package org.microemu.log;

import java.io.PrintStream;

public class StdOutAppender implements LoggerAppender {
   public static boolean enabled = true;

   public static String formatLocation(StackTraceElement var0) {
      return var0 == null ? "" : var0.getClassName() + "." + var0.getMethodName() + "(" + var0.getFileName() + ":" + var0.getLineNumber() + ")";
   }

   public void append(LoggingEvent var1) {
      if (enabled) {
         PrintStream var2 = System.out;
         if (var1.getLevel() == 4) {
            var2 = System.err;
         }

         String var3 = "";
         if (var1.hasData()) {
            var3 = " [" + var1.getFormatedData() + "]";
         }

         String var4;
         if ((var4 = formatLocation(var1.getLocation())).length() > 0) {
            var4 = "\n\t  " + var4;
         }

         var2.println(var1.getMessage() + var3 + var4);
         if (var1.getThrowable() != null) {
            var1.getThrowable().printStackTrace(var2);
         }

      }
   }
}
