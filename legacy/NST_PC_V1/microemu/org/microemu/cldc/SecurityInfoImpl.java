package org.microemu.cldc;

import javax.microedition.io.SecurityInfo;
import javax.microedition.pki.Certificate;
import org.microemu.log.Logger;

public class SecurityInfoImpl implements SecurityInfo {
   private String a;
   private String b;
   private Certificate c;

   public SecurityInfoImpl(String var1, String var2, Certificate var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public String getCipherSuite() {
      return this.a;
   }

   public String getProtocolName() {
      if (this.b.startsWith("TLS")) {
         return "TLS";
      } else if (this.b.startsWith("SSL")) {
         return "SSL";
      } else {
         try {
            throw new RuntimeException();
         } catch (RuntimeException var2) {
            Logger.error((Throwable)var2);
            throw var2;
         }
      }
   }

   public String getProtocolVersion() {
      if (this.b.startsWith("TLS")) {
         return "3.1";
      } else if (this.getProtocolName().equals("SSL")) {
         return "3.0";
      } else {
         try {
            throw new RuntimeException();
         } catch (RuntimeException var2) {
            Logger.error((Throwable)var2);
            throw var2;
         }
      }
   }

   public Certificate getServerCertificate() {
      return this.c;
   }
}
