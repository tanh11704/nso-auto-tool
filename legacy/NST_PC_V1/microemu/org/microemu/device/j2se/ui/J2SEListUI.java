package org.microemu.device.j2se.ui;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.ListUI;

public class J2SEListUI extends DisplayableImplUI implements ListUI {
   public J2SEListUI(List var1) {
      super(var1);
   }

   public int append(String var1, Image var2) {
      return -1;
   }

   public void setSelectCommand(Command var1) {
   }

   public int getSelectedIndex() {
      return 0;
   }

   public String getString(int var1) {
      return null;
   }
}
