import java.net.URL;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

public final class ax implements PrivilegedExceptionAction {
   private final URL a;

   public ax(MIDletClassLoader var1, URL var2) {
      this.a = var2;
   }

   public final Object run() {
      return this.a.openStream();
   }
}
