package org.microemu.app.util;

import java.io.InputStream;
import org.microemu.log.Logger;
import org.microemu.util.ThreadUtils;

public class MIDletResourceLoader {
   public static boolean traceResourceLoading = false;
   public static ClassLoader classLoader;
   private static final String a;
   private static Class b;

   public static InputStream getResourceAsStream(Class var0, String var1) {
      if (traceResourceLoading) {
         Logger.debug("Loading MIDlet resource", var1);
      }

      if (classLoader != var0.getClassLoader()) {
         ThreadUtils.getCallLocation(a);
      }

      var1 = var1;
      var0 = var0;
      if (var1 != null) {
         if (var1.startsWith("/")) {
            var1 = var1.substring(1);
         } else {
            while(var0.isArray()) {
               var0 = var0.getComponentType();
            }

            int var2;
            String var4;
            if ((var2 = (var4 = var0.getName()).lastIndexOf(46)) != -1) {
               var1 = var4.substring(0, var2).replace('.', '/') + "/" + var1;
            }
         }
      }

      InputStream var5;
      if ((var5 = classLoader.getResourceAsStream(var1)) == null) {
         Logger.debug("Resource not found ", var1);
         return null;
      } else {
         return new MIDletResourceInputStream(var5);
      }
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      a = (b == null ? (b = a("org.microemu.Injected")) : b).getName();
   }
}
