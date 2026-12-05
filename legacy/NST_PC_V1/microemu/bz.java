import java.io.IOException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class bz implements PrivilegedExceptionAction {
   private final Method a;
   private final Boolean b;
   private final FileSystemFileConnection c;

   public bz(FileSystemFileConnection var1, Method var2, Boolean var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   public final Object run() {
      try {
         this.a.invoke(FileSystemFileConnection.d(this.c), this.b);
      } catch (Exception var2) {
         throw new IOException(var2.getCause().getMessage());
      }

      FileSystemFileConnection.d(this.c).setReadOnly();
      return null;
   }
}
