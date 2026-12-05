package org.microemu.cldc.socket;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import org.microemu.app.Config;

public final class ProxyStore {
   private static final String LIST_FILE = "nst_proxies.txt";
   private static final String MAP_FILE = "nst_proxy_map.txt";
   private static final String LEGACY_SLOT_FILE = "nst_proxy_acc.txt";
   private static final Object LOCK = new Object();
   private static Snapshot cache;

   private ProxyStore() {
   }

   public static boolean hasMap() {
      return snapshot().mapStamp != 0L;
   }

   public static List loadList() {
      return new ArrayList(snapshot().list);
   }

   public static Map loadMap() {
      return new TreeMap(snapshot().map);
   }

   public static Item assigned(int var0) {
      Snapshot var1 = snapshot();
      return find(var1.list, (String)var1.map.get(var0));
   }

   public static void save(Collection var0, Map var1) {
      StringBuilder var2 = new StringBuilder();

      for(Item var4 : var0) {
         var2.append(var4.name).append('|').append(var4.type).append('|').append(var4.host).append('|').append(var4.port).append('|').append(var4.user).append('|').append(var4.pass).append("\r\n");
      }

      Properties var9 = new Properties();

      for(Map.Entry var5 : var1.entrySet()) {
         var9.setProperty(String.valueOf(var5.getKey()), var5.getValue() == null ? "" : (String)var5.getValue());
      }

      synchronized(LOCK) {
         try {
            writeAtomic("nst_proxies.txt", var2.toString().getBytes("UTF-8"));
            ByteArrayOutputStream var11 = new ByteArrayOutputStream();
            var9.store(var11, (String)null);
            writeAtomic("nst_proxy_map.txt", var11.toByteArray());
         } catch (IOException var7) {
         }

         cache = new Snapshot(stamp(file("nst_proxies.txt")), stamp(file("nst_proxy_map.txt")), new ArrayList(var0), var1);
      }
   }

   private static Snapshot snapshot() {
      synchronized(LOCK) {
         long var1 = stamp(file("nst_proxies.txt"));
         long var3 = stamp(file("nst_proxy_map.txt"));
         if (cache != null && cache.listStamp == var1 && cache.mapStamp == var3) {
            return cache;
         } else {
            try {
               cache = new Snapshot(var1, var3, (List)(var1 == 0L ? new ArrayList() : readList()), (Map)(var3 == 0L ? new TreeMap() : readMap()));
            } catch (IOException var7) {
               if (cache == null) {
                  return new Snapshot(0L, 0L, new ArrayList(), new TreeMap());
               }
            }

            return cache;
         }
      }
   }

   private static long stamp(File var0) {
      return var0.exists() ? var0.lastModified() * 1000003L + var0.length() + 1L : 0L;
   }

   private static List readList() throws IOException {
      ArrayList var0 = new ArrayList();
      BufferedReader var1 = new BufferedReader(new InputStreamReader(new FileInputStream(file("nst_proxies.txt")), "UTF-8"));

      try {
         boolean var3 = true;

         String var2;
         while((var2 = var1.readLine()) != null) {
            if (var3 && var2.startsWith("\ufeff")) {
               var2 = var2.substring(1);
            }

            var3 = false;
            String[] var4 = var2.split("\\|", -1);
            if (var4.length >= 4 && var4[0].trim().length() != 0) {
               var0.add(new Item(var4[0], var4[1], var4[2], var4[3], var4.length > 4 ? var4[4] : "", var4.length > 5 ? var4[5] : ""));
            }
         }
      } finally {
         var1.close();
      }

      return var0;
   }

   private static Map readMap() throws IOException {
      TreeMap var0 = new TreeMap();
      Properties var1 = new Properties();
      FileInputStream var2 = new FileInputStream(file("nst_proxy_map.txt"));

      try {
         var1.load(var2);
      } finally {
         ((InputStream)var2).close();
      }

      for(String var4 : var1.stringPropertyNames()) {
         try {
            var0.put(Integer.valueOf(var4.trim()), clean(var1.getProperty(var4)));
         } catch (NumberFormatException var9) {
         }
      }

      return var0;
   }

