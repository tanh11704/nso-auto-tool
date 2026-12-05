package org.microemu.util;

import java.util.Timer;

public class ThreadUtils {
   private static boolean a = false;
   private static boolean b = false;
   private static Class c;
   private static Class d;

   public static Timer createTimer(String var0) {
      try {
         return (Timer)(d == null ? (d = a("java.util.Timer")) : d).getConstructor(c == null ? (c = a("java.lang.String")) : c).newInstance(var0);
      } catch (Throwable var2) {
         return new Timer();
      }
   }

   public static String getCallLocation(String var0) {
      if (!a) {
         label32: {
            StackTraceElement[] var1;
            int var2;
            try {
               var1 = (new Throwable()).getStackTrace();
               var2 = 0;
            } catch (Throwable var6) {
               boolean var10001 = false;
               break label32;
            }

            while(true) {
               try {
                  if (var2 >= var1.length - 1) {
                     return null;
                  }

                  StackTraceElement var3;
                  if (var0.equals(var1[var2].getClassName()) && !(var3 = var1[var2 + 1]).getClassName().equals(var0)) {
                     return var3.toString();
                  }
               } catch (Throwable var5) {
                  boolean var7 = false;
                  break;
               }

               ++var2;
            }
         }

         a = true;
      }

      return null;
   }

   public static String getTreadStackTrace(Thread var0) {
      if (b) {
         return "";
      } else {
         try {
            StackTraceElement[] var4 = (StackTraceElement[])var0.getClass().getMethod("getStackTrace", (Class[])null).invoke(var0, (Object[])null);
            StringBuffer var1 = new StringBuffer();

            for(int var2 = 0; var2 < var4.length; ++var2) {
               var1.append("\n\tat ").append(var4[var2]);
            }

            return var1.toString();
         } catch (Throwable var3) {
            b = true;
            return "";
         }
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
