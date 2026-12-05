import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import org.microemu.RecordStoreManager;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.RecordStoreChangePanel;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.log.Logger;
import org.microemu.util.MemoryRecordStoreManager;

public final class aC implements ActionListener {
   private final RecordStoreManagerDialog a;

   public aC(RecordStoreManagerDialog var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      if (RecordStoreManagerDialog.a(this.a) == null) {
         RecordStoreManagerDialog.a(this.a, new RecordStoreChangePanel(RecordStoreManagerDialog.b(this.a)));
      }

      String var4;
      if (SwingDialogWindow.show(this.a, "Change Record Store...", RecordStoreManagerDialog.a(this.a), true) && !(var4 = RecordStoreManagerDialog.a(this.a).getSelectedRecordStoreName()).equals(RecordStoreManagerDialog.b(this.a).getRecordStoreManager().getName()) && JOptionPane.showConfirmDialog(this.a, "Changing record store type requires MIDlet restart. \nDo you want to proceed? All MIDlet data will be lost.", "Question?", 0, 3) == 0) {
         for(int var2 = RecordStoreManagerDialog.c(this.a).getRowCount() - 1; var2 >= 0; --var2) {
            RecordStoreManagerDialog.c(this.a).removeRow(var2);
         }

         Object var5;
         if (var4.equals("File record store")) {
            var5 = new FileRecordStoreManager();
         } else {
            var5 = new MemoryRecordStoreManager();
         }

         RecordStoreManagerDialog.b(this.a).setRecordStoreManager((RecordStoreManager)var5);
         Config.setRecordStoreManagerClassName(var5.getClass().getName());
         this.a.refresh();

         try {
            RecordStoreManagerDialog.b(this.a).initMIDlet(true);
            return;
         } catch (Exception var3) {
            Logger.error((Throwable)var3);
         }
      }

   }
}
