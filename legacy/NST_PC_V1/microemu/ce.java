import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import org.microemu.util.RecordEnumerationImpl;

public final class ce implements RecordListener {
   private final RecordEnumerationImpl a;

   public ce(RecordEnumerationImpl var1) {
      this.a = var1;
   }

   public final void recordAdded(RecordStore var1, int var2) {
      this.a.rebuild();
   }

   public final void recordChanged(RecordStore var1, int var2) {
      this.a.rebuild();
   }

   public final void recordDeleted(RecordStore var1, int var2) {
      this.a.rebuild();
   }
}
