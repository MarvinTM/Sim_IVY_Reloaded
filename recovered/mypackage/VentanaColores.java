package mypackage;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class VentanaColores extends JFrame {
   private Microprocesador micro;
   private VisorControles visor;
   private int x;
   private int y;

   void $init$() {
      this.x = -100;
      this.y = 0;
   }

   public VentanaColores(Microprocesador m, VisorControles vm) {
      this.$init$();

      try {
         this.micro = m;
         this.visor = vm;
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(179, 147));
      this.setResizable(false);
      this.setTitle("Colores");
      this.addComponentListener(new ComponentAdapter() {
         @Override
         public void componentMoved(ComponentEvent e) {
            VentanaColores.mav$this_componentMoved(VentanaColores.this, e);
         }
      });
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent e) {
            VentanaColores.mav$this_windowClosing(VentanaColores.this, e);
         }

         @Override
         public void windowOpened(WindowEvent e) {
            VentanaColores.mav$this_windowOpened(VentanaColores.this, e);
         }

         @Override
         public void windowActivated(WindowEvent e) {
            VentanaColores.mav$this_windowActivated(VentanaColores.this, e);
         }
      });
   }

   @Override
   public void paint(Graphics g) {
      JPanel jPanel1 = (JPanel)this.getContentPane();
      Graphics2D g2 = (Graphics2D)jPanel1.getGraphics();
      Font f = g2.getFont();
      g2.setFont(new Font(f.getFontName(), f.getStyle(), 10));
      g2.setPaint(Color.LIGHT_GRAY);
      g2.fillRect(0, 0, jPanel1.getWidth(), jPanel1.getHeight());
      int dEsp = 40;
      int dV;
      if (this.micro.tipo != 0 && this.micro.tipo != 1) {
         dV = 55 + dEsp;
         g2.setPaint(Color.BLACK);
         g2.drawRect(3, 3 + dEsp, 20, 10);
         g2.drawString("Desactivado", 25, 13 + dEsp);
         g2.drawString("Activado", 25, 26 + dEsp);
         g2.drawString("Importante", 70, 26 + dEsp);

         for (int i = 0; i < 5; i++) {
            g2.drawRect(35, 28 + i * 13 + dEsp, 20, 10);
            g2.drawRect(80, 28 + i * 13 + dEsp, 20, 10);
            g2.setPaint(this.micro.colorDesactivada[i]);
            g2.fillRect(36, 28 + i * 13 + 1 + dEsp, 19, 9);
            g2.setPaint(this.micro.colorActivada[i]);
            g2.fillRect(81, 28 + i * 13 + 1 + dEsp, 19, 9);
            g2.setPaint(Color.BLACK);
         }

         g2.drawRect(3, 94 + dEsp, 20, 10);
         g2.drawString("Seleccionado", 25, 104 + dEsp);
         g2.drawRect(3, 107 + dEsp, 20, 10);
         g2.drawString("Señal de control", 25, 117 + dEsp);
         g2.setPaint(Color.BLACK);
         g2.fillRect(4, 4 + dEsp, 19, 9);
         g2.setPaint(Color.RED);
         g2.fillRect(4, 95 + dEsp, 19, 9);
         g2.setPaint(Color.BLUE);
         g2.fillRect(4, 108 + dEsp, 19, 9);
      } else {
         dV = 0 + dEsp;
         g2.setPaint(Color.BLACK);
         g2.drawRect(3, 3 + dEsp, 20, 10);
         g2.drawString("Desactivado", 25, 13 + dEsp);
         g2.drawRect(3, 16 + dEsp, 20, 10);
         g2.drawString("Activado", 25, 26 + dEsp);
         g2.drawRect(3, 29 + dEsp, 20, 10);
         g2.drawString("Importante", 25, 39 + dEsp);
         g2.drawRect(3, 42 + dEsp, 20, 10);
         g2.drawString("Seleccionado", 25, 52 + dEsp);
         g2.drawRect(3, 55 + dEsp, 20, 10);
         g2.drawString("Señal de control", 25, 65 + dEsp);
         g2.setPaint(Color.BLACK);
         g2.fillRect(4, 4 + dEsp, 19, 9);
         g2.setPaint(Color.YELLOW);
         g2.fillRect(4, 17 + dEsp, 19, 9);
         g2.setPaint(Color.GREEN);
         g2.fillRect(4, 30 + dEsp, 19, 9);
         g2.setPaint(Color.RED);
         g2.fillRect(4, 43 + dEsp, 19, 9);
         g2.setPaint(Color.BLUE);
         g2.fillRect(4, 56 + dEsp, 19, 9);
      }

      g2.setPaint(Color.WHITE);
      g2.fillRect(0, 67 + dV, 128, 15);
      g2.setPaint(Color.BLACK);
      g2.drawString("En el Visor de la Memoria", 3, 80 + dV);
      g2.drawRect(3, 85 + dV, 20, 10);
      g2.drawString("Byte Escrito", 25, 95 + dV);
      g2.drawRect(3, 98 + dV, 20, 10);
      g2.drawString("PC", 25, 108 + dV);
      g2.drawRect(3, 111 + dV, 20, 10);
      g2.drawString("Registro de Pila", 25, 121 + dV);
      g2.setPaint(Color.GREEN);
      g2.fillRect(4, 86 + dV, 19, 9);
      g2.setPaint(Color.BLUE);
      g2.fillRect(4, 99 + dV, 19, 9);
      g2.setPaint(Color.YELLOW);
      g2.fillRect(4, 112 + dV, 19, 9);
      g2.setPaint(Color.BLACK);
      g2.drawRect(3, 15, 20, 10);
      g2.drawString("Registro escrito", 25, 25);
      g2.setPaint(Color.GREEN);
      g2.fillRect(4, 16, 19, 9);
      g2.setPaint(Color.WHITE);
      g2.fillRect(0, 29, 128, 12);
      g2.setPaint(Color.BLACK);
      g2.drawString("Señales", 40, 39);
      g2.setPaint(Color.WHITE);
      g2.fillRect(0, 0, 128, 15);
      g2.setPaint(Color.BLACK);
      g2.setFont(new Font(f.getFontName(), f.getStyle(), 9));
      g2.drawString("Registros Propósito General", 0, 12);
   }

   private void this_windowClosing(WindowEvent e) {
      this.visor.cerrarVentanaColores();
   }

   private void this_windowOpened(WindowEvent e) {
   }

   private void this_windowActivated(WindowEvent e) {
      if (this.micro.tipo != 0 && this.micro.tipo != 1) {
         this.setSize(128, 255);
      } else {
         this.setSize(128, 200);
      }

      if (this.x == -100) {
         this.x = this.visor.getX() + this.visor.getWidth() - this.getWidth() - 30;
         this.y = this.visor.getY();
      }

      this.setLocation(this.x, this.y);
   }

   private void this_componentMoved(ComponentEvent e) {
      this.x = (int)this.getLocation().getX();
      this.y = (int)this.getLocation().getY();
   }

   static void mav$this_componentMoved(VentanaColores var0, ComponentEvent var1) {
      var0.this_componentMoved(var1);
   }

   static void mav$this_windowActivated(VentanaColores var0, WindowEvent var1) {
      var0.this_windowActivated(var1);
   }

   static void mav$this_windowOpened(VentanaColores var0, WindowEvent var1) {
      var0.this_windowOpened(var1);
   }

   static void mav$this_windowClosing(VentanaColores var0, WindowEvent var1) {
      var0.this_windowClosing(var1);
   }
}
