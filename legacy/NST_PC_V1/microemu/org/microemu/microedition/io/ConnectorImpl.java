package org.microemu.microedition.io;

import java.io.IOException;
import java.lang.reflect.Proxy;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.cldc.ClosedConnection;
import org.microemu.log.Logger;

public class ConnectorImpl extends ConnectorAdapter {
   private AccessControlContext a = AccessController.getContext();
   public static boolean debugConnectionInvocations = false;
   private final boolean b = a();
   private static Class c;
   private static Class d;

   private static boolean a() {
      try {
         return System.getProperty("javawebstart.version") != null;
      } catch (SecurityException var0) {
         return false;
      }
   }

   public Connection open(String var1, int var2, boolean var3) {
      try {
         return (Connection)AccessController.doPrivileged(new .cb(this, var1, var2, var3), this.a);
      } catch (PrivilegedActionException var4) {
         if (var4.getCause() instanceof IOException) {
            throw (IOException)var4.getCause();
         } else {
            throw new IOException(var4.toString());
         }
      }
   }

   private static Connection a(String var0, int var1, boolean var2) {
      Object var3 = null;
      Object var4 = null;

      try {
         try {
            String var11 = var0.substring(0, var0.indexOf(58));
            Object var6;
            return (var6 = Class.forName("org.microemu.cldc." + var11 + ".Connection").newInstance()) instanceof ConnectionImplementation ? ((ConnectionImplementation)var6).openConnection(var0, var1, var2) : ((ClosedConnection)var6).open(var0);
         } catch (ClassNotFoundException var8) {
            try {
               .e var10000 = (.e)Class.forName("com.sun.cdc.io.j2me." + var4 + ".Protocol").newInstance();
               var0.substring(var0.indexOf(58) + 1);
               return var10000.a();
            } catch (ClassNotFoundException var7) {
               Logger.debug("connection [" + var4 + "] class not found", (Throwable)var8);
               Logger.debug("connection [" + var4 + "] class not found", (Throwable)var7);
               throw new ConnectionNotFoundException("connection [" + var4 + "] class not found");
            }
         }
      } catch (InstantiationException var9) {
         Logger.error("Unable to create", (String)var3, var9);
         throw new ConnectionNotFoundException();
      } catch (IllegalAccessException var10) {
         Logger.error("Unable to create", (String)var3, var10);
         throw new ConnectionNotFoundException();
      }
   }

   public static boolean a(ConnectorImpl var0) {
      return var0.b;
   }

   public static Connection a(ConnectorImpl var0, String var1, int var2, boolean var3, boolean var4) {
      String var9 = var1;
      Connection var8 = a(var1, var2, var3);
      Class var10 = null;
      Class var11 = var8.getClass();
      Vector var5 = new Vector();

      for(Class var12 = var11; var12 != null; var12 = var12.getSuperclass()) {
         Class[] var6 = var12.getInterfaces();

         for(int var7 = 0; var7 < var6.length; ++var7) {
            var5.add(var6[var7]);
         }
      }

      var11 = (Class[])var5.toArray(new Class[var5.size()]);

      for(int var14 = 0; var14 < ((Object[])var11).length; ++var14) {
         if ((c == null ? (c = a("javax.microedition.io.Connection")) : c).isAssignableFrom(((Object[])var11)[var14])) {
            var10 = ((Object[])var11)[var14];
            break;
         }

         if (((Object[])var11)[var14].getClass().getName().equals((c == null ? (c = a("javax.microedition.io.Connection")) : c).getName())) {
            Logger.debugClassLoader("ME2 Connection.class", c == null ? (c = a("javax.microedition.io.Connection")) : c);
            Logger.debugClassLoader(var9 + " Connection.class", ((Object[])var11)[var14]);
            Logger.error("Connection interface loaded by different ClassLoader");
         }
      }

      if (var10 == null) {
         throw new ClassCastException(var8.getClass().getName() + " Connection expected");
      } else {
         return (Connection)Proxy.newProxyInstance((d == null ? (d = a("org.microemu.microedition.io.ConnectorImpl")) : d).getClassLoader(), var11, new ConnectionInvocationHandler(var8, var4));
      }
   }

   public static Connection a(ConnectorImpl var0, String var1, int var2, boolean var3) {
      return a(var1, var2, var3);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
