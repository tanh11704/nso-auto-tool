import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.ImplFactory;

public final class bY implements PrivilegedExceptionAction {
   private final Class a;

   public bY(ImplFactory var1, Class var2) {
      this.a = var2;
   }

   public final Object run() {
      return this.a.newInstance();
   }
}
