package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;

public abstract class Layer {
   private int width;
   private int height;
   private int x;
   private int y;
   private boolean visible;

   Layer(int var1, int var2, int var3, int var4, boolean var5) {
      this.setSize(var3, var4);
      this.setPosition(var1, var2);
      this.setVisible(var5);
   }

   void setSize(int var1, int var2) {
      if (var1 > 0 && var2 > 0) {
         this.width = var1;
         this.height = var2;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public final int getWidth() {
      return this.width;
   }

   public final int getHeight() {
      return this.height;
   }

   public final int getX() {
      return this.x;
   }

   public final int getY() {
      return this.y;
   }

   public final boolean isVisible() {
      return this.visible;
   }

   public void move(int var1, int var2) {
      synchronized(this) {
         this.x += var1;
         this.y += var2;
      }
   }

   public abstract void paint(Graphics var1);

   public void setPosition(int var1, int var2) {
      synchronized(this) {
         this.x = var1;
         this.y = var2;
      }
   }

   public void setVisible(boolean var1) {
      this.visible = var1;
   }
}
