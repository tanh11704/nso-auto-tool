import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import org.microemu.cldc.ssl.Connection;

public final class bN implements X509TrustManager {
   public bN(Connection var1) {
   }

   public final X509Certificate[] getAcceptedIssuers() {
      return null;
   }

   public final void checkClientTrusted(X509Certificate[] var1, String var2) {
   }

   public final void checkServerTrusted(X509Certificate[] var1, String var2) {
   }
}
