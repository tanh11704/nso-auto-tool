package org.microemu.device;

public class DeviceFactory {
   private static Device a;

   public static Device getDevice() {
      return a;
   }

   public static void setDevice(Device var0) {
      if (a != null) {
         a.destroy();
      }

      var0.init();
      a = var0;
   }
}
