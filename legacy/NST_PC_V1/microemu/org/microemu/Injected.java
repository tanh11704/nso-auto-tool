package org.microemu;

import java.io.InputStream;
import java.io.PrintStream;
import java.io.Serializable;
import org.microemu.app.util.MIDletOutputStreamRedirector;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.log.Logger;

public final class Injected implements Serializable {
   public static final PrintStream out;
   public static final PrintStream err;
   private static Class a;

   private Injected() {
   }

   public static void printStackTrace(Throwable var0) {
      Logger.error("MIDlet caught", var0);
   }

   public static String getProperty(String var0) {
      return MIDletSystemProperties.getProperty(var0);
   }

   public static InputStream getResourceAsStream(Class var0, String var1) {
      return MIDletResourceLoader.getResourceAsStream(var0, var1);
   }

   public static Throwable handleCatchThrowable(Throwable var0) {
      Logger.error("MIDlet caught", var0);
      return var0;
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      out = MIDletOutputStreamRedirector.out;
      err = MIDletOutputStreamRedirector.err;
      Logger.addLogOrigin(a == null ? (a = a("org.microemu.Injected")) : a);
   }
}
