package org.microemu.app.ui.swing.logconsole;

import java.awt.Rectangle;
import javax.swing.text.DefaultCaret;

public class LogTextCaret extends DefaultCaret {
   private boolean a = true;

   protected void adjustVisibility(Rectangle var1) {
      if (this.a) {
         super.adjustVisibility(var1);
      }

   }

   public void setVisibilityAdjustment(boolean var1) {
      this.a = var1;
   }
}
