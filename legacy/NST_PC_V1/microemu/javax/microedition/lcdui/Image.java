package javax.microedition.lcdui;

import java.io.InputStream;
import org.microemu.device.DeviceFactory;

public class Image {
   public static Image createImage(int var0, int var1) {
      if (var0 > 0 && var1 > 0) {
         return DeviceFactory.getDevice().getDeviceDisplay().createImage(var0, var1);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static Image createImage(String var0) {
      return DeviceFactory.getDevice().getDeviceDisplay().createImage(var0);
   }

   public static Image createImage(Image var0) {
      return DeviceFactory.getDevice().getDeviceDisplay().createImage(var0);
   }

   public static Image createImage(byte[] var0, int var1, int var2) {
      return DeviceFactory.getDevice().getDeviceDisplay().createImage(var0, var1, var2);
   }

   public Graphics getGraphics() {
      throw new IllegalStateException("Image is immutable");
   }

   public int getHeight() {
      return 0;
   }

   public int getWidth() {
      return 0;
   }

   public boolean isMutable() {
      return false;
   }

   public void getRGB(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
   }

   public static Image createImage(InputStream var0) {
      return DeviceFactory.getDevice().getDeviceDisplay().createImage(var0);
   }

   public static Image createImage(Image var0, int var1, int var2, int var3, int var4, int var5) {
      return DeviceFactory.getDevice().getDeviceDisplay().createImage(var0, var1, var2, var3, var4, var5);
   }

   public static Image createRGBImage(int[] var0, int var1, int var2, boolean var3) {
      return DeviceFactory.getDevice().getDeviceDisplay().createRGBImage(var0, var1, var2, var3);
   }
}
