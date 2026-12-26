package mypackage;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JTextArea;

public class VisorMensajes extends JFrame {
   private JTextArea jTextArea1;
   private Microprocesador micro;
   private VisorControles visor;
   private int x;
   private int y;

   void $init$() {
      this.jTextArea1 = new JTextArea();
      this.x = -100;
      this.y = 0;
   }

   public VisorMensajes(Microprocesador micro, VisorControles visor) {
      this.$init$();

      try {
         this.micro = micro;
         this.visor = visor;
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(193, 144));
      this.setResizable(false);
      this.setTitle("Mensajes");
      this.addComponentListener(new ComponentAdapter() {
         @Override
         public void componentMoved(ComponentEvent e) {
            VisorMensajes.mav$this_componentMoved(VisorMensajes.this, e);
         }
      });
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowActivated(WindowEvent e) {
            VisorMensajes.mav$this_windowActivated(VisorMensajes.this, e);
         }

         @Override
         public void windowClosing(WindowEvent e) {
            VisorMensajes.mav$this_windowClosing(VisorMensajes.this, e);
         }
      });
      this.jTextArea1.setBounds(new Rectangle(0, 0, 190, 105));
      this.jTextArea1.setEditable(false);
      this.jTextArea1.setFocusable(false);
      this.jTextArea1.setFont(new Font("Lucida Grande", 0, 9));
      this.jTextArea1.setWrapStyleWord(true);
      this.jTextArea1.setLineWrap(true);
      this.getContentPane().add(this.jTextArea1, null);
   }

   private void this_windowActivated(WindowEvent e) {
      this.setSize(200, 100);
      if (this.x == -100) {
         this.x = this.visor.getX() + this.visor.getWidth() - this.getWidth() - 30 - 128;
         this.y = this.visor.getY();
      }

      this.setLocation(this.x, this.y);
      this.jTextArea1.setSize(this.getSize());
   }

   private void this_componentMoved(ComponentEvent e) {
      this.x = (int)this.getLocation().getX();
      this.y = (int)this.getLocation().getY();
   }

   private void this_windowClosing(WindowEvent e) {
      this.visor.cerrarVentanaMensajes();
   }

   public void actualizarMensaje() {
      if (!this.visor.micro.sucesos.equals("")) {
         this.jTextArea1.setText(this.visor.micro.sucesos);
      } else {
         this.jTextArea1.setText("No hay mensajes.");
      }
   }

   static void mav$this_componentMoved(VisorMensajes var0, ComponentEvent var1) {
      var0.this_componentMoved(var1);
   }

   static void mav$this_windowClosing(VisorMensajes var0, WindowEvent var1) {
      var0.this_windowClosing(var1);
   }

   static void mav$this_windowActivated(VisorMensajes var0, WindowEvent var1) {
      var0.this_windowActivated(var1);
   }
}