   public static Item find(List var0, String var1) {
      if (var1 != null && var1.length() != 0) {
         for(Item var3 : var0) {
            if (var3.name.equals(var1)) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static boolean anyUsable() {
      Snapshot var0 = snapshot();
      if (var0.mapStamp != 0L) {
         for(String var2 : var0.map.values()) {
            Item var3 = find(var0.list, var2);
            if (var3 != null && var3.usable()) {
               return true;
            }
         }

         return false;
      } else {
         for(int var1 = 1; var1 <= legacyMaxAcc(); ++var1) {
            if (legacyAcc(var1).usable()) {
               return true;
            }
         }

         return false;
      }
   }

   public static Item legacyAcc(int var0) {
      if (var0 == 1) {
         String[] var4 = null;

         try {
            var4 = Config.getProxy();
         } catch (Throwable var3) {
         }

         return var4 == null ? new Item("", "socks5", "", "", "", "") : new Item("", ProxyHolder.readSavedType(), var4[0], var4[1], var4[2], var4[3]);
      } else {
         Properties var1 = readLegacySlots();
         String var2 = var0 + ".";
         return new Item("", var1.getProperty(var2 + "type", "socks5"), var1.getProperty(var2 + "host", ""), var1.getProperty(var2 + "port", ""), var1.getProperty(var2 + "user", ""), var1.getProperty(var2 + "pass", ""));
      }
   }

   public static int legacyMaxAcc() {
      int var0 = 1;

      for(String var2 : readLegacySlots().stringPropertyNames()) {
         int var3 = var2.indexOf(46);

         try {
            var0 = Math.max(var0, Integer.parseInt(var2.substring(0, var3 < 0 ? var2.length() : var3)));
         } catch (NumberFormatException var5) {
         }
      }

      return var0;
   }

   private static Properties readLegacySlots() {
      Properties var0 = new Properties();
      File var1 = file("nst_proxy_acc.txt");
      if (!var1.exists()) {
         return var0;
      } else {
         try {
            FileInputStream var2 = new FileInputStream(var1);

            try {
               var0.load(var2);
            } finally {
               ((InputStream)var2).close();
            }
         } catch (Exception var7) {
         }

         return var0;
      }
   }

   private static void writeAtomic(String var0, byte[] var1) throws IOException {
      File var2 = file(var0);
      var2.getParentFile().mkdirs();
      File var3 = new File(var2.getParentFile(), var0 + ".tmp");
      FileOutputStream var4 = new FileOutputStream(var3);

      try {
         ((OutputStream)var4).write(var1);
      } finally {
         ((OutputStream)var4).close();
      }

      int var5 = 0;

      while(true) {
         try {
            Files.move(var3.toPath(), var2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            return;
         } catch (IOException var13) {
            if (var5 >= 20) {
               var3.delete();
               throw var13;
            }

            try {
               Thread.sleep(25L);
            } catch (InterruptedException var12) {
               var3.delete();
               throw var13;
            }

            ++var5;
         }
      }
   }

   private static File file(String var0) {
      return new File(new File(System.getProperty("user.home"), ".microemulator"), var0);
   }

   private static String clean(String var0) {
      return var0 == null ? "" : var0.replace("|", "").replace("\r", "").replace("\n", "").trim();
   }

   public static final class Item {
      public final String name;
      public final String type;
      public final String host;
      public final String port;
      public final String user;
      public final String pass;

      public Item(String var1, String var2, String var3, String var4, String var5, String var6) {
         this.name = ProxyStore.clean(var1);
         this.type = ProxyStore.clean(var2).toLowerCase().startsWith("http") ? "http" : "socks5";
         this.host = ProxyStore.clean(var3);
         this.port = ProxyStore.clean(var4);
         this.user = ProxyStore.clean(var5);
         this.pass = ProxyStore.clean(var6);
      }

      public int portNumber() {
         try {
            return Integer.parseInt(this.port);
         } catch (NumberFormatException var2) {
            return -1;
         }
      }

      public boolean usable() {
         int var1 = this.portNumber();
         return this.host.length() > 0 && var1 > 0 && var1 <= 65535;
      }

      public String key() {
         return this.type + "|" + this.host + "|" + this.port + "|" + this.user + "|" + this.pass;
      }

      public ProxyHolder.Info toInfo() {
         return new ProxyHolder.Info("http".equals(this.type) ? 2 : 1, this.host, this.portNumber(), this.user, this.pass, this.name);
      }
   }

   private static final class Snapshot {
      final long listStamp;
      final long mapStamp;
      final List list;
      final Map map;

      Snapshot(long var1, long var3, List var5, Map var6) {
         this.listStamp = var1;
         this.mapStamp = var3;
         this.list = Collections.unmodifiableList(new ArrayList(var5));
         this.map = Collections.unmodifiableMap(new TreeMap(var6));
      }
   }
}
