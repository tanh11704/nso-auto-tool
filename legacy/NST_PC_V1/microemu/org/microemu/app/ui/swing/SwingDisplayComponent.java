package org.microemu.app.ui.swing;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelListener;
import java.awt.image.ImageObserver;
import java.util.Enumeration;
import javax.swing.JComponent;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.MerKeyHook;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.Device;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEMutableImage;

public class SwingDisplayComponent extends JComponent implements DisplayComponent {
   private SwingDeviceComponent b;
   private Graphics d;
   private SoftButton e;
   private DisplayRepaintListener f;
   J2SEMutableImage c = null;
   boolean a = false;
   private Point g = new Point();
   private MouseAdapter h;
   private MouseMotionListener i;
   private MouseWheelListener j;

   SwingDisplayComponent(SwingDeviceComponent var1) {
      this.b = var1;
      this.setFocusable(false);
      SleepOverlay.register(this);

      try {
         MerKeyHook.installFromComponent(var1);
      } catch (Throwable var4) {
      }

      try {
         this.h = (MouseAdapter)Class.forName("aN").getConstructor(SwingDisplayComponent.class).newInstance(this);
         this.i = (MouseMotionListener)Class.forName("aO").getConstructor(SwingDisplayComponent.class).newInstance(this);
         this.j = (MouseWheelListener)Class.forName("aP").getConstructor(SwingDisplayComponent.class).newInstance(this);
         this.addMouseListener(this.h);
         this.addMouseMotionListener(this.i);
         this.addMouseWheelListener(this.j);
      } catch (Exception var3) {
         var3.printStackTrace();
      }

   }

   public void init() {
      synchronized(this) {
         this.c = null;
         this.e = null;
      }
   }

   public void addDisplayRepaintListener(DisplayRepaintListener var1) {
      this.f = var1;
   }

   public void removeDisplayRepaintListener(DisplayRepaintListener var1) {
      if (this.f == var1) {
         this.f = null;
      }

   }

   public MutableImage getDisplayImage() {
      return this.c;
   }

   public Dimension getPreferredSize() {
      Device var1 = DeviceFactory.getDevice();
      return var1 == null ? new Dimension(0, 0) : new Dimension(var1.getDeviceDisplay().getFullWidth(), var1.getDeviceDisplay().getFullHeight());
   }

   protected void paintComponent(Graphics var1) {
      if (this.c != null) {
         synchronized(this.c) {
            var1.drawImage(this.c.getImage(), 0, 0, (ImageObserver)null);
         }
      }

      SleepOverlay.paint(var1, this.getWidth(), this.getHeight());
   }

   public void repaintRequest(int var1, int var2, int var3, int var4) {
      MIDletAccess var5 = MIDletBridge.getMIDletAccess();
      if (var5 != null) {
         DisplayAccess var6 = var5.getDisplayAccess();
         if (var6 != null && var6.getCurrent() != null) {
            Device var7 = DeviceFactory.getDevice();
            if (var7 != null) {
               J2SEDeviceDisplay var8 = (J2SEDeviceDisplay)var7.getDeviceDisplay();
               synchronized(this) {
                  if (this.c == null) {
                     this.c = new J2SEMutableImage(var7.getDeviceDisplay().getFullWidth(), var7.getDeviceDisplay().getFullHeight());
                     this.d = this.c.getImage().getGraphics();
                  }

                  synchronized(this.c) {
                     var8.paintDisplayable(this.d, var1, var2, var3, var4);
                     if (!var8.isFullScreenMode()) {
                        var8.paintControls(this.d);
                     }
                  }

                  if (this.f != null) {
                     this.f.repaintInvoked(this.c);
                  }
               }

               if (var8.isFullScreenMode()) {
                  this.repaint(var1, var2, var3, var4);
               } else {
                  this.repaint(0, 0, this.c.getWidth(), this.c.getHeight());
               }

            }
         }
      }
   }

   public static Point a(DeviceDisplay var0, Point var1) {
      if (var0.isFullScreenMode()) {
         return var1;
      } else {
         Rectangle var2 = ((J2SEDeviceDisplay)var0).getDisplayPaintable();
         return new Point(var1.x - var2.x, var1.y - var2.y);
      }
   }

   public MutableImage getScaledDisplayImage(int var1) {
      return this.c.scale(var1);
   }

   public MouseAdapter getMouseListener() {
      return this.h;
   }

   public MouseMotionListener getMouseMotionListener() {
      return this.i;
   }

   public MouseWheelListener getMouseWheelListener() {
      return this.j;
   }

   public static SwingDeviceComponent a(SwingDisplayComponent var0) {
      return var0.b;
   }

   public static Point a(SwingDisplayComponent var0, Point var1) {
      var0.g = var1;
      return var1;
   }

   public static SoftButton a(SwingDisplayComponent var0, SoftButton var1) {
      var0.e = var1;
      return var1;
   }

   public static SoftButton b(SwingDisplayComponent var0) {
      return var0.e;
   }

   public static J2SEButton a(SwingDisplayComponent var0, ButtonName var1) {
      Enumeration var2 = DeviceFactory.getDevice().getButtons().elements();

      while(var2.hasMoreElements()) {
         J2SEButton var3 = (J2SEButton)var2.nextElement();
         if (var3.getFunctionalName() == var1) {
            return var3;
         }
      }

      return null;
   }

   public static boolean c(SwingDisplayComponent var0) {
      return var0.a;
   }

   public static Point d(SwingDisplayComponent var0) {
      return var0.g;
   }
}
