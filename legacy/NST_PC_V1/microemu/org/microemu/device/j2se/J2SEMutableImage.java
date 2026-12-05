package org.microemu.device.j2se;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.awt.image.PixelGrabber;
import org.microemu.device.MutableImage;
import org.microemu.log.Logger;

public class J2SEMutableImage extends MutableImage {
   private BufferedImage a;
   private PixelGrabber b = null;
   private int[] c;

   public J2SEMutableImage(int var1, int var2) {
      this.a = new BufferedImage(var1, var2, 1);
      Graphics var3;
      (var3 = this.a.getGraphics()).setColor(Color.WHITE);
      var3.fillRect(0, 0, var1, var2);
   }

   public javax.microedition.lcdui.Graphics getGraphics() {
      Graphics2D var1;
      (var1 = (Graphics2D)this.a.getGraphics()).setClip(0, 0, this.getWidth(), this.getHeight());
      J2SEDisplayGraphics var2;
      (var2 = new J2SEDisplayGraphics(var1, this)).setColor(0);
      var2.translate(-var2.getTranslateX(), -var2.getTranslateY());
      return var2;
   }

   public boolean isMutable() {
      return true;
   }

   public int getHeight() {
      return this.a.getHeight();
   }

   public Image getImage() {
      return this.a;
   }

   public int getWidth() {
      return this.a.getWidth();
   }

   public int[] getData() {
      if (this.b == null) {
         this.c = new int[this.getWidth() * this.getHeight()];
         this.b = new PixelGrabber(this.a, 0, 0, this.getWidth(), this.getHeight(), this.c, 0, this.getWidth());
      }

      try {
         this.b.grabPixels();
      } catch (InterruptedException var2) {
         Logger.error((Throwable)var2);
      }

      return this.c;
   }

   public MutableImage scale(int var1) {
      BufferedImage var2;
      Graphics2D var3;
      (var3 = (var2 = new BufferedImage(this.a.getWidth() * var1, this.a.getHeight() * var1, this.a.getType())).createGraphics()).scale((double)var1, (double)var1);
      var3.drawImage(this.a, 0, 0, (ImageObserver)null);
      J2SEMutableImage var4;
      (var4 = new J2SEMutableImage(var2.getWidth(), var2.getHeight())).a = var2;
      return var4;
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
}
