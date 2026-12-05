package org.microemu.app.ui.swing;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import org.microemu.app.util.MRUListListener;

public class JMRUMenu extends JMenu implements MRUListListener {
   private static Class a;

   public JMRUMenu(String var1) {
      super(var1);
   }

   public void listItemChanged(Object var1) {
      String var2 = var1.toString();

      for(int var3 = 0; var3 < this.getItemCount(); ++var3) {
         if (this.getItem(var3).getText().equals(var2)) {
            this.remove(var3);
            break;
         }
      }

      .aB var5 = new .aB(this, var2, var1);
      JMenuItem var4 = new JMenuItem(var5);
      this.insert(var4, 0);
   }

   public void fireActionPerformed(ActionEvent var1) {
      Object[] var2;
      for(int var3 = (var2 = this.listenerList.getListenerList()).length - 2; var3 >= 0; var3 -= 2) {
         if (var2[var3] == (a == null ? (a = a("java.awt.event.ActionListener")) : a)) {
            ((ActionListener)var2[var3 + 1]).actionPerformed(var1);
         }
      }

   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
