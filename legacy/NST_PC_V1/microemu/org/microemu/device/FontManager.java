package org.microemu.device;

import javax.microedition.lcdui.Font;

public interface FontManager {
   void init();

   int charWidth(Font var1, char var2);

   int charsWidth(Font var1, char[] var2, int var3, int var4);

   int getBaselinePosition(Font var1);

   int getHeight(Font var1);

   int stringWidth(Font var1, String var2);
}
