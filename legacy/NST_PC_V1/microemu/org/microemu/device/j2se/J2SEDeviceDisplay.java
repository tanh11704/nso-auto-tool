package org.microemu.device.j2se;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.MediaTracker;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.FilteredImageSource;
import java.awt.image.ImageFilter;
import java.awt.image.ImageObserver;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import org.microemu.DisplayAccess;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.util.IOUtils;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.impl.Button;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.PositionedImage;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;

public class J2SEDeviceDisplay implements DeviceDisplayImpl {
   private EmulatorContext c;
   private Rectangle d;
   private Rectangle e;
   private boolean f;
   private int g;
   private int h;
   Color a;
   Color b;
   private PositionedImage i;
   private PositionedImage j;
   private PositionedImage k;
   private boolean l;

   public J2SEDeviceDisplay(EmulatorContext var1) {
      this.c = var1;
   }

   public MutableImage getDisplayImage() {
      return this.c.getDisplayComponent().getDisplayImage();
   }

   public int getHeight() {
      return this.e.height;
   }

   public int getWidth() {
      return this.e.width;
   }

   public int getFullHeight() {
      return this.d.height;
   }

   public int getFullWidth() {
      return this.d.width;
   }

   public boolean isColor() {
      return this.f;
   }

   public boolean isFullScreenMode() {
      MIDletAccess var1;
      if ((var1 = MIDletBridge.getMIDletAccess()) == null) {
         return false;
      } else {
         DisplayAccess var2;
         return (var2 = var1.getDisplayAccess()) == null ? false : var2.isFullScreenMode();
      }
   }

   public int numAlphaLevels() {
      return this.h;
   }

   public int numColors() {
      return this.g;
   }

   public void paintControls(Graphics var1) {
      Device var2 = DeviceFactory.getDevice();
      var1.setColor(this.a);
      var1.fillRect(0, 0, this.d.width, this.e.y);
      var1.fillRect(0, this.e.y, this.e.x, this.e.height);
      var1.fillRect(this.e.x + this.e.width, this.e.y, this.d.width - this.e.x - this.e.width, this.e.height);
      var1.fillRect(0, this.e.y + this.e.height, this.d.width, this.d.height - this.e.y - this.e.height);
      var1.setColor(this.b);
      Enumeration var3 = var2.getSoftButtons().elements();

      while(var3.hasMoreElements()) {
         ((J2SESoftButton)var3.nextElement()).paint(var1);
      }

      int var4;
      if ((var4 = var2.getInputMethod().getInputMode()) == 1) {
         var1.drawImage(((J2SEImmutableImage)this.i.getImage()).getImage(), this.i.getRectangle().x, this.i.getRectangle().y, (ImageObserver)null);
      } else if (var4 == 2) {
         var1.drawImage(((J2SEImmutableImage)this.j.getImage()).getImage(), this.j.getRectangle().x, this.j.getRectangle().y, (ImageObserver)null);
      } else {
         if (var4 == 3) {
            var1.drawImage(((J2SEImmutableImage)this.k.getImage()).getImage(), this.k.getRectangle().x, this.k.getRectangle().y, (ImageObserver)null);
         }

      }
   }

   public void paintDisplayable(Graphics var1, int var2, int var3, int var4, int var5) {
      MIDletAccess var6;
      if ((var6 = MIDletBridge.getMIDletAccess()) != null) {
         DisplayAccess var7;
         if ((var7 = var6.getDisplayAccess()) != null) {
            Displayable var10;
            if ((var10 = var7.getCurrent()) != null) {
               var1.setColor(this.b);
               Shape var8 = var1.getClip();
               if (!(var10 instanceof Canvas) || ((Canvas)var10).getWidth() != this.d.width || ((Canvas)var10).getHeight() != this.d.height) {
                  var1.translate(this.e.x, this.e.y);
               }

               var1.setClip(var2, var3, var4, var5);
               Font var9 = var1.getFont();
               var6.getDisplayAccess().paint(new J2SEDisplayGraphics((Graphics2D)var1, this.getDisplayImage()));
               var1.setFont(var9);
               if (!(var10 instanceof Canvas) || ((Canvas)var10).getWidth() != this.d.width || ((Canvas)var10).getHeight() != this.d.height) {
                  var1.translate(-this.e.x, -this.e.y);
               }

               var1.setClip(var8);
            }
         }
      }
   }

   public void repaint(int var1, int var2, int var3, int var4) {
      this.c.getDisplayComponent().repaintRequest(var1, var2, var3, var4);
   }

