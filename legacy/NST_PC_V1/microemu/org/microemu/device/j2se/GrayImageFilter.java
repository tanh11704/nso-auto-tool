package org.microemu.device.j2se;

import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Color;

public class GrayImageFilter extends java.awt.image.RGBImageFilter {
   private double a;
   private double b;
   private double c;
   private double d;
   private double e;
   private double f;

   public GrayImageFilter() {
      this(0.2126, 0.7152, 0.0722);
   }

   public GrayImageFilter(double var1, double var3, double var5) {
      this.a = var1;
      this.b = var3;
      this.c = var5;
      this.canFilterIndexColorModel = true;
      Color var7 = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor();
      Color var2 = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
      this.d = (double)(var7.getRed() - var2.getRed()) / (double)256.0F;
      this.e = (double)(var7.getGreen() - var2.getGreen()) / (double)256.0F;
      this.f = (double)(var7.getBlue() - var2.getBlue()) / (double)256.0F;
   }

   public int filterRGB(int var1, int var2, int var3) {
      var1 = var3 & -16777216;
      var2 = var3 >>> 16 & 255;
      int var4 = var3 >>> 8 & 255;
      var3 &= 255;
      if ((var3 = (int)(this.a * (double)var2 + this.b * (double)var4 + this.c * (double)var3) % 256) > 255) {
         var3 = 255;
      }

      Color var5 = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
      var2 = (int)(this.d * (double)var3) + var5.getRed();
      var4 = (int)(this.e * (double)var3) + var5.getGreen();
      var3 = (int)(this.f * (double)var3) + var5.getBlue();
      return var1 | var2 << 16 | var4 << 8 | var3;
   }
}
