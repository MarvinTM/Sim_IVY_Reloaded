package mypackage;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Point;
import java.io.Serializable;
import java.math.BigInteger;
import javax.swing.text.Document;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyleContext;

public class Registro implements Serializable {
   protected boolean[] bits;
   protected int num_bits;
   protected int modo;
   protected int etapa;
   protected int posicion_nombre;
   protected String nombre;
   protected String descripcion;
   protected boolean resaltado;
   protected boolean activado;
   protected boolean importante;
   protected int coordx;
   protected int coordy;
   protected Color colorActivado;
   protected Color colorImportante;

   void $init$() {
      this.descripcion = "";
   }

   public Registro(int anchura) {
      this.$init$();
      this.num_bits = anchura;
      this.bits = new boolean[this.num_bits];

      for (int i = 0; i < this.num_bits; i++) {
         this.bits[i] = false;
      }

      this.activado = false;
      this.importante = false;
   }

   public Registro(int anchura, String nombre_, int modo_, int posicion_nombre_, int coordx_, int coordy_) {
      this.$init$();
      this.num_bits = anchura;
      this.bits = new boolean[this.num_bits];

      for (int i = 0; i < this.num_bits; i++) {
         this.bits[i] = false;
      }

      this.nombre = nombre_;
      this.modo = modo_;
      this.resaltado = false;
      this.activado = false;
      this.posicion_nombre = posicion_nombre_;
      this.coordx = coordx_;
      this.coordy = coordy_;
   }

   public static Registro regDec(int nbits, int num) {
      Registro r = new Registro(nbits);
      r.rellenarConDecimal(num);
      return r;
   }

   public static Registro regBin(int nbits, String bin) {
      Registro r = new Registro(nbits);
      r.rellenarConBinario(bin);
      return r;
   }

   public int numBits() {
      return this.num_bits;
   }

   public void rellenarConBinario(String valoresBinarios) {
      try {
         if (valoresBinarios.length() > this.num_bits) {
            System.out.println("Error en la asignación binaria del valor de un registro. Anchura mayor que la del registro.");
         } else {
            int i;
            for (i = 0; i < this.num_bits - valoresBinarios.length(); i++) {
               this.bits[i] = false;
            }

            for (int z = i; z < this.num_bits; z++) {
               if (valoresBinarios.charAt(z - i) == '1') {
                  this.bits[z] = true;
               } else if (valoresBinarios.charAt(z - i) == '0') {
                  this.bits[z] = false;
               } else {
                  System.out.println("Error en la asignación de valor a un registro. Cadena formada por datos no permitidos.");
               }
            }
         }
      } catch (Exception e) {
         System.out.println("Error en la asignación binaria a un registro.");
      }
   }

   public void rellenarConDecimal(int valorDecimal) {
      int aux = valorDecimal;
      if (aux <= 0) {
         for (int i = 0; i < this.num_bits; i++) {
            this.bits[i] = false;
         }
      } else {
         int posicion;
         for (posicion = this.num_bits - 1; aux > 1; posicion--) {
            if (aux % 2 == 0) {
               this.bits[posicion] = false;
               aux /= 2;
            } else {
               this.bits[posicion] = true;
               aux = (aux - 1) / 2;
            }
         }

         this.bits[posicion] = true;

         for (int i = posicion - 1; i >= 0; i--) {
            this.bits[i] = false;
         }
      }
   }

   public void imprimirBits() {
      for (int i = 0; i < this.num_bits; i++) {
         if (this.bits[i]) {
            System.out.println("1");
         } else {
            System.out.println("0");
         }
      }
   }

