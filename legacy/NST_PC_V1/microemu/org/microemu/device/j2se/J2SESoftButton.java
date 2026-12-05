package org.microemu.device.j2se;

import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.Shape;
import org.microemu.device.impl.SoftButton;

public class J2SESoftButton extends J2SEButton implements SoftButton {
   public static int LEFT = 1;
   public static int RIGHT = 2;
   private int b;
   private Image c;
   private Image d;
   private Vector e = new Vector();
   private Command f = null;
   private Rectangle g;
   private int h;
   private boolean i;
   private boolean j;
   private Font k;
   private static Class l;
   private static Class m;

   public J2SESoftButton(int var1, String var2, Shape var3, int var4, String var5, Rectangle var6, String var7, Vector var8, Font var9) {
      super(var1, var2, var3, var4, var5, (String)null, new Hashtable(), false);
      this.b = 1;
      this.g = var6;
      this.i = true;
      this.j = false;
      this.k = var9;
      if (var7 != null) {
         try {
            this.h = (l == null ? (l = a("org.microemu.device.j2se.J2SESoftButton")) : l).getField(var7).getInt((Object)null);
         } catch (Exception var11) {
            System.err.println(var11);
         }
      }

      Enumeration var12 = var8.elements();

      while(var12.hasMoreElements()) {
         var2 = (String)var12.nextElement();

         try {
            this.addCommandType((m == null ? (m = a("javax.microedition.lcdui.Command")) : m).getField(var2).getInt((Object)null));
         } catch (Exception var10) {
            System.err.println("a3" + var10);
         }
      }

   }

   public J2SESoftButton(int var1, String var2, Rectangle var3, Image var4, Image var5) {
      super(var1, var2, (Shape)null, Integer.MIN_VALUE, (String)null, (String)null, (Hashtable)null, false);
      this.b = 2;
      this.g = var3;
      this.c = var4;
      this.d = var5;
      this.i = true;
      this.j = false;
   }

   public int getType() {
      return this.b;
   }

   public void setCommand(Command var1) {
      synchronized(this) {
         this.f = var1;
      }
   }

   public Command getCommand() {
      return this.f;
   }

   public Rectangle getPaintable() {
      return this.g;
   }

   public boolean isVisible() {
      return this.i;
   }

   public void setVisible(boolean var1) {
      this.i = var1;
   }

   public boolean isPressed() {
      return this.j;
   }

   public void setPressed(boolean var1) {
      this.j = var1;
   }

   public void paint(Graphics var1) {
      if (this.i && this.g != null) {
         java.awt.Shape var2 = var1.getClip();
         var1.setClip(this.g.x, this.g.y, this.g.width, this.g.height);
         if (this.b == 1) {
            int var3 = 0;
            Device var4;
            J2SEDeviceDisplay var5 = (J2SEDeviceDisplay)(var4 = DeviceFactory.getDevice()).getDeviceDisplay();
            if (this.j) {
               var1.setColor(var5.b);
            } else {
               var1.setColor(var5.a);
            }

            var1.fillRect(this.g.x, this.g.y, this.g.width, this.g.height);
            synchronized(this) {
               if (this.f != null) {
                  if (this.k != null) {
                     J2SEFont var8 = (J2SEFont)((J2SEFontManager)var4.getFontManager()).a(this.k);
                     var1.setFont(var8.getFont());
                  }

                  FontMetrics var9 = var1.getFontMetrics();
                  if (this.h == RIGHT) {
                     var3 = this.g.width - var9.stringWidth(this.f.getLabel()) - 1;
                  }

                  if (this.j) {
                     var1.setColor(var5.a);
                  } else {
                     var1.setColor(var5.b);
                  }

                  var1.drawString(this.f.getLabel(), this.g.x + var3, this.g.y + this.g.height - var9.getDescent());
               }
            }
         } else if (this.b == 2) {
            if (this.j) {
               var1.drawImage(((J2SEImmutableImage)this.d).getImage(), this.g.x, this.g.y, (ImageObserver)null);
            } else {
               var1.drawImage(((J2SEImmutableImage)this.c).getImage(), this.g.x, this.g.y, (ImageObserver)null);
            }
         }

         var1.setClip(var2);
      }
   }

   public boolean preferredCommandType(Command var1) {
      Enumeration var2 = this.e.elements();

      while(var2.hasMoreElements()) {
         if (var1.getCommandType() == (Integer)var2.nextElement()) {
            return true;
         }
      }

      return false;
   }

   public void addCommandType(int var1) {
      this.e.addElement(var1);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
