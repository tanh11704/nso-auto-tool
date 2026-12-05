package org.microemu.device.impl;

import javax.microedition.lcdui.Command;

public interface SoftButton {
   int TYPE_COMMAND = 1;
   int TYPE_ICON = 2;

   String getName();

   int getType();

   Command getCommand();

   void setCommand(Command var1);

   boolean isVisible();

   void setVisible(boolean var1);

   boolean isPressed();

   void setPressed(boolean var1);

   Rectangle getPaintable();

   boolean preferredCommandType(Command var1);
}
