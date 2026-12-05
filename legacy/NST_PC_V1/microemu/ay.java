import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

public final class ay implements PrivilegedExceptionAction {
   private final String a;
   private final MIDletClassLoader b;

   public ay(MIDletClassLoader var1, String var2) {
      this.b = var1;
      this.a = var2;
   }

   public final Object run() {
      return this.b.getResourceAsStream(MIDletClassLoader.getClassResourceName(this.a));
   }
}
