package org.microemu.app.ui.swing;

import java.awt.event.ActionEvent;

public class JMRUMenu$MRUActionEvent extends ActionEvent {
   private Object a;

   public JMRUMenu$MRUActionEvent(Object var1, ActionEvent var2) {
      super(var2.getSource(), var2.getID(), var2.getActionCommand(), var2.getWhen(), var2.getModifiers());
      this.a = var1;
   }

   public Object getSourceMRU() {
      return this.a;
   }
}
