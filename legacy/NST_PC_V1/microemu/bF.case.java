import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bF implements PrivilegedExceptionAction {
   private final FileSystemFileConnection a;

   public bF(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      if (!FileSystemFileConnection.d(this.a).createNewFile()) {
         throw new IOException("File already exists  " + FileSystemFileConnection.d(this.a).getAbsolutePath());
      } else {
         return null;
      }
   }
}
