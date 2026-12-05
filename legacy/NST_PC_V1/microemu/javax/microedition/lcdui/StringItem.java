package javax.microedition.lcdui;

public class StringItem extends Item {
   .w stringComponent;

   public StringItem(String var1, String var2) {
      this(var1, var2, 0);
   }

   public StringItem(String var1, String var2, int var3) {
      super(var1);
      this.stringComponent = new .w(var2);
   }

   public int getAppearanceMode() {
      return 0;
   }

   public Font getFont() {
      return Font.getDefaultFont();
   }

   public void setFont(Font var1) {
   }

   public void setPreferredSize(int var1, int var2) {
   }

   public String getText() {
      return this.stringComponent.a;
   }

   public void setText(String var1) {
      this.stringComponent.a(var1);
      this.repaint();
   }

   int getHeight() {
      return super.getHeight() + this.stringComponent.b();
   }

   int paint(Graphics var1) {
      super.paintContent(var1);
      var1.translate(0, super.getHeight());
      this.stringComponent.a(var1);
      var1.translate(0, -super.getHeight());
      return this.getHeight();
   }

   int traverse(int var1, int var2, int var3, boolean var4) {
      Font var5 = Font.getDefaultFont();
      if (var1 == 1) {
         if (var2 > 0) {
            return var2 % var5.getHeight() == 0 ? -var5.getHeight() : -(var2 % var5.getHeight());
         } else {
            return Integer.MAX_VALUE;
         }
      } else if (var1 == 6) {
         if (var3 < this.getHeight()) {
            return this.getHeight() - var3 < var5.getHeight() ? this.getHeight() - var3 : var5.getHeight();
         } else {
            return Integer.MAX_VALUE;
         }
      } else {
         return 0;
      }
   }
}
