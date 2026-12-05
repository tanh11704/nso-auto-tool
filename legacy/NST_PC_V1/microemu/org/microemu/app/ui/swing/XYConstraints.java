package org.microemu.app.ui.swing;

import java.awt.Rectangle;

public class XYConstraints implements Cloneable {
   int a;
   int b;
   int c;
   int d;

   public XYConstraints() {
      this(0, 0, 0, 0);
   }

   public XYConstraints(int var1, int var2, int var3, int var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public XYConstraints(Rectangle var1) {
      this.a = var1.x;
      this.b = var1.y;
      this.c = var1.width;
      this.d = var1.height;
   }

   public int getX() {
      return this.a;
   }

   public void setX(int var1) {
      this.a = var1;
   }

   public int getY() {
      return this.b;
   }

   public void setY(int var1) {
      this.b = var1;
   }

   public int getWidth() {
      return this.c;
   }

   public void setWidth(int var1) {
      this.c = var1;
   }

   public int getHeight() {
      return this.d;
   }

   public void setHeight(int var1) {
      this.d = var1;
   }

   public int hashCode() {
      return this.a ^ this.b * 37 ^ this.c * 43 ^ this.d * 47;
   }

   public boolean equals(Object var1) {
      if (var1 instanceof XYConstraints) {
         XYConstraints var2;
         return (var2 = (XYConstraints)var1).a == this.a && var2.b == this.b && var2.c == this.c && var2.d == this.d;
      } else {
         return false;
      }
   }

   public Object clone() {
      return new XYConstraints(this.a, this.b, this.c, this.d);
   }

   public String toString() {
      return "XYConstraints[" + this.a + "," + this.b + "," + this.c + "," + this.d + "]";
   }
}
