package org.microemu.app.ui;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.microemu.log.Logger;

public class Message {
   public static final int ERROR = 0;
   public static final int INFO = 1;
   public static final int WARN = 2;
   private static List a = new Vector();
   private static Class b;

   public static void error(String var0, String var1) {
      Logger.error("Message: " + var0 + ": " + var1);
      a(0, var0, var1, (Throwable)null);
   }

   public static void error(String var0) {
      Logger.error("Message: Error: " + var0);
      a(0, "Error", var0, (Throwable)null);
   }

   public static void error(String var0, String var1, Throwable var2) {
      Logger.error("Message: " + var0 + ": " + var1, var2);
      a(0, var0, var1, var2);
   }

   public static void error(String var0, Throwable var1) {
      Logger.error("Message: Error : " + var0, var1);
      a(0, "Error", var0, var1);
   }

   public static void info(String var0) {
      Logger.info("Message: info: " + var0);
      a(1, "Info", var0, (Throwable)null);
   }

   public static void warn(String var0) {
      Logger.warn("Message: warn: " + var0);
      a(1, "Warning", var0, (Throwable)null);
   }

   public static String getCauseMessage(Throwable var0) {
      while(var0.getCause() != null) {
         var0 = var0.getCause();
      }

      return var0.toString();
   }

   private static void a(int var0, String var1, String var2, Throwable var3) {
      Iterator var4 = a.iterator();

      while(var4.hasNext()) {
         ((MessageListener)var4.next()).showMessage(var0, var1, var2, var3);
      }

   }

   public static void addListener(MessageListener var0) {
      a.add(var0);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      Logger.addLogOrigin(b == null ? (b = a("org.microemu.app.ui.Message")) : b);
   }
}
