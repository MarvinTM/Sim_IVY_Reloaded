package mypackage;

import java.io.*;
import java.lang.reflect.Field;
import java.nio.file.*;
import java.util.*;

/**
 * Development only. Runs programs on the original JAR and records every register, pipeline field and signal.
 * Args: input file, output file, mode, share index, share count. Input: one program per line, "gpr,...;text=hexword;...".
 * Output: one line per run, cycles separated by '|', holding only the values that changed as id=hex.
 */
public class Probe {
  static String hex(Registro r) { return new java.math.BigInteger(r.valorEnBinario(), 2).toString(16); }
  static Registro word(long v) { return Registro.regBin(32, String.format("%32s", Long.toBinaryString(v & 0xffffffffL)).replace(' ', '0')); }

  public static void main(String[] a) throws Exception {
    System.setOut(new PrintStream(OutputStream.nullOutputStream()));
    int mode = Integer.parseInt(a[2]), share = Integer.parseInt(a[3]), shares = Integer.parseInt(a[4]);
    List<Field> fields = new ArrayList<>();
    for (Field f : Microprocesador.class.getDeclaredFields()) {
      f.setAccessible(true);
      if (Registro.class.isAssignableFrom(f.getType()) || Signal.class.isAssignableFrom(f.getType())) fields.add(f);
    }
    List<String> in = Files.readAllLines(Path.of(a[0]));
    try (PrintWriter out = new PrintWriter(a[1])) {
      for (int p = share; p < in.size(); p += shares) {
        String[] parts = in.get(p).split(";");
        if (mode == 3 && in.get(p).contains("MOVEIST")) continue; // D5 changes its timing
        Microprocesador m = new Microprocesador(32, 32, mode);
        String[] gpr = parts[0].split(",");
        for (int i = 0; i < gpr.length; i++) m.obtenerGPR(i).copiar(word(Long.parseLong(gpr[i])));
        for (int i = 1; i < parts.length; i++) {
          String[] both = parts[i].split("=");
          Registro w = word(Long.parseLong(both[1], 16)), own = null;
          try { own = new Instruccion(both[0]).palabra; } catch (RuntimeException e) { /* reported below */ }
          if (own == null || !own.valorEnBinario().equals(w.valorEnBinario()))
            System.err.println("1.2 assembler: " + both[0] + " -> " + (own == null ? "rejected" : hex(own)) + ", expected " + both[1]);
          for (int b = 0; b < 4; b++) m.mem.enviarByte(word(4L * (i - 1) + b), w.segmento(8 * b, 8 * b + 7));
        }
        StringBuilder line = new StringBuilder(p + " " + mode + " ");
        Map<String, String> last = new HashMap<>();
        for (int c = 1; c <= 32; c++) {
          if (m.pc.segmento(30, 31).valorEnDecimal() != 0) break;
          m.ejecutarCiclo();
          if (c > 1) line.append('|');
          Map<String, String> now = new LinkedHashMap<>();
          for (Field f : fields) {
            Object v = f.get(m);
            if (v != null) now.put(f.getName(), hex(v instanceof Registro ? (Registro) v : ((Signal) v).obtenerValor()));
          }
          for (int i = 0; i < 32; i++) now.put("R" + i, hex(m.obtenerGPR(i)));
          for (int i = 0; i < 8; i++) { now.put("M" + (1024 + 4 * i), hex(m.mem.palabra(256 + i))); }
          Instruccion[] stages = {m.inst1, m.inst2, m.inst3, m.inst4, m.inst5};
          for (int i = 0; i < 5; i++) now.put("@" + i, stages[i] == null ? "-" : hex(stages[i].miDireccion));
          now.forEach((k, v) -> { if (!v.equals(last.getOrDefault(k, "0"))) line.append(k).append('=').append(v).append(' '); });
          last.putAll(now);
        }
        out.println(line);
      }
    }
  }
}
