package org.microemu.cldc.ssl;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.microedition.io.SecureConnection;
import javax.microedition.io.SecurityInfo;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.microemu.cldc.CertificateImpl;
import org.microemu.cldc.ClosedConnection;
import org.microemu.cldc.SecurityInfoImpl;
import org.microemu.cldc.socket.SocketConnection;

public class Connection extends SocketConnection implements SecureConnection, ClosedConnection {
   private SecurityInfo a = null;

   public javax.microedition.io.Connection open(String var1) {
      if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
         throw new IOException("No network");
      } else {
         int var2 = var1.lastIndexOf(58);
         int var3 = Integer.parseInt(var1.substring(var2 + 1));
         var1 = var1.substring(6, var2);
         TrustManager[] var8 = new TrustManager[]{new .bN(this)};

         try {
            SSLContext var4;
            (var4 = SSLContext.getInstance("SSL")).init((KeyManager[])null, var8, new SecureRandom());
            SSLSocketFactory var9 = var4.getSocketFactory();
            this.socket = var9.createSocket(var1, var3);
            return this;
         } catch (NoSuchAlgorithmException var5) {
            throw new IOException(var5.toString());
         } catch (KeyManagementException var6) {
            throw new IOException(var6.toString());
         }
      }
   }

   public void close() {
      this.socket.close();
   }

   public SecurityInfo getSecurityInfo() {
      if (this.a == null) {
         SSLSession var1;
         Certificate[] var2;
         if ((var2 = (var1 = ((SSLSocket)this.socket).getSession()).getPeerCertificates()).length == 0) {
            throw new IOException();
         }

         this.a = new SecurityInfoImpl(var1.getCipherSuite(), var1.getProtocol(), new CertificateImpl((X509Certificate)var2[0]));
      }

      return this.a;
   }
}
