package org.microemu.cldc.socket;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import org.microemu.app.Config;

public final class ProxyHolder {
   public static final int NONE = 0;
   public static final int SOCKS5 = 1;
   public static final int HTTP = 2;

   private ProxyHolder() {
   }

   public static Info current(int var0) {
      if (isOn(System.getProperty("mer.proxy.enabled"))) {
         String var1 = trim(System.getProperty("mer.proxy.host"));
         int var2 = parsePort(System.getProperty("mer.proxy.port"));
         if (var1 != null && var2 > 0) {
            int var10 = parseType(System.getProperty("mer.proxy.type"));
            String var11 = trim(System.getProperty("mer.proxy.user"));
            String var5 = orEmpty(System.getProperty("mer.proxy.pass"));
            if (var10 == 1) {
               applySocksSystemProps(var1, var2, var11, var5);
            }

            return new Info(var10, var1, var2, var11, var5, "QLTK");
         }
      }

      if (ProxyStore.hasMap()) {
         if (!masterOn()) {
            return null;
         } else {
            ProxyStore.Item var8 = ProxyStore.assigned(var0);
            return var8 != null && var8.usable() ? var8.toInfo() : null;
         }
      } else if (var0 > 1) {
         if (!masterOn()) {
            return null;
         } else {
            ProxyStore.Item var7 = ProxyStore.legacyAcc(var0);
            return var7.usable() ? var7.toInfo() : null;
         }
      } else {
         String var6 = trim(System.getProperty("socksProxyHost"));
         if (var6 != null) {
            int var9 = parsePort(System.getProperty("socksProxyPort"));
            if (var9 > 0) {
               String var3 = trim(System.getProperty("java.net.socks.username"));
               String var4 = orEmpty(System.getProperty("java.net.socks.password"));
               return new Info(parseType(readSavedType()), var6, var9, var3, var4, "");
            }
         }

         return null;
      }
   }

   public static boolean masterOn() {
      try {
         String[] var0 = Config.getProxy();
         return var0 != null && "true".equals(var0[5]);
      } catch (Throwable var1) {
         return false;
      }
   }

   private static void applySocksSystemProps(String var0, int var1, String var2, String var3) {
      System.setProperty("socksProxyHost", var0);
      System.setProperty("socksProxyPort", String.valueOf(var1));
      if (var2 != null && var2.length() > 0) {
         System.setProperty("java.net.socks.username", var2);
         System.setProperty("java.net.socks.password", var3 == null ? "" : var3);
      }

   }

   private static int parseType(String var0) {
      if (var0 == null) {
         return 1;
      } else {
         var0 = var0.trim().toLowerCase();
         return var0.startsWith("http") ? 2 : 1;
      }
   }

   private static boolean isOn(String var0) {
      if (var0 == null) {
         return false;
      } else {
         var0 = var0.trim();
         return var0.equals("1") || var0.equalsIgnoreCase("true") || var0.equalsIgnoreCase("yes");
      }
   }

   private static int parsePort(String var0) {
      if (var0 == null) {
         return -1;
      } else {
         try {
            return Integer.parseInt(var0.trim());
         } catch (NumberFormatException var2) {
            return -1;
         }
      }
   }

   private static String trim(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.trim();
         return var0.length() == 0 ? null : var0;
      }
   }

   private static String orEmpty(String var0) {
      return var0 == null ? "" : var0.trim();
   }

   public static String readSavedType() {
      try {
         File var0 = new File(new File(System.getProperty("user.home"), ".microemulator"), "nst_proxytype.txt");
         if (!var0.exists()) {
            return "socks5";
         } else {
            BufferedReader var1 = new BufferedReader(new FileReader(var0));

            String var3;
            try {
               String var2 = var1.readLine();
               var3 = var2 != null && var2.trim().toLowerCase().startsWith("http") ? "http" : "socks5";
            } finally {
               var1.close();
            }

            return var3;
         }
      } catch (Exception var8) {
         return "socks5";
      }
   }

   public static void writeSavedType(String var0) {
      try {
         File var1 = new File(System.getProperty("user.home"), ".microemulator");
         var1.mkdirs();
         FileWriter var2 = new FileWriter(new File(var1, "nst_proxytype.txt"), false);

         try {
            boolean var3 = var0 != null && var0.trim().toLowerCase().startsWith("http");
            var2.write(var3 ? "http" : "socks5");
         } finally {
            var2.close();
         }
      } catch (Exception var8) {
      }

   }

   public static final class Info {
      public final int type;
      public final String host;
      public final int port;
      public final String user;
      public final String pass;
      public final String name;

      Info(int var1, String var2, int var3, String var4, String var5, String var6) {
         this.type = var1;
         this.host = var2;
         this.port = var3;
         this.user = var4;
         this.pass = var5;
         this.name = var6 == null ? "" : var6;
      }

      public boolean hasAuth() {
         return this.user != null && this.user.length() > 0;
      }

      public String typeName() {
         return this.type == 2 ? "HTTP" : "SOCKS5";
      }
   }
}
