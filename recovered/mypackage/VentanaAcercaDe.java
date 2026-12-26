package mypackage;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.SystemColor;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;

public class VentanaAcercaDe extends JDialog {
   private JLabel jLabel1;
   private JLabel jLabel2;
   private JLabel jLabel3;
   private JLabel jLabel4;
   private JLabel jLabel5;
   private JTextArea jTextArea1;

   void $init$() {
      this.jLabel1 = new JLabel();
      this.jLabel2 = new JLabel();
      this.jLabel3 = new JLabel();
      this.jLabel4 = new JLabel();
      this.jLabel5 = new JLabel();
      this.jTextArea1 = new JTextArea();
   }

   public VentanaAcercaDe(JFrame f) {
      super(f);
      this.$init$();

      try {
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(420, 309));
      this.jLabel1.setText("Sim_IVY");
      this.jLabel1.setBounds(new Rectangle(20, 15, 330, 25));
      this.jLabel1.setFont(new Font("Lucida Grande", 0, 24));
      this.jLabel2.setText("Simulador Visual del Microprocesador IVY-1");
      this.jLabel2.setBounds(new Rectangle(20, 40, 300, 25));
      this.jLabel3.setText("Diseñador y Programador: Antonio Moreno Pérez");
      this.jLabel3.setBounds(new Rectangle(20, 85, 300, 25));
      this.jLabel3.setFont(new Font("Lucida Grande", 0, 12));
      this.jLabel4.setText("Director de proyecto: Miguel de Achaerandio Alvira");
      this.jLabel4.setBounds(new Rectangle(20, 115, 310, 15));
      this.jLabel4.setFont(new Font("Lucida Grande", 0, 12));
      this.jLabel5.setFont(new Font("Lucida Grande", 0, 10));
      this.jLabel5.setText("Versión 1.0");
      this.jLabel5.setBounds(new Rectangle(20, 60, 75, 15));
      String t = "";
      t = "-> Quiero agradecer muy especialmente a Javier Fermín Palacios Eseverri su inestimable ayuda en el proceso de prueba.\n\n";
      t = t + "-> Igualmente, también quiero agradecer a Javier Armendáriz, Augusto Mauch, y José Miguel Muñoz las pruebas realizadas\n\n";
      t = t + "-> Este programa está dedicado a toda mi familia, por aguantarme durante los interminables meses de desarrollo.";
      this.setResizable(false);
      this.setTitle("Acerca de Sim_IVY");
      this.jTextArea1.setFont(new Font("Lucida Grande", 0, 10));
      this.jTextArea1.setEditable(false);
      this.jTextArea1.setFocusable(false);
      this.jTextArea1.setText(t);
      this.jTextArea1.setBounds(new Rectangle(20, 150, 380, 115));
      this.jTextArea1.setLineWrap(true);
      this.jTextArea1.setWrapStyleWord(true);
      this.jTextArea1.setBackground(SystemColor.window);
      this.getContentPane().add(this.jTextArea1, null);
      this.getContentPane().add(this.jLabel5, null);
      this.getContentPane().add(this.jLabel4, null);
      this.getContentPane().add(this.jLabel3, null);
      this.getContentPane().add(this.jLabel2, null);
      this.getContentPane().add(this.jLabel1, null);
   }
}
