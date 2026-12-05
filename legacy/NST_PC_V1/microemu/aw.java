import java.net.URL;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

public final class aw implements PrivilegedExceptionAction {
   private final String a;
   private final MIDletClassLoader b;

   public aw(MIDletClassLoader var1, String var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      URL var1;
      if ((var1 = this.b.findResource(this.a)) == null && MIDletClassLoader.a(this.b) && this.b.getParent() != null) {
         var1 = this.b.getParent().getResource(this.a);
      }

      return var1;
   }
}
