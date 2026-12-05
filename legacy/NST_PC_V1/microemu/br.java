import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class br implements PrivilegedAction {
   private final FileSystemFileConnection a;

   public br(FileSystemFileConnection var1) {
      this.a = var1;
   }

   public final Object run() {
      return new Long(FileSystemFileConnection.d(this.a).lastModified());
   }
}
