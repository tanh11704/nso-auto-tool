import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.io.ConnectionInvocationHandler;

public final class ca implements PrivilegedExceptionAction {
   private final Method a;
   private final Object[] b;
   private final ConnectionInvocationHandler c;

   public ca(ConnectionInvocationHandler var1, Method var2, Object[] var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   public final Object run() {
      return this.a.invoke(ConnectionInvocationHandler.a(this.c), this.b);
   }
}
