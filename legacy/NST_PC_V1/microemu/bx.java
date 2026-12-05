import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import org.microemu.cldc.file.FileSystemFileConnection;

final class bx extends FileOutputStream {
   private final bw a;

   bx(bw var1, File var2, boolean var3) {
      super(var2, var3);
      this.a = var1;
   }

   public final void close() {
      FileSystemFileConnection.a((FileSystemFileConnection)bw.a(this.a), (OutputStream)null);
      super.close();
   }
}
