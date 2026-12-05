package org.microemu.app;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Vector;
import javax.microedition.lcdui.Displayable;
import org.microemu.EmulatorContext;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.app.util.MRUList;
import org.microemu.app.util.MidletURLReference;
import org.microemu.device.impl.Rectangle;
import org.microemu.log.Logger;

public class Config {
   private static File a;
   private static String b;
   private static .G c = new .G();
   private static DeviceEntry d;
   private static DeviceEntry e;
   private static EmulatorContext f;
   private static MRUList g = new MRUList(MidletURLReference.class, "midlet");
   public static int tabId = 0;

   private static File b() {
      try {
         File var0 = new File(System.getProperty("user.home") + "/.microemulator/");
         return b != null ? new File(var0, b) : var0;
      } catch (SecurityException var1) {
         Logger.error("Cannot access user.home", (Throwable)var1);
         return null;
      }
   }

   public static void loadConfig(DeviceEntry var0, EmulatorContext var1) {
      d = var0;
      f = var1;
      File var8 = new File(getConfigPath(), "nst_config2.xml");

      try {
         if (var8.exists()) {
            a("nst_config2.xml");
         } else {
            if ((new File(getConfigPath(), "config.xml")).exists()) {
               a("config.xml");
               Enumeration var9 = getDeviceEntries().elements();

               while(var9.hasMoreElements()) {
                  DeviceEntry var10;
                  if ((var10 = (DeviceEntry)var9.nextElement()).canRemove()) {
                     removeDeviceEntry(var10);
                     File var2 = new File(getConfigPath(), var10.getFileName());
                     File var3 = File.createTempFile("dev", ".jar", getConfigPath());
                     IOUtils.copyFile(var2, var3);
                     var10.setFileName(var3.getName());
                     addDeviceEntry(var10);
                  }
               }
            } else {
               c();
            }

            if (e == null) {
               getDeviceEntries();
            } else {
               saveConfig();
            }
         }
      } catch (IOException var6) {
         Logger.error((Throwable)var6);
         c();
      } finally {
         if (c == null) {
            c();
         }

      }

      g.read(c.c("files").c("recent"));
      d();
   }

   private static void a(String var0) {
      File var10 = new File(getConfigPath(), var0);
      FileInputStream var1 = null;
      String var2 = "";

      try {
         byte[] var3;
         for(BufferedInputStream var11 = new BufferedInputStream(var1 = new FileInputStream(var10)); ((InputStream)var11).available() > 0; var2 = var2 + new String(var3)) {
            var3 = new byte[((InputStream)var11).available()];
            ((InputStream)var11).read(var3);
         }

         .G var10000 = c = new .G();
         var2 = var2;
         .G var12 = var10000;

         try {
            var12.a((Reader)(new StringReader(var2)), 1);
         } catch (IOException var7) {
         }

         return;
      } catch (.H var8) {
         Logger.error((Throwable)var8);
         c();
      } finally {
         IOUtils.closeQuietly((InputStream)var1);
      }

   }

   private static void c() {
      .G var10000 = c = new .G();
      String var1 = "config";
      var10000.c = var1;
   }

   public static void saveConfig() {
      g.save(c.c("files").c("recent"));
      File var0 = new File(getConfigPath(), "nst_config2.xml");
      getConfigPath().mkdirs();
      FileWriter var1 = null;

      try {
         var1 = new FileWriter(var0);
         c.a((Writer)var1);
         var1.close();
         return;
      } catch (IOException var4) {
         Logger.error((Throwable)var4);
      } finally {
         IOUtils.closeQuietly((Writer)var1);
      }

   }

