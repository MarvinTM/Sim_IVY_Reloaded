package mypackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Vector;

public class Memoria implements Serializable {
   Vector posiciones;
   int num_palabras;
   int num_bytes_palabra;
   int retardo;
   int num_bits_direccion;

   public Memoria(int num_bits_direccion_, int num_bytes_palabra_, int num_palabras_) {
      this.num_palabras = num_palabras_;
      this.num_bytes_palabra = num_bytes_palabra_;
      float num_bytes_total = this.num_palabras * this.num_bytes_palabra;
      this.num_bits_direccion = num_bits_direccion_;
      System.out.println(this.num_bits_direccion);
      this.posiciones = new Vector();
   }

   public int numPalabras() {
      return this.num_palabras;
   }

   public int bytesPorPalabra() {
      return this.num_bytes_palabra;
   }

   public int bitsPorDireccion() {
      return this.num_bits_direccion;
   }

   public Registro palabra(int num_palabra) {
      Registro reg_resultante = new Registro(0);
      Registro dir = new Registro(this.num_bits_direccion);

      for (int i = 0; i < this.num_bytes_palabra; i++) {
         dir.rellenarConDecimal(this.num_bytes_palabra * num_palabra + i);
         reg_resultante = reg_resultante.concatenarCon(this.leerByte(dir));
      }

      return reg_resultante;
   }

   public Registro leerByte(Registro direccion) {
      Registro resul = new Registro(8);
      Iterator it = this.posiciones.iterator();
      if (!it.hasNext()) {
         resul.rellenarConDecimal(0);
      } else {
         Posicion p = (Posicion)it.next();

         while (it.hasNext() && !p.direccion.valorEnHexadecimal().equals(direccion.valorEnHexadecimal())) {
            p = (Posicion)it.next();
         }

         if (p.direccion.valorEnHexadecimal().equals(direccion.valorEnHexadecimal())) {
            resul.rellenarConBinario(p.dato.valorEnBinario());
         } else {
            resul.rellenarConDecimal(0);
         }
      }

      return resul;
   }

   public void enviarByte(Registro direccion, Registro dato) {
      Iterator it = this.posiciones.iterator();
      if (!it.hasNext()) {
         Posicion pr = new Posicion(direccion, dato);
         this.posiciones.add(pr);
      } else {
         Posicion p = (Posicion)it.next();

         while (it.hasNext() && !p.direccion.valorEnHexadecimal().equals(direccion.valorEnHexadecimal())) {
            p = (Posicion)it.next();
         }

         if (p.direccion.valorEnHexadecimal().equals(direccion.valorEnHexadecimal())) {
            p.dato.rellenarConBinario(dato.valorEnBinario());
         } else {
            Posicion pr = new Posicion(direccion, dato);
            this.posiciones.add(pr);
         }
      }
   }

   public void vaciarMemoria() {
      this.posiciones.clear();
   }
}
