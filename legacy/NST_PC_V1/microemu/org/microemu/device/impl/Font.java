package org.microemu.device.impl;

public interface Font {
   int charWidth(char var1);

   int charsWidth(char[] var1, int var2, int var3);

   int getBaselinePosition();

   int getHeight();

   int stringWidth(String var1);
}
