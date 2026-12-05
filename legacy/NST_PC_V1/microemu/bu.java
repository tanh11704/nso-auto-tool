import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bu implements PrivilegedExceptionAction {
   private final FileSystemFileConnection a;

   public bu(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      return new bv(this, FileSystemFileConnection.d(this.a));
   }

   static FileSystemFileConnection a(bu var0) {
      return var0.a;
   }
}
