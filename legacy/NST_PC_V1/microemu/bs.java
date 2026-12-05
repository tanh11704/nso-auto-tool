import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bs implements PrivilegedExceptionAction {
   private final FileSystemFileConnection a;

   public bs(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      if (!FileSystemFileConnection.d(this.a).mkdir()) {
         throw new IOException("Can't create directory " + FileSystemFileConnection.d(this.a).getAbsolutePath());
      } else {
         return null;
      }
   }
}
