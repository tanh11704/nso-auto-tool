import java.util.Comparator;
import org.microemu.util.RecordEnumerationImpl;

public final class cf implements Comparator {
   private final RecordEnumerationImpl a;

   public cf(RecordEnumerationImpl var1) {
      this.a = var1;
   }

   public final int compare(Object var1, Object var2) {
      int var3;
      if ((var3 = RecordEnumerationImpl.a(this.a).compare(((cg)var1).b, ((cg)var2).b)) == 0) {
         return 0;
      } else {
         return var3 == 1 ? 1 : -1;
      }
   }
}
