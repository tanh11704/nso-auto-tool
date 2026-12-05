import java.io.File;
import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class by implements PrivilegedExceptionAction {
   private final String a;
   private final FileSystemFileConnection b;

   public by(FileSystemFileConnection var1, String var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      File var1 = new File(FileSystemFileConnection.d(this.b).getParentFile(), this.a);
      if (!FileSystemFileConnection.d(this.b).renameTo(var1)) {
         throw new IOException("Unable to rename " + FileSystemFileConnection.d(this.b).getAbsolutePath() + " to " + var1.getAbsolutePath());
      } else {
         return null;
      }
   }
}
