import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public abstract class bL implements PrivilegedAction {
   private bL(FileSystemFileConnection var1) {
   }

   public Object run() {
      return new Boolean(this.a());
   }

   abstract boolean a();

   bL(FileSystemFileConnection var1, byte var2) {
      this(var1);
   }
}
