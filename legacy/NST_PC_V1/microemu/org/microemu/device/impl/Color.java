package org.microemu.device.impl;

public class Color {
   private int a;

   public Color(int var1) {
      this.a = var1;
   }

   public int getRed() {
      return this.a >> 16 & 255;
   }

   public int getGreen() {
      return this.a >> 8 & 255;
   }

   public int getBlue() {
      return this.a & 255;
   }

   public int getRGB() {
      return this.a;
   }
}
