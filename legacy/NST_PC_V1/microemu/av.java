import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.ExtensionsClassLoader;

public final class av implements PrivilegedExceptionAction {
   private final String a;
   private final ExtensionsClassLoader b;

   public av(ExtensionsClassLoader var1, String var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      return this.b.findResource(this.a);
   }
}
