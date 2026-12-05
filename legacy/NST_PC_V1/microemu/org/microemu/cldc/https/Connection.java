package org.microemu.cldc.https;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.microedition.io.HttpsConnection;
import javax.microedition.io.SecurityInfo;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.microemu.cldc.CertificateImpl;
import org.microemu.cldc.SecurityInfoImpl;
import org.microemu.log.Logger;

public class Connection extends org.microemu.cldc.http.Connection implements HttpsConnection {
   private SSLContext a;
   private SecurityInfo b;

   public Connection() {
      try {
         this.a = SSLContext.getInstance("SSL");
      } catch (NoSuchAlgorithmException var2) {
         Logger.error((Throwable)var2);
      }

      this.b = null;
   }

   public SecurityInfo getSecurityInfo() {
      if (this.b == null) {
         if (this.cn == null) {
            throw new IOException();
         }

         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         HttpsURLConnection var1;
         Certificate[] var2;
         if ((var2 = (var1 = (HttpsURLConnection)this.cn).getServerCertificates()).length == 0) {
            throw new IOException();
         }

         this.b = new SecurityInfoImpl(var1.getCipherSuite(), this.a.getProtocol(), new CertificateImpl((X509Certificate)var2[0]));
      }

      return this.b;
   }

   public String getProtocol() {
      return "https";
   }

   public int getPort() {
      if (this.cn == null) {
         return -1;
      } else {
         int var1;
         return (var1 = this.cn.getURL().getPort()) == -1 ? 443 : var1;
      }
   }
}
