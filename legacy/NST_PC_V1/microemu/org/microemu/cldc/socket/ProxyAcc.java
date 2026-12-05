package org.microemu.cldc.socket;

import java.util.ArrayList;
import java.util.List;
import org.microemu.MIDletBridge;

public final class ProxyAcc {
   private static final Entry SINGLE = new Entry(1, "", "");

   private ProxyAcc() {
   }

   public static List entries() {
      ArrayList var0 = new ArrayList();
      int var1 = 0;

      while(true) {
         String var2 = appProperty(String.valueOf(var1));
         if (var2 == null) {
            return var0;
         }

         String[] var3 = var2.split(",");
         if (var3.length >= 3) {
            String var4 = var3[2].trim();
            int var5 = var4.lastIndexOf(46);
            var0.add(new Entry(var1 + 1, var3[0].trim(), var5 < 0 ? "" : var4.substring(0, var5)));
         }

         ++var1;
      }
   }

   public static boolean isMulti() {
      return entries().size() > 1;
   }

   public static Entry detect() {
      List var0 = entries();
      if (var0.size() < 2) {
         return SINGLE;
      } else {
         for(StackTraceElement var4 : (new Throwable()).getStackTrace()) {
            String var5 = var4.getClassName();

            for(Entry var7 : var0) {
               if (var7.pkg.length() > 0 && var5.startsWith(var7.pkg + ".")) {
                  return var7;
               }
            }
         }

         for(Entry var9 : var0) {
            if (var9.pkg.length() == 0) {
               return var9;
            }
         }

         return (Entry)var0.get(0);
      }
   }

   private static String appProperty(String var0) {
      try {
         return MIDletBridge.getAppProperty(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static final class Entry {
      public final int acc;
      public final String name;
      public final String pkg;

      Entry(int var1, String var2, String var3) {
         this.acc = var1;
         this.name = var2;
         this.pkg = var3;
      }

      public String label() {
         return this.name.length() == 0 ? "acc " + this.acc : this.name;
      }
   }
}
