package org.microemu.device.impl;

import java.net.URL;
import org.microemu.device.FontManager;

public interface FontManagerImpl extends FontManager {
   void setAntialiasing(boolean var1);

   void setFont(String var1, String var2, String var3, Font var4);

   Font createSystemFont(String var1, String var2, int var3, boolean var4);

   Font createTrueTypeFont(URL var1, String var2, int var3, boolean var4);
}
