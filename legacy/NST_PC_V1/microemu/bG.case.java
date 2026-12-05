import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bG implements PrivilegedExceptionAction {
   private final FileSystemFileConnection a;

   public bG(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      if (!FileSystemFileConnection.d(this.a).delete()) {
         throw new IOException("Unable to delete " + FileSystemFileConnection.d(this.a).getAbsolutePath());
      } else {
         return null;
      }
   }
}
