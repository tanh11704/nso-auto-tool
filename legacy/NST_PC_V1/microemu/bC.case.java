import java.io.RandomAccessFile;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bC implements PrivilegedExceptionAction {
   private final long a;
   private final FileSystemFileConnection b;

   public bC(FileSystemFileConnection var1, long var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      RandomAccessFile var1 = new RandomAccessFile(FileSystemFileConnection.d(this.b), "rw");

      try {
         var1.setLength(this.a);
      } finally {
         var1.close();
      }

      return null;
   }
}
