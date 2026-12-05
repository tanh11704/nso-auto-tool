package org.microemu.app.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class BuildVersion {
   private static Class a;

   public static String getVersion() {
      InputStream var0;
      if ((var0 = (a == null ? (a = a("org.microemu.app.util.BuildVersion")) : a).getResourceAsStream("/META-INF/microemulator-build.version")) != null) {
         Properties var1 = new Properties();

         try {
            var1.load(var0);
            String var2;
            if ((var2 = var1.getProperty("build.version")) != null) {
               String var3;
               if ((var3 = var1.getProperty("build.buildNum")) != null) {
                  var2 = var2 + "." + var3;
               }

               var2 = var2;
               return var2;
            }
         } catch (IOException var14) {
         } finally {
            IOUtils.closeQuietly(var0);
         }
      }

      InputStream var16;
      if ((var16 = (a == null ? (a = a("org.microemu.app.util.BuildVersion")) : a).getResourceAsStream("/META-INF/maven/org.microemu/microemu-javase/pom.properties")) != null) {
         Properties var18 = new Properties();

         try {
            var18.load(var16);
            String var20;
            if ((var20 = var18.getProperty("version")) == null) {
               return "n/a";
            }

            var19 = var20;
         } catch (IOException var12) {
            return "n/a";
         } finally {
            IOUtils.closeQuietly(var16);
         }

         return var19;
      } else {
         return "n/a";
      }
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
