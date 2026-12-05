package org.microemu.app.capture;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.ImageObserver;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class AnimatedGifEncoder {
   protected int width;
   protected int height;
   protected Color transparent = null;
   protected int transIndex;
   protected int repeat = -1;
   protected int delay = 0;
   protected boolean started = false;
   protected OutputStream out;
   protected BufferedImage image;
   protected byte[] pixels;
   protected byte[] indexedPixels;
   protected int colorDepth;
   protected byte[] colorTab;
   protected boolean[] usedEntry = new boolean[256];
   protected int palSize = 7;
   protected int dispose = -1;
   protected boolean closeStream = false;
   protected boolean firstFrame = true;
   protected boolean sizeSet = false;
   protected int sample = 10;

   public void setDelay(int var1) {
      this.delay = Math.round((float)var1 / 10.0F);
   }

   public void setDispose(int var1) {
      if (var1 >= 0) {
         this.dispose = var1;
      }

   }

   public void setRepeat(int var1) {
      if (var1 >= 0) {
         this.repeat = var1;
      }

   }

   public void setTransparent(Color var1) {
      this.transparent = var1;
   }

   public boolean addFrame(BufferedImage var1) {
      if (var1 != null && this.started) {
         boolean var2 = true;

         try {
            if (!this.sizeSet) {
               this.setSize(var1.getWidth(), var1.getHeight());
            }

            this.image = var1;
            this.getImagePixels();
            this.analyzePixels();
            if (this.firstFrame) {
               this.writeLSD();
               this.writePalette();
               if (this.repeat >= 0) {
                  this.writeNetscapeExt();
               }
            }

            this.writeGraphicCtrlExt();
            this.writeImageDesc();
            if (!this.firstFrame) {
               this.writePalette();
            }

            this.writePixels();
            this.firstFrame = false;
         } catch (IOException var3) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public boolean finish() {
      if (!this.started) {
         return false;
      } else {
         boolean var1 = true;
         this.started = false;

         try {
            this.out.write(59);
            this.out.flush();
            if (this.closeStream) {
               this.out.close();
            }
         } catch (IOException var2) {
            var1 = false;
         }

         this.transIndex = 0;
         this.out = null;
         this.image = null;
         this.pixels = null;
         this.indexedPixels = null;
         this.colorTab = null;
         this.closeStream = false;
         this.firstFrame = true;
         return var1;
      }
   }

   public void setFrameRate(float var1) {
      if (var1 != 0.0F) {
         this.delay = Math.round(100.0F / var1);
      }

   }

   public void setQuality(int var1) {
      if (var1 <= 0) {
         var1 = 1;
      }

      this.sample = var1;
   }

   public void setSize(int var1, int var2) {
      if (!this.started || this.firstFrame) {
         this.width = var1;
         this.height = var2;
         if (this.width <= 0) {
            this.width = 320;
         }

         if (this.height <= 0) {
            this.height = 240;
         }

         this.sizeSet = true;
      }
   }

   public boolean start(OutputStream var1) {
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = true;
         this.closeStream = false;
         this.out = var1;

         try {
            this.writeString("GIF89a");
         } catch (IOException var3) {
            var2 = false;
         }

         return this.started = var2;
      }
   }

   public boolean start(String var1) {
      try {
         this.out = new BufferedOutputStream(new FileOutputStream(var1));
         var3 = this.start(this.out);
         this.closeStream = true;
      } catch (IOException var2) {
         var3 = false;
      }

      return this.started = var3;
   }

   protected void analyzePixels() {
      int var1;
      int var2 = (var1 = this.pixels.length) / 3;
      this.indexedPixels = new byte[var2];
      NeuQuant var6 = new NeuQuant(this.pixels, var1, this.sample);
      this.colorTab = var6.process();

      for(int var3 = 0; var3 < this.colorTab.length; var3 += 3) {
         byte var4 = this.colorTab[var3];
         byte[] var10002 = this.colorTab;
         var10002[var3] = var10002[var3 + 2];
         this.colorTab[var3 + 2] = var4;
         this.usedEntry[var3 / 3] = false;
      }

      int var7 = 0;

      for(int var10 = 0; var10 < var2; ++var10) {
         int var5 = var6.map(this.pixels[var7++] & 255, this.pixels[var7++] & 255, this.pixels[var7++] & 255);
         this.usedEntry[var5] = true;
         this.indexedPixels[var10] = (byte)var5;
      }

      this.pixels = null;
      this.colorDepth = 8;
      this.palSize = 7;
      if (this.transparent != null) {
         this.transIndex = this.findClosest(this.transparent);
      }

   }

   protected int findClosest(Color var1) {
      if (this.colorTab == null) {
         return -1;
      } else {
         int var2 = var1.getRed();
         int var3 = var1.getGreen();
         int var11 = var1.getBlue();
         int var4 = 0;
         int var5 = 16777216;
         int var6 = this.colorTab.length;

         for(int var7 = 0; var7 < var6; ++var7) {
            int var8 = var2 - (this.colorTab[var7++] & 255);
            int var9 = var3 - (this.colorTab[var7++] & 255);
            int var10 = var11 - (this.colorTab[var7] & 255);
            var8 = var8 * var8 + var9 * var9 + var10 * var10;
            var9 = var7 / 3;
            if (this.usedEntry[var9] && var8 < var5) {
               var5 = var8;
               var4 = var9;
            }
         }

         return var4;
      }
   }

   protected void getImagePixels() {
      int var1 = this.image.getWidth();
      int var2 = this.image.getHeight();
      int var3 = this.image.getType();
      if (var1 != this.width || var2 != this.height || var3 != 5) {
         BufferedImage var4;
         (var4 = new BufferedImage(this.width, this.height, 5)).createGraphics().drawImage(this.image, 0, 0, (ImageObserver)null);
         this.image = var4;
      }

      this.pixels = ((DataBufferByte)this.image.getRaster().getDataBuffer()).getData();
   }

   protected void writeGraphicCtrlExt() {
      this.out.write(33);
      this.out.write(249);
      this.out.write(4);
      byte var1;
      int var2;
      if (this.transparent == null) {
         var1 = 0;
         var2 = 0;
      } else {
         var1 = 1;
         var2 = 2;
      }

      if (this.dispose >= 0) {
         var2 = this.dispose & 7;
      }

      var2 <<= 2;
      this.out.write(0 | var2 | var1);
      this.writeShort(this.delay);
      this.out.write(this.transIndex);
      this.out.write(0);
   }

   protected void writeImageDesc() {
      this.out.write(44);
      this.writeShort(0);
      this.writeShort(0);
      this.writeShort(this.width);
      this.writeShort(this.height);
      if (this.firstFrame) {
         this.out.write(0);
      } else {
         this.out.write(128 | this.palSize);
      }
   }

   protected void writeLSD() {
      this.writeShort(this.width);
      this.writeShort(this.height);
      this.out.write(240 | this.palSize);
      this.out.write(0);
      this.out.write(0);
   }

   protected void writeNetscapeExt() {
      this.out.write(33);
      this.out.write(255);
      this.out.write(11);
      this.writeString("NETSCAPE2.0");
      this.out.write(3);
      this.out.write(1);
      this.writeShort(this.repeat);
      this.out.write(0);
   }

   protected void writePalette() {
      this.out.write(this.colorTab, 0, this.colorTab.length);
      int var1 = 768 - this.colorTab.length;

      for(int var2 = 0; var2 < var1; ++var2) {
         this.out.write(0);
      }

   }

   protected void writePixels() {
      (new .A(this.width, this.height, this.indexedPixels, this.colorDepth)).b(this.out);
   }

   protected void writeShort(int var1) {
      this.out.write(var1 & 255);
      this.out.write(var1 >> 8 & 255);
   }

   protected void writeString(String var1) {
      for(int var2 = 0; var2 < var1.length(); ++var2) {
         this.out.write((byte)var1.charAt(var2));
      }

   }
}