   static Map a() {
      HashMap var0 = new HashMap();
      .G var1;
      if ((var1 = c.b("extensions")) == null) {
         return var0;
      } else {
         Enumeration var9 = var1.b.elements();

         while(var9.hasMoreElements()) {
            .G var2;
            String var3;
            if ((var2 = (.G)var9.nextElement()).c.equals("extension") && (var3 = var2.c("className", (String)null)) != null) {
               HashMap var4;
               (var4 = new HashMap()).put("emulatorID", getEmulatorID());
               Enumeration var10 = var2.b.elements();

               while(var10.hasMoreElements()) {
                  .G var5;
                  if ((var5 = (.G)var10.nextElement()).c.equals("properties")) {
                     Enumeration var11 = var5.b.elements();

                     while(var11.hasMoreElements()) {
                        .G var6;
                        if ((var6 = (.G)var11.nextElement()).c.equals("property")) {
                           String var8 = "name";
                           String var10001 = var6.d(var8, (String)null);
                           var8 = "value";
                           var4.put(var10001, var6.d(var8, (String)null));
                        }
                     }
                  }
               }

               var0.put(var3, var4);
            }
         }

         return var0;
      }
   }

   private static void d() {
      Object var0 = null;
      Enumeration var1 = c.b.elements();

      while(var1.hasMoreElements()) {
         .G var2;
         if ((var2 = (.G)var1.nextElement()).c.equals("system-properties")) {
            var0 = new HashMap();
            Enumeration var3 = var2.b.elements();

            while(var3.hasMoreElements()) {
               .G var4;
               if ((var4 = (.G)var3.nextElement()).c.equals("system-property")) {
                  String var7 = "name";
                  String var10001 = var4.d(var7, (String)null);
                  var7 = "value";
                  ((Map)var0).put(var10001, var4.d(var7, (String)null));
               }
            }
         }
      }

      if (var0 == null) {
         ((Map)(var0 = new Properties())).put("microedition.configuration", "CLDC-1.0");
         ((Map)var0).put("microedition.profiles", "MIDP-2.0");
         ((Map)var0).put("avetana.forceNativeLibrary", Boolean.TRUE.toString());
         .G var6 = c.c("system-properties");

         for(Map.Entry var10 : ((Map)var0).entrySet()) {
            .G var11;
            (var11 = var6.a("system-property")).a((String)"value", (Object)((String)var10.getValue()));
            var11.a((String)"name", (Object)((String)var10.getKey()));
         }

         saveConfig();
      }

      MIDletSystemProperties.setProperties((Map)var0);
   }

   public static File getConfigPath() {
      if (a == null) {
         a = b();
      }

      return a;
   }

   public static Vector getDeviceEntries() {
      Vector var0 = new Vector();
      if (d == null) {
         d = new DeviceEntry("Default device", (String)null, "org/microemu/device/default/device.xml", true, false);
      }

      d.setDefaultDevice(true);
      var0.add(d);
      if (e == null) {
         addDeviceEntry(e = new DeviceEntry("Resizable device", (String)null, "org/microemu/device/resizable/device.xml", true, false));
         addDeviceEntry(new DeviceEntry("NST Gray", (String)null, "org/microemu/device/resizable/gray_device.xml", false, false));
         addDeviceEntry(new DeviceEntry("NST Black", (String)null, "org/microemu/device/resizable/black_device.xml", false, false));
      }

      .G var1;
      if ((var1 = c.b("devices")) == null) {
         return var0;
      } else {
         Enumeration var7 = var1.b.elements();

         while(var7.hasMoreElements()) {
            .G var2;
            if ((var2 = (.G)var7.nextElement()).c.equals("device")) {
               boolean var3 = false;
               String var5 = "default";
               if (var2.d(var5, (String)null) != null) {
                  var5 = "default";
                  if (var2.d(var5, (String)null).equals("true")) {
                     var3 = true;
                     d.setDefaultDevice(false);
                  }
               }

               String var4 = var2.c("name", (String)null);
               var5 = var2.c("filename", (String)null);
               String var6 = var2.c("class", (String)null);
               String var8;
               if ((var8 = var2.c("descriptor", (String)null)) == null) {
                  var0.add(new DeviceEntry(var4, var5, var3, var6, f));
               } else {
                  var0.add(new DeviceEntry(var4, var5, var8, var3));
               }
            }
         }

         return var0;
      }
   }

