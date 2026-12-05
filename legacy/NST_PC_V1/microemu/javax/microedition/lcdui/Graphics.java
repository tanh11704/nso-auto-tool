package javax.microedition.lcdui;

public class Graphics {
   public static final int SOLID = 0;
   public static final int DOTTED = 1;
   public static final int LEFT = 4;
   public static final int RIGHT = 8;
   public static final int TOP = 16;
   public static final int BASELINE = 64;
   public static final int BOTTOM = 32;
   public static final int HCENTER = 1;
   public static final int VCENTER = 2;
   int strokeStyle = 0;
   int translateX = 0;
   int translateY = 0;

   public void clipRect(int var1, int var2, int var3, int var4) {
      this.implementationError();
   }

   public void drawArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.implementationError();
   }

   public void drawChar(char var1, int var2, int var3, int var4) {
      char[] var5;
      (var5 = new char[1])[0] = var1;
      this.drawString(new String(var5), var2, var3, var4);
   }

   public void drawChars(char[] var1, int var2, int var3, int var4, int var5, int var6) {
      this.drawString(new String(var1, var2, var3), var4, var5, var6);
   }

   public void drawImage(Image var1, int var2, int var3, int var4) {
      this.implementationError();
   }

   public void drawLine(int var1, int var2, int var3, int var4) {
      this.implementationError();
   }

   public void drawRect(int var1, int var2, int var3, int var4) {
      this.implementationError();
   }

   public void drawRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.implementationError();
   }

   public void drawString(String var1, int var2, int var3, int var4) {
      this.implementationError();
   }

   public void drawSubstring(String var1, int var2, int var3, int var4, int var5, int var6) {
      this.drawString(var1.substring(var2, var2 + var3), var4, var5, var6);
   }

   public void fillArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.implementationError();
   }

   public void fillRect(int var1, int var2, int var3, int var4) {
      this.implementationError();
   }

   public void fillRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.implementationError();
   }

   public int getBlueComponent() {
      return this.getColor() & 255;
   }

   public int getClipHeight() {
      this.implementationError();
      return -1;
   }

   public int getClipWidth() {
      this.implementationError();
      return -1;
   }

   public int getClipX() {
      this.implementationError();
      return -1;
   }

   public int getClipY() {
      this.implementationError();
      return -1;
   }

   public int getColor() {
      this.implementationError();
      return -1;
   }

   public Font getFont() {
      this.implementationError();
      return null;
   }

   public int getGrayScale() {
      return (this.getRedComponent() + this.getGreenComponent() + this.getBlueComponent()) / 3;
   }

   public int getGreenComponent() {
      return this.getColor() >> 8 & 255;
   }

   public int getRedComponent() {
      return this.getColor() >> 16 & 255;
   }

   public int getStrokeStyle() {
      return this.strokeStyle;
   }

   public int getTranslateX() {
      return this.translateX;
   }

   public int getTranslateY() {
      return this.translateY;
   }

   public void setClip(int var1, int var2, int var3, int var4) {
      this.implementationError();
   }

   public void setColor(int var1) {
      this.implementationError();
   }

   public void setColor(int var1, int var2, int var3) {
      var2 = var3 + (var2 << 8) + (var1 << 16);
      this.setColor(var2);
   }

   public void setFont(Font var1) {
      this.implementationError();
   }

   public void setGrayScale(int var1) {
      if (var1 >= 0 && var1 <= 255) {
         this.setColor(var1, var1, var1);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setStrokeStyle(int var1) {
      if (var1 != 0 && var1 != 1) {
         throw new IllegalArgumentException();
      } else {
         this.strokeStyle = var1;
      }
   }

   public void translate(int var1, int var2) {
      this.translateX += var1;
      this.translateY += var2;
   }

   public void drawRegion(Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      this.implementationError();
   }

   public void drawRGB(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      this.implementationError();
   }

   public void fillTriangle(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.implementationError();
   }

   public void copyArea(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.implementationError();
   }

   public int getDisplayColor(int var1) {
      this.implementationError();
      return -1;
   }

   private void implementationError() {
      try {
         throw new RuntimeException("Must be implemented in DisplayGraphics");
      } catch (RuntimeException var2) {
         var2.printStackTrace();
      }
   }
}