   public void setScrollDown(boolean var1) {
      Enumeration var2 = DeviceFactory.getDevice().getSoftButtons().elements();

      while(var2.hasMoreElements()) {
         SoftButton var3;
         if ((var3 = (SoftButton)var2.nextElement()).getType() == 2 && var3.getName().equals("down")) {
            var3.setVisible(var1);
         }
      }

   }

   public void setScrollUp(boolean var1) {
      Enumeration var2 = DeviceFactory.getDevice().getSoftButtons().elements();

      while(var2.hasMoreElements()) {
         SoftButton var3;
         if ((var3 = (SoftButton)var2.nextElement()).getType() == 2 && var3.getName().equals("up")) {
            var3.setVisible(var1);
         }
      }

   }

   public boolean isResizable() {
      return this.l;
   }

   public void setResizable(boolean var1) {
      this.l = var1;
   }

   public Rectangle getDisplayRectangle() {
      return this.d;
   }

   public Rectangle getDisplayPaintable() {
      return this.e;
   }

   public org.microemu.device.impl.Color getBackgroundColor() {
      return new org.microemu.device.impl.Color(this.a.getRGB());
   }

   public org.microemu.device.impl.Color getForegroundColor() {
      return new org.microemu.device.impl.Color(this.b.getRGB());
   }

