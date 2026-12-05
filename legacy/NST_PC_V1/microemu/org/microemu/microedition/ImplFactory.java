package org.microemu.microedition;

import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;
import org.microemu.microedition.io.ConnectorDelegate;

public class ImplFactory {
   public static final String DEFAULT = "org.microemu.default";
   private Map b;
   private Map c;
   private AccessControlContext d;
   private static Class e;
   public static Class a;

   private ImplFactory() {
      this.b = new HashMap();
      this.c = new HashMap();
      this.d = AccessController.getContext();
   }

   public static ImplFactory instance() {
      return .bZ.a();
   }

   public static void register(Class var0, Class var1) {
      instance().b.put(var0, var1);
   }

   public static void register(Class var0, Object var1) {
      instance().b.put(var0, var1);
   }

   public static void unregister(Class var0, Class var1) {
   }

   public static void registerGCF(String var0, Object var1) {
      if (!(e == null ? (e = a("org.microemu.microedition.io.ConnectorDelegate")) : e).isAssignableFrom(var1.getClass())) {
         throw new IllegalArgumentException();
      } else {
         if (var0 == null) {
            var0 = "org.microemu.default";
         }

         Object var2;
         if ((var2 = instance().c.get(var0)) instanceof ImplementationUnloadable) {
            ((ImplementationUnloadable)var2).unregisterImplementation();
         }

         instance().c.put(var0, var1);
      }
   }

   public static void unregistedGCF(String var0, Object var1) {
      if (!(e == null ? (e = a("org.microemu.microedition.io.ConnectorDelegate")) : e).isAssignableFrom(var1.getClass())) {
         throw new IllegalArgumentException();
      } else {
         if (var0 == null) {
            var0 = "org.microemu.default";
         }

         if (instance().c.get(var0) == var1) {
            instance().c.remove(var0);
         }

      }
   }

   private Object a(Class var1) {
      try {
         String var2;
         if ((var2 = var1.getName()).endsWith("Delegate")) {
            var2 = var2.substring(0, var2.length() - 8);
         }

         var2 = var2 + "Impl";
         return AccessController.doPrivileged(new .bX(this, var2), this.d);
      } catch (Throwable var3) {
         throw new RuntimeException("Unable create " + var1.getName() + " implementation", var3);
      }
   }

   private Object b(Class var1) {
      try {
         return AccessController.doPrivileged(new .bY(this, var1), this.d);
      } catch (Throwable var3) {
         throw new RuntimeException("Unable create " + var1.getName() + " implementation", var3);
      }
   }

   public static String getCGFScheme(String var0) {
      return var0.substring(0, var0.indexOf(58));
   }

   public static ConnectorDelegate getCGFImplementation(String var0) {
      var0 = getCGFScheme(var0);
      ConnectorDelegate var2;
      if ((var2 = (ConnectorDelegate)instance().c.get(var0)) != null) {
         return var2;
      } else {
         return (var2 = (ConnectorDelegate)instance().c.get("org.microemu.default")) != null ? var2 : (ConnectorDelegate)instance().a(e == null ? (e = a("org.microemu.microedition.io.ConnectorDelegate")) : e);
      }
   }

   public static Implementation getImplementation(Class var0, Class var1) {
      Object var2;
      if ((var2 = instance().b.get(var1)) != null) {
         return var2 instanceof Class ? (Implementation)instance().b((Class)var2) : (Implementation)var2;
      } else {
         return (Implementation)instance().a(var1);
      }
   }

   public ImplFactory(byte var1) {
      this();
   }

   public static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
