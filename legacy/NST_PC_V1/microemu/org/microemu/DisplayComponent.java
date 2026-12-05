package org.microemu;

import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;

public interface DisplayComponent {
   void addDisplayRepaintListener(DisplayRepaintListener var1);

   void removeDisplayRepaintListener(DisplayRepaintListener var1);

   MutableImage getDisplayImage();

   void repaintRequest(int var1, int var2, int var3, int var4);
}
