package org.microemu.device.ui;

public interface TextBoxUI extends DisplayableUI {
   int getCaretPosition();

   String getString();

   void setString(String var1);
}
