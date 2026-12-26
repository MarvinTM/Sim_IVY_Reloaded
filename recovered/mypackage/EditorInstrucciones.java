package mypackage;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class EditorInstrucciones extends JFrame {
   private JTextArea jTextArea1;
   private JButton jButton1;
   private JCheckBox jCheckBox1;
   private JScrollPane jScrollPane1;
   private VisorControles visor;
   private Microprocesador micro;
   private String textoEditor;

   void $init$() {
      this.jTextArea1 = new JTextArea();
      this.jButton1 = new JButton();
      this.jCheckBox1 = new JCheckBox();
      this.jScrollPane1 = new JScrollPane(this.jTextArea1);
   }

   public EditorInstrucciones(VisorControles visor, Microprocesador micro, String textoEditor) {
      this.$init$();
      this.visor = visor;
      this.micro = micro;
      this.textoEditor = textoEditor;

      try {
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(410, 426));
      this.setTitle("Insertar Instrucciones");
      this.setResizable(false);
      this.jScrollPane1.setBounds(new Rectangle(15, 15, 370, 320));
      this.jButton1.setText("Insertar Instrucciones");
      this.jButton1.setBounds(new Rectangle(110, 355, 170, 30));
      this.jButton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            EditorInstrucciones.mav$jButton1_actionPerformed(EditorInstrucciones.this, e);
         }
      });
      this.jCheckBox1.setText("Borrar memoria");
      this.jCheckBox1.setBounds(new Rectangle(115, 335, 220, 20));
      this.jCheckBox1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            EditorInstrucciones.mav$jCheckBox1_actionPerformed(EditorInstrucciones.this, e);
         }
      });
      this.getContentPane().add(this.jScrollPane1, null);
      this.getContentPane().add(this.jCheckBox1, null);
      this.getContentPane().add(this.jButton1, null);
   }

   private void jButton1_actionPerformed(ActionEvent e) {
      if (this.jCheckBox1.isSelected()) {
         this.micro.obtenerMemoria().vaciarMemoria();
      }

      this.micro.interpretarCadena(this.jTextArea1.getText(), this);
      this.dispose();
      this.visor.modificarTabla();
      this.visor.modificarTextoEditor(this.jTextArea1.getText());
   }

   private void jCheckBox1_actionPerformed(ActionEvent e) {
   }

   static void mav$jButton1_actionPerformed(EditorInstrucciones var0, ActionEvent var1) {
      var0.jButton1_actionPerformed(var1);
   }

   static void mav$jCheckBox1_actionPerformed(EditorInstrucciones var0, ActionEvent var1) {
      var0.jCheckBox1_actionPerformed(var1);
   }
}
