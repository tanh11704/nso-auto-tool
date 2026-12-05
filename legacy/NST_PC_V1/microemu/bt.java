import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bt implements PrivilegedExceptionAction {
   private final String a;
   private final boolean b;
   private final FileSystemFileConnection c;

   public bt(FileSystemFileConnection var1, String var2, boolean var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   public final Object run() {
      return FileSystemFileConnection.a(this.c, this.a, this.b);
   }
}
