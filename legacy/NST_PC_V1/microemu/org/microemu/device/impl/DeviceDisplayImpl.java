package org.microemu.device.impl;

import java.net.URL;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import org.microemu.device.DeviceDisplay;

public interface DeviceDisplayImpl extends DeviceDisplay {
   Image createSystemImage(URL var1);

   Button createButton(int var1, String var2, Shape var3, int var4, String var5, String var6, Hashtable var7, boolean var8);

   SoftButton createSoftButton(int var1, String var2, Shape var3, int var4, String var5, Rectangle var6, String var7, Vector var8, javax.microedition.lcdui.Font var9);

   SoftButton createSoftButton(int var1, String var2, Rectangle var3, Image var4, Image var5);

   void setNumColors(int var1);

   void setIsColor(boolean var1);

   void setNumAlphaLevels(int var1);

   void setBackgroundColor(Color var1);

   void setForegroundColor(Color var1);

   void setDisplayRectangle(Rectangle var1);

   void setDisplayPaintable(Rectangle var1);

   void setMode123Image(PositionedImage var1);

   void setModeAbcLowerImage(PositionedImage var1);

   void setModeAbcUpperImage(PositionedImage var1);

   boolean isResizable();

   void setResizable(boolean var1);
}
