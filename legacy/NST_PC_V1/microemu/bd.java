import java.io.File;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

public final class bd implements PrivilegedExceptionAction {
   private final File a;
   private final String b;
   private final FileRecordStoreManager c;

   public bd(FileRecordStoreManager var1, File var2, String var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   public final Object run() {
      this.a.delete();
      this.c.fireRecordStoreListener(10, this.b);
      return null;
   }
}
