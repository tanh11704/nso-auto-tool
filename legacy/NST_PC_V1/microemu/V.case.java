import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.j2se.J2SEMutableImage;

public final class V implements ActionListener {
   private DisplayRepaintListener b;
   // $FF: synthetic field
   final Main a;

   public V(Main var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      JCheckBoxMenuItem var2;
      if ((var2 = (JCheckBoxMenuItem)var1.getSource()).isSelected()) {
         for(int var3 = 0; var3 < Main.r(this.a).length; ++var3) {
            if (Main.r(this.a)[var3] != var1.getSource()) {
               Main.r(this.a)[var3].setSelected(false);
            }
         }

         int var7 = Integer.parseInt(var1.getActionCommand());
         if (Main.p(this.a) != null) {
            this.a.emulatorContext.getDisplayComponent().removeDisplayRepaintListener(this.b);
            Main.p(this.a).dispose();
         }

         Main.a(this.a, new JFrame(this.a.getTitle()));
         Main.p(this.a).setContentPane(new JLabel(new ImageIcon()));
         this.b = new W(this, var7);
         Main.p(this.a).addWindowListener(new X(this, var2));
         Main.p(this.a).getContentPane().addMouseListener(new Y(this, var7));
         Main.p(this.a).getContentPane().addMouseMotionListener(new Z(this, var7));
         Main.p(this.a).getContentPane().addMouseWheelListener(new aa(this, var7));
         Main.p(this.a).addKeyListener(Main.a(this.a));
         this.a(var7, Main.p(this.a));
         this.a.emulatorContext.getDisplayComponent().addDisplayRepaintListener(this.b);
         Main.p(this.a).setIconImage(this.a.getIconImage());
         Main.p(this.a).setResizable(false);
         Point var4 = this.a.getLocation();
         Dimension var6 = this.a.getSize();
         Rectangle var5 = Config.getWindow("scaledDisplay", new Rectangle(var4.x + var6.width, var4.y, 0, 0));
         Main.p(this.a).setLocation(var5.x, var5.y);
         Config.setWindow("scaledDisplay", new Rectangle(Main.p(this.a).getX(), Main.p(this.a).getY(), 0, 0), false);
         Main.p(this.a).pack();
         Main.p(this.a).setVisible(true);
      } else {
         this.a.emulatorContext.getDisplayComponent().removeDisplayRepaintListener(this.b);
         Main.p(this.a).dispose();
      }
   }

   private void a(int var1, JFrame var2) {
      J2SEMutableImage var3 = (J2SEMutableImage)((SwingDisplayComponent)this.a.emulatorContext.getDisplayComponent()).getScaledDisplayImage(var1);
      ((ImageIcon)((JLabel)var2.getContentPane()).getIcon()).setImage(var3.getImage());
      ((JLabel)var2.getContentPane()).repaint();
   }

   // $FF: synthetic method
   static void a(V var0, int var1, JFrame var2) {
      var0.a(var1, var2);
   }

   // $FF: synthetic method
   static MouseEvent a(V var0, MouseEvent var1, int var2) {
      return new MouseEvent(var1.getComponent(), var1.getID(), var1.getWhen(), var1.getModifiers(), var1.getX() / var2, var1.getY() / var2, var1.getClickCount(), var1.isPopupTrigger(), var1.getButton());
   }

   // $FF: synthetic method
   static MouseWheelEvent a(V var0, MouseWheelEvent var1, int var2) {
      return new MouseWheelEvent(var1.getComponent(), var1.getID(), var1.getWhen(), var1.getModifiers(), var1.getX() / var2, var1.getY() / var2, var1.getClickCount(), var1.isPopupTrigger(), var1.getScrollType(), var1.getScrollAmount(), var1.getWheelRotation());
   }
}
