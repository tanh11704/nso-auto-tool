package org.microemu.app.ui.swing;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.ImageObserver;
import java.io.IOException;
import javax.swing.JPanel;
import javax.swing.UIManager;
import org.microemu.DisplayComponent;
import org.microemu.MIDletBridge;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Polygon;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.Shape;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEImmutableImage;
import org.microemu.device.j2se.J2SEInputMethod;
import org.microemu.device.j2se.J2SEMutableImage;
import org.microemu.log.Logger;

public class SwingDeviceComponent extends JPanel implements KeyListener {
   private SwingDisplayComponent d = new SwingDisplayComponent(this);
   public J2SEButton a;
   public J2SEButton b;
   public J2SEButton c;
   private boolean e = false;
   private Image f;
   private Graphics g;
   private boolean h = false;
   private int i;
   private int j;
   private MouseAdapter k = new .aI(this);
   private MouseMotionListener l = new .aJ(this);

   public SwingDeviceComponent() {
      this.setLayout(new XYLayout());
      this.addMouseListener(this.k);
      this.addMouseMotionListener(this.l);
   }

   public DisplayComponent getDisplayComponent() {
      return this.d;
   }

   public void init() {
      this.d.init();
      this.remove(this.d);
      Rectangle var1 = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getDisplayRectangle();
      this.add(this.d, new XYConstraints(var1.x, var1.y, -1, -1));
      this.revalidate();
   }

   private void a(Rectangle var1) {
      this.repaint(var1.x, var1.y, var1.width, var1.height);
   }

   public void switchShowMouseCoordinates() {
      SwingDisplayComponent var1;
      (var1 = this.d).a = !var1.a;
   }

   public void keyTyped(KeyEvent var1) {
      if (MIDletBridge.getCurrentMIDlet() != null) {
         J2SEInputMethod var2;
         J2SEButton var3;
         if ((var3 = (var2 = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod()).getButton(var1)) != null) {
            var2.buttonTyped(var3);
         }

      }
   }

   public void keyPressed(KeyEvent var1) {
      if (MIDletBridge.getCurrentMIDlet() != null) {
         J2SEInputMethod var2 = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod();
         if (var1.getKeyCode() == 86 && (var1.getModifiers() & 2) != 0) {
            Transferable var9;
            if ((var9 = Toolkit.getDefaultToolkit().getSystemClipboard().getContents((Object)null)) != null) {
               try {
                  Object var8;
                  if ((var8 = var9.getTransferData(DataFlavor.stringFlavor)) instanceof String) {
                     var2.clipboardPaste((String)var8);
                  }

                  return;
               } catch (UnsupportedFlavorException var5) {
                  Logger.error((Throwable)var5);
                  return;
               } catch (IOException var6) {
                  Logger.error((Throwable)var6);
               }
            }

         } else {
            switch (var1.getKeyCode()) {
               case 0:
                  if (var1.getKeyChar() == 0) {
                     return;
                  }
               default:
                  char var3 = 0;
                  if (var1.getKeyChar() >= ' ' && var1.getKeyChar() != '\uffff') {
                     var3 = var1.getKeyChar();
                  }

                  J2SEButton var4;
                  if ((var4 = var2.getButton(var1)) != null) {
                     this.c = var4;
                     if (var1.getKeyCode() >= 96 && var1.getKeyCode() <= 105) {
                        var3 = 0;
                     }

                     if (var1.getKeyCode() >= 112 && var1.getKeyCode() <= 123) {
                        var3 = 0;
                     }

                     Shape var7;
                     if ((var7 = var4.getShape()) != null) {
                        this.a(var7.getBounds());
                     }
                  }

                  var2.buttonPressed(var4, var3);
                  return;
               case 16:
               case 17:
               case 18:
            }
         }
      }
   }

