package org.microemu.app.ui.swing;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import org.microemu.app.Common;
import org.microemu.app.util.FileRecordStoreManager;

public class RecordStoreChangePanel extends SwingDialogPanel {
   private Common c;
   private JComboBox d = new JComboBox(new String[]{"File record store", "Memory record store"});

   public RecordStoreChangePanel(Common var1) {
      this.c = var1;
      this.add(new JLabel("Record store type:"));
      this.add(this.d);
   }

   protected void showNotify() {
      if (this.c.getRecordStoreManager() instanceof FileRecordStoreManager) {
         this.d.setSelectedIndex(0);
      } else {
         this.d.setSelectedIndex(1);
      }
   }

   public String getSelectedRecordStoreName() {
      return (String)this.d.getSelectedItem();
   }
}
