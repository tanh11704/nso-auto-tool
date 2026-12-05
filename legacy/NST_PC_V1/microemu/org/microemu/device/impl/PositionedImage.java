package org.microemu.device.impl;

import javax.microedition.lcdui.Image;

public class PositionedImage {
   private Image a;
   private Rectangle b;

   public PositionedImage(Image var1, Rectangle var2) {
      this.a = var1;
      this.b = var2;
   }

   public Image getImage() {
      return this.a;
   }

   public Rectangle getRectangle() {
      return this.b;
   }
}
