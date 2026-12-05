import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bH implements PrivilegedExceptionAction {
   private final boolean a;
   private final FileSystemFileConnection b;

   public bH(FileSystemFileConnection var1, boolean var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      if (!FileSystemFileConnection.d(this.b).isDirectory()) {
         throw new IOException("Not a directory " + FileSystemFileConnection.d(this.b).getAbsolutePath());
      } else {
         return new Long(FileSystemFileConnection.a(FileSystemFileConnection.d(this.b), this.a));
      }
   }
}
