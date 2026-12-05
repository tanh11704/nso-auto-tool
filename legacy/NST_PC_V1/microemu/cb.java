import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.io.ConnectorImpl;

public final class cb implements PrivilegedExceptionAction {
   private final String a;
   private final int b;
   private final boolean c;
   private final ConnectorImpl d;

   public cb(ConnectorImpl var1, String var2, int var3, boolean var4) {
      this.d = var1;
      this.a = var2;
      this.b = var3;
      this.c = var4;
   }

   public final Object run() {
      return !ConnectorImpl.debugConnectionInvocations && !ConnectorImpl.a(this.d) ? ConnectorImpl.a(this.d, this.a, this.b, this.c) : ConnectorImpl.a(this.d, this.a, this.b, this.c, ConnectorImpl.a(this.d));
   }
}
