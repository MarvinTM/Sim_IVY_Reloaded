package mypackage;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;

public class VentanaInicio extends JFrame {
   private JLabel jLabel1;
   private JRadioButton jRadioButton1;
   private JRadioButton jRadioButton2;
   private JRadioButton jRadioButton3;
   private JRadioButton jRadioButton4;
   private JButton jButton1;
   private JSeparator jSeparator1;
   private JCheckBox jCheckBox1;
   private JCheckBox jCheckBox2;
   private JLabel jLabel2;
   private JCheckBox jCheckBox3;
   private JLabel jLabel3;
   private JSeparator jSeparator2;
   private JRadioButton jRadioButton5;
   private JRadioButton jRadioButton6;

   void $init$() {
      this.jLabel1 = new JLabel();
      this.jRadioButton1 = new JRadioButton();
      this.jRadioButton2 = new JRadioButton();
      this.jRadioButton3 = new JRadioButton();
      this.jRadioButton4 = new JRadioButton();
      this.jButton1 = new JButton();
      this.jSeparator1 = new JSeparator();
      this.jCheckBox1 = new JCheckBox();
      this.jCheckBox2 = new JCheckBox();
      this.jLabel2 = new JLabel();
      this.jCheckBox3 = new JCheckBox();
      this.jLabel3 = new JLabel();
      this.jSeparator2 = new JSeparator();
      this.jRadioButton5 = new JRadioButton();
      this.jRadioButton6 = new JRadioButton();
   }

