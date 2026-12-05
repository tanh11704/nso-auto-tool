package org.microemu.app.util;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Hashtable;

public class ResURLStreamHandler extends URLStreamHandler {
   private Hashtable a;

   public ResURLStreamHandler(Hashtable var1) {
      this.a = var1;
   }

   protected URLConnection openConnection(URL var1) {
      return new ResURLConnection(var1, this.a);
   }
}
