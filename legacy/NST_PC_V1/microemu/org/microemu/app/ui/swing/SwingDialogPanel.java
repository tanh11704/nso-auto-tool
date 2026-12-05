package org.microemu.app.ui.swing;

import javax.swing.JButton;
import javax.swing.JPanel;

public class SwingDialogPanel extends JPanel {
   public JButton btOk = new JButton("OK");
   public JButton btCancel = new JButton("Cancel");
   public boolean a;
   public boolean b;

   public boolean check(boolean var1) {
      return true;
   }

   public void hideNotify() {
   }

   protected void showNotify() {
   }

   protected JButton getExtraButton() {
      return null;
   }

   public boolean isExtraButtonPressed() {
      return this.b;
   }
}
