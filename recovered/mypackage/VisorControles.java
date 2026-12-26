package mypackage;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JToggleButton;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.filechooser.FileFilter;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;

public class VisorControles extends JFrame {
   private JComboBox jComboBox1;
   private JLabel jLabel2;
   private JTextField jTextField1;
   public Microprocesador micro;
   private Memoria mem;
   private Vector vectorRegs;
   private Vector vectorSignals;
   private JTableHeader jTableHeader1;
   private TableColumnModel tableColumnModel1;
   private String[][] datos;
   private String[] columnNames;
   private JComboBox jComboBox2;
   private JTextField jTextField2;
   private JLabel jLabel4;
   private int modoSignals;
   private JToggleButton jToggleButton1;
   private JToggleButton jToggleButton2;
   private JToggleButton jToggleButton3;
   private JToggleButton jToggleButton4;
   private JToggleButton jToggleButton5;
   private JToggleButton jToggleButton6;
   private JTable jTable1;
   private JScrollBar jScrollBar1;
   private JScrollBar jScrollBar2;
   private JScrollPane jScrollPane1;
   private JScrollPane jScrollPane2;
   private JLabel jLabel5;
   private JToggleButton jToggleButton7;
   private JToggleButton jToggleButton8;
   private JToggleButton jToggleButton9;
   private JLabel jLabel6;
   private JToggleButton jToggleButton10;
   private JToggleButton jToggleButton11;
   private JToggleButton jToggleButton12;
   private JToggleButton jToggleButton13;
   private JToggleButton jToggleButton14;
   private JToggleButton jToggleButton15;
   private JButton jButton1;
   private JPanel jPanel1;
   private JButton jButton2;
   private JButton jButton3;
   private String textoEditor;
   private JTabbedPane jTabbedPane1;
   private JPanel jPanelTab1;
   private JPanel jPanelTab2;
   private JPanel jPanelTab3;
   private JPanel jPanelTab4;
   private JTable jTable2;
   private JCheckBox jCheckBox1;
   private JCheckBox jCheckBox2;
   private JCheckBox jCheckBox3;
   private JCheckBox jCheckBox4;
   private JCheckBox jCheckBox5;
   private JCheckBox jCheckBox6;
   private JCheckBox jCheckBox7;
   private JCheckBox jCheckBox8;
   private JCheckBox jCheckBox9;
   private JCheckBox jCheckBox10;
   private JCheckBox jCheckBox11;
   private JButton jButton4;
   private JTextPane jTextPane1;
   private JTextPane jTextPane2;
   private JScrollPane jScrollPane3;
   private JScrollPane jScrollPane4;
   private JButton jButton5;
   private JButton jButton6;
   private JButton jButton7;
   private JButton jButton8;
   private JButton jButton9;
   private JButton jButton10;
   private JButton jButton11;
   private int[] anchosColumnas;
   public JPanel panelMicro;
   public JPanel panelInterior;
   public JScrollBar barraHorizontal;
   public JScrollBar barraVertical;
   private int despAnterior;
   private boolean hemosMovido;
   private JMenuBar jMenuBar1;
   private JMenu jMenu1;
   private JMenuItem jMenuItem1;
   private JMenuItem jMenuItem2;
   private JMenuItem jMenuItem3;
   private JMenuItem jMenuItem4;
   private JMenuItem jMenuItem5;
   private JLabel textoAyuda;
   private JMenu jMenu2;
   private JMenuItem jMenuItem6;
   private JMenuItem jMenuItem7;
   public int modoVisualizacion;
   private JMenuItem jMenuItem8;
   private VentanaColores ventanaColores;
   private boolean mostrarColores;
   private VisorMensajes visorMensajes;
   private boolean mostrarMensajes;
   private VentanaAcercaDe ventAcerca;
   private JMenu jMenu3;
   private JMenuItem jMenuItem9;
   private JMenuItem jMenuItem10;
   private JMenuItem jMenuItem11;

   void $init$() {
      this.jComboBox1 = new JComboBox();
      this.jLabel2 = new JLabel();
      this.jTextField1 = new JTextField();
      this.jTableHeader1 = new JTableHeader();
      this.tableColumnModel1 = new DefaultTableColumnModel();
      this.columnNames = new String[]{"Dirección", "Byte 0", "Byte 1", "Byte 2", "Byte 3"};
      this.jComboBox2 = new JComboBox();
      this.jTextField2 = new JTextField();
      this.jLabel4 = new JLabel();
      this.modoSignals = 1;
      this.jToggleButton1 = new JToggleButton();
      this.jToggleButton2 = new JToggleButton();
      this.jToggleButton3 = new JToggleButton();
      this.jToggleButton4 = new JToggleButton();
      this.jToggleButton5 = new JToggleButton();
      this.jToggleButton6 = new JToggleButton();
      this.jTable1 = new JTable();
      this.jScrollBar1 = new JScrollBar();
      this.jScrollBar2 = new JScrollBar();
      this.jScrollPane1 = new JScrollPane();
      this.jScrollPane2 = new JScrollPane();
      this.jLabel5 = new JLabel();
      this.jToggleButton7 = new JToggleButton();
      this.jToggleButton8 = new JToggleButton();
      this.jToggleButton9 = new JToggleButton();
      this.jLabel6 = new JLabel();
      this.jToggleButton10 = new JToggleButton();
      this.jToggleButton11 = new JToggleButton();
      this.jToggleButton12 = new JToggleButton();
      this.jToggleButton13 = new JToggleButton();
      this.jToggleButton14 = new JToggleButton();
      this.jToggleButton15 = new JToggleButton();
      this.jButton1 = new JButton();
      this.jPanel1 = new JPanel();
      this.jButton2 = new JButton();
      this.jButton3 = new JButton();
      this.textoEditor = "";
      this.jTabbedPane1 = new JTabbedPane();
      this.jPanelTab1 = new JPanel();
      this.jPanelTab2 = new JPanel();
      this.jPanelTab3 = new JPanel();
      this.jPanelTab4 = new JPanel();
      this.jTable2 = new JTable();
      this.jCheckBox1 = new JCheckBox();
      this.jCheckBox2 = new JCheckBox();
      this.jCheckBox3 = new JCheckBox();
      this.jCheckBox4 = new JCheckBox();
      this.jCheckBox5 = new JCheckBox();
      this.jCheckBox6 = new JCheckBox();
      this.jCheckBox7 = new JCheckBox();
      this.jCheckBox8 = new JCheckBox();
      this.jCheckBox9 = new JCheckBox();
      this.jCheckBox10 = new JCheckBox();
      this.jCheckBox11 = new JCheckBox();
      this.jButton4 = new JButton();
      this.jTextPane1 = new JTextPane();
      this.jTextPane2 = new JTextPane();
      this.jScrollPane3 = new JScrollPane(this.jTextPane1);
      this.jScrollPane4 = new JScrollPane(this.jTextPane2);
      this.jButton5 = new JButton();
      this.jButton6 = new JButton();
      this.jButton7 = new JButton();
      this.jButton8 = new JButton();
      this.jButton9 = new JButton();
      this.jButton10 = new JButton();
      this.jButton11 = new JButton();
      this.anchosColumnas = null;
      this.panelMicro = new JPanel();
      this.panelInterior = new JPanel();
      this.barraHorizontal = new JScrollBar();
      this.barraVertical = new JScrollBar();
      this.hemosMovido = false;
      this.jMenuBar1 = new JMenuBar();
      this.jMenu1 = new JMenu();
      this.jMenuItem1 = new JMenuItem();
      this.jMenuItem2 = new JMenuItem();
      this.jMenuItem3 = new JMenuItem();
      this.jMenuItem4 = new JMenuItem();
      this.jMenuItem5 = new JMenuItem();
      this.textoAyuda = new JLabel();
      this.jMenu2 = new JMenu();
      this.jMenuItem6 = new JMenuItem();
      this.jMenuItem7 = new JMenuItem();
      this.modoVisualizacion = 0;
      this.jMenuItem8 = new JMenuItem();
      this.mostrarColores = false;
      this.mostrarMensajes = false;
      this.ventAcerca = new VentanaAcercaDe(this);
      this.jMenu3 = new JMenu();
      this.jMenuItem9 = new JMenuItem();
      this.jMenuItem10 = new JMenuItem();
      this.jMenuItem11 = new JMenuItem();
   }