   public VentanaInicio() {
      this.$init$();

      try {
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(325, 469));
      this.setTitle("Sim_IVY");
      this.setResizable(false);
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent e) {
            VentanaInicio.mav$this_windowClosing(VentanaInicio.this, e);
         }
      });
      this.jLabel1.setText("Crear nuevo procesador:");
      this.jLabel1.setBounds(new Rectangle(30, 20, 230, 25));
      this.jLabel1.setFont(new Font("Lucida Grande", 0, 10));
      this.jRadioButton1.setText("Multiciclo");
      this.jRadioButton1.setBounds(new Rectangle(40, 85, 210, 20));
      this.jRadioButton1.setSelected(true);
      this.jRadioButton1.setFont(new Font("Lucida Grande", 0, 10));
      this.jRadioButton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VentanaInicio.mav$jRadioButton1_actionPerformed(VentanaInicio.this, e);
         }
      });
      this.jRadioButton2.setText("Pipelining sin detección de fallos");
      this.jRadioButton2.setBounds(new Rectangle(40, 115, 220, 25));
      this.jRadioButton2.setFont(new Font("Lucida Grande", 0, 10));
      this.jRadioButton2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VentanaInicio.mav$jRadioButton2_actionPerformed(VentanaInicio.this, e);
         }
      });
      this.jRadioButton3.setText("Pipelining con detección de fallos");
      this.jRadioButton3.setBounds(new Rectangle(40, 145, 220, 25));
      this.jRadioButton3.setFont(new Font("Lucida Grande", 0, 10));
      this.jRadioButton3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VentanaInicio.mav$jRadioButton3_actionPerformed(VentanaInicio.this, e);
         }
      });
      this.jRadioButton4.setText("Uniciclo");
      this.jRadioButton4.setBounds(new Rectangle(40, 55, 220, 25));
      this.jRadioButton4.setFont(new Font("Lucida Grande", 0, 10));
      this.jRadioButton4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VentanaInicio.mav$jRadioButton4_actionPerformed(VentanaInicio.this, e);
         }
      });
      this.jButton1.setText("Iniciar simulación");
      this.jButton1.setBounds(new Rectangle(80, 390, 150, 30));
      this.jButton1.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VentanaInicio.mav$jButton1_actionPerformed(VentanaInicio.this, e);
         }
      });
      this.jSeparator1.setBounds(new Rectangle(40, 175, 215, 10));
      this.jCheckBox1.setText("Señales ocultas por defecto");
      this.jCheckBox1.setBounds(new Rectangle(40, 205, 225, 20));
      this.jCheckBox1.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox2.setText("Descodificador de la memoria oculto por defecto");
      this.jCheckBox2.setBounds(new Rectangle(40, 230, 270, 20));
      this.jCheckBox2.setFont(new Font("Lucida Grande", 0, 10));
      this.jLabel2.setText("Opciones");
      this.jLabel2.setBounds(new Rectangle(30, 180, 230, 25));
      this.jLabel2.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox3.setText("Registros de etapa ocultos por defecto");
      this.jCheckBox3.setBounds(new Rectangle(40, 255, 260, 20));
      this.jCheckBox3.setFont(new Font("Lucida Grande", 0, 10));
      this.jLabel3.setText("© Antonio Moreno Pérez, 2005");
      this.jLabel3.setBounds(new Rectangle(155, 420, 160, 20));
      this.jLabel3.setFont(new Font("Lucida Grande", 0, 10));
      this.jSeparator2.setBounds(new Rectangle(35, 310, 220, 10));
      this.jRadioButton5.setText("Ver Exterior por defecto");
      this.jRadioButton5.setBounds(new Rectangle(40, 320, 175, 20));
      this.jRadioButton5.setSelected(true);
      this.jRadioButton5.setFont(new Font("Lucida Grande", 0, 10));
      this.jRadioButton5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VentanaInicio.mav$jRadioButton5_actionPerformed(VentanaInicio.this, e);
         }
      });
      this.jRadioButton6.setText("Ver Interior por defecto");
      this.jRadioButton6.setBounds(new Rectangle(40, 345, 185, 20));
      this.jRadioButton6.setFont(new Font("Lucida Grande", 0, 10));
      this.jRadioButton6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VentanaInicio.mav$jRadioButton6_actionPerformed(VentanaInicio.this, e);
         }
      });
      this.getContentPane().add(this.jRadioButton6, null);
      this.getContentPane().add(this.jRadioButton5, null);
      this.getContentPane().add(this.jSeparator2, null);
      this.getContentPane().add(this.jLabel3, null);
      this.getContentPane().add(this.jCheckBox3, null);
      this.getContentPane().add(this.jLabel2, null);
      this.getContentPane().add(this.jCheckBox2, null);
      this.getContentPane().add(this.jCheckBox1, null);
      this.getContentPane().add(this.jSeparator1, null);
      this.getContentPane().add(this.jButton1, null);
      this.getContentPane().add(this.jRadioButton4, null);
      this.getContentPane().add(this.jRadioButton3, null);
      this.getContentPane().add(this.jRadioButton2, null);
      this.getContentPane().add(this.jRadioButton1, null);
      this.getContentPane().add(this.jLabel1, null);
   }

   private void jButton1_actionPerformed(ActionEvent e) {
      Microprocesador micro = null;
      if (this.jRadioButton1.isSelected()) {
         micro = new Microprocesador(32, 32, 1);
      } else if (this.jRadioButton4.isSelected()) {
         micro = new Microprocesador(32, 32, 0);
      } else if (this.jRadioButton2.isSelected()) {
         micro = new Microprocesador(32, 32, 2);
      } else if (this.jRadioButton3.isSelected()) {
         micro = new Microprocesador(32, 32, 3);
      }

      if (this.jCheckBox1.isSelected()) {
         for (int i = 1; i <= 5; i++) {
            micro.verSignalEtapa(i, false);
         }
      }

      micro.verDescodificador(this.jCheckBox2.isSelected() ^ true);

      for (int i = 1; i <= 5; i++) {
         micro.verRegEtapa(i, this.jCheckBox3.isSelected() ^ true);
      }

      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 0), Registro.regBin(8, "11011000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 1), Registro.regBin(8, "00100001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 2), Registro.regBin(8, "00000000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 3), Registro.regBin(8, "00000001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 4), Registro.regBin(8, "11011000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 5), Registro.regBin(8, "00100001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 6), Registro.regBin(8, "00000000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 7), Registro.regBin(8, "00000001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 8), Registro.regBin(8, "11011000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 9), Registro.regBin(8, "00100001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 10), Registro.regBin(8, "00000000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 11), Registro.regBin(8, "00000001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 12), Registro.regBin(8, "00110000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 13), Registro.regBin(8, "00000001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 14), Registro.regBin(8, "00000000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 15), Registro.regBin(8, "00000010"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 16), Registro.regBin(8, "10100100"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 17), Registro.regBin(8, "00000001"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 18), Registro.regBin(8, "00000000"));
      micro.obtenerMemoria().enviarByte(Registro.regDec(32, 19), Registro.regBin(8, "00010001"));
      System.out.println(Registro.regBin(8, "10000000").complementoA2().valorEnBinario());
      VisorControles visorCont = new VisorControles(micro);
      visorCont.setLocation(0, 0);
      visorCont.show();
      this.dispose();
   }

   private void jRadioButton1_actionPerformed(ActionEvent e) {
      this.jRadioButton1.setSelected(true);
      this.jRadioButton2.setSelected(false);
      this.jRadioButton3.setSelected(false);
      this.jRadioButton4.setSelected(false);
   }

   private void jRadioButton2_actionPerformed(ActionEvent e) {
      this.jRadioButton1.setSelected(false);
      this.jRadioButton2.setSelected(true);
      this.jRadioButton3.setSelected(false);
      this.jRadioButton4.setSelected(false);
   }

   private void jRadioButton3_actionPerformed(ActionEvent e) {
      this.jRadioButton1.setSelected(false);
      this.jRadioButton2.setSelected(false);
      this.jRadioButton3.setSelected(true);
      this.jRadioButton4.setSelected(false);
   }

   private void jRadioButton4_actionPerformed(ActionEvent e) {
      this.jRadioButton1.setSelected(false);
      this.jRadioButton2.setSelected(false);
      this.jRadioButton3.setSelected(false);
      this.jRadioButton4.setSelected(true);
   }

   private void this_windowClosing(WindowEvent e) {
      System.out.println("Adiós");
      System.exit(0);
   }

   private void jRadioButton5_actionPerformed(ActionEvent e) {
      this.jRadioButton5.setSelected(true);
      this.jRadioButton6.setSelected(false);
   }

   private void jRadioButton6_actionPerformed(ActionEvent e) {
      this.jRadioButton5.setSelected(false);
      this.jRadioButton6.setSelected(true);
   }

   public static void main(String[] args) {
      VentanaInicio v = new VentanaInicio();
      v.show();
   }

   static void mav$this_windowClosing(VentanaInicio var0, WindowEvent var1) {
      var0.this_windowClosing(var1);
   }

   static void mav$jRadioButton1_actionPerformed(VentanaInicio var0, ActionEvent var1) {
      var0.jRadioButton1_actionPerformed(var1);
   }

   static void mav$jRadioButton2_actionPerformed(VentanaInicio var0, ActionEvent var1) {
      var0.jRadioButton2_actionPerformed(var1);
   }

   static void mav$jRadioButton3_actionPerformed(VentanaInicio var0, ActionEvent var1) {
      var0.jRadioButton3_actionPerformed(var1);
   }

   static void mav$jRadioButton4_actionPerformed(VentanaInicio var0, ActionEvent var1) {
      var0.jRadioButton4_actionPerformed(var1);
   }

   static void mav$jButton1_actionPerformed(VentanaInicio var0, ActionEvent var1) {
      var0.jButton1_actionPerformed(var1);
   }

   static void mav$jRadioButton5_actionPerformed(VentanaInicio var0, ActionEvent var1) {
      var0.jRadioButton5_actionPerformed(var1);
   }

   static void mav$jRadioButton6_actionPerformed(VentanaInicio var0, ActionEvent var1) {
      var0.jRadioButton6_actionPerformed(var1);
   }
}
