package org.microemu.cldc.socket;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ProxyLog {
   public static final String FILE_NAME = "nst_proxy_log.txt";
   private static final long MAX_BYTES = 1048576L;

   private ProxyLog() {
   }

   public static synchronized void write(String var0) {
      try {
         File var1 = new File(dir(), "nst_proxy_log.txt");
         boolean var2 = var1.length() < 1048576L;
         OutputStreamWriter var3 = new OutputStreamWriter(new FileOutputStream(var1, var2), "UTF-8");

         try {
            ((Writer)var3).write((new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(new Date()) + " | " + var0 + "\r\n");
         } finally {
            ((Writer)var3).close();
         }
      } catch (Exception var8) {
      }

   }

   public static String describe(ProxyHolder.Info var0) {
      return var0 == null ? "DIRECT" : (var0.name.length() > 0 ? var0.name + " " : "") + var0.typeName() + " " + var0.host + ":" + var0.port;
   }

   public static File dir() {
      String var0 = System.getProperty("nst.exe");
      if (var0 != null && var0.length() > 0) {
         File var1 = (new File(var0)).getAbsoluteFile().getParentFile();
         if (var1 != null) {
            return var1;
         }
      }

      String var3 = System.getProperty("java.class.path", "").split(File.pathSeparator)[0];
      if (var3.toLowerCase().endsWith(".jar")) {
         File var2 = (new File(var3)).getAbsoluteFile().getParentFile();
         if (var2 != null) {
            return var2;
         }
      }

      return new File(System.getProperty("user.dir"));
   }
}
