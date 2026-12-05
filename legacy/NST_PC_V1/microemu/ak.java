import java.net.Authenticator;
import java.net.PasswordAuthentication;

public final class ak extends Authenticator {
   // $FF: synthetic field
   private String[] a;

   public ak(String[] var1) {
      this.a = var1;
      super();
   }

   protected final PasswordAuthentication getPasswordAuthentication() {
      return new PasswordAuthentication(this.a[2], this.a[3].toCharArray());
   }
}
