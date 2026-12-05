package org.microemu.app.util;

public class RuntimeDetect {
   private static boolean a = false;
   private static boolean b = false;
   private static boolean c = false;
   private static boolean d = false;
   private static boolean e = false;

   private static synchronized void a() {
      if (!e) {
         if (b()) {
            c();
            StackTraceElement[] var0 = (new Throwable()).getStackTrace();

            for(int var1 = 0; var1 < var0.length; ++var1) {
               if (var0[var1].getClassName().startsWith("org.eclipse.jdt")) {
                  d = true;
                  break;
               }
            }
         }

         e = true;
      }
   }

   private static synchronized boolean b() {
      try {
         Class.forName("java.lang.StackTraceElement");
         b = true;
      } catch (Throwable var0) {
      }

      return b;
   }

   private static boolean c() {
      try {
         if (Thread.currentThread().getStackTrace() != null) {
            boolean var10000 = true;
         } else {
            boolean var1 = false;
         }

         c = true;
      } catch (Throwable var0) {
      }

      return c;
   }

   public static boolean isJava13() {
      a();
      return false;
   }

   public static boolean isJava14() {
      a();
      return b;
   }

   public static boolean isJava15() {
      a();
      return c;
   }

   public static boolean isInEclipseUnitTests() {
      a();
      return d;
   }
}
