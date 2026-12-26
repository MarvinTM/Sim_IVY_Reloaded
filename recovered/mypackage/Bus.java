package mypackage;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Polygon;
import java.util.Iterator;
import java.util.Vector;

public class Bus extends Signal {
   public Bus(String nombre, Vector puntos_, int nbits, int etapa) {
      super(nombre, puntos_, new Registro(nbits));
      this.tipo = 1;
      this.rellenarEtapa(etapa);
   }

   @Override
   public void dibujar(Graphics2D g2, int dH, int dV) {
      new Polygon();
      Iterator it = this.puntos.iterator();
      if (this.resaltado) {
         g2.setPaint(Color.RED);
      } else if (this.activo) {
         if (this.control) {
            g2.setPaint(Color.BLUE);
         } else if (this.importante) {
            if (this.colorImportante != null) {
               g2.setPaint(this.colorImportante);
            } else {
               g2.setPaint(Color.GREEN);
            }
         } else if (this.colorActivado != null) {
            g2.setPaint(this.colorActivado);
         } else {
            g2.setPaint(Color.YELLOW);
         }
      } else {
         g2.setPaint(Color.BLACK);
      }

      Point pt1 = (Point)it.next();
      if (this.empalma) {
         g2.fillOval((int)pt1.getX() - 3 - dH, (int)pt1.getY() - 3 - dV, 6, 6);
      }

      while (it.hasNext()) {
         Point pt2 = (Point)it.next();
         g2.drawLine((int)pt1.getX() - dH, (int)pt1.getY() - dV, (int)pt2.getX() - dH, (int)pt2.getY() - dV);
         g2.drawLine((int)pt1.getX() - 1 - dH, (int)pt1.getY() - 1 - dV, (int)pt2.getX() - 1 - dH, (int)pt2.getY() - 1 - dV);
         g2.drawLine((int)pt1.getX() + 1 - dH, (int)pt1.getY() + 1 - dV, (int)pt2.getX() + 1 - dH, (int)pt2.getY() + 1 - dV);
         g2.drawLine((int)pt1.getX() + 1 - dH, (int)pt1.getY() - 1 - dV, (int)pt2.getX() + 1 - dH, (int)pt2.getY() - 1 - dV);
         g2.drawLine((int)pt1.getX() - 1 - dH, (int)pt1.getY() + 1 - dV, (int)pt2.getX() - 1 - dH, (int)pt2.getY() + 1 - dV);
         pt1 = pt2;
      }
   }

   @Override
   public void dibujarExterior(Graphics2D g2) {
      if (this.puntosExterior != null) {
         new Polygon();
         Iterator it = this.puntosExterior.iterator();
         int dH = 0;
         int dV = 0;
         if (this.resaltado) {
            g2.setPaint(Color.RED);
         } else if (this.activo) {
            if (this.control) {
               g2.setPaint(Color.BLUE);
            } else if (this.importante) {
               if (this.colorImportante != null) {
                  g2.setPaint(this.colorImportante);
               } else {
                  g2.setPaint(Color.GREEN);
               }
            } else if (this.colorActivado != null) {
               g2.setPaint(this.colorActivado);
            } else {
               g2.setPaint(Color.YELLOW);
            }
         } else {
            g2.setPaint(Color.BLACK);
         }

         Point pt1 = (Point)it.next();
         if (this.empalma) {
            g2.fillOval((int)pt1.getX() - 3 - dH, (int)pt1.getY() - 3 - dV, 6, 6);
         }

         while (it.hasNext()) {
            Point pt2 = (Point)it.next();
            g2.drawLine((int)pt1.getX() - dH, (int)pt1.getY() - dV, (int)pt2.getX() - dH, (int)pt2.getY() - dV);
            g2.drawLine((int)pt1.getX() - 1 - dH, (int)pt1.getY() - 1 - dV, (int)pt2.getX() - 1 - dH, (int)pt2.getY() - 1 - dV);
            g2.drawLine((int)pt1.getX() + 1 - dH, (int)pt1.getY() + 1 - dV, (int)pt2.getX() + 1 - dH, (int)pt2.getY() + 1 - dV);
            g2.drawLine((int)pt1.getX() + 1 - dH, (int)pt1.getY() - 1 - dV, (int)pt2.getX() + 1 - dH, (int)pt2.getY() - 1 - dV);
            g2.drawLine((int)pt1.getX() - 1 - dH, (int)pt1.getY() + 1 - dV, (int)pt2.getX() - 1 - dH, (int)pt2.getY() + 1 - dV);
            pt1 = pt2;
         }
      }
   }

   @Override
   public boolean estaEnPosicion(Point p, int dH, int dV) {
      Iterator it = this.puntos.iterator();
      Point pt1 = (Point)it.next();
      if (!it.hasNext()) {
         return false;
      }

      Point pt2;
      for (pt2 = (Point)it.next(); it.hasNext() && !this.condicionColision(p, pt1, pt2, dH, dV); pt2 = (Point)it.next()) {
         pt1 = pt2;
      }

      return this.condicionColision(p, pt1, pt2, dH, dV);
   }

   @Override
   public boolean estaEnPosicionExterior(Point p) {
      if (this.puntosExterior == null) {
         return false;
      }

      int dH = 0;
      int dV = 0;
      Iterator it = this.puntosExterior.iterator();
      Point pt1 = (Point)it.next();
      if (!it.hasNext()) {
         return false;
      }

      Point pt2;
      for (pt2 = (Point)it.next(); it.hasNext() && !this.condicionColision(p, pt1, pt2, dH, dV); pt2 = (Point)it.next()) {
         pt1 = pt2;
      }

      return this.condicionColision(p, pt1, pt2, dH, dV);
   }

   private boolean condicionColision(Point p, Point pt1, Point pt2, int dH, int dV) {
      int ap = 2;
      return p.getX() >= this.min(pt1.getX(), pt2.getX()) - dH - ap
         && p.getX() <= this.max(pt1.getX(), pt2.getX()) - dH + ap
         && p.getY() >= this.min(pt1.getY(), pt2.getY()) - dV - ap
         && p.getY() <= this.max(pt1.getY(), pt2.getY()) - dV + ap;
   }

   private double max(double a, double b) {
      return a > b ? a : b;
   }

   private double min(double a, double b) {
      return a < b ? a : b;
   }
}
