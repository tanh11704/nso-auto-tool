import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemConnectorImpl;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bp implements PrivilegedExceptionAction {
   private final String a;
   private final FileSystemConnectorImpl b;

   public bp(FileSystemConnectorImpl var1, String var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      return new FileSystemFileConnection(FileSystemConnectorImpl.a(this.b), this.a.substring(7), this.b);
   }
}
