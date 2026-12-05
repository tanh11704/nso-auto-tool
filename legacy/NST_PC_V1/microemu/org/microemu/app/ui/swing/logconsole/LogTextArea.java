package org.microemu.app.ui.swing.logconsole;

import javax.swing.JTextArea;
import javax.swing.JViewport;

public class LogTextArea extends JTextArea {
   private LogTextCaret a = new LogTextCaret();

   public LogTextArea(int var1, int var2, int var3) {
      super(var1, var2);
      this.setCaret(this.a);
      this.setEditable(false);
   }

   public void setText(String var1) {
      super.setText(var1);
      this.a.setVisibilityAdjustment(true);
   }

   public void append(String var1) {
      super.append(var1);
      JViewport var2;
      boolean var3 = Math.abs((var2 = (JViewport)this.getParent()).getViewPosition().getY() - (double)(this.getHeight() - var2.getHeight())) < (double)100.0F;
      this.a.setVisibilityAdjustment(var3);
      if (var3) {
         this.setCaretPosition(this.getText().length());
      }

   }
}
