package org.microemu.app.ui.swing;

import javax.swing.JTextField;

public class MIDletUrlPanel extends SwingDialogPanel {
   private JTextField c = new JTextField(50);

   public MIDletUrlPanel() {
      this.add(this.c);
   }

   public String getText() {
      return this.c.getText();
   }

   protected void showNotify() {
      this.c.setText("");
   }
}
