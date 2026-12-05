package org.microemu.device.j2se;

import org.microemu.device.DeviceFactory;

public class BWImageFilter extends java.awt.image.RGBImageFilter {
   private double a;
   private double b;
   private double c;

   public BWImageFilter() {
      this(0.2126, 0.7152, 0.0722);
   }

   public BWImageFilter(double var1, double var3, double var5) {
      this.a = var1;
      this.b = var3;
      this.c = var5;
      this.canFilterIndexColorModel = true;
   }

   public int filterRGB(int var1, int var2, int var3) {
      var1 = var3 & -16777216;
      var2 = var3 >>> 16 & 255;
      int var4 = var3 >>> 8 & 255;
      var3 &= 255;
      return (int)(this.a * (double)var2 + this.b * (double)var4 + this.c * (double)var3) > 127 ? var1 | ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor().getRGB() : var1 | ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor().getRGB();
   }
}
