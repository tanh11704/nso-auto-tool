import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

public final class be implements PrivilegedExceptionAction {
   private final FileRecordStoreManager a;

   public be(FileRecordStoreManager var1) {
      this.a = var1;
   }

   public final Object run() {
      return this.a.getSuiteFolder().list(FileRecordStoreManager.a(this.a));
   }
}
