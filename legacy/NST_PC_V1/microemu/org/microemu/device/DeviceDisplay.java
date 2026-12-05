package org.microemu.device;

import java.io.InputStream;
import javax.microedition.lcdui.Image;

public interface DeviceDisplay {
   MutableImage getDisplayImage();

   int getWidth();

   int getHeight();

   int getFullWidth();

   int getFullHeight();

   boolean isColor();

   boolean isFullScreenMode();

   int numAlphaLevels();

   int numColors();

   void repaint(int var1, int var2, int var3, int var4);

   void setScrollDown(boolean var1);

   void setScrollUp(boolean var1);

   Image createImage(int var1, int var2);

   Image createImage(String var1);

   Image createImage(Image var1);

   Image createImage(byte[] var1, int var2, int var3);

   Image createImage(InputStream var1);

   Image createRGBImage(int[] var1, int var2, int var3, boolean var4);

   Image createImage(Image var1, int var2, int var3, int var4, int var5, int var6);
}