   public VisorControles(Microprocesador m) {
      this.$init$();
      this.micro = m;
      this.mem = m.obtenerMemoria();

      try {
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.getContentPane().setLayout(null);
      this.jPanelTab1.setLayout(null);
      this.jPanelTab2.setLayout(null);
      this.jPanelTab3.setLayout(null);
      this.jPanelTab4.setLayout(null);
      this.setSize(new Dimension(1024, 170));
      this.jComboBox1.setBounds(new Rectangle(5, 5, 185, 25));
      this.jComboBox1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jComboBox1_actionPerformed(VisorControles.this, e);
         }
      });
      this.jLabel2.setText("Valor del Registro:");
      this.getContentPane().add(this.textoAyuda, null);
      this.getContentPane().add(this.panelMicro, null);
      this.getContentPane().add(this.barraVertical, null);
      this.getContentPane().add(this.barraHorizontal, null);
      this.getContentPane().add(this.jButton4, null);
      this.getContentPane().add(this.jButton3, null);
      this.getContentPane().add(this.jButton2, null);
      this.getContentPane().add(this.jPanel1, null);
      this.getContentPane().add(this.jButton1, null);
      this.getContentPane().add(this.jToggleButton12, null);
      this.getContentPane().add(this.jToggleButton11, null);
      this.getContentPane().add(this.jToggleButton10, null);
      this.getContentPane().add(this.jLabel6, null);
      this.getContentPane().add(this.jToggleButton9, null);
      this.getContentPane().add(this.jToggleButton8, null);
      this.getContentPane().add(this.jToggleButton7, null);
      this.getContentPane().add(this.jLabel5, null);
      this.getContentPane().add(this.jScrollBar1, null);
      this.getContentPane().add(this.jTable1, null);
      this.getContentPane().add(this.jScrollPane1);
      this.getContentPane().add(this.jTabbedPane1, null);
      this.jPanelTab4.add(this.jButton5, null);
      this.jPanelTab4.add(this.jButton6, null);
      this.jPanelTab4.add(this.jButton7, null);
      this.jPanelTab4.add(this.jButton8, null);
      this.jPanelTab4.add(this.jButton9, null);
      this.jPanelTab4.add(this.jButton10, null);
      this.jPanelTab4.add(this.jButton11, null);
      this.jPanelTab4.add(this.jCheckBox11, null);
      this.jPanelTab4.add(this.jCheckBox10, null);
      this.jPanelTab4.add(this.jCheckBox9, null);
      this.jPanelTab4.add(this.jCheckBox8, null);
      this.jPanelTab4.add(this.jCheckBox7, null);
      this.jPanelTab4.add(this.jCheckBox6, null);
      this.jPanelTab4.add(this.jCheckBox5, null);
      this.jPanelTab4.add(this.jCheckBox4, null);
      this.jPanelTab4.add(this.jCheckBox3, null);
      this.jPanelTab4.add(this.jCheckBox2, null);
      this.jPanelTab4.add(this.jCheckBox1, null);
      this.jPanelTab2.add(this.jToggleButton6, null);
      this.jPanelTab2.add(this.jToggleButton5, null);
      this.jPanelTab2.add(this.jToggleButton4, null);
      this.jPanelTab2.add(this.jLabel4, null);
      this.jPanelTab2.add(this.jTextField2, null);
      this.jPanelTab2.add(this.jComboBox2, null);
      this.jPanelTab1.add(this.jScrollPane3, null);
      this.jPanelTab1.add(this.jToggleButton3, null);
      this.jPanelTab1.add(this.jToggleButton2, null);
      this.jPanelTab1.add(this.jToggleButton1, null);
      this.jPanelTab1.add(this.jTextField1, null);
      this.jPanelTab1.add(this.jLabel2, null);
      this.jPanelTab1.add(this.jComboBox1, null);
      this.jTabbedPane1.setFont(new Font("Lucida Grande", 0, 10));
      this.jPanelTab3.add(this.jScrollBar2, null);
      this.jPanelTab3.add(this.jToggleButton13, null);
      this.jPanelTab3.add(this.jToggleButton14, null);
      this.jPanelTab3.add(this.jToggleButton15, null);
      this.jPanelTab3.add(this.jScrollPane2, null);
      this.jTabbedPane1.addTab("Registros Propósito General", this.jPanelTab3);
      this.jTabbedPane1.addTab("Registros Ocultos", this.jPanelTab1);
      this.jTabbedPane1.addTab("Señales", this.jPanelTab2);
      this.jTabbedPane1.addTab("Opciones", this.jPanelTab4);
      this.textoAyuda.setBounds(new Rectangle(5, 490, 1005, 25));
      int ver = (int)(this.textoAyuda.getLocation().getY() + this.textoAyuda.getSize().getHeight() + 10.0);
      this.jScrollBar2.setMaximum(37);
      this.jScrollPane2.setBounds(0, 0, 200, 100);
      this.vectorRegs = this.micro.obtenerVectorRegistros();
      this.vectorSignals = this.micro.obtenerVectorSignals();
      Iterator it = this.vectorRegs.iterator();
      this.setResizable(true);
      this.jTextField2.setBounds(new Rectangle(210, 85, 220, 25));
      this.jComboBox1.setBounds(new Rectangle(5, 5, 185, 25));
      this.jComboBox2.setBounds(new Rectangle(5, 5, 185, 25));
      this.jComboBox1.addItem(" ");

      while (it.hasNext()) {
         this.jComboBox1.addItem(((Registro)it.next()).obtenerNombre());
      }

      it = this.vectorSignals.iterator();
      this.jComboBox2.addItem(" ");

      while (it.hasNext()) {
         this.jComboBox2.addItem(((Signal)it.next()).obtenerNombre());
      }

      Font f = this.jComboBox1.getFont();
      this.jButton3.setSize(new Dimension(105, 30));
      this.jScrollPane4.setBounds(new Rectangle(255, ver + 5, 140, 90));
      this.jTextPane2.setEditable(false);
      this.jTextPane1.setEditable(false);
      this.jScrollPane3.setBounds(new Rectangle(255, 5, 140, 90));
      this.jButton4.setEnabled(false);
      this.jButton4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton4_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton4.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton4.setBounds(new Rectangle(820, ver + 110, 100, 30));
      this.jButton4.setText("Ciclo Anterior");
      this.jButton5.setEnabled(true);
      this.jButton5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton5_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton5.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton5.setBounds(new Rectangle(240, 0, 80, 20));
      this.jButton5.setText("Etapa 1");
      this.jButton6.setEnabled(true);
      this.jButton6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton6_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton6.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton6.setBounds(new Rectangle(240, 20, 80, 20));
      this.jButton6.setText("Etapa 2");
      this.jButton7.setEnabled(true);
      this.jButton7.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton7_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton7.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton7.setBounds(new Rectangle(240, 40, 80, 20));
      this.jButton7.setText("Etapa 3");
      this.jButton8.setEnabled(true);
      this.jButton8.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton8_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton8.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton8.setBounds(new Rectangle(240, 60, 80, 20));
      this.jButton8.setText("Etapa 4");
      this.jButton11.setEnabled(true);
      this.jButton11.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton11_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton11.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton11.setBounds(new Rectangle(240, 80, 80, 20));
      this.jButton11.setText("Etapa 5");
      this.jButton9.setEnabled(true);
      this.jButton9.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton9_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton9.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton9.setBounds(new Rectangle(320, 0, 70, 20));
      this.jButton9.setText("Todo");
      this.jButton10.setEnabled(true);
      this.jButton10.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton10_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton10.setFont(new Font("Lucida Grande", 0, 10));
      this.jButton10.setBounds(new Rectangle(320, 20, 70, 20));
      this.jButton10.setText("Nada");
      this.jCheckBox6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox6_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox6.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox6.setBounds(new Rectangle(130, 60, 110, 20));
      this.jCheckBox6.setText("Registro Etapa 4");
      this.jCheckBox6.setSelected(this.micro.obtenerVerRegEtapa(4));
      this.jCheckBox5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox5_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox5.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox5.setBounds(new Rectangle(130, 40, 110, 20));
      this.jCheckBox5.setText("Registro Etapa 3");
      this.jCheckBox5.setSelected(this.micro.obtenerVerRegEtapa(3));
      this.jCheckBox4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox4_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox4.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox4.setBounds(new Rectangle(130, 20, 110, 20));
      this.jCheckBox4.setText("Registro Etapa 2");
      this.jCheckBox4.setSelected(this.micro.obtenerVerRegEtapa(2));
      this.jCheckBox3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox3_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox3.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox3.setBounds(new Rectangle(130, 0, 110, 20));
      this.jCheckBox3.setText("Registro Etapa 1");
      this.jCheckBox3.setSelected(this.micro.obtenerVerRegEtapa(1));
      this.jCheckBox2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox2_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox2.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox2.setBounds(new Rectangle(130, 80, 110, 20));
      this.jCheckBox2.setText("Descodificador");
      this.jCheckBox2.setSelected(this.micro.obtenerVerDescodificador());
      this.jCheckBox1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox1_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox1.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox1.setBounds(new Rectangle(20, 20, 125, 20));
      this.jCheckBox1.setText("Ver Señales");
      this.jCheckBox1.setSelected(this.micro.obtenerVerSignals());
      this.jCheckBox1.setVisible(false);
      this.jCheckBox7.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox7_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox7.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox7.setBounds(new Rectangle(5, 0, 125, 20));
      this.jCheckBox7.setText("Ver Señales Etapa 1");
      this.jCheckBox7.setSelected(this.micro.obtenerVerSignalEtapa(1));
      this.jCheckBox8.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox8_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox8.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox8.setBounds(new Rectangle(5, 20, 125, 20));
      this.jCheckBox8.setText("Ver Señales Etapa 2");
      this.jCheckBox8.setSelected(this.micro.obtenerVerSignalEtapa(2));
      this.jCheckBox9.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox9_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox9.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox9.setBounds(new Rectangle(5, 40, 125, 20));
      this.jCheckBox9.setText("Ver Señales Etapa 3");
      this.jCheckBox9.setSelected(this.micro.obtenerVerSignalEtapa(3));
      this.jCheckBox10.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox10_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox10.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox10.setBounds(new Rectangle(5, 60, 125, 20));
      this.jCheckBox10.setText("Ver Señales Etapa 4");
      this.jCheckBox10.setSelected(this.micro.obtenerVerSignalEtapa(4));
      this.jCheckBox11.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jCheckBox11_actionPerformed(VisorControles.this, e);
         }
      });
      this.jCheckBox11.setFont(new Font("Lucida Grande", 0, 10));
      this.jCheckBox11.setBounds(new Rectangle(5, 80, 125, 20));
      this.jCheckBox11.setText("Ver Señales Etapa 5");
      this.jCheckBox11.setSelected(this.micro.obtenerVerSignalEtapa(1));
      this.jScrollBar2.addAdjustmentListener(new AdjustmentListener() {
         @Override
         public void adjustmentValueChanged(AdjustmentEvent e) {
            VisorControles.mav$jScrollBar2_adjustmentValueChanged(VisorControles.this, e);
         }
      });
      this.jScrollPane2.setBounds(new Rectangle(0, 0, 315, 100));
      this.jScrollBar2.setBounds(new Rectangle(310, 0, 20, 100));
      this.jTabbedPane1.setSelectedIndex(3);
      this.jToggleButton3.setBounds(new Rectangle(5, 5, 75, 30));
      this.jToggleButton2.setBounds(new Rectangle(85, 5, 75, 30));
      this.jToggleButton1.setBounds(new Rectangle(165, 5, 75, 30));
      this.jTextField1.setBounds(new Rectangle(5, 70, 230, 25));
      this.jTextField2.setBounds(new Rectangle(5, 70, 230, 25));
      this.jLabel2.setBounds(new Rectangle(5, 50, 150, 15));
      this.jPanelTab1.setLayout(null);
      this.jTabbedPane1.setBounds(new Rectangle(0, ver, 415, 145));
      this.jButton3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton3_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton3.setBounds(new Rectangle(820, ver + 80, 100, 30));
      this.jButton3.setText("Insertar");
      this.jButton2.setFont(new Font("Lucida Grande", 0, 9));
      this.jButton2.setText(" Cargar Fichero");
      this.jButton2.setBounds(new Rectangle(918, ver + 80, 107, 30));
      this.jButton2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton2_actionPerformed(VisorControles.this, e);
         }
      });
      this.jTable1.setBounds(new Rectangle(-5, ver, 0, 0));
      this.jPanel1.setBounds(new Rectangle(830, ver + 10, 180, 60));
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent e) {
            VisorControles.mav$this_windowClosing(VisorControles.this, e);
         }

         @Override
         public void windowOpened(WindowEvent e) {
            VisorControles.mav$this_windowOpened(VisorControles.this, e);
         }
      });
      this.setFont(new Font("Lucida Grande", 0, 9));
      this.jTextField2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jTextField2_actionPerformed(VisorControles.this, e);
         }
      });
      this.jTextField1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jTextField1_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jButton1_actionPerformed(VisorControles.this, e);
         }
      });
      this.jButton1.setBounds(new Rectangle(918, ver + 110, 107, 30));
      this.jButton1.setText("Ciclo Siguiente");
      this.jLabel6.setFont(new Font("Lucida Grande", 0, 9));
      this.jLabel5.setFont(new Font("Lucida Grande", 0, 9));
      this.jScrollBar1.addAdjustmentListener(new AdjustmentListener() {
         @Override
         public void adjustmentValueChanged(AdjustmentEvent e) {
            VisorControles.mav$jScrollBar1_adjustmentValueChanged(VisorControles.this, e);
         }
      });
      this.jToggleButton9.setSize(new Dimension(46, 15));
      this.jLabel5.setHorizontalAlignment(0);
      this.jLabel6.setHorizontalAlignment(0);
      this.jToggleButton12.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton12_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton12.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton12.setBounds(new Rectangle(675, ver + 125, 55, 15));
      this.jToggleButton12.setText("Hex");
      this.jToggleButton12.setEnabled(false);
      this.jToggleButton11.setEnabled(false);
      this.jToggleButton11.setText("Bin");
      this.jToggleButton11.setBounds(new Rectangle(620, ver + 125, 55, 15));
      this.jToggleButton11.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton11.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton11_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton10.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton10_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton10.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton10.setBounds(new Rectangle(570, ver + 125, 55, 15));
      this.jToggleButton10.setText("Dec");
      this.jToggleButton10.setEnabled(false);
      this.jToggleButton15.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton15_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton15.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton15.setBounds(new Rectangle(335, 45, 60, 15));
      this.jToggleButton15.setText("Hex");
      this.jToggleButton15.setEnabled(true);
      this.jToggleButton14.setEnabled(true);
      this.jToggleButton14.setText("Bin");
      this.jToggleButton14.setBounds(new Rectangle(335, 30, 60, 15));
      this.jToggleButton14.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton14.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton14_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton13.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton13_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton13.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton13.setBounds(new Rectangle(335, 15, 60, 15));
      this.jToggleButton13.setText("Dec");
      this.jToggleButton13.setEnabled(true);
      this.jLabel6.setText("Dato");
      this.jLabel6.setBounds(new Rectangle(545, ver + 125, 30, 15));
      this.jToggleButton9.setEnabled(false);
      this.jToggleButton9.setText("Hex");
      this.jToggleButton9.setBounds(new Rectangle(495, ver + 125, 55, 15));
      this.jToggleButton9.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton9.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton9_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton8.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton8_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton8.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton8.setBounds(new Rectangle(375, ver + 45, 45, 15));
      this.jToggleButton8.setText("Bin");
      this.jToggleButton8.setEnabled(false);
      this.jToggleButton7.setEnabled(false);
      this.jToggleButton7.setText("Dec");
      this.jToggleButton7.setBounds(new Rectangle(440, ver + 125, 55, 15));
      this.jToggleButton7.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton7.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton7_actionPerformed(VisorControles.this, e);
         }
      });
      this.jLabel5.setBounds(new Rectangle(420, ver + 125, 25, 15));
      this.jLabel5.setText("Dir");
      this.jScrollBar1.setBounds(new Rectangle(805, ver + 5, 15, 120));
      this.jToggleButton6.setEnabled(false);
      this.jToggleButton6.setText("Hex");
      this.jToggleButton6.setBounds(new Rectangle(125, 30, 60, 15));
      this.jToggleButton6.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton6_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton5.setEnabled(false);
      this.jToggleButton5.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton5.setBounds(new Rectangle(65, 30, 60, 15));
      this.jToggleButton5.setText("Bin");
      this.jToggleButton5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton5_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton4.setEnabled(false);
      this.jToggleButton4.setText("Dec");
      this.jToggleButton4.setBounds(new Rectangle(5, 30, 60, 15));
      this.jToggleButton4.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton4_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton3_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton2_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jToggleButton1_actionPerformed(VisorControles.this, e);
         }
      });
      this.jToggleButton3.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton3.setBounds(new Rectangle(125, 30, 60, 15));
      this.jToggleButton3.setText("Hex");
      this.jToggleButton2.setText("Bin");
      this.jToggleButton2.setBounds(new Rectangle(65, 30, 60, 15));
      this.jToggleButton2.setFont(new Font("Lucida Grande", 0, 9));
      this.setTitle("Controles");
      this.jToggleButton1.setFont(new Font("Lucida Grande", 0, 9));
      this.jToggleButton1.setBounds(new Rectangle(5, 30, 60, 15));
      this.jToggleButton1.setText("Dec");
      this.jTextField2.setEditable(false);
      this.jTextField1.setEditable(false);
      this.jComboBox2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jComboBox2_actionPerformed(VisorControles.this, e);
         }
      });
      this.jLabel4.setFont(new Font(f.getName(), f.getStyle(), 10));
      this.jLabel4.setBounds(new Rectangle(5, 50, 90, 15));
      this.jLabel4.setText("Valor de la Señal:");
      this.jComboBox1.setFont(new Font(f.getName(), f.getStyle(), 10));
      this.jLabel2.setFont(new Font(f.getName(), f.getStyle(), 10));
      this.jComboBox2.setFont(new Font(f.getName(), f.getStyle(), 10));
      this.jTextField1.setFont(new Font(f.getName(), f.getStyle(), 10));
      this.jTextField2.setFont(new Font(f.getName(), f.getStyle(), 10));
      this.jTextPane2.setVisible(false);
      this.jToggleButton1.setEnabled(false);
      this.jToggleButton2.setEnabled(false);
      this.jToggleButton3.setEnabled(false);
      this.jToggleButton4.setEnabled(false);
      this.jToggleButton5.setEnabled(false);
      this.jToggleButton6.setEnabled(false);
      this.jToggleButton7.setEnabled(true);
      this.jToggleButton8.setEnabled(true);
      this.jToggleButton9.setEnabled(true);
      this.jToggleButton10.setEnabled(true);
      this.jToggleButton11.setEnabled(true);
      this.jToggleButton12.setEnabled(true);
      this.jToggleButton7.setSelected(true);
      this.jToggleButton10.setSelected(true);
      this.jToggleButton8.setVisible(false);
      this.jToggleButton13.setSelected(true);
      this.jButton1.setFont(new Font("Lucida Grande", 0, 9));
      this.jButton2.setFont(new Font("Lucida Grande", 0, 9));
      this.jButton3.setFont(new Font("Lucida Grande", 0, 9));
      this.jButton4.setFont(new Font("Lucida Grande", 0, 9));
      this.jScrollPane1.setBounds(new Rectangle(415, ver + 5, 390, 120));
      this.jMenuItem7.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem7_actionPerformed(VisorControles.this, e);
         }
      });
      this.setTitle("Sim_IVY  -  Simulador visual del microprocesador IVY-1");
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowOpened(WindowEvent e) {
            VisorControles.mav$this_windowOpened(VisorControles.this, e);
         }

         @Override
         public void windowClosing(WindowEvent e) {
            VisorControles.mav$this_windowClosing(VisorControles.this, e);
         }
      });
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(1024, 732));
      this.setBounds(new Rectangle(10, 10, 1024, 732));
      this.setJMenuBar(this.jMenuBar1);
      this.addComponentListener(new ComponentAdapter() {
         @Override
         public void componentResized(ComponentEvent e) {
            VisorControles.mav$this_componentResized(VisorControles.this, e);
         }
      });
      this.panelMicro.setBounds(new Rectangle(0, 0, 1004, 490));
      this.panelMicro.setOpaque(false);
      this.panelMicro.setRequestFocusEnabled(false);
      this.panelMicro.addMouseMotionListener(new MouseMotionAdapter() {
         @Override
         public void mouseMoved(MouseEvent e) {
            VisorControles.mav$panelMicro_mouseMoved(VisorControles.this, e);
         }
      });
      this.panelInterior.setBounds(new Rectangle(0, 0, 1004, 490));
      this.panelMicro.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            VisorControles.mav$panelMicro_mouseClicked(VisorControles.this, e);
         }
      });
      this.panelMicro.addComponentListener(new ComponentAdapter() {
         @Override
         public void componentHidden(ComponentEvent e) {
            VisorControles.mav$panelMicro_componentHidden(VisorControles.this, e);
         }
      });
      this.barraHorizontal.setBounds(new Rectangle(0, 513, 1004, 15));
      this.barraHorizontal.setOrientation(0);
      this.barraHorizontal.setMaximum(200);
      this.barraHorizontal.addAdjustmentListener(new AdjustmentListener() {
         @Override
         public void adjustmentValueChanged(AdjustmentEvent e) {
            VisorControles.mav$barraHorizontal_adjustmentValueChanged(VisorControles.this, e);
         }
      });
      this.barraHorizontal.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseReleased(MouseEvent e) {
            VisorControles.mav$barraHorizontal_mouseReleased(VisorControles.this, e);
         }
      });
      this.barraHorizontal.addPropertyChangeListener(new PropertyChangeListener() {
         @Override
         public void propertyChange(PropertyChangeEvent e) {
            VisorControles.mav$barraHorizontal_propertyChange(VisorControles.this, e);
         }
      });
      this.barraHorizontal.setVisible(false);
      this.barraVertical.setBlockIncrement(15);
      this.barraVertical.setUnitIncrement(8);
      this.barraVertical.setBounds(new Rectangle(1006, 0, 15, 475));
      this.barraVertical.setMaximum(150);
      this.barraVertical.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseReleased(MouseEvent e) {
            VisorControles.mav$barraVertical_mouseReleased(VisorControles.this, e);
         }
      });
      this.barraVertical.addAdjustmentListener(new AdjustmentListener() {
         @Override
         public void adjustmentValueChanged(AdjustmentEvent e) {
            VisorControles.mav$barraVertical_adjustmentValueChanged(VisorControles.this, e);
         }
      });
      this.jMenu1.setText("Archivo");
      this.jMenu1.addMenuListener(new MenuListener() {
         @Override
         public void menuSelected(MenuEvent e) {
         }

         @Override
         public void menuDeselected(MenuEvent e) {
            VisorControles.mav$jMenu1_menuDeselected(VisorControles.this, e);
         }

         @Override
         public void menuCanceled(MenuEvent e) {
         }
      });
      this.jMenuItem1.setText("Cargar Fichero de Microprocesador");
      this.jMenuItem1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem1_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem2.setText("Cargar Fichero de Memoria");
      this.jMenuItem2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem2_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem3.setText("Guardar Fichero de Memoria");
      this.jMenuItem3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem3_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem4.setText("Guardar Fichero de Microprocesador");
      this.jMenuItem4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem4_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem5.setText("Salir del Programa");
      this.jMenuItem5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem5_actionPerformed(VisorControles.this, e);
         }
      });
      this.textoAyuda.setFont(new Font("Lucida Grande", 0, 10));
      this.jMenu2.setText("Modo de Visualización");
      this.jMenu2.addMenuListener(new MenuListener() {
         @Override
         public void menuSelected(MenuEvent e) {
         }

         @Override
         public void menuDeselected(MenuEvent e) {
            VisorControles.mav$jMenu2_menuDeselected(VisorControles.this, e);
         }

         @Override
         public void menuCanceled(MenuEvent e) {
         }
      });
      this.jMenuItem6.setText("Ver Exterior");
      this.jMenuItem6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem6_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem7.setText("Ver Interior");
      this.jMenuItem8.setText("Cerrar Microprocesador");
      this.jMenuItem8.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem8_actionPerformed(VisorControles.this, e);
         }
      });
      this.ventanaColores = new VentanaColores(this.micro, this);
      this.visorMensajes = new VisorMensajes(this.micro, this);
      this.jMenuItem11.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem11_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem11.setText("Acerca de Sim_IVY");
      this.jMenuItem10.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem10_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem10.setText("Mostrar Ventana de Mensajes");
      this.jMenu3.addMenuListener(new MenuListener() {
         @Override
         public void menuSelected(MenuEvent e) {
         }

         @Override
         public void menuDeselected(MenuEvent e) {
            VisorControles.mav$jMenu3_menuDeselected(VisorControles.this, e);
         }

         @Override
         public void menuCanceled(MenuEvent e) {
         }
      });
      this.jMenuItem9.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorControles.mav$jMenuItem9_actionPerformed(VisorControles.this, e);
         }
      });
      this.jMenuItem9.setText("Mostrar Leyenda de Colores");
      this.jMenu3.setText("Opciones Adicionales");
      this.addFocusListener(new FocusAdapter() {
         @Override
         public void focusGained(FocusEvent e) {
            VisorControles.mav$this_focusGained(VisorControles.this, e);
         }
      });
      if (1020 - (int)this.panelMicro.getSize().getWidth() < 0) {
         this.barraHorizontal.setMaximum(0);
      } else {
         this.barraHorizontal.setMaximum(1020 - (int)this.panelMicro.getSize().getWidth());
      }

      System.out.println(this.barraHorizontal.getMaximum());
      if (650 - (int)this.panelMicro.getSize().getHeight() < 0) {
         this.barraVertical.setMaximum(0);
      } else {
         this.barraVertical.setMaximum(700 - (int)this.panelMicro.getSize().getHeight());
      }

      this.jMenu1.add(this.jMenuItem2);
      this.jMenu1.add(this.jMenuItem1);
      this.jMenu1.add(this.jMenuItem3);
      this.jMenu1.add(this.jMenuItem4);
      this.jMenu1.add(this.jMenuItem8);
      this.jMenu1.add(this.jMenuItem5);
      this.jMenuBar1.add(this.jMenu1);
      this.jMenu2.add(this.jMenuItem6);
      this.jMenu2.add(this.jMenuItem7);
      this.jMenuBar1.add(this.jMenu2);
      this.jMenu3.add(this.jMenuItem9);
      this.jMenu3.add(this.jMenuItem10);
      this.jMenu3.add(this.jMenuItem11);
      this.jMenuBar1.add(this.jMenu3);
      this.jMenuBar1.repaint();
      this.jMenuBar1.requestFocus();
      this.rellenarDatos();
      this.jScrollBar1.setMinimum(0);
      this.jScrollBar1.setMaximum(this.mem.numPalabras() + 4);
      this.actualizarGPR();
   }

   private void jComboBox1_actionPerformed(ActionEvent e) {
      this.actualizarValorRegistro();
      this.resaltarRegs();
   }

   private void actualizarValorRegistro() {
      if (this.jComboBox1.getSelectedIndex() != 0) {
         this.jToggleButton1.setEnabled(true);
         this.jToggleButton2.setEnabled(true);
         this.jToggleButton3.setEnabled(true);
         if (((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).obtenerModo() == 0) {
            this.jToggleButton1.setSelected(true);
            this.jToggleButton2.setSelected(false);
            this.jToggleButton3.setSelected(false);
            this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnDecimalString());
         } else if (((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).obtenerModo() == 1) {
            this.jToggleButton1.setSelected(false);
            this.jToggleButton2.setSelected(true);
            this.jToggleButton3.setSelected(false);
            this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnBinario());
         } else if (((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).obtenerModo() == 2) {
            this.jToggleButton1.setSelected(false);
            this.jToggleButton2.setSelected(false);
            this.jToggleButton3.setSelected(true);
            this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnHexadecimal());
         }

         this.jTextField1.setEditable(true);
         this.jComboBox2.setSelectedIndex(0);
         ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).incorporarDescripcion(this.jTextPane1.getDocument());
         this.jScrollPane3.getVerticalScrollBar().setValue(0);
      } else {
         this.jToggleButton1.setEnabled(false);
         this.jToggleButton2.setEnabled(false);
         this.jToggleButton3.setEnabled(false);
         this.jTextField1.setEditable(false);
         this.jTextField1.setText("");
         this.jTextPane1.setText("");
      }
   }

   private void resaltarRegs() {
      Iterator iter = this.vectorRegs.iterator();
      Graphics2D g = (Graphics2D)this.panelMicro.getGraphics();

      while (iter.hasNext()) {
         Registro r = (Registro)iter.next();
         if (r.resaltado) {
            r.desresaltar();
         }
      }

      if (this.jComboBox1.getSelectedIndex() != 0) {
         ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).resaltar();
      }

      this.repaint();
   }

   private void jComboBox2_actionPerformed(ActionEvent e) {
      this.actualizarValorSignal();
      this.resaltarSignal();
   }

   private void actualizarValorSignal() {
      if (this.jComboBox2.getSelectedIndex() != 0) {
         this.jTextPane2.setText(((Signal)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerDescripcion());
         if (((Signal)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerTipo() == 0) {
            this.jToggleButton4.setEnabled(false);
            this.jToggleButton5.setEnabled(false);
            this.jToggleButton6.setEnabled(false);
            this.jTextField2.setText(((CSignal)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnBinario());
         } else {
            this.jToggleButton4.setEnabled(true);
            this.jToggleButton5.setEnabled(true);
            this.jToggleButton6.setEnabled(true);
            if (this.modoSignals == 0) {
               this.jToggleButton4.setSelected(true);
               this.jToggleButton5.setSelected(false);
               this.jToggleButton6.setSelected(false);
               this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnDecimalString());
            } else if (this.modoSignals == 1) {
               this.jToggleButton4.setSelected(false);
               this.jToggleButton5.setSelected(true);
               this.jToggleButton6.setSelected(false);
               this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnBinario());
            } else if (this.modoSignals == 2) {
               this.jToggleButton4.setSelected(false);
               this.jToggleButton5.setSelected(false);
               this.jToggleButton6.setSelected(true);
               this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnHexadecimal());
            }
         }

         this.jTextField2.setEditable(true);
         this.jComboBox1.setSelectedIndex(0);
      } else {
         this.jToggleButton4.setEnabled(false);
         this.jToggleButton5.setEnabled(false);
         this.jToggleButton6.setEnabled(false);
         this.jTextField2.setEditable(false);
         this.jTextField2.setText("");
         this.jTextPane2.setText("");
      }
   }

   private void resaltarSignal() {
      for (Signal s : this.vectorSignals) {
         if (s.resaltado) {
            s.desresaltar();
         }
      }

      if (this.jComboBox2.getSelectedIndex() != 0) {
         ((Signal)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).resaltar();
      }

      if (this.modoVisualizacion == 1) {
         this.micro.dibujarSignals((Graphics2D)this.panelMicro.getGraphics(), this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical());
      }
   }

   public void clic(Point p) {
      this.jComboBox1.setSelectedIndex(0);
      this.jComboBox2.setSelectedIndex(0);
      Iterator it = this.vectorRegs.iterator();
      Registro r = (Registro)it.next();

      while (it.hasNext() && !r.estaEnPosicion(p, this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical())) {
         r = (Registro)it.next();
      }

      if (r.estaEnPosicion(p, this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical()) && this.modoVisualizacion == 1) {
         this.jComboBox1.setSelectedItem(r.obtenerNombre());
         this.jTabbedPane1.setSelectedIndex(1);
         this.toFront();
         this.jTextField1.requestFocus();
      } else {
         it = this.vectorSignals.iterator();
         Signal s = (Signal)it.next();
         if (this.modoVisualizacion == 1) {
            while (it.hasNext() && !s.estaEnPosicion(p, this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical())) {
               s = (Signal)it.next();
            }

            if (s.estaEnPosicion(p, this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical())) {
               this.jComboBox2.setSelectedItem(s.obtenerNombre());
               this.jTabbedPane1.setSelectedIndex(2);
               this.toFront();
               this.jTextField2.requestFocus();
            }
         } else {
            while (it.hasNext() && !s.estaEnPosicionExterior(p)) {
               s = (Signal)it.next();
            }

            if (s.estaEnPosicionExterior(p)) {
               this.repaint();
               this.jComboBox2.setSelectedItem(s.obtenerNombre());
               this.jTabbedPane1.setSelectedIndex(2);
               this.toFront();
               this.jTextField2.requestFocus();
            }
         }
      }
   }

   private void jToggleButton1_actionPerformed(ActionEvent e) {
      ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).modificarModo(0);
      this.jToggleButton1.setSelected(true);
      this.jToggleButton2.setSelected(false);
      this.jToggleButton3.setSelected(false);
      this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnDecimalString());
      this.resaltarRegs();
   }

   private void jToggleButton2_actionPerformed(ActionEvent e) {
      ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).modificarModo(1);
      this.jToggleButton1.setSelected(false);
      this.jToggleButton2.setSelected(true);
      this.jToggleButton3.setSelected(false);
      this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnBinario());
      this.resaltarRegs();
   }

   private void jToggleButton3_actionPerformed(ActionEvent e) {
      ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).modificarModo(2);
      this.jToggleButton1.setSelected(false);
      this.jToggleButton2.setSelected(false);
      this.jToggleButton3.setSelected(true);
      this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnHexadecimal());
      this.resaltarRegs();
   }

   private void jToggleButton4_actionPerformed(ActionEvent e) {
      this.modoSignals = 0;
      this.jToggleButton4.setSelected(true);
      this.jToggleButton5.setSelected(false);
      this.jToggleButton6.setSelected(false);
      this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnDecimalString());
      this.resaltarSignal();
   }

   private void jToggleButton5_actionPerformed(ActionEvent e) {
      this.modoSignals = 1;
      this.jToggleButton4.setSelected(false);
      this.jToggleButton5.setSelected(true);
      this.jToggleButton6.setSelected(false);
      this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnBinario());
      this.resaltarSignal();
   }

   private void jToggleButton6_actionPerformed(ActionEvent e) {
      this.modoSignals = 2;
      this.jToggleButton4.setSelected(false);
      this.jToggleButton5.setSelected(false);
      this.jToggleButton6.setSelected(true);
      this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnHexadecimal());
      this.resaltarSignal();
   }

   public void rellenarDatos() {
      this.datos = new String[6][2 + this.mem.bytesPorPalabra()];
      Registro dir = new Registro(this.mem.bitsPorDireccion());
      int palabra = -1;
      BigInteger i = new BigInteger(new Integer(this.jScrollBar1.getValue()).toString());
      i = i.multiply(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString()));
      BigInteger f = new BigInteger(new Integer(this.jScrollBar1.getValue() + 6).toString());
      f = f.multiply(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString()));
      Registro pinstruc = null;

      while (i.compareTo(f) == -1) {
         dir.rellenarConDecimalString(i.toString());
         if (i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() == 0) {
            palabra++;
            if (this.jToggleButton9.isSelected()) {
               this.datos[palabra][0] = dir.valorEnHexadecimal();
            } else if (this.jToggleButton8.isSelected()) {
               this.datos[palabra][0] = dir.valorEnBinario();
            } else {
               this.datos[palabra][0] = dir.valorEnDecimalString();
            }
         }

         if (this.jToggleButton12.isSelected()) {
            this.datos[palabra][i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() + 1] = this.mem
               .leerByte(dir)
               .valorEnHexadecimal();
         } else if (this.jToggleButton11.isSelected()) {
            this.datos[palabra][i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() + 1] = this.mem
               .leerByte(dir)
               .valorEnBinario();
         } else {
            this.datos[palabra][i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() + 1] = new Integer(
                  this.mem.leerByte(dir).valorEnDecimal()
               )
               .toString();
         }

         if (pinstruc == null) {
            pinstruc = this.mem.leerByte(dir);
         } else {
            pinstruc = pinstruc.concatenarCon(this.mem.leerByte(dir));
         }

         if (i.mod(new BigInteger(new Integer(this.mem.bytesPorPalabra()).toString())).intValue() == this.mem.bytesPorPalabra() - 1) {
            Instruccion inst = new Instruccion(pinstruc);
            this.datos[palabra][5] = inst.obtenerMnemonico();
            pinstruc = null;
         }

         i = i.add(new BigInteger("1"));
      }
   }

   public void modificarTabla() {
      int valoractual = this.jScrollPane1.getVerticalScrollBar().getValue();
      this.jScrollPane1.getViewport().remove(this.jTable1);
      this.rellenarDatos();
      if (this.anchosColumnas != null) {
         TableColumn column = null;

         for (int i = 0; i < 5; i++) {
            column = this.jTable1.getColumnModel().getColumn(i);
            this.anchosColumnas[i] = column.getPreferredWidth();
         }
      }

      TableModel dataModel = new AbstractTableModel() {
         @Override
         public int getColumnCount() {
            return 6;
         }

         @Override
         public int getRowCount() {
            return 6;
         }

         @Override
         public Object getValueAt(int row, int col) {
            return VisorControles.ra$datos(VisorControles.this)[row][col];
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
                  break;
               case 5:
                  a = "Instrucción";
            }

            return a;
         }

         @Override
         public boolean isCellEditable(int row, int col) {
            return col > 0;
         }

         @Override
         public void setValueAt(Object value, int row, int col) {
            BigInteger i = new BigInteger(new Integer(VisorControles.ra$jScrollBar1(VisorControles.this).getValue()).toString());
            i = i.add(new BigInteger(new Integer(row).toString()));
            i = i.multiply(new BigInteger(new Integer(VisorControles.ra$mem(VisorControles.this).bytesPorPalabra()).toString()));
            if (col != 5) {
               i = i.add(new BigInteger(new Integer(col - 1).toString()));
               Registro dir = new Registro(VisorControles.ra$mem(VisorControles.this).bitsPorDireccion());
               dir.rellenarConDecimalString(i.toString());
               Registro dato = new Registro(8);
               if (VisorControles.ra$jToggleButton12(VisorControles.this).isSelected()) {
                  dato.rellenarConHexadecimal(value.toString());
               } else if (VisorControles.ra$jToggleButton11(VisorControles.this).isSelected()) {
                  dato.rellenarConBinario(value.toString());
               } else {
                  dato.rellenarConDecimalString(value.toString());
               }

               VisorControles.ra$mem(VisorControles.this).enviarByte(dir, dato);
               VisorControles.this.modificarTabla();
            } else {
               Registro dir = new Registro(VisorControles.ra$mem(VisorControles.this).bitsPorDireccion());
               dir.rellenarConDecimalString(i.toString());
               Instruccion inst = null;

               try {
                  inst = new Instruccion((String)value);
                  if (inst != null) {
                     if (inst.cod_error.equals("")) {
                        VisorControles.ra$mem(VisorControles.this)
                           .enviarByte(
                              Registro.suma(dir, Registro.regDec(VisorControles.ra$mem(VisorControles.this).bitsPorDireccion(), 0)),
                              inst.palabra.segmento(0, 7)
                           );
                        VisorControles.ra$mem(VisorControles.this)
                           .enviarByte(
                              Registro.suma(dir, Registro.regDec(VisorControles.ra$mem(VisorControles.this).bitsPorDireccion(), 1)),
                              inst.palabra.segmento(8, 15)
                           );
                        VisorControles.ra$mem(VisorControles.this)
                           .enviarByte(
                              Registro.suma(dir, Registro.regDec(VisorControles.ra$mem(VisorControles.this).bitsPorDireccion(), 2)),
                              inst.palabra.segmento(16, 23)
                           );
                        VisorControles.ra$mem(VisorControles.this)
                           .enviarByte(
                              Registro.suma(dir, Registro.regDec(VisorControles.ra$mem(VisorControles.this).bitsPorDireccion(), 3)),
                              inst.palabra.segmento(24, 31)
                           );
                        VisorControles.this.modificarTabla();
                     } else {
                        JOptionPane.showMessageDialog(null, "Error en la instruccion: " + inst.cod_error);
                     }
                  }
               } catch (Exception exc) {
                  if (inst != null) {
                     JOptionPane.showMessageDialog(null, "Error en la instruccion: " + inst.cod_error);
                  } else {
                     JOptionPane.showMessageDialog(null, "Error no determinado en la instruccion: " + exc.toString());
                     exc.printStackTrace(System.out);
                  }
               }
            }
         }
      };
      this.jTable1 = new JTable(dataModel) {
         @Override
         public Component prepareRenderer(TableCellRenderer r, int row, int col) {
            Component c = super.prepareRenderer(r, row, col);
            BigInteger i = new BigInteger(new Integer(VisorControles.ra$jScrollBar1(VisorControles.this).getValue()).toString());
            i = i.add(new BigInteger(new Integer(row).toString()));
            i = i.multiply(new BigInteger(new Integer(VisorControles.ra$mem(VisorControles.this).bytesPorPalabra()).toString()));
            c.setBackground(Color.WHITE);
            c.setForeground(Color.BLACK);
            if ((
                  !VisorControles.ra$datos(VisorControles.this)[row][0].equals(VisorControles.this.micro.obtenerPC().valorEnDecimalString())
                     || !VisorControles.ra$jToggleButton7(VisorControles.this).isSelected()
               )
               && (
                  !VisorControles.ra$datos(VisorControles.this)[row][0].equals(VisorControles.this.micro.obtenerPC().valorEnHexadecimal())
                     || !VisorControles.ra$jToggleButton9(VisorControles.this).isSelected()
               )) {
               if ((
                     !VisorControles.ra$datos(VisorControles.this)[row][0].equals(VisorControles.this.micro.obtenerRegPila().valorEnDecimalString())
                        || !VisorControles.ra$jToggleButton7(VisorControles.this).isSelected()
                  )
                  && (
                     !VisorControles.ra$datos(VisorControles.this)[row][0].equals(VisorControles.this.micro.obtenerRegPila().valorEnHexadecimal())
                        || !VisorControles.ra$jToggleButton9(VisorControles.this).isSelected()
                  )) {
                  if (col > 0
                     && col < 5
                     && i.equals(new BigInteger(VisorControles.this.micro.busDireccion2Mem.valorEnDecimalString()))
                     && VisorControles.this.micro.bytesAct.segmento(col - 1, col - 1).valorEnDecimal() == 1
                     && VisorControles.this.micro.ControlEscribirMemoria.valorSignal.valorEnDecimal() == 1
                     && VisorControles.this.micro.inst4 != null) {
                     System.out.println(VisorControles.this.micro.bytesAct.valorEnBinario());
                     System.out.println(col - 1);
                     System.out.println(VisorControles.this.micro.bytesAct.segmento(col - 1, col - 1).valorEnDecimal());
                     c.setBackground(Color.GREEN);
                     c.setForeground(Color.BLACK);
                  }
               } else {
                  c.setBackground(Color.YELLOW);
                  c.setForeground(Color.BLACK);
               }
            } else {
               c.setBackground(Color.BLUE);
               c.setForeground(Color.WHITE);
            }

            return c;
         }
      };
      if (this.anchosColumnas == null) {
         this.anchosColumnas = new int[5];

         for (int i = 0; i < 5; i++) {
            if (i == 0) {
               this.anchosColumnas[i] = 50;
            } else if (i == 5) {
               this.anchosColumnas[i] = 150;
            } else {
               this.anchosColumnas[i] = 35;
            }
         }
      }

      TableColumn column = null;

      for (int i = 0; i < 5; i++) {
         column = this.jTable1.getColumnModel().getColumn(i);
         column.setPreferredWidth(this.anchosColumnas[i]);
      }

      this.jTable1.setGridColor(Color.black);
      this.jTable1.setFont(new Font("Lucida Grande", 0, 10));
      this.jScrollPane1.getViewport().add(this.jTable1, null);
      this.jScrollPane1.getVerticalScrollBar().setValue(valoractual);
   }

   private void jToggleButton7_actionPerformed(ActionEvent e) {
      this.jToggleButton7.setSelected(true);
      this.jToggleButton8.setSelected(false);
      this.jToggleButton9.setSelected(false);
      this.modificarTabla();
   }

   private void jToggleButton8_actionPerformed(ActionEvent e) {
      this.jToggleButton7.setSelected(false);
      this.jToggleButton8.setSelected(true);
      this.jToggleButton9.setSelected(false);
      this.modificarTabla();
   }

   private void jToggleButton9_actionPerformed(ActionEvent e) {
      this.jToggleButton7.setSelected(false);
      this.jToggleButton8.setSelected(false);
      this.jToggleButton9.setSelected(true);
      this.modificarTabla();
   }

   private void jToggleButton10_actionPerformed(ActionEvent e) {
      this.jToggleButton10.setSelected(true);
      this.jToggleButton11.setSelected(false);
      this.jToggleButton12.setSelected(false);
      this.modificarTabla();
   }

   private void jToggleButton11_actionPerformed(ActionEvent e) {
      this.jToggleButton10.setSelected(false);
      this.jToggleButton11.setSelected(true);
      this.jToggleButton12.setSelected(false);
      this.modificarTabla();
   }

   private void jToggleButton12_actionPerformed(ActionEvent e) {
      this.jToggleButton10.setSelected(false);
      this.jToggleButton11.setSelected(false);
      this.jToggleButton12.setSelected(true);
      this.modificarTabla();
   }

   private void jToggleButton13_actionPerformed(ActionEvent e) {
      this.jToggleButton13.setSelected(true);
      this.jToggleButton14.setSelected(false);
      this.jToggleButton15.setSelected(false);
      this.actualizarGPR();
   }

   private void jToggleButton14_actionPerformed(ActionEvent e) {
      this.jToggleButton13.setSelected(false);
      this.jToggleButton14.setSelected(true);
      this.jToggleButton15.setSelected(false);
      this.actualizarGPR();
   }

   private void jToggleButton15_actionPerformed(ActionEvent e) {
      this.jToggleButton13.setSelected(false);
      this.jToggleButton14.setSelected(false);
      this.jToggleButton15.setSelected(true);
      this.actualizarGPR();
   }

   private void jScrollBar1_adjustmentValueChanged(AdjustmentEvent e) {
      this.modificarTabla();
   }

   private void jButton1_actionPerformed(ActionEvent e) {
      try {
         this.micro.ejecutarCiclo();
      } catch (Exception exc) {
         JOptionPane.showMessageDialog(
            null, "Se ha producido un error grave en la ejecución. Por favor, comunique el siguiente mensaje al desarrollador: " + exc.toString()
         );
         exc.printStackTrace();
      }

      if (this.micro.obtenerVerRegEtapa(1) && this.micro.obtenerVerRegEtapa(2) && this.micro.obtenerVerRegEtapa(3) && this.micro.obtenerVerRegEtapa(4)) {
         boolean b = false;
      } else {
         boolean b = true;
      }

      this.jButton4.setEnabled(true);
      this.actualizarTodo();
   }

   private void actualizarTodo() {
      int n1 = this.jComboBox1.getSelectedIndex();
      int n2 = this.jComboBox2.getSelectedIndex();
      if (n1 != 0) {
         this.actualizarValorRegistro();
      }

      if (n2 != 0) {
         this.actualizarValorSignal();
      }

      this.repaint();
      this.actualizarMensaje();
      if (Microprocesador.cuantosMicrosQuedanAntes() < 1) {
         this.jButton4.setEnabled(false);
      }

      this.rellenarDatos();
      this.modificarTabla();
      this.actualizarPipeline();
      this.actualizarGPR();
   }

   private void jTextField1_actionPerformed(ActionEvent e) {
      if (((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).obtenerModo() == 0) {
         ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).rellenarConDecimalString(this.jTextField1.getText());
         this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnDecimalString());
      } else if (((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).obtenerModo() == 1) {
         ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).rellenarConBinario(this.jTextField1.getText());
         this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnBinario());
      } else if (((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).obtenerModo() == 2) {
         ((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).rellenarConHexadecimal(this.jTextField1.getText());
         this.jTextField1.setText(((Registro)this.vectorRegs.get(this.jComboBox1.getSelectedIndex() - 1)).valorEnHexadecimal());
      }

      if (this.modoVisualizacion == 1) {
         this.micro.dibujarRegistros((Graphics2D)this.panelMicro.getGraphics(), this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical());
      }

      this.modificarTabla();
   }

   private void jTextField2_actionPerformed(ActionEvent e) {
      if (((Signal)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerTipo() == 0) {
         ((CSignal)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().rellenarConBinario(this.jTextField2.getText());
         this.jTextField2.setText(((CSignal)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnBinario());
      } else if (this.modoSignals == 0) {
         ((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().rellenarConDecimalString(this.jTextField2.getText());
         this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnDecimalString());
      } else if (this.modoSignals == 1) {
         ((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().rellenarConBinario(this.jTextField2.getText());
         this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnBinario());
      } else if (this.modoSignals == 2) {
         ((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().rellenarConHexadecimal(this.jTextField2.getText());
         this.jTextField2.setText(((Bus)this.vectorSignals.get(this.jComboBox2.getSelectedIndex() - 1)).obtenerValor().valorEnHexadecimal());
      }

      if (this.modoVisualizacion == 1) {
         this.micro.dibujarSignals((Graphics2D)this.panelMicro.getGraphics(), this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical());
      }
   }

   public void actualizarPipeline() {
      BufferedImage im = new BufferedImage(this.jPanel1.getWidth(), this.jPanel1.getHeight(), 5);
      Graphics2D g = (Graphics2D)im.getGraphics();
      g.setFont(new Font(g.getFont().getFontName(), g.getFont().getStyle(), 10));
      Color c = null;
      int i = 0;
      int a = 35;
      int d = 2;
      int y = 15;
      g.setPaint(Color.lightGray);
      g.fillRect(0, 0, 200, 2 * a + 4);
      g.setPaint(Color.black);
      if (this.micro.tipo == 0) {
         if (this.micro.inst1 != null && !this.micro.inst1.identificador.equals("-")) {
            g.drawString("Instrucción ejecutada:", i * a + d, y);
            g.drawString(this.micro.inst1.identificadorTotal, i * a + d, y + 15);
         }
      } else {
         int j = 0;

         for (int var17 = 0; var17 < 5; var17++) {
            g.drawString("Etapa" + (var17 + 1), var17 * a, y - 2);
         }

         if (this.micro.inst1 != null && !this.micro.inst1.identificador.equals("-")) {
            if (this.micro.inst1.micolorActivada != null) {
               c = this.micro.inst1.micolorActivada;
               g.setPaint(c);
            }

            g.fillRect(i * a, y, a, 30);
            if (c != null) {
               g.setPaint(this.colorTexto(c));
            } else {
               g.setPaint(Color.white);
            }

            g.drawString(this.micro.inst1.idprincipal, i * a + d, y + 15);
         }

         c = null;
         i++;
         if (this.micro.inst2 != null && !this.micro.inst2.identificador.equals("-")) {
            if (this.micro.inst2.micolorActivada != null) {
               c = this.micro.inst2.micolorActivada;
               g.setPaint(c);
            }

            g.fillRect(i * a, y, a, 30);
            if (c != null) {
               g.setPaint(this.colorTexto(c));
            } else {
               g.setPaint(Color.white);
            }

            g.drawString(this.micro.inst2.idprincipal, i * a + d, y + 15);
         }

         c = null;
         i++;
         if (this.micro.inst3 != null && !this.micro.inst3.identificador.equals("-")) {
            if (this.micro.inst3.micolorActivada != null) {
               c = this.micro.inst3.micolorActivada;
               g.setPaint(c);
            }

            g.fillRect(i * a, y, a, 30);
            if (c != null) {
               g.setPaint(this.colorTexto(c));
            } else {
               g.setPaint(Color.white);
            }

            g.drawString(this.micro.inst3.idprincipal, i * a + d, y + 15);
         }

         c = null;
         i++;
         if (this.micro.inst4 != null && !this.micro.inst4.identificador.equals("-")) {
            if (this.micro.inst4.micolorActivada != null) {
               c = this.micro.inst4.micolorActivada;
               g.setPaint(c);
            }

            g.fillRect(i * a, y, a, 30);
            if (c != null) {
               g.setPaint(this.colorTexto(c));
            } else {
               g.setPaint(Color.white);
            }

            g.drawString(this.micro.inst4.idprincipal, i * a + d, y + 15);
         }

         c = null;
         i++;
         if (this.micro.inst5 != null && !this.micro.inst5.identificador.equals("-")) {
            if (this.micro.inst5.micolorActivada != null) {
               c = this.micro.inst5.micolorActivada;
               g.setPaint(c);
            }

            g.fillRect(i * a, y, a, 30);
            if (c != null) {
               g.setPaint(this.colorTexto(c));
            } else {
               g.setPaint(Color.white);
            }

            g.drawString(this.micro.inst5.idprincipal, i * a + d, y + 15);
         }
      }

      this.jPanel1.getGraphics().drawImage(im, 0, 0, null);
   }

   private Color colorTexto(Color c) {
      return c.getBlue() + c.getRed() + c.getGreen() > 384 ? Color.BLACK : Color.WHITE;
   }

   private void this_windowClosing(WindowEvent e) {
      System.out.println("adios");
      System.exit(0);
   }

   private void this_windowOpened(WindowEvent e) {
      this.actualizarPipeline();
   }

   private void jButton2_actionPerformed(ActionEvent e) {
      JFileChooser fc = new JFileChooser();
      fc.setFileFilter(new FileFilter() {
         @Override
         public boolean accept(File file) {
            String filename = file.getName();
            return filename.endsWith(".asm");
         }

         @Override
         public String getDescription() {
            return "Fichero de Texto con Ensamblador ascii .asm";
         }
      });
      int returnVal = fc.showOpenDialog(this);
      if (returnVal == 0) {
         try {
            File file = fc.getSelectedFile();
            BufferedReader br = new BufferedReader(new FileReader(file));
            String texto = br.readLine();

            String linea;
            while ((linea = br.readLine()) != null) {
               texto = texto + "\n" + linea;
            }

            this.micro.interpretarCadena(texto, this);
            this.modificarTabla();
         } catch (Exception exc) {
            JOptionPane.showMessageDialog(this, "Ha habido un error en la lectura del archivo: " + exc.toString());
         }
      }
   }

   private void jButton3_actionPerformed(ActionEvent e) {
      EditorInstrucciones ed = new EditorInstrucciones(this, this.micro, this.textoEditor);
      ed.show();
   }

   public void modificarTextoEditor(String texto) {
      this.textoEditor = texto;
   }

   public void actualizarGPR() {
      int valoractual = this.jScrollPane2.getVerticalScrollBar().getValue();
      this.jScrollPane2.getViewport().remove(this.jTable2);
      TableModel dataModel = new AbstractTableModel() {
         @Override
         public int getColumnCount() {
            return 2;
         }

         @Override
         public int getRowCount() {
            return 5;
         }

         @Override
         public Object getValueAt(int row, int col) {
            String s = "";
            if (col == 1) {
               Registro r = VisorControles.this.micro.obtenerGPR(row + VisorControles.ra$jScrollBar2(VisorControles.this).getValue());
               if (VisorControles.ra$jToggleButton13(VisorControles.this).isSelected()) {
                  s = r.valorEnDecimalString();
               } else if (VisorControles.ra$jToggleButton14(VisorControles.this).isSelected()) {
                  s = r.valorEnBinario();
               } else if (VisorControles.ra$jToggleButton15(VisorControles.this).isSelected()) {
                  s = r.valorEnHexadecimal();
               }

               return s;
            } else {
               if (col == 0) {
                  s = "R" + (row + VisorControles.ra$jScrollBar2(VisorControles.this).getValue());
               }

               return s;
            }
         }

         @Override
         public String getColumnName(int col) {
            String a = "";
            switch (col) {
               case 0:
                  a = "Registro";
                  break;
               case 1:
                  a = "Valor";
            }

            return a;
         }

         @Override
         public boolean isCellEditable(int row, int col) {
            return col > 0;
         }

         @Override
         public void setValueAt(Object value, int row, int col) {
            Registro r = VisorControles.this.micro.obtenerGPR(row + VisorControles.ra$jScrollBar2(VisorControles.this).getValue());
            if (VisorControles.ra$jToggleButton15(VisorControles.this).isSelected()) {
               r.rellenarConHexadecimal(value.toString());
            } else if (VisorControles.ra$jToggleButton14(VisorControles.this).isSelected()) {
               r.rellenarConBinario(value.toString());
            } else {
               r.rellenarConDecimalString(value.toString());
            }

            VisorControles.this.actualizarGPR();
         }
      };
      this.jTable2 = new JTable(dataModel) {
         @Override
         public Component prepareRenderer(TableCellRenderer r, int row, int col) {
            Component c = super.prepareRenderer(r, row, col);
            if (VisorControles.this.micro.ST4RegResulOpResul.valorSignal.valorEnDecimal()
                  == row + VisorControles.ra$jScrollBar2(VisorControles.this).getValue()
               && VisorControles.this.micro.ST4RegResulOpResul.activo
               && VisorControles.this.micro.ControlEscribirRegistro.valorSignal.valorEnDecimal() == 1) {
               c.setBackground(Color.GREEN);
               c.setForeground(Color.BLACK);
            } else {
               c.setBackground(this.getBackground());
               c.setForeground(this.getForeground());
            }

            return c;
         }
      };
      TableColumn column = null;

      for (int i = 0; i < 2; i++) {
         column = this.jTable2.getColumnModel().getColumn(i);
         if (i == 0) {
            column.setPreferredWidth(10);
         } else {
            column.setPreferredWidth(200);
         }
      }

      this.jTable2.setGridColor(Color.black);
      this.jTable2.setFont(new Font("Lucida Grande", 0, 10));
      this.jScrollPane2.getViewport().add(this.jTable2, null);
      this.jScrollPane2.getVerticalScrollBar().setValue(valoractual);
   }

   private void jScrollBar2_adjustmentValueChanged(AdjustmentEvent e) {
      this.actualizarGPR();
   }

   private void jCheckBox1_actionPerformed(ActionEvent e) {
      this.micro.verSignals(this.jCheckBox1.isSelected());
      this.repaint();
   }

   private void jCheckBox2_actionPerformed(ActionEvent e) {
      this.micro.verDescodificador(this.jCheckBox2.isSelected());
      this.repaint();
   }

   private void jCheckBox3_actionPerformed(ActionEvent e) {
      this.micro.verRegEtapa(1, this.jCheckBox3.isSelected());
      this.repaint();
   }

   private void jCheckBox4_actionPerformed(ActionEvent e) {
      this.micro.verRegEtapa(2, this.jCheckBox4.isSelected());
      this.repaint();
   }

   private void jCheckBox5_actionPerformed(ActionEvent e) {
      this.micro.verRegEtapa(3, this.jCheckBox5.isSelected());
      this.repaint();
   }

   private void jCheckBox6_actionPerformed(ActionEvent e) {
      this.micro.verRegEtapa(4, this.jCheckBox6.isSelected());
      this.repaint();
   }

   private void jCheckBox7_actionPerformed(ActionEvent e) {
      this.micro.verSignalEtapa(1, this.jCheckBox7.isSelected());
      this.repaint();
   }

   private void jCheckBox8_actionPerformed(ActionEvent e) {
      this.micro.verSignalEtapa(2, this.jCheckBox8.isSelected());
      this.repaint();
   }

   private void jCheckBox9_actionPerformed(ActionEvent e) {
      this.micro.verSignalEtapa(3, this.jCheckBox9.isSelected());
      this.repaint();
   }

   private void jCheckBox10_actionPerformed(ActionEvent e) {
      this.micro.verSignalEtapa(4, this.jCheckBox10.isSelected());
      this.repaint();
   }

   private void jCheckBox11_actionPerformed(ActionEvent e) {
      this.micro.verSignalEtapa(5, this.jCheckBox11.isSelected());
      this.repaint();
   }

   private void jButton4_actionPerformed(ActionEvent e) {
      if (Microprocesador.cuantosMicrosQuedanAntes() >= 1) {
         Microprocesador nuevomicro = Microprocesador.cargarMicroAnterior();
         this.asignarNuevoMicro(nuevomicro);
         this.asignarMicroprocesador(nuevomicro);
         if (Microprocesador.cuantosMicrosQuedanAntes() < 1) {
            this.jButton4.setEnabled(false);
         }

         this.actualizarMensaje();
      }
   }

   public void asignarNuevoMicro(Microprocesador micro) {
      this.micro = micro;
      this.mem = micro.obtenerMemoria();
      this.vectorRegs = micro.obtenerVectorRegistros();
      this.vectorSignals = micro.obtenerVectorSignals();
      this.actualizarTodo();
   }

   public void asignarNuevaMemoria(Memoria m) {
      this.mem = m;
      this.actualizarTodo();
   }

   @Override
   public void paint(Graphics g) {
      BufferedImage im = new BufferedImage(this.panelMicro.getWidth(), this.panelMicro.getHeight(), 5);
      Graphics2D g2 = (Graphics2D)im.getGraphics();
      Color blanco = Color.white;
      g2.setPaint(blanco);
      Color fg3D = Color.lightGray;
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setPaint(fg3D);
      g2.fillRect(0, 0, (int)this.panelMicro.getSize().getWidth(), (int)this.panelMicro.getSize().getHeight());
      if (this.modoVisualizacion == 0) {
         this.micro.dibujarExterior(g2);
      } else {
         this.micro.dibujar(g2, this.barraHorizontal.getValue(), this.barraVertical.getValue());
      }

      this.panelMicro.getGraphics().drawImage(im, 0, 0, this.panelMicro);
      this.barraVertical.repaint();
      this.barraHorizontal.repaint();
      this.textoAyuda.repaint();
      this.jMenuBar1.repaint();
      this.jMenuItem1.repaint();
      this.jMenuItem2.repaint();
      this.jMenuItem3.repaint();
      this.jMenuItem4.repaint();
      this.jMenuItem5.repaint();
      this.jMenuItem6.repaint();
      this.jMenuItem7.repaint();
      this.jMenuItem8.repaint();
      this.jMenuItem9.repaint();
      this.jMenuItem10.repaint();
      this.jMenuItem11.repaint();
      this.jMenu3.repaint();
      this.jMenu2.repaint();
      this.jMenu1.repaint();
      Component[] c = this.getContentPane().getComponents();

      for (int i = 0; i < c.length; i++) {
         if (c[i] != this.jPanel1 && c[i] != this.panelMicro) {
            c[i].repaint();
         }
      }

      this.actualizarPipeline();
   }

   private void jButton5_actionPerformed(ActionEvent e) {
      this.jCheckBox3.setSelected(true);
      this.jCheckBox4.setSelected(false);
      this.jCheckBox5.setSelected(false);
      this.jCheckBox6.setSelected(false);
      this.jCheckBox3_actionPerformed(null);
      this.jCheckBox4_actionPerformed(null);
      this.jCheckBox5_actionPerformed(null);
      this.jCheckBox6_actionPerformed(null);
      this.jCheckBox2_actionPerformed(null);
      this.jCheckBox7.setSelected(true);
      this.jCheckBox8.setSelected(false);
      this.jCheckBox9.setSelected(false);
      this.jCheckBox10.setSelected(false);
      this.jCheckBox11.setSelected(false);
      this.jCheckBox7_actionPerformed(null);
      this.jCheckBox8_actionPerformed(null);
      this.jCheckBox9_actionPerformed(null);
      this.jCheckBox10_actionPerformed(null);
      this.jCheckBox11_actionPerformed(null);
   }

   private void jButton6_actionPerformed(ActionEvent e) {
      this.jCheckBox3.setSelected(true);
      this.jCheckBox4.setSelected(true);
      this.jCheckBox5.setSelected(false);
      this.jCheckBox6.setSelected(false);
      this.jCheckBox3_actionPerformed(null);
      this.jCheckBox4_actionPerformed(null);
      this.jCheckBox5_actionPerformed(null);
      this.jCheckBox6_actionPerformed(null);
      this.jCheckBox2_actionPerformed(null);
      this.jCheckBox7.setSelected(false);
      this.jCheckBox8.setSelected(true);
      this.jCheckBox9.setSelected(false);
      this.jCheckBox10.setSelected(false);
      this.jCheckBox11.setSelected(false);
      this.jCheckBox7_actionPerformed(null);
      this.jCheckBox8_actionPerformed(null);
      this.jCheckBox9_actionPerformed(null);
      this.jCheckBox10_actionPerformed(null);
      this.jCheckBox11_actionPerformed(null);
   }

   private void jButton7_actionPerformed(ActionEvent e) {
      this.jCheckBox3.setSelected(false);
      this.jCheckBox4.setSelected(true);
      this.jCheckBox5.setSelected(true);
      this.jCheckBox6.setSelected(false);
      this.jCheckBox3_actionPerformed(null);
      this.jCheckBox4_actionPerformed(null);
      this.jCheckBox5_actionPerformed(null);
      this.jCheckBox6_actionPerformed(null);
      this.jCheckBox2_actionPerformed(null);
      this.jCheckBox7.setSelected(false);
      this.jCheckBox8.setSelected(false);
      this.jCheckBox9.setSelected(true);
      this.jCheckBox10.setSelected(false);
      this.jCheckBox11.setSelected(false);
      this.jCheckBox7_actionPerformed(null);
      this.jCheckBox8_actionPerformed(null);
      this.jCheckBox9_actionPerformed(null);
      this.jCheckBox10_actionPerformed(null);
      this.jCheckBox11_actionPerformed(null);
   }

   private void jButton8_actionPerformed(ActionEvent e) {
      this.jCheckBox3.setSelected(false);
      this.jCheckBox4.setSelected(false);
      this.jCheckBox5.setSelected(true);
      this.jCheckBox6.setSelected(true);
      this.jCheckBox3_actionPerformed(null);
      this.jCheckBox4_actionPerformed(null);
      this.jCheckBox5_actionPerformed(null);
      this.jCheckBox6_actionPerformed(null);
      this.jCheckBox2_actionPerformed(null);
      this.jCheckBox7.setSelected(false);
      this.jCheckBox8.setSelected(false);
      this.jCheckBox9.setSelected(false);
      this.jCheckBox10.setSelected(true);
      this.jCheckBox11.setSelected(false);
      this.jCheckBox7_actionPerformed(null);
      this.jCheckBox8_actionPerformed(null);
      this.jCheckBox9_actionPerformed(null);
      this.jCheckBox10_actionPerformed(null);
      this.jCheckBox11_actionPerformed(null);
   }

   private void jButton9_actionPerformed(ActionEvent e) {
      this.jCheckBox3.setSelected(true);
      this.jCheckBox4.setSelected(true);
      this.jCheckBox5.setSelected(true);
      this.jCheckBox6.setSelected(true);
      this.jCheckBox2.setSelected(true);
      this.jCheckBox3_actionPerformed(null);
      this.jCheckBox4_actionPerformed(null);
      this.jCheckBox5_actionPerformed(null);
      this.jCheckBox6_actionPerformed(null);
      this.jCheckBox2_actionPerformed(null);
      this.jCheckBox7.setSelected(true);
      this.jCheckBox8.setSelected(true);
      this.jCheckBox9.setSelected(true);
      this.jCheckBox10.setSelected(true);
      this.jCheckBox11.setSelected(true);
      this.jCheckBox7_actionPerformed(null);
      this.jCheckBox8_actionPerformed(null);
      this.jCheckBox9_actionPerformed(null);
      this.jCheckBox10_actionPerformed(null);
      this.jCheckBox11_actionPerformed(null);
   }

   private void jButton10_actionPerformed(ActionEvent e) {
      this.jCheckBox3.setSelected(false);
      this.jCheckBox4.setSelected(false);
      this.jCheckBox5.setSelected(false);
      this.jCheckBox6.setSelected(false);
      this.jCheckBox2.setSelected(false);
      this.jCheckBox3_actionPerformed(null);
      this.jCheckBox4_actionPerformed(null);
      this.jCheckBox5_actionPerformed(null);
      this.jCheckBox6_actionPerformed(null);
      this.jCheckBox2_actionPerformed(null);
      this.jCheckBox7.setSelected(false);
      this.jCheckBox8.setSelected(false);
      this.jCheckBox9.setSelected(false);
      this.jCheckBox10.setSelected(false);
      this.jCheckBox11.setSelected(false);
      this.jCheckBox7_actionPerformed(null);
      this.jCheckBox8_actionPerformed(null);
      this.jCheckBox9_actionPerformed(null);
      this.jCheckBox10_actionPerformed(null);
      this.jCheckBox11_actionPerformed(null);
   }

   private void jButton11_actionPerformed(ActionEvent e) {
      this.jCheckBox3.setSelected(false);
      this.jCheckBox4.setSelected(false);
      this.jCheckBox5.setSelected(false);
      this.jCheckBox6.setSelected(true);
      this.jCheckBox3_actionPerformed(null);
      this.jCheckBox4_actionPerformed(null);
      this.jCheckBox5_actionPerformed(null);
      this.jCheckBox6_actionPerformed(null);
      this.jCheckBox2_actionPerformed(null);
      this.jCheckBox7.setSelected(false);
      this.jCheckBox8.setSelected(false);
      this.jCheckBox9.setSelected(false);
      this.jCheckBox10.setSelected(false);
      this.jCheckBox11.setSelected(true);
      this.jCheckBox7_actionPerformed(null);
      this.jCheckBox8_actionPerformed(null);
      this.jCheckBox9_actionPerformed(null);
      this.jCheckBox10_actionPerformed(null);
      this.jCheckBox11_actionPerformed(null);
   }

   private void desplazar() {
   }

   private void panelMicro_mouseClicked(MouseEvent e) {
      if (this.micro.clicEnMicroExterior(e.getPoint()) && this.modoVisualizacion == 0) {
         this.rellenarModoVisualizacion(1);
         this.repaint();
      } else {
         this.clic(e.getPoint());
      }
   }

   public void rellenarModoVisualizacion(int modo) {
      this.modoVisualizacion = modo;
      if (this.modoVisualizacion == 0) {
         this.barraVertical.setVisible(false);
         this.jMenuItem6.setEnabled(false);
         this.jMenuItem7.setEnabled(true);
      } else {
         this.barraVertical.setVisible(true);
         this.jMenuItem6.setEnabled(true);
         this.jMenuItem7.setEnabled(false);
      }
   }

   private void barraVertical_adjustmentValueChanged(AdjustmentEvent e) {
      this.repaint();
   }

   public void asignarMicroprocesador(Microprocesador micro) {
      this.micro = micro;
      this.repaint();
   }

   private void this_componentResized(ComponentEvent e) {
      this.panelMicro.setLocation(0, 0);
      this.panelMicro
         .setSize((int)this.getSize().getWidth() - 20, (int)this.getSize().getHeight() - 30 - this.jMenuBar1.getHeight() - this.textoAyuda.getHeight());
      this.barraHorizontal
         .setLocation((int)this.panelMicro.getLocation().getX(), (int)(this.panelMicro.getLocation().getY() + this.panelMicro.getSize().getHeight()));
      this.barraHorizontal.setSize((int)this.panelMicro.getSize().getWidth(), (int)this.barraHorizontal.getSize().getHeight());
      this.barraVertical
         .setLocation((int)(this.panelMicro.getLocation().getX() + this.panelMicro.getSize().getWidth()), (int)this.panelMicro.getLocation().getY());
      this.barraVertical.setSize((int)this.barraVertical.getSize().getWidth(), (int)this.panelMicro.getSize().getHeight() - 15);
      this.textoAyuda.setLocation(5, (int)this.panelMicro.getSize().getHeight());
      if (1020 - (int)this.panelMicro.getSize().getWidth() < 0) {
         this.barraHorizontal.setMaximum(0);
      } else {
         this.barraHorizontal.setMaximum(1020 - (int)this.panelMicro.getSize().getWidth());
      }

      System.out.println(this.barraHorizontal.getMaximum());
      if (650 - (int)this.panelMicro.getSize().getHeight() < 0) {
         this.barraVertical.setMaximum(0);
      } else {
         this.barraVertical.setMaximum(700 - (int)this.panelMicro.getSize().getHeight());
      }

      this.repaint();
      this.barraHorizontal.setVisible(false);
      this.barraVertical.repaint();
   }

   private void barraHorizontal_propertyChange(PropertyChangeEvent e) {
      this.repaint();
   }

   private void barraHorizontal_adjustmentValueChanged(AdjustmentEvent e) {
      this.hemosMovido = true;
   }

   private void barraHorizontal_mouseReleased(MouseEvent e) {
      if (this.hemosMovido) {
         this.hemosMovido = false;
         this.repaint();
      }
   }

   private void barraVertical_mouseReleased(MouseEvent e) {
      if (this.hemosMovido) {
         this.hemosMovido = false;
         this.repaint();
      }
   }

   private void jMenuItem1_actionPerformed(ActionEvent e) {
      JFileChooser fc = new JFileChooser();
      fc.setFileFilter(new FileFilter() {
         @Override
         public boolean accept(File file) {
            String filename = file.getName();
            return filename.endsWith(".ivy");
         }

         @Override
         public String getDescription() {
            return "Fichero de Microprocesador .ivy";
         }
      });
      int returnVal = fc.showOpenDialog(this);
      if (returnVal == 0) {
         try {
            File file = fc.getSelectedFile();
            ObjectInputStream s = new ObjectInputStream(new FileInputStream(file));
            Microprocesador micro = (Microprocesador)s.readObject();
            Microprocesador.numCiclosAnteriores = 0;
            this.asignarMicroprocesador(micro);
            this.asignarNuevoMicro(micro);
         } catch (Exception exc) {
            JOptionPane.showMessageDialog(this, "Ha habido un error en la lectura del archivo: " + exc.toString());
         }
      }
   }

   private void jMenuItem2_actionPerformed(ActionEvent e) {
      JFileChooser fc = new JFileChooser();
      fc.setFileFilter(new FileFilter() {
         @Override
         public boolean accept(File file) {
            String filename = file.getName();
            return filename.endsWith(".mem");
         }

         @Override
         public String getDescription() {
            return "Fichero de Memoria .mem";
         }
      });
      int returnVal = fc.showOpenDialog(this);
      if (returnVal == 0) {
         try {
            File file = fc.getSelectedFile();
            ObjectInputStream s = new ObjectInputStream(new FileInputStream(file));
            Memoria mem = (Memoria)s.readObject();
            this.micro.asignarMemoria(mem);
            this.asignarNuevaMemoria(mem);
         } catch (Exception exc) {
            JOptionPane.showMessageDialog(this, "Ha habido un error en la lectura del archivo: " + exc.toString());
         }
      }
   }

   private void jMenuItem3_actionPerformed(ActionEvent e) {
      JFileChooser fc = new JFileChooser();
      fc.setFileFilter(new FileFilter() {
         @Override
         public boolean accept(File file) {
            String filename = file.getName();
            return filename.endsWith(".mem");
         }

         @Override
         public String getDescription() {
            return "Fichero de Memoria .mem";
         }
      });
      int returnVal = fc.showSaveDialog(this);
      if (returnVal == 0) {
         try {
            File file = fc.getSelectedFile();
            if (!file.getAbsolutePath().endsWith(".mem")) {
               file = new File(file.getAbsolutePath() + ".mem");
            }

            ObjectOutputStream s = new ObjectOutputStream(new FileOutputStream(file));
            s.writeObject(this.micro.obtenerMemoria());
         } catch (Exception exc) {
            JOptionPane.showMessageDialog(this, "Ha habido un error en la grabación del archivo: " + exc.toString());
         }
      }
   }

   private void jMenuItem4_actionPerformed(ActionEvent e) {
      JFileChooser fc = new JFileChooser();
      fc.setFileFilter(new FileFilter() {
         @Override
         public boolean accept(File file) {
            String filename = file.getName();
            return filename.endsWith(".ivy");
         }

         @Override
         public String getDescription() {
            return "Fichero de Microprocesador .ivy";
         }
      });
      int returnVal = fc.showSaveDialog(this);
      if (returnVal == 0) {
         try {
            File file = fc.getSelectedFile();
            if (!file.getAbsolutePath().endsWith(".ivy")) {
               file = new File(file.getAbsolutePath() + ".ivy");
            }

            ObjectOutputStream s = new ObjectOutputStream(new FileOutputStream(file));
            s.writeObject(this.micro);
         } catch (Exception exc) {
            JOptionPane.showMessageDialog(this, "Ha habido un error en la grabación del archivo: " + exc.toString());
         }
      }
   }

   private void jMenuItem5_actionPerformed(ActionEvent e) {
      System.out.println("Adios :-)");
      System.exit(0);
   }

   private void jMenu1_menuDeselected(MenuEvent e) {
      this.repaint();
   }

   private void panelMicro_mouseMoved(MouseEvent e) {
      if (this.modoVisualizacion == 1) {
         this.textoAyuda.setText(this.micro.obtenerDescripcion(e.getPoint(), this.obtenerDesfaseHorizontal(), this.obtenerDesfaseVertical()));
      } else {
         this.textoAyuda.setText(this.micro.obtenerDescripcionExterior(e.getPoint()));
      }
   }

   private void jMenuItem6_actionPerformed(ActionEvent e) {
      this.rellenarModoVisualizacion(0);
      this.repaint();
   }

   private void jMenuItem7_actionPerformed(ActionEvent e) {
      this.rellenarModoVisualizacion(1);
      this.repaint();
   }

   private void jMenu2_menuDeselected(MenuEvent e) {
      this.repaint();
   }

   private void jMenuItem8_actionPerformed(ActionEvent e) {
      this.cerrarVentanaColores();
      this.cerrarVentanaMensajes();
      this.dispose();
      VentanaInicio in = new VentanaInicio();
      Microprocesador.numCiclosAnteriores = 0;
      in.show();
   }

   private void this_focusGained(FocusEvent e) {
      if (this.mostrarMensajes) {
         this.visorMensajes.show();
      }

      if (this.mostrarColores) {
         this.ventanaColores.show();
      }
   }

   private void jMenuItem9_actionPerformed(ActionEvent e) {
      this.mostrarColores ^= true;
      if (this.mostrarColores) {
         this.ventanaColores.show();
         this.jMenuItem9.setText("Ocultar Leyenda de Colores");
      } else {
         this.ventanaColores.dispose();
         this.jMenuItem9.setText("Mostrar Leyenda de Colores");
      }

      this.this_focusGained(null);
   }

   public void cerrarVentanaColores() {
      this.mostrarColores = false;
      this.ventanaColores.dispose();
      this.jMenuItem9.setText("Mostrar Leyenda de Colores");
   }

   public void cerrarVentanaMensajes() {
      this.mostrarMensajes = false;
      this.visorMensajes.dispose();
      this.jMenuItem10.setText("Mostrar Ventana de Mensajes");
   }

   private void jMenu3_menuDeselected(MenuEvent e) {
      this.repaint();
   }

   private void jMenuItem10_actionPerformed(ActionEvent e) {
      this.mostrarMensajes ^= true;
      if (this.mostrarMensajes) {
         this.visorMensajes.show();
         this.visorMensajes.actualizarMensaje();
         this.jMenuItem10.setText("Ocultar Ventana de Mensajes");
      } else {
         this.visorMensajes.dispose();
         this.jMenuItem10.setText("Mostrar Ventana de Mensajes");
      }

      this.this_focusGained(null);
   }

   public void actualizarMensaje() {
      this.visorMensajes.actualizarMensaje();
   }

   private void jMenuItem11_actionPerformed(ActionEvent e) {
      this.ventAcerca.show();
   }

   public int obtenerDesfaseHorizontal() {
      return this.barraHorizontal.getValue() + this.micro.CONST_DESFASEH;
   }

   public int obtenerDesfaseVertical() {
      return this.barraVertical.getValue() + this.micro.CONST_DESFASEV;
   }

   private void panelMicro_componentHidden(ComponentEvent e) {
      this.repaint();
   }

   static void mav$jComboBox1_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jComboBox1_actionPerformed(var1);
   }

   static void mav$jButton4_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton4_actionPerformed(var1);
   }

   static void mav$jButton5_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton5_actionPerformed(var1);
   }

   static void mav$jButton6_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton6_actionPerformed(var1);
   }

   static void mav$jButton7_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton7_actionPerformed(var1);
   }

   static void mav$jButton8_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton8_actionPerformed(var1);
   }

   static void mav$jButton11_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton11_actionPerformed(var1);
   }

   static void mav$jButton9_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton9_actionPerformed(var1);
   }

   static void mav$jButton10_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton10_actionPerformed(var1);
   }

   static void mav$jCheckBox6_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox6_actionPerformed(var1);
   }

   static void mav$jCheckBox5_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox5_actionPerformed(var1);
   }

   static void mav$jCheckBox4_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox4_actionPerformed(var1);
   }

   static void mav$jCheckBox3_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox3_actionPerformed(var1);
   }

   static void mav$jCheckBox2_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox2_actionPerformed(var1);
   }

   static void mav$jCheckBox1_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox1_actionPerformed(var1);
   }

   static void mav$jCheckBox7_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox7_actionPerformed(var1);
   }

   static void mav$jCheckBox8_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox8_actionPerformed(var1);
   }

   static void mav$jCheckBox9_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox9_actionPerformed(var1);
   }

   static void mav$jCheckBox10_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox10_actionPerformed(var1);
   }

   static void mav$jCheckBox11_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jCheckBox11_actionPerformed(var1);
   }

   static void mav$jScrollBar2_adjustmentValueChanged(VisorControles var0, AdjustmentEvent var1) {
      var0.jScrollBar2_adjustmentValueChanged(var1);
   }

   static void mav$jButton3_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton3_actionPerformed(var1);
   }

   static void mav$jButton2_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton2_actionPerformed(var1);
   }

   static void mav$this_windowOpened(VisorControles var0, WindowEvent var1) {
      var0.this_windowOpened(var1);
   }

   static void mav$this_windowClosing(VisorControles var0, WindowEvent var1) {
      var0.this_windowClosing(var1);
   }

   static void mav$jTextField2_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jTextField2_actionPerformed(var1);
   }

   static void mav$jTextField1_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jTextField1_actionPerformed(var1);
   }

   static void mav$jButton1_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jButton1_actionPerformed(var1);
   }

   static void mav$jScrollBar1_adjustmentValueChanged(VisorControles var0, AdjustmentEvent var1) {
      var0.jScrollBar1_adjustmentValueChanged(var1);
   }

   static void mav$jToggleButton12_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton12_actionPerformed(var1);
   }

   static void mav$jToggleButton11_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton11_actionPerformed(var1);
   }

   static void mav$jToggleButton10_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton10_actionPerformed(var1);
   }

   static void mav$jToggleButton15_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton15_actionPerformed(var1);
   }

   static void mav$jToggleButton14_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton14_actionPerformed(var1);
   }

   static void mav$jToggleButton13_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton13_actionPerformed(var1);
   }

   static void mav$jToggleButton9_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton9_actionPerformed(var1);
   }

   static void mav$jToggleButton8_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton8_actionPerformed(var1);
   }

   static void mav$jToggleButton7_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton7_actionPerformed(var1);
   }

   static void mav$jToggleButton6_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton6_actionPerformed(var1);
   }

   static void mav$jToggleButton5_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton5_actionPerformed(var1);
   }

   static void mav$jToggleButton4_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton4_actionPerformed(var1);
   }

   static void mav$jToggleButton3_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton3_actionPerformed(var1);
   }

   static void mav$jToggleButton2_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton2_actionPerformed(var1);
   }

   static void mav$jToggleButton1_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jToggleButton1_actionPerformed(var1);
   }

   static void mav$jComboBox2_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jComboBox2_actionPerformed(var1);
   }

   static void mav$jMenuItem7_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem7_actionPerformed(var1);
   }

   static void mav$this_componentResized(VisorControles var0, ComponentEvent var1) {
      var0.this_componentResized(var1);
   }

   static void mav$panelMicro_mouseMoved(VisorControles var0, MouseEvent var1) {
      var0.panelMicro_mouseMoved(var1);
   }

   static void mav$panelMicro_mouseClicked(VisorControles var0, MouseEvent var1) {
      var0.panelMicro_mouseClicked(var1);
   }

   static void mav$panelMicro_componentHidden(VisorControles var0, ComponentEvent var1) {
      var0.panelMicro_componentHidden(var1);
   }

   static void mav$barraHorizontal_adjustmentValueChanged(VisorControles var0, AdjustmentEvent var1) {
      var0.barraHorizontal_adjustmentValueChanged(var1);
   }

   static void mav$barraHorizontal_mouseReleased(VisorControles var0, MouseEvent var1) {
      var0.barraHorizontal_mouseReleased(var1);
   }

   static void mav$barraHorizontal_propertyChange(VisorControles var0, PropertyChangeEvent var1) {
      var0.barraHorizontal_propertyChange(var1);
   }

   static void mav$barraVertical_mouseReleased(VisorControles var0, MouseEvent var1) {
      var0.barraVertical_mouseReleased(var1);
   }

   static void mav$barraVertical_adjustmentValueChanged(VisorControles var0, AdjustmentEvent var1) {
      var0.barraVertical_adjustmentValueChanged(var1);
   }

   static void mav$jMenu1_menuDeselected(VisorControles var0, MenuEvent var1) {
      var0.jMenu1_menuDeselected(var1);
   }

   static void mav$jMenuItem1_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem1_actionPerformed(var1);
   }

   static void mav$jMenuItem2_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem2_actionPerformed(var1);
   }

   static void mav$jMenuItem3_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem3_actionPerformed(var1);
   }

   static void mav$jMenuItem4_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem4_actionPerformed(var1);
   }

   static void mav$jMenuItem5_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem5_actionPerformed(var1);
   }

   static void mav$jMenu2_menuDeselected(VisorControles var0, MenuEvent var1) {
      var0.jMenu2_menuDeselected(var1);
   }

   static void mav$jMenuItem6_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem6_actionPerformed(var1);
   }

   static void mav$jMenuItem8_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem8_actionPerformed(var1);
   }

   static void mav$jMenuItem11_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem11_actionPerformed(var1);
   }

   static void mav$jMenuItem10_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem10_actionPerformed(var1);
   }

   static void mav$jMenu3_menuDeselected(VisorControles var0, MenuEvent var1) {
      var0.jMenu3_menuDeselected(var1);
   }

   static void mav$jMenuItem9_actionPerformed(VisorControles var0, ActionEvent var1) {
      var0.jMenuItem9_actionPerformed(var1);
   }

   static void mav$this_focusGained(VisorControles var0, FocusEvent var1) {
      var0.this_focusGained(var1);
   }

   static JScrollBar ra$jScrollBar1(VisorControles var0) {
      return var0.jScrollBar1;
   }

   static Memoria ra$mem(VisorControles var0) {
      return var0.mem;
   }

   static JToggleButton ra$jToggleButton12(VisorControles var0) {
      return var0.jToggleButton12;
   }

   static JToggleButton ra$jToggleButton11(VisorControles var0) {
      return var0.jToggleButton11;
   }

   static String[][] ra$datos(VisorControles var0) {
      return var0.datos;
   }

   static JToggleButton ra$jToggleButton7(VisorControles var0) {
      return var0.jToggleButton7;
   }

   static JToggleButton ra$jToggleButton9(VisorControles var0) {
      return var0.jToggleButton9;
   }

   static JScrollBar ra$jScrollBar2(VisorControles var0) {
      return var0.jScrollBar2;
   }

   static JToggleButton ra$jToggleButton15(VisorControles var0) {
      return var0.jToggleButton15;
   }

   static JToggleButton ra$jToggleButton14(VisorControles var0) {
      return var0.jToggleButton14;
   }

   static JToggleButton ra$jToggleButton13(VisorControles var0) {
      return var0.jToggleButton13;
   }
}
