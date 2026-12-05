package org.microemu.app.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;

public class IOUtils {
   public static String getCanonicalFileURL(File var0) {
      String var1 = var0.getAbsoluteFile().getPath();
      if (File.separatorChar != '/') {
         var1 = var1.replace(File.separatorChar, '/');
      }

      if (!var1.startsWith("//")) {
         if (var1.startsWith("/")) {
            var1 = "//" + var1;
         } else {
            var1 = "///" + var1;
         }
      }

      return "file:" + var1;
   }

   public static String getCanonicalFileClassLoaderURL(File var0) {
      String var1 = getCanonicalFileURL(var0);
      if (var0.isDirectory() && !var1.endsWith("/")) {
         var1 = var1 + "/";
      }

      return var1;
   }

   public static void copyFile(File var0, File var1) {
      FileInputStream var2 = null;

      try {
         copyToFile(var2 = new FileInputStream(var0), var1);
      } finally {
         closeQuietly((InputStream)var2);
      }

   }

   public static void copyToFile(InputStream var0, File var1) {
      FileOutputStream var2 = null;

      try {
         var2 = new FileOutputStream(var1);
         byte[] var6 = new byte[1024];

         int var3;
         while((var3 = var0.read(var6)) != -1) {
            var2.write(var6, 0, var3);
         }
      } finally {
         closeQuietly((OutputStream)var2);
      }

   }

   public static void closeQuietly(InputStream var0) {
      try {
         if (var0 != null) {
            var0.close();
         }

      } catch (IOException var1) {
      }
   }

   public static void closeQuietly(OutputStream var0) {
      try {
         if (var0 != null) {
            var0.close();
         }

      } catch (IOException var1) {
      }
   }

   public static void closeQuietly(Writer var0) {
      try {
         if (var0 != null) {
            var0.close();
         }

      } catch (IOException var1) {
      }
   }
}
