package org.microemu.microedition.io;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import javax.microedition.io.Connection;
import org.microemu.log.Logger;

public class ConnectionInvocationHandler implements InvocationHandler {
   private Connection a;
   private AccessControlContext b;
   private static Class c;

   public ConnectionInvocationHandler(Connection var1, boolean var2) {
      this.a = var1;
      if (var2) {
         this.b = AccessController.getContext();
      }

   }

   public Object invoke(Object var1, Method var2, Object[] var3) {
      if (ConnectorImpl.debugConnectionInvocations) {
         Logger.debug("invoke", (Object)var2);
      }

      try {
         return this.b != null ? AccessController.doPrivileged(new .ca(this, var2, var3), this.b) : var2.invoke(this.a, var3);
      } catch (PrivilegedActionException var4) {
         if (var4.getCause() instanceof InvocationTargetException) {
            if (ConnectorImpl.debugConnectionInvocations) {
               Logger.error("Connection." + var2.getName(), var4.getCause().getCause());
            }

            throw var4.getCause().getCause();
         } else {
            if (ConnectorImpl.debugConnectionInvocations) {
               Logger.error("Connection." + var2.getName(), var4.getCause());
            }

            throw var4.getCause();
         }
      } catch (InvocationTargetException var5) {
         if (ConnectorImpl.debugConnectionInvocations) {
            Logger.error("Connection." + var2.getName(), var5.getCause());
         }

         throw var5.getCause();
      }
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   public static Connection a(ConnectionInvocationHandler var0) {
      return var0.a;
   }

   static {
      Logger.addLogOrigin(c == null ? (c = a("org.microemu.microedition.io.ConnectionInvocationHandler")) : c);
   }
}
