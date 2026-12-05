import java.io.File;
import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bq implements PrivilegedAction {
   private final FileSystemFileConnection a;

   public bq(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      FileSystemFileConnection.a(this.a, FileSystemFileConnection.getRoot(FileSystemFileConnection.a(this.a)));
      FileSystemFileConnection.b(this.a, new File(FileSystemFileConnection.b(this.a), FileSystemFileConnection.c(this.a)));
      FileSystemFileConnection.a(this.a, FileSystemFileConnection.d(this.a).isDirectory());
      return null;
   }
}
