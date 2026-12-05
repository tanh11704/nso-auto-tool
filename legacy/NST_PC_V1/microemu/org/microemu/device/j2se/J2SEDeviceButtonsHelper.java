package org.microemu.device.j2se;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.log.Logger;

public class J2SEDeviceButtonsHelper {
   private static Map a = new WeakHashMap();
   private static Class b;

   public static SoftButton getSoftButton(MouseEvent var0) {
      Iterator var1 = DeviceFactory.getDevice().getSoftButtons().iterator();

      while(var1.hasNext()) {
         SoftButton var2;
         Rectangle var3;
         if ((var2 = (SoftButton)var1.next()).isVisible() && (var3 = var2.getPaintable()) != null && var3.contains(var0.getX(), var0.getY())) {
            return var2;
         }
      }

      return null;
   }

   public static J2SEButton getSkinButton(MouseEvent var0) {
      Enumeration var1 = DeviceFactory.getDevice().getButtons().elements();

      while(var1.hasMoreElements()) {
         J2SEButton var2;
         if ((var2 = (J2SEButton)var1.nextElement()).getShape() != null && var2.getShape().contains(var0.getX(), var0.getY())) {
            return var2;
         }
      }

      return null;
   }

   public static J2SEButton getButton(KeyEvent var0) {
      .bS var1;
      J2SEButton var2;
      return (var2 = (J2SEButton)(var1 = a()).b.get(new Integer(var0.getKeyChar()))) != null ? var2 : (J2SEButton)var1.a.get(new Integer(var0.getKeyCode()));
   }

   public static J2SEButton getButton(ButtonName var0) {
      return (J2SEButton)a().c.get(var0);
   }

   private static .bS a() {
      Device var0 = DeviceFactory.getDevice();
      synchronized(b == null ? (b = a("org.microemu.device.j2se.J2SEDeviceButtonsHelper")) : b) {
         .bS var1;
         if ((var1 = (.bS)a.get(var0)) == null) {
            var1 = new .bS((byte)0);
            boolean var3 = false;
            Enumeration var4 = var0.getButtons().elements();

            while(var4.hasMoreElements()) {
               J2SEButton var5;
               int[] var6 = (var5 = (J2SEButton)var4.nextElement()).getKeyboardKeyCodes();

               for(int var7 = 0; var7 < var6.length; ++var7) {
                  var1.a.put(new Integer(var6[var7]), var5);
               }

               char[] var12 = var5.getKeyboardCharCodes();

               for(int var11 = 0; var11 < var12.length; ++var11) {
                  var1.b.put(new Integer(var12[var11]), var5);
               }

               var1.c.put(var5.getFunctionalName(), var5);
               if (var5.isModeChange()) {
                  var3 = true;
               }
            }

            if (!var3) {
               J2SEButton var10;
               if ((var10 = (J2SEButton)var1.c.get(ButtonName.KEY_POUND)) != null) {
                  var10.a = true;
               } else {
                  Logger.warn("Device has no ModeChange and POUND buttons");
               }
            }

            if (var1.c.get(ButtonName.DELETE) == null) {
               var0.getButtons().add(new J2SEButton(ButtonName.DELETE));
            }

            if (var1.c.get(ButtonName.BACK_SPACE) == null) {
               var0.getButtons().add(new J2SEButton(ButtonName.BACK_SPACE));
            }

            var1 = var1;
         }

         return var1;
      }
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
