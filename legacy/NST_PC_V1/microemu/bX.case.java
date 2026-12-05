import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.ImplFactory;

public final class bX implements PrivilegedExceptionAction {
   private final String a;

   public bX(ImplFactory var1, String var2) {
      this.a = var2;
   }

   public final Object run() {
      Class var1 = (ImplFactory.a == null ? (ImplFactory.a = ImplFactory.a("org.microemu.microedition.ImplFactory")) : ImplFactory.a).getClassLoader().loadClass(this.a);

      try {
         var1.getConstructor((Class[])null);
      } catch (NoSuchMethodException var2) {
         throw new InstantiationException("No default constructor in class " + this.a);
      }

      return var1.newInstance();
   }
}
