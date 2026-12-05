import java.io.File;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

public final class bf implements PrivilegedExceptionAction {
   private final File a;
   private final FileRecordStoreManager b;

   public bf(FileRecordStoreManager var1, File var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      return FileRecordStoreManager.a(this.b, this.a);
   }
}
