package org.microemu.device.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class ButtonDetaultDeviceKeyCodes {
   private static Map a = new HashMap();
   private static Map b = new HashMap();

   public static int getKeyCode(ButtonName var0) {
      Integer var1;
      return (var1 = (Integer)a.get(var0)) != null ? var1 : 0;
   }

   public static int getGameAction(ButtonName var0) {
      Integer var1;
      return (var1 = (Integer)b.get(var0)) != null ? var1 : 0;
   }

   public static ButtonName getButtonNameByGameAction(int var0) {
      Integer var1 = var0;
      if (b.containsValue(var1)) {
         Iterator var2 = b.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3;
            if ((var3 = (Map.Entry)var2.next()).getValue().equals(var1)) {
               return (ButtonName)var3.getKey();
            }
         }
      }

      throw new IllegalArgumentException("Illegal action " + var0);
   }

   private static void a(ButtonName var0, int var1) {
      a.put(var0, var1);
   }

   private static void a(ButtonName var0, int var1, int var2) {
      a(var0, var1);
      b.put(var0, var2);
   }

   static {
      a(ButtonName.SOFT1, -6);
      a(ButtonName.SOFT2, -7);
      a(ButtonName.SELECT, -5, 8);
      a(ButtonName.UP, -1, 1);
      a(ButtonName.DOWN, -2, 6);
      a(ButtonName.LEFT, -3, 2);
      a(ButtonName.RIGHT, -4, 5);
      a(ButtonName.BACK_SPACE, -8);
      a(ButtonName.KEY_NUM0, 48);
      a(ButtonName.KEY_NUM1, 49, 9);
      a(ButtonName.KEY_NUM2, 50);
      a(ButtonName.KEY_NUM3, 51, 10);
      a(ButtonName.KEY_NUM4, 52);
      a(ButtonName.KEY_NUM5, 53);
      a(ButtonName.KEY_NUM6, 54);
      a(ButtonName.KEY_NUM7, 55, 11);
      a(ButtonName.KEY_NUM8, 56);
      a(ButtonName.KEY_NUM9, 57, 12);
      a(ButtonName.KEY_STAR, 42);
      a(ButtonName.KEY_POUND, 35);
   }
}
