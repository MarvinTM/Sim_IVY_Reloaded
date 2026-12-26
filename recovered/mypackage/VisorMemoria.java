package mypackage;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.math.BigInteger;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;

public class VisorMemoria extends JFrame {
   private Memoria mem;
   private JTable jTable1;
   private JTableHeader jTableHeader1;
   private TableColumnModel tableColumnModel1;
   private String[][] datos;
   private String[] columnNames;
   private JRadioButton jRadioButton1;
   private JRadioButton jRadioButton2;
   private JRadioButton jRadioButton3;
   private JLabel jLabel6;
   private JRadioButton jRadioButton6;
   private JRadioButton jRadioButton5;
   private JRadioButton jRadioButton4;
   private JLabel jLabel7;
   private JScrollPane jScrollPane1;
   private JScrollBar jScrollBar1;

   void $init$() {
      this.jTableHeader1 = new JTableHeader();
      this.tableColumnModel1 = new DefaultTableColumnModel();
      this.columnNames = new String[]{"Dirección", "Byte 0", "Byte 1", "Byte 2", "Byte 3"};
      this.jRadioButton1 = new JRadioButton();
      this.jRadioButton2 = new JRadioButton();
      this.jRadioButton3 = new JRadioButton();
      this.jLabel6 = new JLabel();
      this.jRadioButton6 = new JRadioButton();
      this.jRadioButton5 = new JRadioButton();
      this.jRadioButton4 = new JRadioButton();
      this.jLabel7 = new JLabel();
      this.jScrollPane1 = new JScrollPane();
      this.jScrollBar1 = new JScrollBar();
   }

