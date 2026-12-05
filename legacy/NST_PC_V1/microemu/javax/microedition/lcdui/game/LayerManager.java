package javax.microedition.lcdui.game;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class LayerManager {
   private Vector layers = new Vector();
   private int viewX;
   private int viewY;
   private int viewW;
   private int viewH;

   public LayerManager() {
      this.viewX = this.viewY = 0;
      this.viewW = this.viewH = Integer.MAX_VALUE;
   }

   public void append(Layer var1) {
      synchronized(this) {
         if (var1 == null) {
            throw new NullPointerException();
         } else {
            this.layers.add(var1);
         }
      }
   }

   public Layer getLayerAt(int var1) {
      return (Layer)this.layers.get(var1);
   }

   public int getSize() {
      return this.layers.size();
   }

   public void insert(Layer var1, int var2) {
      synchronized(this) {
         if (var1 == null) {
            throw new NullPointerException();
         } else {
            this.layers.insertElementAt(var1, var2);
         }
      }
   }

   public void remove(Layer var1) {
      synchronized(this) {
         if (var1 == null) {
            throw new NullPointerException();
         } else {
            this.layers.remove(var1);
         }
      }
   }

   public void setViewWindow(int var1, int var2, int var3, int var4) {
      synchronized(this) {
         if (var3 >= 0 && var4 >= 0) {
            this.viewX = var1;
            this.viewY = var2;
            this.viewW = var3;
            this.viewH = var4;
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public void paint(Graphics var1, int var2, int var3) {
      synchronized(this) {
         if (var1 == null) {
            throw new NullPointerException();
         } else {
            int var5 = var1.getClipX();
            int var6 = var1.getClipY();
            int var7 = var1.getClipWidth();
            int var8 = var1.getClipHeight();
            var1.translate(var2 - this.viewX, var3 - this.viewY);
            var1.clipRect(this.viewX, this.viewY, this.viewW, this.viewH);
            int var9 = this.getSize();

            while(true) {
               --var9;
               if (var9 < 0) {
                  var1.translate(-var2 + this.viewX, -var3 + this.viewY);
                  var1.setClip(var5, var6, var7, var8);
                  return;
               }

               Layer var10;
               if ((var10 = this.getLayerAt(var9)).isVisible()) {
                  var10.paint(var1);
               }
            }
         }
      }
   }
}
