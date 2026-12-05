import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bJ implements PrivilegedExceptionAction {
   private final FileSystemFileConnection a;

   public bJ(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      return new Long(FileSystemFileConnection.d(this.a).length());
   }
}
