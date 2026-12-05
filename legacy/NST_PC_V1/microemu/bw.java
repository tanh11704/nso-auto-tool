import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bw implements PrivilegedExceptionAction {
   private final boolean a;
   private final FileSystemFileConnection b;

   public bw(FileSystemFileConnection var1, boolean var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      return new bx(this, FileSystemFileConnection.d(this.b), this.a);
   }

   static FileSystemFileConnection a(bw var0) {
      return var0.b;
   }
}