   public void keyReleased(KeyEvent var1) {
      if (MIDletBridge.getCurrentMIDlet() != null) {
         switch (var1.getKeyCode()) {
            case 0:
               if (var1.getKeyChar() == 0) {
                  return;
               }
            default:
               J2SEInputMethod var2 = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod();
               char var3 = 0;
               if (var1.getKeyChar() >= ' ' && var1.getKeyChar() != '\uffff') {
                  var3 = var1.getKeyChar();
               }

               if (var1.getKeyCode() >= 96 && var1.getKeyCode() <= 105) {
                  var3 = 0;
               }

               if (var1.getKeyCode() >= 112 && var1.getKeyCode() <= 123) {
                  var3 = 0;
               }

               var2.buttonReleased(var2.getButton(var1), var3);
               this.a = this.c;
               this.c = null;
               Shape var4;
               if (this.a != null && (var4 = this.a.getShape()) != null) {
                  this.a(var4.getBounds());
               }

               return;
            case 16:
            case 17:
            case 18:
         }
      }
   }

   public MouseListener getDefaultMouseListener() {
      return this.k;
   }

   public MouseMotionListener getDefaultMouseMotionListener() {
      return this.l;
   }

   protected void paintComponent(Graphics var1) {
      if (this.g == null || this.f.getWidth((ImageObserver)null) != this.getSize().width || this.f.getHeight((ImageObserver)null) != this.getSize().height) {
         this.f = (new J2SEMutableImage(this.getSize().width, this.getSize().height)).getImage();
         this.g = this.f.getGraphics();
      }

      Dimension var2 = this.getSize();
      this.g.setColor(UIManager.getColor("text"));

      try {
         this.g.fillRect(0, 0, var2.width, var2.height);
      } catch (NullPointerException var4) {
      }

      Device var5;
      if ((var5 = DeviceFactory.getDevice()) == null) {
         var1.drawRect(0, 0, this.getWidth() - 1, this.getHeight() - 1);
      } else if (!((DeviceDisplayImpl)var5.getDeviceDisplay()).isResizable()) {
         this.g.drawImage(((J2SEImmutableImage)var5.getNormalImage()).getImage(), 0, 0, this);
         if (this.a != null) {
            Shape var3;
            if ((var3 = this.a.getShape()) != null) {
               a(this.g, ((J2SEImmutableImage)var5.getNormalImage()).getImage(), var3);
            }

            this.a = null;
         }

         Shape var6;
         if (this.b != null && (var6 = this.b.getShape()) != null) {
            a(this.g, ((J2SEImmutableImage)var5.getOverImage()).getImage(), var6);
         }

         if (this.c != null && (var6 = this.c.getShape()) != null) {
            a(this.g, ((J2SEImmutableImage)var5.getPressedImage()).getImage(), var6);
         }

         var1.drawImage(this.f, 0, 0, (ImageObserver)null);
      }
   }

   private static void a(Graphics var0, Image var1, Shape var2) {
      java.awt.Shape var3 = var0.getClip();
      if (var2 instanceof Polygon) {
         java.awt.Polygon var4 = new java.awt.Polygon(((Polygon)var2).xpoints, ((Polygon)var2).ypoints, ((Polygon)var2).npoints);
         var0.setClip(var4);
      }

      Rectangle var5 = var2.getBounds();
      var0.drawImage(var1, var5.x, var5.y, var5.x + var5.width, var5.y + var5.height, var5.x, var5.y, var5.x + var5.width, var5.y + var5.height, (ImageObserver)null);
      var0.setClip(var3);
   }

   public Dimension getPreferredSize() {
      Device var1;
      if ((var1 = DeviceFactory.getDevice()) == null) {
         return new Dimension(0, 0);
      } else {
         DeviceDisplayImpl var2;
         if ((var2 = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay()).isResizable()) {
            return new Dimension(var2.getFullWidth(), var2.getFullHeight());
         } else {
            javax.microedition.lcdui.Image var3 = var1.getNormalImage();
            return new Dimension(var3.getWidth(), var3.getHeight());
         }
      }
   }

   public static boolean a(SwingDeviceComponent var0, boolean var1) {
      return var0.e = var1;
   }

   public static int a(SwingDeviceComponent var0, int var1) {
      return var0.i = var1;
   }

   public static int b(SwingDeviceComponent var0, int var1) {
      return var0.j = var1;
   }

   public static void a(SwingDeviceComponent var0, Rectangle var1) {
      var0.a(var1);
   }

   public static boolean a(SwingDeviceComponent var0) {
      return false;
   }

   public static boolean b(SwingDeviceComponent var0) {
      return var0.e;
   }

   public static int c(SwingDeviceComponent var0) {
      return var0.i;
   }

   public static int d(SwingDeviceComponent var0) {
      return var0.j;
   }
}
