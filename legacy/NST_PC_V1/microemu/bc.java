import java.io.File;
import java.io.FilenameFilter;
import org.microemu.app.util.FileRecordStoreManager;

public final class bc implements FilenameFilter {
   public bc(FileRecordStoreManager var1) {
   }

   public final boolean accept(File var1, String var2) {
      return var2.endsWith(".rs");
   }
}