   public Image createImage(int var1, int var2) {
      if (var1 > 0 && var2 > 0) {
         return new J2SEMutableImage(var1, var2);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Image createImage(String var1) {
      return this.a(var1);
   }

   public Image createImage(Image var1) {
      return (Image)(var1.isMutable() ? new J2SEImmutableImage((J2SEMutableImage)var1) : var1);
   }

   public Image createImage(InputStream var1) {
      if (var1 == null) {
         throw new IOException();
      } else {
         return this.a(var1);
      }
   }

   public Image createRGBImage(int[] var1, int var2, int var3, boolean var4) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var2 > 0 && var3 > 0) {
         BufferedImage var5 = new BufferedImage(var2, var3, 2);
         if (!var4) {
            int[] var6 = new int[var4 = var1.length];

            for(int var7 = 0; var7 < var4; ++var7) {
               var6[var7] = var1[var7] | -16777216;
            }

            var1 = var6;
         }

         var5.setRGB(0, 0, var2, var3, var1, 0, var2);
         Object var9 = null;
         if (this.isColor()) {
            if (this.a.getRed() != 255 || this.a.getGreen() != 255 || this.a.getBlue() != 255 || this.b.getRed() != 0 || this.b.getGreen() != 0 || this.b.getBlue() != 0) {
               var9 = new RGBImageFilter();
            }
         } else if (this.numColors() == 2) {
            var9 = new BWImageFilter();
         } else {
            var9 = new GrayImageFilter();
         }

         if (var9 != null) {
            FilteredImageSource var10 = new FilteredImageSource(var5.getSource(), (ImageFilter)var9);
            return new J2SEImmutableImage(Toolkit.getDefaultToolkit().createImage(var10));
         } else {
            return new J2SEImmutableImage(var5);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Image createImage(Image var1, int var2, int var3, int var4, int var5, int var6) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var2 + var4 <= var1.getWidth() && var3 + var5 <= var1.getHeight() && var4 > 0 && var5 > 0 && var2 >= 0 && var3 >= 0) {
         int[] var7 = new int[var5 * var4];
         int[] var8 = new int[var5 * var4];
         if (var1 instanceof J2SEImmutableImage) {
            ((J2SEImmutableImage)var1).getRGB(var7, 0, var4, var2, var3, var4, var5);
         } else {
            ((J2SEMutableImage)var1).getRGB(var7, 0, var4, var2, var3, var4, var5);
         }

         int var11;
         switch (var6) {
            case 0:
               var3 = 0;
               var11 = 1;
               var2 = 0;
               break;
            case 1:
               var3 = (var5 - 1) * var4;
               var11 = 1;
               var2 = -(var4 << 1);
               break;
            case 2:
               var3 = var4 - 1;
               var11 = -1;
               var2 = var4 << 1;
               break;
            case 3:
               var3 = var5 * var4 - 1;
               var11 = -1;
               var2 = 0;
               break;
            case 4:
               var3 = 0;
               var11 = var4;
               var2 = -(var5 * var4) + 1;
               var4 = var5;
               var5 = var11;
               break;
            case 5:
               var3 = (var5 - 1) * var4;
               var11 = -var4;
               var2 = var5 * var4 + 1;
               var6 = var4;
               var4 = var5;
               var5 = var6;
               break;
            case 6:
               var3 = var4 - 1;
               var11 = var4;
               var2 = -(var5 * var4) - 1;
               var4 = var5;
               var5 = var11;
               break;
            case 7:
               var3 = var5 * var4 - 1;
               var11 = -var4;
               var2 = var3;
               var6 = var4;
               var4 = var5;
               var5 = var6;
               break;
            default:
               throw new IllegalArgumentException("Bad transform");
         }

         var6 = 0;

         for(int var9 = 0; var6 < var5; var3 += var2) {
            for(int var10 = 0; var10 < var4; ++var9) {
               var8[var9] = var7[var3];
               ++var10;
               var3 += var11;
            }

            ++var6;
         }

         return this.createRGBImage(var8, var4, var5, true);
      } else {
         throw new IllegalArgumentException("Area out of Image");
      }
   }

   public Image createImage(byte[] var1, int var2, int var3) {
      ByteArrayInputStream var5 = new ByteArrayInputStream(var1, var2, var3);

      try {
         return this.a((InputStream)var5);
      } catch (IOException var4) {
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void setNumAlphaLevels(int var1) {
      this.h = var1;
   }

   public void setNumColors(int var1) {
      this.g = var1;
   }

   public void setIsColor(boolean var1) {
      this.f = var1;
   }

   public void setBackgroundColor(org.microemu.device.impl.Color var1) {
      this.a = new Color(var1.getRGB());
   }

   public void setForegroundColor(org.microemu.device.impl.Color var1) {
      this.b = new Color(var1.getRGB());
   }

   public void setDisplayRectangle(Rectangle var1) {
      this.d = var1;
   }

   public void setDisplayPaintable(Rectangle var1) {
      this.e = var1;
   }

   public void setMode123Image(PositionedImage var1) {
      this.i = var1;
   }

   public void setModeAbcLowerImage(PositionedImage var1) {
      this.k = var1;
   }

   public void setModeAbcUpperImage(PositionedImage var1) {
      this.j = var1;
   }

   public Image createSystemImage(URL var1) {
      java.awt.Image var4 = Toolkit.getDefaultToolkit().createImage(var1);
      MediaTracker var2;
      (var2 = new MediaTracker(new java.awt.Canvas())).addImage(var4, 0);

      try {
         var2.waitForID(0);
      } catch (InterruptedException var3) {
      }

      if (var2.isErrorID(0)) {
         throw new IOException();
      } else {
         return new J2SEImmutableImage(var4);
      }
   }

   private Image a(String var1) {
      Object var2;
      if ((var2 = MIDletBridge.getCurrentMIDlet()) == null) {
         var2 = this.getClass();
      }

      InputStream var6;
      if ((var6 = var2.getClass().getResourceAsStream(var1)) == null) {
         throw new IOException(var1 + " could not be found.");
      } else {
         try {
            var5 = this.a(var6);
         } finally {
            IOUtils.closeQuietly(var6);
         }

         return var5;
      }
   }

   private Image a(InputStream var1) {
      byte[] var2 = new byte[1024];
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();

      int var3;
      while((var3 = var1.read(var2)) != -1) {
         var4.write(var2, 0, var3);
      }

      java.awt.Image var6 = Toolkit.getDefaultToolkit().createImage(var4.toByteArray());
      var2 = null;
      if (this.isColor()) {
         if (this.a.getRed() != 255 || this.a.getGreen() != 255 || this.a.getBlue() != 255 || this.b.getRed() != 0 || this.b.getGreen() != 0 || this.b.getBlue() != 0) {
            var2 = (byte[])(new RGBImageFilter());
         }
      } else if (this.numColors() == 2) {
         var2 = (byte[])(new BWImageFilter());
      } else {
         var2 = (byte[])(new GrayImageFilter());
      }

      if (var2 != null) {
         FilteredImageSource var9 = new FilteredImageSource(var6.getSource(), var2);
         var6 = Toolkit.getDefaultToolkit().createImage(var9);
      } else {
         var6 = var6;
      }

      MediaTracker var10;
      (var10 = new MediaTracker(new java.awt.Canvas())).addImage(var6, 0);

      try {
         var10.waitForID(0);
      } catch (InterruptedException var5) {
      }

      if (var10.isErrorID(0)) {
         throw new IOException();
      } else {
         return new J2SEImmutableImage(var6);
      }
   }

   public Button createButton(int var1, String var2, org.microemu.device.impl.Shape var3, int var4, String var5, String var6, Hashtable var7, boolean var8) {
      return new J2SEButton(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public SoftButton createSoftButton(int var1, String var2, org.microemu.device.impl.Shape var3, int var4, String var5, Rectangle var6, String var7, Vector var8, javax.microedition.lcdui.Font var9) {
      return new J2SESoftButton(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public SoftButton createSoftButton(int var1, String var2, Rectangle var3, Image var4, Image var5) {
      return new J2SESoftButton(var1, var2, var3, var4, var5);
   }
}
