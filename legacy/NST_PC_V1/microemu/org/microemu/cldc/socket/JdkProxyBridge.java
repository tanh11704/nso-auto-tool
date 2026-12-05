package org.microemu.cldc.socket;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.Proxy.Type;
import java.util.Collections;
import java.util.List;

public final class JdkProxyBridge extends ProxySelector {
   private static final List DIRECT;
   private static boolean authInstalled;

   private JdkProxyBridge() {
   }

   public static void install() {
      if (System.getProperty("jdk.http.auth.tunneling.disabledSchemes") == null) {
         System.setProperty("jdk.http.auth.tunneling.disabledSchemes", "");
      }

      ProxySelector.setDefault(new JdkProxyBridge());
   }

   public List select(URI var1) {
      installAuthenticatorOnce();
      if (var1 == null) {
         return DIRECT;
      } else {
         String var2 = var1.getScheme();
         boolean var3 = "http".equalsIgnoreCase(var2) || "https".equalsIgnoreCase(var2);
         if (!var3) {
            return DIRECT;
         } else {
            ProxyHolder.Info var4 = ProxyHolder.current(ProxyAcc.detect().acc);
            if (var4 == null) {
               return DIRECT;
            } else {
               Proxy.Type var5 = var4.type == 2 ? Type.HTTP : Type.SOCKS;
               return Collections.singletonList(new Proxy(var5, InetSocketAddress.createUnresolved(var4.host, var4.port)));
            }
         }
      }
   }

   public void connectFailed(URI var1, SocketAddress var2, IOException var3) {
   }

   private static synchronized void installAuthenticatorOnce() {
      if (!authInstalled) {
         authInstalled = true;
         Authenticator.setDefault(new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
               ProxyHolder.Info var1 = ProxyHolder.current(ProxyAcc.detect().acc);
               if (var1 != null && var1.hasAuth()) {
                  if (this.getRequestingPort() != var1.port) {
                     return null;
                  } else {
                     String var2 = this.getRequestingHost();
                     return var2 != null && var2.equalsIgnoreCase(var1.host) ? new PasswordAuthentication(var1.user, (var1.pass == null ? "" : var1.pass).toCharArray()) : null;
                  }
               } else {
                  return null;
               }
            }
         });
      }
   }

   static {
      DIRECT = Collections.singletonList(Proxy.NO_PROXY);
   }
}
