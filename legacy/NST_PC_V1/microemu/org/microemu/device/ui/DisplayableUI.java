package org.microemu.device.ui;

import java.util.Vector;
import javax.microedition.lcdui.CommandListener;

public interface DisplayableUI {
   void addCommandUI(CommandUI var1);

   void removeCommandUI(CommandUI var1);

   void setCommandListener(CommandListener var1);

   void hideNotify();

   void showNotify();

   void invalidate();

   Vector getCommandsUI();
}