   public void rellenarConDecimalString(String valorDecimal) {
      try {
         int resto = 0;
         int expon = 0;
         BigInteger num = new BigInteger(valorDecimal);
         String arrayBinario = "";
         if (num.compareTo(new BigInteger("0")) < 0) {
            for (BigInteger var8 = num.multiply(new BigInteger("-1")); var8.compareTo(new BigInteger("0")) > 0; var8 = var8.divide(new BigInteger("2"))) {
               arrayBinario = new Integer(var8.mod(new BigInteger("2")).intValue()).toString().concat(arrayBinario);
            }

            this.rellenarConBinario(regBin(this.num_bits, arrayBinario).complementoA2().valorEnBinario());
         } else {
            while (num.compareTo(new BigInteger("0")) > 0) {
               arrayBinario = new Integer(num.mod(new BigInteger("2")).intValue()).toString().concat(arrayBinario);
               num = num.divide(new BigInteger("2"));
            }

            this.rellenarConBinario(arrayBinario);
         }
      } catch (Exception e) {
         System.out.println("Error en la asignación decimal a un registro.");
      }
   }

   public void rellenarConHexadecimal(String valor) {
      try {
         BigInteger num = new BigInteger("0");
         BigInteger expon = new BigInteger("1");
         valor = valor.toUpperCase();

         for (int i = valor.length() - 1; i >= 0; i--) {
            switch (valor.charAt(i)) {
               case '0':
               default:
                  break;
               case '1':
                  num = num.add(new BigInteger("1").multiply(expon));
                  break;
               case '2':
                  num = num.add(new BigInteger("2").multiply(expon));
                  break;
               case '3':
                  num = num.add(new BigInteger("3").multiply(expon));
                  break;
               case '4':
                  num = num.add(new BigInteger("4").multiply(expon));
                  break;
               case '5':
                  num = num.add(new BigInteger("5").multiply(expon));
                  break;
               case '6':
                  num = num.add(new BigInteger("6").multiply(expon));
                  break;
               case '7':
                  num = num.add(new BigInteger("7").multiply(expon));
                  break;
               case '8':
                  num = num.add(new BigInteger("8").multiply(expon));
                  break;
               case '9':
                  num = num.add(new BigInteger("9").multiply(expon));
                  break;
               case 'A':
                  num = num.add(new BigInteger("10").multiply(expon));
                  break;
               case 'B':
                  num = num.add(new BigInteger("11").multiply(expon));
                  break;
               case 'C':
                  num = num.add(new BigInteger("12").multiply(expon));
                  break;
               case 'D':
                  num = num.add(new BigInteger("13").multiply(expon));
                  break;
               case 'E':
                  num = num.add(new BigInteger("14").multiply(expon));
                  break;
               case 'F':
                  num = num.add(new BigInteger("15").multiply(expon));
            }

            expon = expon.multiply(new BigInteger("16"));
         }

         this.rellenarConDecimalString(num.toString());
      } catch (Exception e) {
         System.out.println("Error en la asignación hexadecimal a un registro.");
      }
   }

   public String valorEnBinario() {
      String valor = "";

      for (int i = 0; i < this.num_bits; i++) {
         if (this.bits[i]) {
            valor = valor + '1';
         } else {
            valor = valor + '0';
         }
      }

      return valor;
   }

   public int valorEnDecimal() {
      int valor = 0;
      int expon = 1;

      for (int i = this.num_bits - 1; i >= 0; i--) {
         if (this.bits[i]) {
            valor += 1 * expon;
         }

         expon *= 2;
      }

      return valor;
   }

   public String valorEnDecimalString() {
      BigInteger valor = new BigInteger("0");
      BigInteger expon = new BigInteger("1");

      for (int i = this.num_bits - 1; i >= 0; i--) {
         if (this.bits[i]) {
            valor = valor.add(expon);
         }

         expon = expon.multiply(new BigInteger("2"));
      }

      return valor.toString();
   }

   public String valorEnHexadecimal() {
      return Integer.toHexString(this.valorEnDecimal()).toUpperCase();
   }

   public void modificarModo(int nuevomodo) {
      this.modo = nuevomodo;
   }

   public int obtenerModo() {
      return this.modo;
   }

   public String obtenerNombre() {
      return this.nombre;
   }

   public void resaltar() {
      this.resaltado = true;
   }

   public void desresaltar() {
      this.resaltado = false;
   }

   public void activar() {
      this.activado = true;
   }

   public void desactivar() {
      this.activado = false;
   }

