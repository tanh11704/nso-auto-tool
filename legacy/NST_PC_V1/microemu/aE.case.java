import java.util.Date;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreNotOpenException;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.util.ExtendedRecordListener;

public final class aE implements ExtendedRecordListener {
   private final RecordStoreManagerDialog a;

   public aE(RecordStoreManagerDialog var1) {
      this.a = var1;
   }

   public final void recordEvent(int var1, long var2, RecordStore var4, int var5) {
      String var6 = null;
      switch (var1) {
         case 1:
            var6 = "added";
            break;
         case 2:
            var6 = "read";
            break;
         case 3:
            var6 = "changed";
            break;
         case 4:
            var6 = "deleted";
      }

      try {
         RecordStoreManagerDialog.c(this.a).addRow(new Object[]{RecordStoreManagerDialog.d(this.a).format(new Date(var2)), "record " + var6, var4.getName(), "recordId = " + var5});
      } catch (RecordStoreNotOpenException var7) {
         var7.printStackTrace();
      }

      RecordStoreManagerDialog.e(this.a).scrollRectToVisible(RecordStoreManagerDialog.e(this.a).getCellRect(RecordStoreManagerDialog.c(this.a).getRowCount() - 1, 0, true));
   }

   public final void recordStoreEvent(int var1, long var2, String var4) {
      String var5 = null;
      switch (var1) {
         case 8:
            var5 = "opened";
            break;
         case 9:
            var5 = "closed";
            break;
         case 10:
            var5 = "deleted";
      }

      RecordStoreManagerDialog.c(this.a).addRow(new Object[]{RecordStoreManagerDialog.d(this.a).format(new Date(var2)), "store " + var5, var4, null});
      RecordStoreManagerDialog.e(this.a).scrollRectToVisible(RecordStoreManagerDialog.e(this.a).getCellRect(RecordStoreManagerDialog.c(this.a).getRowCount() - 1, 0, true));
   }

   public final void recordAdded(RecordStore var1, int var2) {
   }

   public final void recordChanged(RecordStore var1, int var2) {
   }

   public final void recordDeleted(RecordStore var1, int var2) {
   }
}
