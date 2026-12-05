package org.microemu.device.j2se;

import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Color;

public class RGBImageFilter extends java.awt.image.RGBImageFilter {
   private double a;
   private double b;
   private double c;
   private Color d;
   private Color e;

   public RGBImageFilter() {
      this.canFilterIndexColorModel = true;
      this.d = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor();
      this.e = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
      this.a = (double)(this.e.getRed() - this.d.getRed());
      this.b = (double)(this.e.getGreen() - this.d.getGreen());
      this.c = (double)(this.e.getBlue() - this.d.getBlue());
   }

   public int filterRGB(int var1, int var2, int var3) {
      var1 = var3 & -16777216;
      var2 = var3 >>> 16 & 255;
      int var4 = var3 >>> 8 & 255;
      var3 &= 255;
      if (this.a > (double)0.0F) {
         var2 = (int)((double)var2 * this.a) / 255 + this.d.getRed();
      } else {
         var2 = (int)((double)var2 * -this.a) / 255 + this.e.getRed();
      }

      if (this.a > (double)0.0F) {
         var4 = (int)((double)var4 * this.b) / 255 + this.d.getGreen();
      } else {
         var4 = (int)((double)var4 * -this.b) / 255 + this.e.getGreen();
      }

      if (this.a > (double)0.0F) {
         var3 = (int)((double)var3 * this.c) / 255 + this.d.getBlue();
      } else {
         var3 = (int)((double)var3 * -this.c) / 255 + this.e.getBlue();
      }

      return var1 | var2 << 16 | var4 << 8 | var3;
   }
}
