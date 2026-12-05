package org.microemu.device.impl;

public class Polygon extends Shape {
   public int npoints;
   public int[] xpoints;
   public int[] ypoints;
   private Rectangle a;

   public Polygon() {
      this.a = new Rectangle();
   }

   public Polygon(int[] var1, int[] var2, int var3) {
      this.a = new Rectangle();
      this.xpoints = new int[var3];
      this.ypoints = new int[var3];
      this.npoints = var3;
      System.arraycopy(var1, 0, this.xpoints, 0, var3);
      System.arraycopy(var2, 0, this.ypoints, 0, var3);

      for(int var4 = 0; var4 < var3; ++var4) {
         this.a.add(var1[var4], var2[var4]);
      }

   }

   public Polygon(Polygon var1) {
      this(var1.xpoints, var1.ypoints, var1.npoints);
   }

   public void addPoint(int var1, int var2) {
      if (this.npoints > 0) {
         int[] var3 = this.xpoints;
         int[] var4 = this.ypoints;
         this.xpoints = new int[this.npoints + 1];
         System.arraycopy(var3, 0, this.xpoints, 0, this.npoints);
         this.ypoints = new int[this.npoints + 1];
         System.arraycopy(var4, 0, this.ypoints, 0, this.npoints);
      } else {
         this.xpoints = new int[1];
         this.ypoints = new int[1];
      }

      ++this.npoints;
      this.xpoints[this.npoints - 1] = var1;
      this.ypoints[this.npoints - 1] = var2;
      this.a.add(var1, var2);
   }

   public Rectangle getBounds() {
      return this.a;
   }

   public boolean contains(int var1, int var2) {
      if (!this.getBounds().contains(var1, var2)) {
         return false;
      } else {
         boolean var3 = false;
         int var4 = 0;

         for(int var5 = this.npoints - 1; var4 < this.npoints; var5 = var4++) {
            if ((this.ypoints[var4] <= var2 && var2 < this.ypoints[var5] || this.ypoints[var5] <= var2 && var2 < this.ypoints[var4]) && (double)var1 < (double)(this.xpoints[var5] - this.xpoints[var4]) * (double)(var2 - this.ypoints[var4]) / (double)(this.ypoints[var5] - this.ypoints[var4]) + (double)this.xpoints[var4]) {
               var3 = !var3;
            }
         }

         return var3;
      }
   }
}
