import java.security.PrivilegedExceptionAction;

public final class bi implements PrivilegedExceptionAction {
   private final String a;

   public bi(String var1) {
      this.a = var1;
   }

   public final Object run() {
      return System.getProperty(this.a);
   }
}
