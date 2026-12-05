import java.io.IOException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bA implements PrivilegedExceptionAction {
   private final Method a;
   private final FileSystemFileConnection b;

   public bA(FileSystemFileConnection var1, Method var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      try {
         return this.a.invoke(FileSystemFileConnection.d(this.b));
      } catch (Exception var2) {
         throw new IOException(var2.getCause().getMessage());
      }
   }
}
