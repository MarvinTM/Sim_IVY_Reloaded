package mypackage;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class PanelDibujo extends JPanel {
   VisorControles visor;

   public PanelDibujo(VisorControles visor) {
      try {
         this.jbInit();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void jbInit() throws Exception {
      this.setLayout(null);
   }

   @Override
   public void paint(Graphics g) {
      BufferedImage im = new BufferedImage(this.visor.panelMicro.getWidth(), this.visor.panelMicro.getHeight(), 5);
      Graphics2D g2 = (Graphics2D)im.getGraphics();
      Color blanco = Color.white;
      g2.setPaint(blanco);
      Color fg3D = Color.lightGray;
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setPaint(fg3D);
      g2.fillRect(0, 0, (int)this.visor.panelMicro.getSize().getWidth(), (int)this.visor.panelMicro.getSize().getHeight());
      if (this.visor.modoVisualizacion == 0) {
         this.visor.micro.dibujarExterior(g2);
      } else {
         this.visor.micro.dibujar(g2, this.visor.barraHorizontal.getValue(), this.visor.barraVertical.getValue());
      }

      g.drawImage(im, 0, 0, this);
      System.out.println("evento dibujo panel");
   }
}
