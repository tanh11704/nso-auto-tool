import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;
import org.microemu.cldc.file.FileSystemRegistryImpl;

public final class bM implements PrivilegedAction {
   private final FileSystemRegistryImpl a;

   public bM(FileSystemRegistryImpl var1) {
      this.a = var1;
   }

   public final Object run() {
      return FileSystemFileConnection.a(FileSystemRegistryImpl.a(this.a), FileSystemRegistryImpl.b(this.a));
   }
}
