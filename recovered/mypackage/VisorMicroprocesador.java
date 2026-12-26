package mypackage;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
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
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.filechooser.FileFilter;

public class VisorMicroprocesador extends JFrame {
   protected Microprocesador micro;
   private VisorControles visorCont;
   public JPanel panelMicro;
   private JScrollBar barraHorizontal;
   private JScrollBar barraVertical;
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
   private int modoVisualizacion;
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
      this.panelMicro = new JPanel();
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

   public VisorMicroprocesador(Microprocesador micro_) {
      this.$init$();

      try {
         this.micro = micro_;
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.jMenuItem7.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem7_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.setTitle("Sim_IVY  -  Simulador visual del microprocesador IVY-1");
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowOpened(WindowEvent e) {
            VisorMicroprocesador.mav$this_windowOpened(VisorMicroprocesador.this, e);
         }

         @Override
         public void windowActivated(WindowEvent e) {
            VisorMicroprocesador.mav$this_windowActivated(VisorMicroprocesador.this, e);
         }

         @Override
         public void windowClosing(WindowEvent e) {
            VisorMicroprocesador.mav$this_windowClosing(VisorMicroprocesador.this, e);
         }
      });
      this.getContentPane().setLayout(null);
      this.setSize(new Dimension(1024, 562));
      this.setBounds(new Rectangle(10, 10, 1024, 568));
      this.setJMenuBar(this.jMenuBar1);
      this.addComponentListener(new ComponentAdapter() {
         @Override
         public void componentResized(ComponentEvent e) {
            VisorMicroprocesador.mav$this_componentResized(VisorMicroprocesador.this, e);
         }
      });
      this.panelMicro.setBounds(new Rectangle(0, 0, 1004, 490));
      this.panelMicro.addMouseMotionListener(new MouseMotionAdapter() {
         @Override
         public void mouseDragged(MouseEvent e) {
            VisorMicroprocesador.mav$panelMicro_mouseDragged(VisorMicroprocesador.this, e);
         }

         @Override
         public void mouseMoved(MouseEvent e) {
            VisorMicroprocesador.mav$panelMicro_mouseMoved(VisorMicroprocesador.this, e);
         }
      });
      this.panelMicro.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            VisorMicroprocesador.mav$panelMicro_mouseClicked(VisorMicroprocesador.this, e);
         }
      });
      this.barraHorizontal.setBounds(new Rectangle(0, 513, 1004, 15));
      this.barraHorizontal.setOrientation(0);
      this.barraHorizontal.setMaximum(200);
      this.barraHorizontal.addAdjustmentListener(new AdjustmentListener() {
         @Override
         public void adjustmentValueChanged(AdjustmentEvent e) {
            VisorMicroprocesador.mav$barraHorizontal_adjustmentValueChanged(VisorMicroprocesador.this, e);
         }
      });
      this.barraHorizontal.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseReleased(MouseEvent e) {
            VisorMicroprocesador.mav$barraHorizontal_mouseReleased(VisorMicroprocesador.this, e);
         }
      });
      this.barraHorizontal.addPropertyChangeListener(new PropertyChangeListener() {
         @Override
         public void propertyChange(PropertyChangeEvent e) {
            VisorMicroprocesador.mav$barraHorizontal_propertyChange(VisorMicroprocesador.this, e);
         }
      });
      this.barraHorizontal.setVisible(false);
      this.barraVertical.setBlockIncrement(15);
      this.barraVertical.setUnitIncrement(8);
      this.barraVertical.setBounds(new Rectangle(1004, 0, 15, 475));
      this.barraVertical.setMaximum(150);
      this.barraVertical.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseReleased(MouseEvent e) {
            VisorMicroprocesador.mav$barraVertical_mouseReleased(VisorMicroprocesador.this, e);
         }
      });
      this.barraVertical.addAdjustmentListener(new AdjustmentListener() {
         @Override
         public void adjustmentValueChanged(AdjustmentEvent e) {
            VisorMicroprocesador.mav$barraVertical_adjustmentValueChanged(VisorMicroprocesador.this, e);
         }
      });
      this.jMenu1.setText("Archivo");
      this.jMenu1.addMenuListener(new MenuListener() {
         @Override
         public void menuSelected(MenuEvent e) {
         }

         @Override
         public void menuDeselected(MenuEvent e) {
            VisorMicroprocesador.mav$jMenu1_menuDeselected(VisorMicroprocesador.this, e);
         }

         @Override
         public void menuCanceled(MenuEvent e) {
         }
      });
      this.jMenuItem1.setText("Cargar Fichero de Microprocesador");
      this.jMenuItem1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem1_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem2.setText("Cargar Fichero de Memoria");
      this.jMenuItem2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem2_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem3.setText("Guardar Fichero de Memoria");
      this.jMenuItem3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem3_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem4.setText("Guardar Fichero de Microprocesador");
      this.jMenuItem4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem4_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem5.setText("Salir del Programa");
      this.jMenuItem5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem5_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.textoAyuda.setBounds(new Rectangle(5, 490, 1005, 25));
      this.textoAyuda.setFont(new Font("Lucida Grande", 0, 10));
      this.jMenu2.setText("Modo de Visualización");
      this.jMenu2.addMenuListener(new MenuListener() {
         @Override
         public void menuSelected(MenuEvent e) {
         }

         @Override
         public void menuDeselected(MenuEvent e) {
            VisorMicroprocesador.mav$jMenu2_menuDeselected(VisorMicroprocesador.this, e);
         }

         @Override
         public void menuCanceled(MenuEvent e) {
         }
      });
      this.jMenuItem6.setText("Ver Exterior");
      this.jMenuItem6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem6_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem7.setText("Ver Interior");
      this.jMenuItem8.setText("Cerrar Microprocesador");
      this.jMenuItem8.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem8_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.getContentPane().add(this.textoAyuda, null);
      this.getContentPane().add(this.panelMicro, null);
      this.getContentPane().add(this.barraVertical, null);
      this.getContentPane().add(this.barraHorizontal, null);
      this.jMenuItem11.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem11_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem11.setText("Acerca de Sim_IVY");
      this.jMenuItem10.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem10_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem10.setText("Mostrar Ventana de Mensajes");
      this.jMenu3.addMenuListener(new MenuListener() {
         @Override
         public void menuSelected(MenuEvent e) {
         }

         @Override
         public void menuDeselected(MenuEvent e) {
            VisorMicroprocesador.mav$jMenu3_menuDeselected(VisorMicroprocesador.this, e);
         }

         @Override
         public void menuCanceled(MenuEvent e) {
         }
      });
      this.jMenuItem9.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            VisorMicroprocesador.mav$jMenuItem9_actionPerformed(VisorMicroprocesador.this, e);
         }
      });
      this.jMenuItem9.setText("Mostrar Leyenda de Colores");
      this.jMenu3.setText("Opciones Adicionales");
      this.addFocusListener(new FocusAdapter() {
         @Override
         public void focusGained(FocusEvent e) {
            VisorMicroprocesador.mav$this_focusGained(VisorMicroprocesador.this, e);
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

      this.barraVertical.repaint();
      this.panelMicro.getGraphics().drawImage(im, 0, 0, this.panelMicro);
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
   }

   private void this_windowOpened(WindowEvent e) {
   }

   private void desplazar() {
   }

   private void panelMicro_mouseClicked(MouseEvent e) {
      if (this.micro.clicEnMicroExterior(e.getPoint()) && this.modoVisualizacion == 0) {
         this.rellenarModoVisualizacion(1);
         this.repaint();
      } else {
         this.visorCont.clic(e.getPoint());
      }
   }

   public void setVisorCont(VisorControles v) {
      this.visorCont = v;
   }

   public int obtenerDesfaseHorizontal() {
      return this.barraHorizontal.getValue() + this.micro.CONST_DESFASEH;
   }

   public int obtenerDesfaseVertical() {
      return this.barraVertical.getValue() + this.micro.CONST_DESFASEV;
   }

   public int obtenerModoVisualizacion() {
      return this.modoVisualizacion;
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

   private void this_windowActivated(WindowEvent e) {
   }

   private void this_windowClosing(WindowEvent e) {
      System.out.println("adios");
      System.exit(0);
   }

   private void panelMicro_mouseDragged(MouseEvent e) {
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
            this.visorCont.asignarNuevoMicro(micro);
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
            this.visorCont.asignarNuevaMemoria(mem);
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
      this.visorCont.dispose();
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

   static void mav$jMenuItem7_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem7_actionPerformed(var1);
   }

   static void mav$this_windowClosing(VisorMicroprocesador var0, WindowEvent var1) {
      var0.this_windowClosing(var1);
   }

   static void mav$this_windowActivated(VisorMicroprocesador var0, WindowEvent var1) {
      var0.this_windowActivated(var1);
   }

   static void mav$this_windowOpened(VisorMicroprocesador var0, WindowEvent var1) {
      var0.this_windowOpened(var1);
   }

   static void mav$this_componentResized(VisorMicroprocesador var0, ComponentEvent var1) {
      var0.this_componentResized(var1);
   }

   static void mav$panelMicro_mouseMoved(VisorMicroprocesador var0, MouseEvent var1) {
      var0.panelMicro_mouseMoved(var1);
   }

   static void mav$panelMicro_mouseDragged(VisorMicroprocesador var0, MouseEvent var1) {
      var0.panelMicro_mouseDragged(var1);
   }

   static void mav$panelMicro_mouseClicked(VisorMicroprocesador var0, MouseEvent var1) {
      var0.panelMicro_mouseClicked(var1);
   }

   static void mav$barraHorizontal_adjustmentValueChanged(VisorMicroprocesador var0, AdjustmentEvent var1) {
      var0.barraHorizontal_adjustmentValueChanged(var1);
   }

   static void mav$barraHorizontal_mouseReleased(VisorMicroprocesador var0, MouseEvent var1) {
      var0.barraHorizontal_mouseReleased(var1);
   }

   static void mav$barraHorizontal_propertyChange(VisorMicroprocesador var0, PropertyChangeEvent var1) {
      var0.barraHorizontal_propertyChange(var1);
   }

   static void mav$barraVertical_mouseReleased(VisorMicroprocesador var0, MouseEvent var1) {
      var0.barraVertical_mouseReleased(var1);
   }

   static void mav$barraVertical_adjustmentValueChanged(VisorMicroprocesador var0, AdjustmentEvent var1) {
      var0.barraVertical_adjustmentValueChanged(var1);
   }

   static void mav$jMenu1_menuDeselected(VisorMicroprocesador var0, MenuEvent var1) {
      var0.jMenu1_menuDeselected(var1);
   }

   static void mav$jMenuItem1_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem1_actionPerformed(var1);
   }

   static void mav$jMenuItem2_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem2_actionPerformed(var1);
   }

   static void mav$jMenuItem3_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem3_actionPerformed(var1);
   }

   static void mav$jMenuItem4_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem4_actionPerformed(var1);
   }

   static void mav$jMenuItem5_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem5_actionPerformed(var1);
   }

   static void mav$jMenu2_menuDeselected(VisorMicroprocesador var0, MenuEvent var1) {
      var0.jMenu2_menuDeselected(var1);
   }

   static void mav$jMenuItem6_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem6_actionPerformed(var1);
   }

   static void mav$jMenuItem8_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem8_actionPerformed(var1);
   }

   static void mav$jMenuItem11_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem11_actionPerformed(var1);
   }

   static void mav$jMenuItem10_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem10_actionPerformed(var1);
   }

   static void mav$jMenu3_menuDeselected(VisorMicroprocesador var0, MenuEvent var1) {
      var0.jMenu3_menuDeselected(var1);
   }

   static void mav$jMenuItem9_actionPerformed(VisorMicroprocesador var0, ActionEvent var1) {
      var0.jMenuItem9_actionPerformed(var1);
   }

   static void mav$this_focusGained(VisorMicroprocesador var0, FocusEvent var1) {
      var0.this_focusGained(var1);
   }
}
