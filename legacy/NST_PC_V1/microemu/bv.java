import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import org.microemu.cldc.file.FileSystemFileConnection;

final class bv extends FileInputStream {
   private final bu a;

   bv(bu var1, File var2) {
      super(var2);
      this.a = var1;
   }

   public final void close() {
      FileSystemFileConnection.a((FileSystemFileConnection)bu.a(this.a), (InputStream)null);
      super.close();
   }
}
