package mypackage;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.io.Serializable;
import java.util.Vector;

public abstract class Signal implements Serializable {
   Vector puntos;
   Vector puntosExterior;
   protected String nombre;
   protected String descripcion;
   protected boolean resaltado;
   protected int tipo;
   protected boolean control;
   protected boolean empalma;
   protected boolean activo;
   protected boolean importante;
   protected Registro valorSignal;
   protected int etapa;
   protected Color colorImportante;
   protected Color colorActivado;

   void $init$() {
      this.puntosExterior = null;
      this.descripcion = "";
      this.resaltado = false;
      this.activo = false;
      this.importante = false;
   }

   public Signal(String nombre_, Vector puntos_, Registro r) {
      this.$init$();
      this.nombre = nombre_;
      this.puntos = new Vector();
      this.puntos.addAll(puntos_);
      this.valorSignal = new Registro(r.numBits());
      this.valorSignal.rellenarConBinario(r.valorEnBinario());
   }

   public String obtenerNombre() {
      return this.nombre;
   }

   public String obtenerDescripcion() {
      return this.descripcion;
   }

   public void rellenarDescripcion(String s) {
      this.descripcion = s;
   }

   public int obtenerTipo() {
      return this.tipo;
   }

   public void resaltar() {
      this.resaltado = true;
   }

   public void desresaltar() {
      this.resaltado = false;
   }

   public void rellenarControl(boolean b) {
      this.control = b;
   }

   public boolean obtenerControl() {
      return this.control;
   }

   public void rellenarEmpalma(boolean b) {
      this.empalma = b;
   }

   public boolean obtenerEmpalma(boolean b) {
      return this.empalma;
   }

   public void activar() {
      this.activo = true;
   }

   public void desactivar() {
      this.activo = false;
   }

   public void esImportante() {
      this.importante = true;
   }

   public void yaNoEsImportante() {
      this.importante = false;
   }

   public void rellenarValor(Registro r) {
      this.valorSignal.copiar(r);
   }

   public Registro obtenerValor() {
      return this.valorSignal;
   }

   public void rellenarEtapa(int etapa) {
      this.etapa = etapa;
   }

   public int obtenerEtapa() {
      return this.etapa;
   }

   public void rellenarColorActivado(Color c) {
      this.colorActivado = c;
   }

   public void rellenarColorImportante(Color c) {
      this.colorImportante = c;
   }

   public void rellenarPuntosExteriores(Vector puntos_) {
      this.puntosExterior = new Vector();
      this.puntosExterior.addAll(puntos_);
   }

   public abstract void dibujar(Graphics2D var1, int var2, int var3);

   public abstract boolean estaEnPosicion(Point var1, int var2, int var3);

   public abstract void dibujarExterior(Graphics2D var1);

   public abstract boolean estaEnPosicionExterior(Point var1);
}