   public void esImportante() {
      this.importante = true;
   }

   public void yaNoEsImportante() {
      this.importante = false;
   }

   public void rellenarEtapa(int etapa) {
      this.etapa = etapa;
   }

   public int obtenerEtapa() {
      return this.etapa;
   }

   public void rellenarDescripcion(String s) {
      this.descripcion = s;
   }

   public String obtenerDescripcion() {
      return this.descripcion;
   }

   public void incorporarDescripcion(Document doc) {
      try {
         Style normal = StyleContext.getDefaultStyleContext().getStyle("default");
         Style negrita = StyleContext.getDefaultStyleContext().getStyle("default");
         StyleConstants.setBold(negrita, true);
         StyleConstants.setFontSize(negrita, 10);
         doc.insertString(doc.getLength(), this.nombre + "\n", negrita);
         StyleConstants.setBold(normal, false);
         StyleConstants.setFontSize(normal, 10);
         doc.insertString(doc.getLength(), this.descripcion, normal);
      } catch (Exception e) {
         System.out.println("Excepcion al añadir la descripción de un registro.");
      }
   }

   public boolean estaEnPosicion(Point p, int desH, int desV) {
      int x = this.coordx - desH;
      int y = this.coordy - desV;
      return x <= p.getX() && x + 75 >= p.getX() && y < p.getY() && y + 15 >= p.getY();
   }

   public void rellenarColorActivado(Color c) {
      this.colorActivado = c;
   }

   public void rellenarColorImportante(Color c) {
      this.colorImportante = c;
   }

   public void dibujar(Graphics2D g2, int desH, int desV) {
      int x = this.coordx - desH;
      int y = this.coordy - desV;
      Paint pa = g2.getPaint();
      Font f = g2.getFont();
      int tamanyo_anterior = f.getSize();
      g2.setFont(new Font(f.getFontName(), f.getStyle(), 10));
      g2.setPaint(Color.LIGHT_GRAY);
      g2.fillRect(x, y - 10, 75, 25);
      Color c;
      if (this.resaltado) {
         c = Color.RED;
      } else if (this.importante) {
         if (this.colorImportante != null) {
            c = this.colorImportante;
         } else {
            c = Color.GREEN;
         }
      } else if (this.activado) {
         if (this.colorActivado != null) {
            c = this.colorActivado;
         } else {
            c = Color.YELLOW;
         }
      } else {
         c = Color.LIGHT_GRAY;
      }

      Color colorTexto;
      if ((c.getBlue() + c.getRed() + c.getGreen()) / 3 > 128) {
         colorTexto = Color.BLACK;
      } else {
         colorTexto = Color.WHITE;
      }

      g2.setPaint(c);
      g2.fillRect(x + 1, y + 1, 64, 14);
      g2.setPaint(Color.BLACK);
      g2.drawRect(x, y, 65, 15);
      if (this.modo == 0) {
         double a = Math.pow(2.0, this.num_bits);

         for (int numcifras = 0; a > 10.0; numcifras++) {
            a /= 10.0;
         }

         g2.drawRect(x + 65, y, 9, 15);
         g2.drawString("d", x + 67, y + 13);
         g2.setPaint(colorTexto);
         String v = this.valorEnDecimalString();
         if (v.length() > 10) {
            v = v.substring(0, 9) + "...";
         }

         g2.drawString(v, x + 2, y + 13);
      } else if (this.modo == 1) {
         g2.drawRect(x + 65, y, 9, 15);
         g2.drawString("b", x + 67, y + 13);
         if (this.num_bits > 12) {
            String reg = "";

            for (int i = 0; i < 9; i++) {
               if (this.bits[i]) {
                  reg = reg + "1";
               } else {
                  reg = reg + "0";
               }
            }

            reg = reg + "...";
            g2.setPaint(colorTexto);
            g2.drawString(reg, x + 2, y + 13);
         } else {
            g2.setPaint(colorTexto);
            if (this.num_bits == 11) {
               g2.drawString(this.valorEnBinario(), x + 1, y + 13);
            } else {
               g2.drawString(this.valorEnBinario(), x + 2, y + 13);
            }
         }
      } else if (this.modo == 2) {
         double a = Math.pow(2.0, this.num_bits);

         for (int numcifras = 0; a > 16.0; numcifras++) {
            a /= 16.0;
         }

         g2.drawRect(x + 65, y, 9, 15);
         g2.drawString("h", x + 67, y + 13);
         g2.setPaint(colorTexto);
         g2.drawString(this.valorEnHexadecimal(), x + 2, y + 13);
      }

      g2.setPaint(Color.BLACK);
      if (this.posicion_nombre == 0) {
         g2.drawString(this.nombre, x - this.nombre.length() * 5 - 5, y + 13);
      } else if (this.posicion_nombre == 1) {
         g2.drawString(this.nombre, x + 2, y - 2);
      }

      g2.setFont(new Font(f.getFontName(), f.getStyle(), tamanyo_anterior));
      g2.setPaint(pa);
   }

