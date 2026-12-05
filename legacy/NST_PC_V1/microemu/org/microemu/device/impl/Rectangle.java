package org.microemu.device.impl;

public class Rectangle extends Shape {
   private boolean a;
   public int x;
   public int y;
   public int width;
   public int height;

   public Rectangle() {
      this.a = false;
   }

   public Rectangle(int var1, int var2, int var3, int var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
      this.a = true;
   }

   public Rectangle(Rectangle var1) {
      this.x = var1.x;
      this.y = var1.y;
      this.width = var1.width;
      this.height = var1.height;
      this.a = false;
   }

   public void add(int var1, int var2) {
      if (this.a) {
         if (var1 < this.x) {
            this.width += this.x - var1;
            this.x = var1;
         } else if (var1 > this.x + this.width) {
            this.width = var1 - this.x;
         }

         if (var2 < this.y) {
            this.height += this.y - var2;
            this.y = var2;
            return;
         }

         if (var2 > this.y + this.height) {
            this.height = var2 - this.y;
            return;
         }
      } else {
         this.x = var1;
         this.y = var2;
         this.a = true;
      }

   }

   public boolean contains(int var1, int var2) {
      return var1 >= this.x && var1 < this.x + this.width && var2 >= this.y && var2 < this.y + this.height;
   }

   public Rectangle getBounds() {
      return this;
   }

   public String toString() {
      StringBuffer var1;
      (var1 = new StringBuffer()).append(this.x).append(",").append(this.y).append(" ").append(this.width).append("x").append(this.height);
      return var1.toString();
   }
}
