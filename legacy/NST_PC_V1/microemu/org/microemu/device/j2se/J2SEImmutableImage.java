package org.microemu.device.j2se;

import java.awt.Toolkit;
import java.awt.image.PixelGrabber;
import javax.microedition.lcdui.Image;
import org.microemu.log.Logger;

public class J2SEImmutableImage extends Image {
   private java.awt.Image a;
   private int b;
   private int c;

   public J2SEImmutableImage(java.awt.Image var1) {
      this.a = var1;
      this.b = -1;
      this.c = -1;
   }

   public J2SEImmutableImage(J2SEMutableImage var1) {
      this.a = Toolkit.getDefaultToolkit().createImage(var1.getImage().getSource());
      this.b = -1;
      this.c = -1;
   }

   public int getHeight() {
      if (this.c == -1) {
         .bT var1;
         synchronized(var1 = new .bT(this)) {
            try {
               this.c = this.a.getHeight(var1);
            } catch (NullPointerException var4) {
            }

            if (this.c == -1) {
               try {
                  var1.wait();
               } catch (InterruptedException var3) {
               }
            }
         }
      }

      return this.c;
   }

   public java.awt.Image getImage() {
      return this.a;
   }

   public int getWidth() {
      if (this.b == -1) {
         .bU var1;
         synchronized(var1 = new .bU(this)) {
            try {
               this.b = this.a.getWidth(var1);
            } catch (NullPointerException var4) {
            }

            if (this.b == -1) {
               try {
                  var1.wait();
               } catch (InterruptedException var3) {
               }
            }
         }
      }

      return this.b;
   }

   public void getRGB(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var6 > 0 && var7 > 0) {
         if (var4 >= 0 && var5 >= 0 && var4 + var6 <= this.getWidth() && var5 + var7 <= this.getHeight()) {
            if ((var3 < 0 ? -var3 : var3) < var6) {
               throw new IllegalArgumentException("abs value of scanlength is less than width");
            } else if (var1 == null) {
               throw new NullPointerException("null rgbData");
            } else if (var2 >= 0 && var2 + var6 <= var1.length) {
               if (var3 < 0) {
                  if (var2 + var3 * (var7 - 1) < 0) {
                     throw new ArrayIndexOutOfBoundsException();
                  }
               } else if (var2 + var3 * (var7 - 1) + var6 > var1.length) {
                  throw new ArrayIndexOutOfBoundsException();
               }

               try {
                  (new PixelGrabber(this.a, var4, var5, var6, var7, var1, var2, var3)).grabPixels();
               } catch (InterruptedException var8) {
                  Logger.error((Throwable)var8);
               }
            } else {
               throw new ArrayIndexOutOfBoundsException();
            }
         } else {
            throw new IllegalArgumentException("Specified area exceeds bounds of image");
         }
      }
   }

   public static int a(J2SEImmutableImage var0, int var1) {
      return var0.b = var1;
   }

   public static int b(J2SEImmutableImage var0, int var1) {
      return var0.c = var1;
   }
}
