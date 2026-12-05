package org.microemu.device.ui;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;

public interface ListUI extends DisplayableUI {
   int append(String var1, Image var2);

   int getSelectedIndex();

   String getString(int var1);

   void setSelectCommand(Command var1);
}
