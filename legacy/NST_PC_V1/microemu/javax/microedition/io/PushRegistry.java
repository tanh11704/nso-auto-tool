package javax.microedition.io;

import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.io.PushRegistryDelegate;

public class PushRegistry {
   private static PushRegistryDelegate impl;
   static Class class$javax$microedition$io$PushRegistry;
   static Class class$org$microemu$microedition$io$PushRegistryDelegate;

   public static void registerConnection(String var0, String var1, String var2) {
      impl.registerConnection(var0, var1, var2);
   }

   public static boolean unregisterConnection(String var0) {
      return impl.unregisterConnection(var0);
   }

   public static String[] listConnections(boolean var0) {
      return impl.listConnections(var0);
   }

   public static String getMIDlet(String var0) {
      return impl.getMIDlet(var0);
   }

   public static String getFilter(String var0) {
      return impl.getFilter(var0);
   }

   public static long registerAlarm(String var0, long var1) {
      return impl.registerAlarm(var0, var1);
   }

   static Class class$(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      impl = (PushRegistryDelegate)ImplFactory.getImplementation(class$javax$microedition$io$PushRegistry == null ? (class$javax$microedition$io$PushRegistry = class$("javax.microedition.io.PushRegistry")) : class$javax$microedition$io$PushRegistry, class$org$microemu$microedition$io$PushRegistryDelegate == null ? (class$org$microemu$microedition$io$PushRegistryDelegate = class$("org.microemu.microedition.io.PushRegistryDelegate")) : class$org$microemu$microedition$io$PushRegistryDelegate);
   }
}
