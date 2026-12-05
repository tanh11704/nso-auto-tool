package javax.microedition.lcdui;

import java.util.Hashtable;
import org.microemu.device.DeviceFactory;

public final class Font {
   public static final int STYLE_PLAIN = 0;
   public static final int STYLE_BOLD = 1;
   public static final int STYLE_ITALIC = 2;
   public static final int STYLE_UNDERLINED = 4;
   public static final int SIZE_SMALL = 8;
   public static final int SIZE_MEDIUM = 0;
   public static final int SIZE_LARGE = 16;
   public static final int FACE_SYSTEM = 0;
   public static final int FACE_MONOSPACE = 32;
   public static final int FACE_PROPORTIONAL = 64;
   public static final int FONT_STATIC_TEXT = 0;
   public static final int FONT_INPUT_TEXT = 1;
   private static final Font DEFAULT_FONT = new Font(0, 0, 0);
   private static Font[] fontsBySpecifier;
   private static Hashtable fonts;
   private int face;
   private int style;
   private int size;
   private int baselinePosition = -1;
   private int height = -1;

   private Font(int var1, int var2, int var3) {
      if (var1 != 0 && var1 != 32 && var1 != 64) {
         throw new IllegalArgumentException();
      } else if (!this.isPlain() && !this.isBold() && !this.isItalic() && !this.isUnderlined()) {
         throw new IllegalArgumentException();
      } else if (var3 != 8 && var3 != 0 && var3 != 16) {
         throw new IllegalArgumentException();
      } else {
         this.face = var1;
         this.style = var2;
         this.size = var3;
      }
   }

   public static Font getDefaultFont() {
      return DEFAULT_FONT;
   }

   public static Font getFont(int var0) {
      if (var0 != 1 && var0 != 0) {
         throw new IllegalArgumentException("Bad specifier");
      } else {
         return fontsBySpecifier[var0];
      }
   }

   public static Font getFont(int var0, int var1, int var2) {
      Integer var3 = new Integer(var1 + var2 + var0);
      Font var4;
      if ((var4 = (Font)fonts.get(var3)) == null) {
         var4 = new Font(var0, var1, var2);
         fonts.put(var3, var4);
      }

      return var4;
   }

   public final int getStyle() {
      return this.style;
   }

   public final int getSize() {
      return this.size;
   }

   public final int getFace() {
      return this.face;
   }

   public final boolean isPlain() {
      return this.style == 0;
   }

   public final boolean isBold() {
      return (this.style & 1) != 0;
   }

   public final boolean isItalic() {
      return (this.style & 2) != 0;
   }

   public final boolean isUnderlined() {
      return (this.style & 4) != 0;
   }

   public final int getHeight() {
      if (this.height == -1) {
         this.height = DeviceFactory.getDevice().getFontManager().getHeight(this);
      }

      return this.height;
   }

   public final int getBaselinePosition() {
      if (this.baselinePosition == -1) {
         this.baselinePosition = DeviceFactory.getDevice().getFontManager().getBaselinePosition(this);
      }

      return this.baselinePosition;
   }

   public final int charWidth(char var1) {
      return DeviceFactory.getDevice().getFontManager().charWidth(this, var1);
   }

   public final int charsWidth(char[] var1, int var2, int var3) {
      return DeviceFactory.getDevice().getFontManager().charsWidth(this, var1, var2, var3);
   }

   public final int stringWidth(String var1) {
      return DeviceFactory.getDevice().getFontManager().stringWidth(this, var1);
   }

   public final int substringWidth(String var1, int var2, int var3) {
      return this.stringWidth(var1.substring(var2, var2 + var3));
   }

   public final int hashCode() {
      return this.style + this.size + this.face;
   }

   static {
      fontsBySpecifier = new Font[]{DEFAULT_FONT, DEFAULT_FONT};
      fonts = new Hashtable();
   }
}
