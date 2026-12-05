package org.microemu.device.j2se;

import java.util.HashMap;
import java.util.Map;
import org.microemu.device.impl.ButtonName;

public class J2SEButtonDefaultKeyCodes {
   private static Map a = new HashMap();
   private static Map b = new HashMap();

   public static int[] getKeyCodes(ButtonName var0) {
      .bQ var1;
      return (var1 = (.bQ)a.get(var0)) == null ? new int[0] : var1.a;
   }

   public static String getCharCodes(ButtonName var0) {
      .bQ var1;
      return (var1 = (.bQ)a.get(var0)) == null ? "" : var1.b;
   }

   private static .bQ a(ButtonName var0, int var1) {
      .bQ var2;
      (var2 = new .bQ((byte)0)).a = new int[]{var1};
      a.put(var0, var2);
      b.put(var1, var0);
      return var2;
   }

   private static .bQ a(ButtonName var0, int var1, int var2) {
      .bQ var3;
      (var3 = new .bQ((byte)0)).a = new int[]{var1, var2};
      a.put(var0, var3);
      b.put(var1, var0);
      return var3;
   }

   public static ButtonName getBackwardCompatibleName(int var0) {
      return (ButtonName)b.get(var0);
   }

   static {
      a(ButtonName.SOFT1, 112);
      a(ButtonName.SOFT2, 113);
      a(ButtonName.SELECT, 10);
      a(ButtonName.UP, 38, 224);
      a(ButtonName.DOWN, 40, 225);
      a(ButtonName.LEFT, 37, 226);
      a(ButtonName.RIGHT, 39, 227);
      a(ButtonName.BACK_SPACE, 8);
      a(ButtonName.DELETE, 12, 127);
      a(ButtonName.KEY_NUM0, 48, 96).b = "0";
      a(ButtonName.KEY_NUM1, 49, 97).b = "1";
      a(ButtonName.KEY_NUM2, 50, 98).b = "2";
      a(ButtonName.KEY_NUM3, 51, 99).b = "3";
      a(ButtonName.KEY_NUM4, 52, 100).b = "4";
      a(ButtonName.KEY_NUM5, 53, 101).b = "5";
      a(ButtonName.KEY_NUM6, 54, 102).b = "6";
      a(ButtonName.KEY_NUM7, 55, 103).b = "7";
      a(ButtonName.KEY_NUM8, 56, 104).b = "8";
      a(ButtonName.KEY_NUM9, 57, 105).b = "9";
      a(ButtonName.KEY_STAR, 106, 151).b = "*";
      a(ButtonName.KEY_POUND, 31, 109).b = "#";
   }
}
