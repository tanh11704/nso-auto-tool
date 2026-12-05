package javax.microedition.lcdui;

import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;

public class Ticker {
   static int PAINT_TIMEOUT = 250;
   public static int PAINT_MOVE = 5;
   static int PAINT_GAP = 10;
   Ticker instance = null;
   String text;
   public int textPos = 0;
   public int resetTextPosTo = -1;

   public Ticker(String var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.instance = this;
         this.text = var1;
      }
   }

   public String getString() {
      return this.text;
   }

   public void setString(String var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.text = var1;
      }
   }

   int getHeight() {
      return Font.getDefaultFont().getHeight();
   }

   int paintContent(Graphics var1) {
      Font var2 = Font.getDefaultFont();
      synchronized(this.instance) {
         int var4 = var2.stringWidth(this.text) + PAINT_GAP;
         var1.drawString(this.text, this.textPos, 0, 20);
         int var5 = this.textPos + var4;

         for(DisplayAccess var6 = MIDletBridge.getMIDletAccess().getDisplayAccess(); var5 < var6.getCurrent().getWidth(); var5 += var4) {
            var1.drawString(this.text, var5, 0, 20);
         }

         if (this.textPos + var4 < 0) {
            this.resetTextPosTo = this.textPos + var4;
         }
      }

      return var2.getHeight();
   }
}
