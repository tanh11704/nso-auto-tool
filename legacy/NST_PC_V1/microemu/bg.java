import java.io.File;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.util.RecordStoreImpl;

public final class bg implements PrivilegedExceptionAction {
   private final File a;
   private final RecordStoreImpl b;
   private final FileRecordStoreManager c;

   public bg(FileRecordStoreManager var1, File var2, RecordStoreImpl var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   public final Object run() {
      FileRecordStoreManager.a(this.c, this.a, this.b);
      return null;
   }
}
