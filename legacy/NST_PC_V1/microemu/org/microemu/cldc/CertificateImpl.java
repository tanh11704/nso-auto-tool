package org.microemu.cldc;

import java.security.cert.X509Certificate;
import javax.microedition.pki.Certificate;

public class CertificateImpl implements Certificate {
   private X509Certificate a;

   public CertificateImpl(X509Certificate var1) {
      this.a = var1;
   }

   public String getIssuer() {
      return this.a.getIssuerDN().getName();
   }

   public long getNotAfter() {
      return this.a.getNotAfter().getTime();
   }

   public long getNotBefore() {
      return this.a.getNotBefore().getTime();
   }

   public String getSerialNumber() {
      return this.a.getSerialNumber().toString();
   }

   public String getSigAlgName() {
      return this.a.getSigAlgName();
   }

   public String getSubject() {
      return this.a.getSubjectDN().getName();
   }

   public String getType() {
      return this.a.getType();
   }

   public String getVersion() {
      return Integer.toString(this.a.getVersion());
   }
}
