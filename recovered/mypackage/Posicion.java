package mypackage;

import java.io.Serializable;

public class Posicion implements Serializable {
   public Registro direccion;
   public Registro dato;

   public Posicion(Registro dir, Registro dat) {
      this.direccion = new Registro(dir.numBits());
      this.dato = new Registro(dat.numBits());
      this.direccion.copiar(dir);
      this.dato.copiar(dat);
   }
}