   public VisorMemoria(Memoria mem_) {
      this.$init$();

      try {
         this.mem = mem_;
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(512, 482));
      this.setTitle("Memoria");
      this.rellenarDatos();
      this.jTable1 = new JTable(this.datos, this.columnNames);
      this.setResizable(false);
      this.jTable1.setTableHeader(this.jTableHeader1);
      this.jTable1.setBorder(BorderFactory.createLineBorder(Color.black, 1));
      this.jTable1.setGridColor(Color.black);
      this.jTable1.setFont(new Font("Lucida Grande", 0, 9));
      this.jRadioButton1.setText("En Decimal");
      this.jRadioButton1.setBounds(new Rectangle(395, 90, 95, 20));
      this.jRadioButton1.setSelected(true);
      this.jRadioButton1.setFont(new Font("Lucida Grande", 0, 11));
      this.jRadioButton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMemoria.mav$jRadioButton1_actionPerformed(VisorMemoria.this, e);
         }
      });
      this.jRadioButton2.setText("En Hexadecimal");
      this.jRadioButton2.setBounds(new Rectangle(395, 110, 115, 20));
      this.jRadioButton2.setFont(new Font("Lucida Grande", 0, 11));
      this.jRadioButton2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMemoria.mav$jRadioButton2_actionPerformed(VisorMemoria.this, e);
         }
      });
      this.jRadioButton3.setText("En Binario");
      this.jRadioButton3.setBounds(new Rectangle(395, 130, 95, 20));
      this.jRadioButton3.setFont(new Font("Lucida Grande", 0, 11));
      this.jRadioButton3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMemoria.mav$jRadioButton3_actionPerformed(VisorMemoria.this, e);
         }
      });
      this.jLabel6.setText("Dirección");
      this.jLabel6.setBounds(new Rectangle(395, 65, 100, 20));
      this.jLabel6.setHorizontalAlignment(0);
      this.jRadioButton6.setText("En Binario");
      this.jRadioButton6.setBounds(new Rectangle(395, 230, 95, 20));
      this.jRadioButton6.setFont(new Font("Lucida Grande", 0, 11));
      this.jRadioButton6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMemoria.mav$jRadioButton6_actionPerformed(VisorMemoria.this, e);
         }
      });
      this.jRadioButton5.setText("En Hexadecimal");
      this.jRadioButton5.setBounds(new Rectangle(395, 210, 115, 20));
      this.jRadioButton5.setFont(new Font("Lucida Grande", 0, 11));
      this.jRadioButton5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMemoria.mav$jRadioButton5_actionPerformed(VisorMemoria.this, e);
         }
      });
      this.jRadioButton4.setText("En Decimal");
      this.jRadioButton4.setBounds(new Rectangle(395, 190, 95, 20));
      this.jRadioButton4.setSelected(true);
      this.jRadioButton4.setFont(new Font("Lucida Grande", 0, 11));
      this.jRadioButton4.setActionCommand("En DecimalD");
      this.jRadioButton4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMemoria.mav$jRadioButton4_actionPerformed(VisorMemoria.this, e);
         }
      });
      this.jLabel7.setText("Datos");
      this.jLabel7.setBounds(new Rectangle(395, 165, 100, 20));
      this.jLabel7.setHorizontalAlignment(0);
      this.jScrollPane1.setBounds(new Rectangle(15, 10, 250, 420));
      this.jScrollBar1.setBounds(new Rectangle(265, 10, 15, 420));
      this.jScrollBar1.addMouseWheelListener(new MouseWheelListener() {
         @Override
         public void mouseWheelMoved(MouseWheelEvent e) {
            VisorMemoria.mav$jScrollBar1_mouseWheelMoved(VisorMemoria.this, e);
         }
      });
      this.jScrollBar1.addAdjustmentListener(new AdjustmentListener() {
         @Override
         public void adjustmentValueChanged(AdjustmentEvent e) {
            VisorMemoria.mav$jScrollBar1_adjustmentValueChanged(VisorMemoria.this, e);
         }
      });
      this.getContentPane().add(this.jScrollBar1, null);
      this.jScrollPane1.getViewport().add(this.jTable1, null);
      this.getContentPane().add(this.jScrollPane1, null);
      this.getContentPane().add(this.jLabel7, null);
      this.getContentPane().add(this.jRadioButton4, null);
      this.getContentPane().add(this.jRadioButton5, null);
      this.getContentPane().add(this.jRadioButton6, null);
      this.getContentPane().add(this.jLabel6, null);
      this.getContentPane().add(this.jRadioButton3, null);
      this.getContentPane().add(this.jRadioButton2, null);
      this.getContentPane().add(this.jRadioButton1, null);
      this.jScrollBar1.setMinimum(0);
      this.jScrollBar1.setMaximum(this.mem.numPalabras() - 15);
   }

   public void rellenarDatos() {
      this.datos = new String[25][1 + this.mem.bytesPorPalabra()];
      Registro dir = new Registro(this.mem.bitsPorDireccion());
      int palabra = -1;
      BigInteger i = new BigInteger(new Integer(this.jScrollBar1.getValue()).toString());
      i = i.multiply(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString()));
      BigInteger f = new BigInteger(new Integer(this.jScrollBar1.getValue() + 25).toString());

      for (BigInteger var6 = f.multiply(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString()));
         i.compareTo(var6) == -1;
         i = i.add(new BigInteger("1"))
      ) {
         dir.rellenarConDecimalString(i.toString());
         if (i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() == 0) {
            palabra++;
            if (this.jRadioButton2.isSelected()) {
               this.datos[palabra][0] = dir.valorEnHexadecimal();
            } else if (this.jRadioButton3.isSelected()) {
               this.datos[palabra][0] = dir.valorEnBinario();
            } else {
               this.datos[palabra][0] = dir.valorEnDecimalString();
            }
         }

         if (this.jRadioButton5.isSelected()) {
            this.datos[palabra][i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() + 1] = this.mem
               .leerByte(dir)
               .valorEnHexadecimal();
         } else if (this.jRadioButton6.isSelected()) {
            this.datos[palabra][i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() + 1] = this.mem
               .leerByte(dir)
               .valorEnBinario();
         } else {
            this.datos[palabra][i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() + 1] = new Integer(
                  this.mem.leerByte(dir).valorEnDecimal()
               )
               .toString();
         }
      }
   }

   private void jRadioButton1_actionPerformed(ActionEvent e) {
      this.jRadioButton1.setSelected(true);
      this.jRadioButton2.setSelected(false);
      this.jRadioButton3.setSelected(false);
      this.modificarTabla();
   }

   private void jRadioButton2_actionPerformed(ActionEvent e) {
      this.jRadioButton1.setSelected(false);
      this.jRadioButton2.setSelected(true);
      this.jRadioButton3.setSelected(false);
      this.modificarTabla();
   }

   private void jRadioButton3_actionPerformed(ActionEvent e) {
      this.jRadioButton2.setSelected(false);
      this.jRadioButton3.setSelected(true);
      this.jRadioButton1.setSelected(false);
      this.modificarTabla();
   }

   private void jRadioButton4_actionPerformed(ActionEvent e) {
      this.jRadioButton4.setSelected(true);
      this.jRadioButton5.setSelected(false);
      this.jRadioButton6.setSelected(false);
      this.modificarTabla();
   }

   private void jRadioButton5_actionPerformed(ActionEvent e) {
      this.jRadioButton4.setSelected(false);
      this.jRadioButton5.setSelected(true);
      this.jRadioButton6.setSelected(false);
      this.modificarTabla();
   }

   private void jRadioButton6_actionPerformed(ActionEvent e) {
      this.jRadioButton4.setSelected(false);
      this.jRadioButton5.setSelected(false);
      this.jRadioButton6.setSelected(true);
      this.modificarTabla();
   }

   private void modificarTabla() {
      int valoractual = this.jScrollPane1.getVerticalScrollBar().getValue();
      this.jScrollPane1.getViewport().remove(this.jTable1);
      this.rellenarDatos();
      TableModel dataModel = new AbstractTableModel() {
         @Override
         public int getColumnCount() {
            return 5;
         }

         @Override
         public int getRowCount() {
            return 25;
         }

         @Override
         public Object getValueAt(int row, int col) {
            return VisorMemoria.ra$datos(VisorMemoria.this)[row][col];
         }

         @Override
         public String getColumnName(int col) {
            String a = "";
            switch (col) {
               case 0:
                  a = "Dirección";
                  break;
               case 1:
               case 2:
               case 3:
               case 4:
                  a = "Byte " + col;
            }

            return a;
         }
      };
      this.jTable1 = new JTable(dataModel);
      TableColumn column = null;

      for (int i = 0; i < 5; i++) {
         column = this.jTable1.getColumnModel().getColumn(i);
         if (i == 0) {
            column.setPreferredWidth(100);
         } else {
            column.setPreferredWidth(50);
         }
      }

      this.jTable1.setGridColor(Color.black);
      this.jTable1.setFont(new Font("Lucida Grande", 0, 9));
      this.jScrollPane1.getViewport().add(this.jTable1, null);
      this.jScrollPane1.getVerticalScrollBar().setValue(valoractual);
      this.repaint();
   }

   private void jScrollBar1_adjustmentValueChanged(AdjustmentEvent e) {
      this.modificarTabla();
   }

   private void jScrollBar1_mouseWheelMoved(MouseWheelEvent e) {
      this.modificarTabla();
   }

   static void mav$jRadioButton1_actionPerformed(VisorMemoria var0, ActionEvent var1) {
      var0.jRadioButton1_actionPerformed(var1);
   }

   static void mav$jRadioButton2_actionPerformed(VisorMemoria var0, ActionEvent var1) {
      var0.jRadioButton2_actionPerformed(var1);
   }

   static void mav$jRadioButton3_actionPerformed(VisorMemoria var0, ActionEvent var1) {
      var0.jRadioButton3_actionPerformed(var1);
   }

   static void mav$jRadioButton6_actionPerformed(VisorMemoria var0, ActionEvent var1) {
      var0.jRadioButton6_actionPerformed(var1);
   }

   static void mav$jRadioButton5_actionPerformed(VisorMemoria var0, ActionEvent var1) {
      var0.jRadioButton5_actionPerformed(var1);
   }

   static void mav$jRadioButton4_actionPerformed(VisorMemoria var0, ActionEvent var1) {
      var0.jRadioButton4_actionPerformed(var1);
   }

   static void mav$jScrollBar1_mouseWheelMoved(VisorMemoria var0, MouseWheelEvent var1) {
      var0.jScrollBar1_mouseWheelMoved(var1);
   }

   static void mav$jScrollBar1_adjustmentValueChanged(VisorMemoria var0, AdjustmentEvent var1) {
      var0.jScrollBar1_adjustmentValueChanged(var1);
   }

   static String[][] ra$datos(VisorMemoria var0) {
      return var0.datos;
   }
}
