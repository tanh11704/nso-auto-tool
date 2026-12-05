import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bB implements PrivilegedExceptionAction {
   private final FileSystemFileConnection a;

   public bB(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      FileSystemFileConnection.d(this.a).setReadOnly();
      return null;
   }
}
