package org.microemu.app.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Hashtable;

public class ResURLConnection extends URLConnection {
   private Hashtable a;

   protected ResURLConnection(URL var1, Hashtable var2) {
      super(var1);
      this.a = var2;
   }

   public void connect() {
   }

   public InputStream getInputStream() {
      String var1;
      int var2;
      if ((var2 = (var1 = this.url.toString()).indexOf("res:")) == -1) {
         throw new IOException();
      } else {
         var1 = var1.substring(var2 + 4);
         byte[] var4;
         if ((var4 = (byte[])this.a.get(var1)) == null) {
            throw new IOException();
         } else {
            return new ByteArrayInputStream(var4);
         }
      }
   }
}