   public Registro concatenarCon(Registro r) {
      Registro resul = new Registro(r.num_bits + this.num_bits);

      int pos;
      for (pos = 0; pos < this.num_bits; pos++) {
         resul.bits[pos] = this.bits[pos];
      }

      for (int i = 0; i < r.num_bits; i++) {
         resul.bits[pos + i] = r.bits[i];
      }

      return resul;
   }

   public static Registro suma(Registro r1, Registro r2) {
      if (r1.numBits() != r2.numBits()) {
         System.out.println("Error en suma de registros. Los registros no tienen igual anchura.");
         return null;
      }

      Registro resul = new Registro(r1.numBits());
      boolean acarreo = false;

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] ^ r2.bits[i] ^ acarreo;
         acarreo = r1.bits[i] && r2.bits[i] || r2.bits[i] && acarreo || r1.bits[i] && acarreo;
      }

      return resul;
   }

   public static Registro resta(Registro r1, Registro r2) {
      if (r1.numBits() != r2.numBits()) {
         System.out.println("Error en resta de registros. Los registros no tienen igual anchura.");
         return null;
      }

      Registro resul = new Registro(r1.numBits());
      boolean acarreo = true;

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] ^ r2.bits[i] ^ true ^ acarreo;
         acarreo = r1.bits[i] && !r2.bits[i] || !r2.bits[i] && acarreo || r1.bits[i] && acarreo;
      }

      return resul;
   }

   public static Registro and(Registro r1, Registro r2) {
      if (r1.numBits() != r2.numBits()) {
         System.out.println("Error en AND de registros. Los registros no tienen igual anchura.");
         return null;
      }

      Registro resul = new Registro(r1.numBits());

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] && r2.bits[i];
      }

      return resul;
   }

   public static Registro or(Registro r1, Registro r2) {
      if (r1.numBits() != r2.numBits()) {
         System.out.println("Error en OR de registros. Los registros no tienen igual anchura.");
         return null;
      }

      Registro resul = new Registro(r1.numBits());

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] || r2.bits[i];
      }

      return resul;
   }

   public static Registro not(Registro r1) {
      Registro resul = new Registro(r1.numBits());

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] ^ true;
      }

      return resul;
   }

   public Registro extSigno(int nbits) {
      Registro r = new Registro(nbits);

      for (int i = 0; i < nbits - this.num_bits; i++) {
         r.bits[i] = this.bits[0];
      }

      for (int var4 = nbits - this.num_bits; var4 < nbits; var4++) {
         r.bits[var4] = this.bits[var4 - (nbits - this.num_bits)];
      }

      return r;
   }

   public boolean mayorQue(Registro r) {
      int n = this.num_bits;
      int i = 0;

      while (this.bits[i] == r.bits[i] && i < n - 1) {
         i++;
      }

      return this.bits[i] && !r.bits[i];
   }

   public boolean menorQue(Registro r) {
      int n = this.num_bits;
      int i = 0;

      while (this.bits[i] == r.bits[i] && i < n - 1) {
         i++;
      }

      return !this.bits[i] && r.bits[i];
   }

   public boolean igual(Registro r) {
      int n = this.num_bits;
      int i = 0;

      while (this.bits[i] == r.bits[i] && i < n - 1) {
         i++;
      }

      return this.bits[i] == r.bits[i];
   }

   public void copiar(Registro r) {
      for (int i = 0; i < this.num_bits; i++) {
         this.bits[i] = r.bits[i];
      }
   }

   public void copiar(Registro r, int izda, int dcha) {
      for (int i = izda; i <= dcha; i++) {
         this.bits[i - izda] = r.bits[i];
      }
   }

   public Registro segmento(int izda, int dcha) {
      Registro r = new Registro(dcha - izda + 1);

      for (int i = izda; i <= dcha; i++) {
         r.bits[i - izda] = this.bits[i];
      }

      return r;
   }

   public static Registro shiftizda(Registro r) {
      Registro d = new Registro(r.num_bits);

      for (int i = 1; i < r.num_bits; i++) {
         d.bits[i - 1] = r.bits[i];
      }

      d.bits[r.num_bits - 1] = false;
      return d;
   }

   public static Registro rotizda(Registro r) {
      Registro d = new Registro(r.num_bits);
      System.out.println("Registro que entra: " + r.valorEnBinario());

      for (int i = 1; i < r.num_bits; i++) {
         d.bits[i - 1] = r.bits[i];
      }

      d.bits[r.num_bits - 1] = r.bits[0];
      System.out.println("Registro que sale: " + d.valorEnBinario());
      return d;
   }

   public static Registro shiftdcha(Registro r) {
      Registro d = new Registro(r.num_bits);

      for (int i = 0; i < r.num_bits - 1; i++) {
         d.bits[i + 1] = r.bits[i];
      }

      d.bits[0] = false;
      return d;
   }

   public static Registro rotdcha(Registro r) {
      Registro d = new Registro(r.num_bits);

      for (int i = 0; i < r.num_bits - 1; i++) {
         d.bits[i + 1] = r.bits[i];
      }

      d.bits[0] = r.bits[r.num_bits - 1];
      return d;
   }

   public static Registro shiftizda(Registro r, Registro nbits) {
      Registro resul = new Registro(r.numBits());
      resul.copiar(r);

      for (int i = 0; i < nbits.valorEnDecimal(); i++) {
         resul = shiftizda(resul);
      }

      return resul;
   }

   public static Registro rotizda(Registro r, Registro nbits) {
      Registro resul = new Registro(r.numBits());
      resul.copiar(r);

      for (int i = 0; i < nbits.valorEnDecimal(); i++) {
         resul = rotizda(resul);
      }

      return resul;
   }

   public static Registro shiftdcha(Registro r, Registro nbits) {
      Registro resul = new Registro(r.numBits());
      resul.copiar(r);

      for (int i = 0; i < nbits.valorEnDecimal(); i++) {
         resul = shiftdcha(resul);
      }

      return resul;
   }

   public static Registro rotdcha(Registro r, Registro nbits) {
      Registro resul = new Registro(r.numBits());
      resul.copiar(r);

      for (int i = 0; i < nbits.valorEnDecimal(); i++) {
         resul = rotdcha(resul);
      }

      return resul;
   }

   public static Registro producto(Registro r1o, Registro r2o) {
      Registro r1 = new Registro(r1o.num_bits);
      Registro r2 = new Registro(r2o.num_bits);
      r1.copiar(r1o);
      r2.copiar(r2o);
      Registro[] filas = new Registro[r2.num_bits];

      for (int i = 0; i < r2.num_bits; i++) {
         filas[i] = new Registro(r1.num_bits);

         for (int j = 0; j < r1.num_bits; j++) {
            filas[i].bits[j] = r2.bits[r2.num_bits - i - 1] && r1.bits[j];
         }
      }

      boolean acarreo = false;
      Registro resultado = new Registro(r1.num_bits * 2);
      resultado.rellenarConDecimal(0);

      for (int i = 0; i < r2.num_bits; i++) {
         acarreo = false;

         for (int j = r1.num_bits - 1; j >= 0; j--) {
            boolean res = resultado.bits[j + r1.num_bits - i] ^ filas[i].bits[j] ^ acarreo;
            acarreo = resultado.bits[j + r1.num_bits - i] && filas[i].bits[j] || filas[i].bits[j] && acarreo || resultado.bits[j + r1.num_bits - i] && acarreo;
            resultado.bits[j + r1.num_bits - i] = res;
         }
      }

      return resultado;
   }

   public static Registro cociente(Registro r1, Registro r2) {
      Registro dividendo = new Registro(r1.num_bits);
      dividendo.copiar(r1);
      Registro divisor = new Registro(r2.num_bits);
      divisor.copiar(r2);
      Registro cociente = new Registro(r1.num_bits);
      cociente.rellenarConDecimal(0);
      Registro resto = new Registro(r1.num_bits);
      resto.rellenarConDecimal(0);
      if (divisor.valorEnDecimal() == 0) {
         for (int i = 0; i < cociente.num_bits; i++) {
            cociente.bits[i] = true;
         }

         return cociente;
      } else {
         if (divisor.mayorQue(dividendo)) {
            return cociente;
         }

         Registro d = new Registro(r1.num_bits);

         int numbits;
         for (numbits = r1.num_bits; resto.menorQue(divisor); numbits--) {
            boolean bit = dividendo.bits[0];
            resto = shiftizda(resto);
            resto.bits[resto.num_bits - 1] = bit;
            d.copiar(dividendo);
            dividendo = shiftizda(dividendo);
         }

         dividendo.copiar(d);
         resto = shiftdcha(resto);
         numbits++;

         for (int i = 0; i < numbits; i++) {
            boolean var14 = dividendo.bits[0];
            resto = shiftizda(resto);
            resto.bits[resto.num_bits - 1] = var14;
            Registro t = resta(resto, divisor);
            boolean q = t.bits[0] ^ true;
            dividendo = shiftizda(dividendo);
            cociente = shiftizda(cociente);
            cociente.bits[cociente.num_bits - 1] = q;
            if (q) {
               resto.copiar(t);
            }
         }

         return cociente;
      }
   }

   public static Registro resto(Registro r1, Registro r2) {
      Registro dividendo = new Registro(r1.num_bits);
      dividendo.copiar(r1);
      Registro divisor = new Registro(r2.num_bits);
      divisor.copiar(r2);
      Registro cociente = new Registro(r1.num_bits);
      cociente.rellenarConDecimal(0);
      Registro resto = new Registro(r1.num_bits);
      resto.rellenarConDecimal(0);
      if (divisor.valorEnDecimal() == 0) {
         for (int i = 0; i < resto.num_bits; i++) {
            resto.bits[i] = true;
         }

         return resto;
      } else {
         if (divisor.mayorQue(dividendo)) {
            return dividendo;
         }

         Registro d = new Registro(r1.num_bits);

         int numbits;
         for (numbits = r1.num_bits; resto.menorQue(divisor); numbits--) {
            boolean bit = dividendo.bits[0];
            resto = shiftizda(resto);
            resto.bits[resto.num_bits - 1] = bit;
            d.copiar(dividendo);
            dividendo = shiftizda(dividendo);
         }

         dividendo.copiar(d);
         resto = shiftdcha(resto);
         numbits++;

         for (int i = 0; i < numbits; i++) {
            boolean var14 = dividendo.bits[0];
            resto = shiftizda(resto);
            resto.bits[resto.num_bits - 1] = var14;
            Registro t = resta(resto, divisor);
            boolean q = t.bits[0] ^ true;
            dividendo = shiftizda(dividendo);
            cociente = shiftizda(cociente);
            cociente.bits[cociente.num_bits - 1] = q;
            if (q) {
               resto.copiar(t);
            }
         }

         return resto;
      }
   }

   public boolean esNegativo() {
      return this.bits[0];
   }

   public Registro complementoA2() {
      Registro r = not(this);
      return suma(r, regDec(this.num_bits, 1));
   }

   public static Registro muls(Registro r1, Registro r2) {
      boolean negativo = false;
      Registro op1 = new Registro(r1.numBits());
      Registro op2 = new Registro(r2.numBits());
      if (r1.esNegativo()) {
         negativo ^= true;
         op1 = r1.complementoA2();
      } else {
         op1.copiar(r1);
      }

      if (r2.esNegativo()) {
         negativo ^= true;
         op2 = r2.complementoA2();
      } else {
         op2.copiar(r2);
      }

      Registro p = producto(op1, op2);
      if (negativo) {
         p = p.complementoA2();
      }

      return p;
   }

   public static Registro divs(Registro r1, Registro r2) {
      boolean negativo = false;
      Registro op1 = new Registro(r1.numBits());
      Registro op2 = new Registro(r2.numBits());
      if (r2.valorEnDecimal() != 0) {
         if (r1.esNegativo()) {
            negativo ^= true;
            op1 = r1.complementoA2();
         } else {
            op1.copiar(r1);
         }

         if (r2.esNegativo()) {
            negativo ^= true;
            op2 = r2.complementoA2();
         } else {
            op2.copiar(r2);
         }

         Registro p = cociente(op1, op2);
         if (negativo) {
            p = p.complementoA2();
         }

         return p;
      } else {
         Registro cociente = new Registro(r1.num_bits);

         for (int i = 0; i < cociente.num_bits; i++) {
            cociente.bits[i] = true;
         }

         return cociente;
      }
   }

   public static Registro rests(Registro r1, Registro r2) {
      Registro op1 = new Registro(r1.numBits());
      Registro op2 = new Registro(r2.numBits());
      if (r2.valorEnDecimal() != 0) {
         if (r1.esNegativo()) {
            op1 = r1.complementoA2();
         } else {
            op1.copiar(r1);
         }

         if (r2.esNegativo()) {
            op2 = r2.complementoA2();
         } else {
            op2.copiar(r2);
         }

         Registro resul = resto(op1, op2);
         if (r1.esNegativo()) {
            resul = resul.complementoA2();
         }

         return resul;
      } else {
         Registro resto = new Registro(r1.num_bits);

         for (int i = 0; i < resto.num_bits; i++) {
            resto.bits[i] = true;
         }

         return resto;
      }
   }

   public static Registro acarreoSuma(Registro r1, Registro r2) {
      Registro resul = new Registro(r1.numBits());
      boolean acarreo = false;

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] ^ r2.bits[i] ^ acarreo;
         acarreo = r1.bits[i] && r2.bits[i] || r2.bits[i] && acarreo || r1.bits[i] && acarreo;
      }

      return acarreo ? regDec(1, 1) : regDec(1, 0);
   }

   public static Registro acarreoResta(Registro r1, Registro r2) {
      Registro resul = new Registro(r1.numBits());
      boolean acarreo = false;
      r2 = r2.complementoA2();

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] ^ r2.bits[i] ^ acarreo;
         acarreo = r1.bits[i] && r2.bits[i] || r2.bits[i] && acarreo || r1.bits[i] && acarreo;
      }

      return acarreo ? regDec(1, 0) : regDec(1, 1);
   }

   public static Registro overflowSuma(Registro r1, Registro r2) {
      Registro resul = new Registro(r1.numBits());
      boolean acarreo = false;
      boolean acarreoviejo = false;

      for (int i = r1.numBits() - 1; i >= 0; i--) {
         resul.bits[i] = r1.bits[i] ^ r2.bits[i] ^ acarreo;
         acarreoviejo = acarreo;
         acarreo = r1.bits[i] && r2.bits[i] || r2.bits[i] && acarreo || r1.bits[i] && acarreo;
      }

      return acarreo ^ acarreoviejo ? regDec(1, 1) : regDec(1, 0);
   }

   public static Registro overflowResta(Registro r1, Registro r2) {
      return overflowSuma(r1, r2.complementoA2());
   }
}
