package org.microemu.device.j2se.ui;

import javax.microedition.lcdui.TextBox;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.TextBoxUI;

public class J2SETextBoxUI extends DisplayableImplUI implements TextBoxUI {
   private String a;

   public J2SETextBoxUI(TextBox var1) {
      super(var1);
   }

   public int getCaretPosition() {
      return -1;
   }

   public String getString() {
      return this.a;
   }

   public void setString(String var1) {
      this.a = var1;
   }
}
