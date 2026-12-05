package org.microemu.app.ui.swing;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.awt.Rectangle;
import java.util.Hashtable;

public class XYLayout implements LayoutManager2 {
   private int a;
   private int b;
   private Hashtable c = new Hashtable();
   private static XYConstraints d = new XYConstraints();

   public XYLayout() {
   }

   public XYLayout(int var1, int var2) {
      this.a = var1;
      this.b = var2;
   }

   public int getWidth() {
      return this.a;
   }

   public void setWidth(int var1) {
      this.a = var1;
   }

   public int getHeight() {
      return this.b;
   }

   public void setHeight(int var1) {
      this.b = var1;
   }

   public String toString() {
      return "XYLayout[width=" + this.a + ",height=" + this.b + "]";
   }

   public void addLayoutComponent(String var1, Component var2) {
   }

   public void removeLayoutComponent(Component var1) {
      this.c.remove(var1);
   }

   public Dimension preferredLayoutSize(Container var1) {
      return this.a(var1, true);
   }

   public Dimension minimumLayoutSize(Container var1) {
      return this.a(var1, false);
   }

   public void layoutContainer(Container var1) {
      Insets var2 = var1.getInsets();
      int var3 = var1.getComponentCount();

      for(int var4 = 0; var4 < var3; ++var4) {
         Component var5;
         if ((var5 = var1.getComponent(var4)).isVisible()) {
            Rectangle var6 = this.a(var5, true);
            var5.setBounds(var2.left + var6.x, var2.top + var6.y, var6.width, var6.height);
         }
      }

   }

   public void addLayoutComponent(Component var1, Object var2) {
      if (var2 instanceof XYConstraints) {
         this.c.put(var1, var2);
      }

   }

   public Dimension maximumLayoutSize(Container var1) {
      return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
   }

   public float getLayoutAlignmentX(Container var1) {
      return 0.5F;
   }

   public float getLayoutAlignmentY(Container var1) {
      return 0.5F;
   }

   public void invalidateLayout(Container var1) {
   }

   private Rectangle a(Component var1, boolean var2) {
      XYConstraints var3;
      if ((var3 = (XYConstraints)this.c.get(var1)) == null) {
         var3 = d;
      }

      Rectangle var5;
      if ((var5 = new Rectangle(var3.a, var3.b, var3.c, var3.d)).width <= 0 || var5.height <= 0) {
         Dimension var4 = var2 ? var1.getPreferredSize() : var1.getMinimumSize();
         if (var5.width <= 0) {
            var5.width = var4.width;
         }

         if (var5.height <= 0) {
            var5.height = var4.height;
         }
      }

      return var5;
   }

   private Dimension a(Container var1, boolean var2) {
      Dimension var3 = new Dimension(0, 0);
      if (this.a <= 0 || this.b <= 0) {
         int var4 = var1.getComponentCount();

         for(int var5 = 0; var5 < var4; ++var5) {
            Component var6;
            if ((var6 = var1.getComponent(var5)).isVisible()) {
               Rectangle var8 = this.a(var6, var2);
               var3.width = Math.max(var3.width, var8.x + var8.width);
               var3.height = Math.max(var3.height, var8.y + var8.height);
            }
         }
      }

      if (this.a > 0) {
         var3.width = this.a;
      }

      if (this.b > 0) {
         var3.height = this.b;
      }

      Insets var7 = var1.getInsets();
      var3.width += var7.left + var7.right;
      var3.height += var7.top + var7.bottom;
      return var3;
   }
}
