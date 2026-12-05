package org.microemu.app;

import java.util.ArrayList;
import org.microemu.EmulatorContext;
import org.microemu.app.util.DeviceEntry;
import org.microemu.log.Logger;

public class Headless {
   private Common a;
   private EmulatorContext b = new .J(this);
   private static Class c;

   public Headless() {
      this.a = new Common(this.b);
   }

   public static void main(String[] var0) {
      StringBuffer var1 = new StringBuffer();
      ArrayList var2;
      (var2 = new ArrayList()).add("--rms");
      var2.add("memory");

      for(int var3 = 0; var3 < var0.length; ++var3) {
         var2.add(var0[var3]);
         if (var1.length() != 0) {
            var1.append(", ");
         }

         var1.append("[").append(var0[var3]).append("]");
      }

      if (var0.length > 0) {
         Logger.debug("headless arguments", var1.toString());
      }

      Headless var5 = new Headless();
      DeviceEntry var4 = new DeviceEntry("Default device", (String)null, "org/microemu/device/default/device.xml", true, false);
      var5.a.initParams(var2, var4, c == null ? (c = a("org.microemu.device.j2se.J2SEDevice")) : c);
      var5.a.initMIDlet(true);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
