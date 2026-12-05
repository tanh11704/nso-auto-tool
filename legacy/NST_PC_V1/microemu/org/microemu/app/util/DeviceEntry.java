package org.microemu.app.util;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import org.microemu.EmulatorContext;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.log.Logger;

public class DeviceEntry {
   private String a;
   private String b;
   private String c;
   private boolean d;
   private boolean e;
   private String f;
   private EmulatorContext g;

   public DeviceEntry(String var1, String var2, String var3, boolean var4) {
      this(var1, var2, var3, var4, true);
   }

   public DeviceEntry(String var1, String var2, String var3, boolean var4, boolean var5) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
   }

   public DeviceEntry(String var1, String var2, boolean var3, String var4, EmulatorContext var5) {
      this(var1, var2, (String)null, var3, true);
      this.f = var4;
      this.g = var5;
   }

   public boolean canRemove() {
      return this.e;
   }

   public String getDescriptorLocation() {
      if (this.c == null) {
         URL[] var1 = new URL[1];

         try {
            var1[0] = (new File(Config.getConfigPath(), this.b)).toURI().toURL();
            ClassLoader var7 = Common.createExtensionsClassLoader(var1);
            .d var8 = (.d)Class.forName(this.f, true, var7).newInstance();
            .b var2 = new .b(this.g);
            var8.a(var2);
            this.c = var8.getDescriptorLocation();
         } catch (MalformedURLException var3) {
            Logger.error((Throwable)var3);
         } catch (ClassNotFoundException var4) {
            Logger.error((Throwable)var4);
         } catch (InstantiationException var5) {
            Logger.error((Throwable)var5);
         } catch (IllegalAccessException var6) {
            Logger.error((Throwable)var6);
         }
      }

      return this.c;
   }

   public String getFileName() {
      return this.b;
   }

   public void setFileName(String var1) {
      this.b = var1;
   }

   public String getName() {
      return this.a;
   }

   public boolean isDefaultDevice() {
      return this.d;
   }

   public void setDefaultDevice(boolean var1) {
      this.d = var1;
   }

   public boolean equals(DeviceEntry var1) {
      if (var1 == null) {
         return false;
      } else {
         return var1.getDescriptorLocation().equals(this.getDescriptorLocation());
      }
   }

   public String toString() {
      return this.d ? this.a + " (default)" : this.a;
   }
}
