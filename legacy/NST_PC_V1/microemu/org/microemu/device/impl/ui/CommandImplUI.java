package org.microemu.device.impl.ui;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;
import org.microemu.device.ui.CommandUI;

public class CommandImplUI implements CommandUI {
   private Command a;

   public CommandImplUI(Command var1) {
      this.a = var1;
   }

   public Command getCommand() {
      return this.a;
   }

   public void setImage(Image var1) {
   }
}