   public static void addDeviceEntry(DeviceEntry var0) {
      Enumeration var1 = getDeviceEntries().elements();

      while(var1.hasMoreElements()) {
         if (((DeviceEntry)var1.nextElement()).getDescriptorLocation().equals(var0.getDescriptorLocation())) {
            return;
         }
      }

      .G var2 = c.c("devices").a("device");
      if (var0.isDefaultDevice()) {
         var2.a((String)"default", (Object)"true");
      }

      var2.a("name", var0.getName());
      var2.a("filename", var0.getFileName());
      var2.a("descriptor", var0.getDescriptorLocation());
      saveConfig();
   }

   public static void removeDeviceEntry(DeviceEntry var0) {
      .G var1;
      if ((var1 = c.b("devices")) != null) {
         Enumeration var2 = var1.b.elements();

         while(var2.hasMoreElements()) {
            .G var3;
            if ((var3 = (.G)var2.nextElement()).c.equals("device")) {
               String var4;
               if ((var4 = var3.c("descriptor", (String)null)) == null) {
                  var1.b(var3);
                  saveConfig();
               } else if (var4.equals(var0.getDescriptorLocation())) {
                  var1.b(var3);
                  saveConfig();
                  return;
               }
            }
         }

      }
   }

   public static void changeDeviceEntry(DeviceEntry var0) {
      .G var1;
      if ((var1 = c.b("devices")) != null) {
         Enumeration var4 = var1.b.elements();

         while(var4.hasMoreElements()) {
            .G var2;
            if ((var2 = (.G)var4.nextElement()).c.equals("device") && var2.c("descriptor", (String)null).equals(var0.getDescriptorLocation())) {
               if (var0.isDefaultDevice()) {
                  var2.a((String)"default", (Object)"true");
               } else {
                  var2.e("default");
               }

               saveConfig();
               return;
            }
         }

      }
   }

   public static Rectangle getDeviceEntryDisplaySize(DeviceEntry var0) {
      .G var1;
      if ((var1 = c.b("devices")) != null) {
         Enumeration var5 = var1.b.elements();

         while(var5.hasMoreElements()) {
            .G var2;
            String var10000 = (var2 = (.G)var5.nextElement()).c;
            if (var10000.equals("device") && var2.c("descriptor", (String)null).equals(var0.getDescriptorLocation()) && (var2 = var2.b("rectangle")) != null) {
               Rectangle var4;
               (var4 = new Rectangle()).x = var2.a((String)"x", -1);
               var4.y = var2.a((String)"y", -1);
               var4.width = var2.a((String)"width", -1);
               var4.height = var2.a((String)"height", -1);
               return var4;
            }
         }
      }

      return null;
   }

   public static void setDeviceEntryDisplaySize(DeviceEntry var0, Rectangle var1) {
      if (var0 != null) {
         .G var2;
         if ((var2 = c.b("devices")) != null) {
            Enumeration var6 = var2.b.elements();

            while(var6.hasMoreElements()) {
               .G var3;
               if ((var3 = (.G)var6.nextElement()).c.equals("device") && var3.c("descriptor", (String)null).equals(var0.getDescriptorLocation())) {
                  .G var5;
                  .G var10000 = (var5 = var3.c("rectangle")).c("x");
                  String var7 = String.valueOf(var1.x);
                  var10000.d = var7;
                  var10000 = var5.c("y");
                  var7 = String.valueOf(var1.y);
                  var10000.d = var7;
                  var10000 = var5.c("width");
                  var7 = String.valueOf(var1.width);
                  var10000.d = var7;
                  var10000 = var5.c("height");
                  var7 = String.valueOf(var1.height);
                  var10000.d = var7;
                  saveConfig();
                  return;
               }
            }

         }
      }
   }

   public static String getRecordStoreManagerClassName() {
      .G var0;
      if ((var0 = c.b("recordStoreManager")) == null) {
         return null;
      } else {
         String var1 = "class";
         return var0.d(var1, (String)null);
      }
   }

   public static void setRecordStoreManagerClassName(String var0) {
      c.c("recordStoreManager").a((String)"class", (Object)var0);
      saveConfig();
   }

