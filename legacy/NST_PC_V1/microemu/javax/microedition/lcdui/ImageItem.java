package javax.microedition.lcdui;

public class ImageItem extends Item {
   public static final int LAYOUT_DEFAULT = 0;
   public static final int LAYOUT_LEFT = 1;
   public static final int LAYOUT_RIGHT = 2;
   public static final int LAYOUT_CENTER = 3;
   public static final int LAYOUT_NEWLINE_BEFORE = 256;
   public static final int LAYOUT_NEWLINE_AFTER = 512;
   Image img;
   String altText;
   private int appearanceMode;

   public ImageItem(String var1, Image var2, int var3, String var4) {
      this(var1, var2, var3, var4, 0);
   }

   public ImageItem(String var1, Image var2, int var3, String var4, int var5) {
      super(var1);
      this.setLayout(var3);
      if (var5 != 0 && var5 != 1 && var5 != 2) {
         throw new IllegalArgumentException();
      } else {
         this.setImage(var2);
         this.altText = var4;
         this.appearanceMode = var5;
      }
   }

   public String getAltText() {
      return this.altText;
   }

   public int getAppearanceMode() {
      return this.appearanceMode;
   }

   public Image getImage() {
      return this.img;
   }

   public int getLayout() {
      return super.getLayout();
   }

   public void setAltText(String var1) {
      this.altText = var1;
   }

   public void setImage(Image var1) {
      if (var1 != null && var1.isMutable()) {
         var1 = Image.createImage(var1);
      }

      this.img = var1;
      this.repaint();
   }

   public void setLayout(int var1) {
      super.setLayout(var1);
   }

   int getHeight() {
      return this.img == null ? super.getHeight() : super.getHeight() + this.img.getHeight();
   }

   int paint(Graphics var1) {
      super.paintContent(var1);
      if (this.img != null) {
         var1.translate(0, super.getHeight());
         if (this.layout != 0 && this.layout != 1) {
            if (this.layout == 2) {
               var1.drawImage(this.img, this.owner.getWidth(), 0, 24);
            } else if (this.layout == 3) {
               var1.drawImage(this.img, this.owner.getWidth() / 2, 0, 17);
            } else {
               var1.drawImage(this.img, 0, 0, 20);
            }
         } else {
            var1.drawImage(this.img, 0, 0, 20);
         }

         var1.translate(0, -super.getHeight());
      }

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
