package org.microemu.app.util;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.StringTokenizer;
import java.util.Vector;
import org.microemu.log.Logger;

public class MidletURLReference implements XMLItem {
   private String a;
   private String b;

   public MidletURLReference() {
   }

   public MidletURLReference(String var1, String var2) {
      this.a = var1;
      this.b = var2;
   }

   public boolean equals(Object var1) {
      return !(var1 instanceof MidletURLReference) ? false : ((MidletURLReference)var1).b.equals(this.b);
   }

   public String toString() {
      URL var1;
      try {
         var1 = new URL(this.b);
      } catch (MalformedURLException var5) {
         Logger.error((Throwable)var5);
         return this.b;
      }

      StringBuffer var2 = new StringBuffer();
      String var3;
      if (!(var3 = var1.getProtocol()).equals("file") && !var3.startsWith("http")) {
         var2.append(this.b);
      } else {
         var2.append(var3).append("://");
         if (var1.getHost() != null) {
            var2.append(var1.getHost());
         }

         Vector var6 = new Vector();
         StringTokenizer var4 = new StringTokenizer(var1.getPath(), "/");

         while(var4.hasMoreTokens()) {
            var6.add(var4.nextToken());
         }

         if (var6.size() > 3) {
            var2.append("/");
            var2.append(var6.get(0));
            var2.append("/...").append("/");
            var2.append(var6.get(var6.size() - 2));
            var2.append("/");
            var2.append(var6.get(var6.size() - 1));
         } else {
            var2.append(var1.getPath());
         }
      }

      if (this.a != null) {
         var2.append(" - ");
         var2.append(this.a);
      }

      return var2.toString();
   }

   public void read(.G var1) {
      this.a = var1.c("name", "");
      this.b = var1.c("url", "");
   }

   public void save(.G var1) {
      var1.b.removeAllElements();
      var1.a("name", this.a);
      var1.a("url", this.b);
   }

   public String getName() {
      return this.a;
   }

   public String getUrl() {
      return this.b;
   }
}