   public static boolean isLogConsoleLocationEnabled() {
      .G var0;
      return (var0 = c.b("logConsole")) == null ? true : var0.a("locationEnabled", true);
   }

   public static void setLogConsoleLocationEnabled(boolean var0) {
      .G var1 = c.c("logConsole");
      if (var0) {
         var1.a((String)"locationEnabled", (Object)"true");
      } else {
         var1.a((String)"locationEnabled", (Object)"false");
      }

      saveConfig();
   }

   public static boolean isWindowOnStart(String var0) {
      .G var1;
      if ((var1 = c.b("windows")) == null) {
         return false;
      } else {
         .G var2;
         if ((var2 = var1.b(var0)) == null) {
            return false;
         } else {
            return var2.d("onstart", "false").trim().toLowerCase().equals("true");
         }
      }
   }

   public static boolean isAutoSleepEnabled() {
      .G var0;
      return (var0 = c.b("chipAutoSleep")) == null ? Displayable.enableAutoSleep : var0.a("enabled", Displayable.enableAutoSleep);
   }

   public static void setAutoSleepEnabled(boolean var0) {
      .G var1 = c.c("chipAutoSleep");
      if (var0) {
         var1.a((String)"enabled", (Object)"true");
      } else {
         var1.a((String)"enabled", (Object)"false");
      }

      saveConfig();
   }

   public static String[] getProxy() {
      .G var0;
      return (var0 = c.b("chipProxy")) != null ? new String[]{var0.c("host", ""), var0.c("port", ""), var0.c("user", ""), var0.c("pass", ""), var0.c("except", ""), var0.a("enabled", false) ? "true" : "false"} : null;
   }

   public static void setProxy(boolean var0, String var1, int var2, String var3, String var4, String var5) {
      .G var6;
      (var6 = c.c("chipProxy")).a((String)"enabled", (Object)(var0 ? "true" : "false"));
      var6.c("host").d = var1;
      .G var10000 = var6.c("port");
      var1 = var2 >= 0 ? String.valueOf(var2) : "";
      var10000.d = var1;
      var6.c("user").d = var3;
      var6.c("pass").d = var4;
      var6.c("except").d = var5;
      saveConfig();
   }

   public static Rectangle getWindow(String var0, Rectangle var1) {
      .G var2;
      if ((var2 = c.b("windows")) == null) {
         return var1;
      } else {
         .G var3;
         if ((var3 = var2.b(var0)) == null) {
            return var1;
         } else {
            Rectangle var4;
            (var4 = new Rectangle()).x = var3.a("x", var1.x);
            var4.y = var3.a("y", var1.y);
            var4.width = var3.a("width", var1.width);
            var4.height = var3.a("height", var1.height);
            return var4;
         }
      }
   }

   public static void setWindow(String var0, Rectangle var1, boolean var2) {
      .G var4 = c.c("windows").c(var0);
      if (var2) {
         var4.a((String)"onstart", (Object)"true");
      } else {
         var4.e("onstart");
      }

      .G var10000 = var4.c("x");
      String var3 = String.valueOf(var1.x);
      var10000.d = var3;
      var10000 = var4.c("y");
      var3 = String.valueOf(var1.y);
      var10000.d = var3;
      var10000 = var4.c("width");
      var3 = String.valueOf(var1.width);
      var10000.d = var3;
      var10000 = var4.c("height");
      var3 = String.valueOf(var1.height);
      var10000.d = var3;
      saveConfig();
   }

   public static String getRecentDirectory(String var0) {
      String var1 = ".";
      .G var2;
      return (var2 = c.b("files")) == null ? var1 : var2.c(var0, var1);
   }

   public static void setRecentDirectory(String var0, String var1) {
      c.c("files").c(var0).d = var1;
      saveConfig();
   }

   public static MRUList getUrlsMRU() {
      return g;
   }

   public static String getEmulatorID() {
      return b;
   }

   public static void setEmulatorID(String var0) {
      b = var0;
   }
}
