package org.microemu.device.impl;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public final class ButtonName {
   private static Map a = new HashMap();
   public static final ButtonName SOFT1 = new ButtonName();
   public static final ButtonName SOFT2 = new ButtonName();
   public static final ButtonName SOFT3 = new ButtonName();
   public static final ButtonName SELECT = new ButtonName("SEL");
   public static final ButtonName UP = new ButtonName("U");
   public static final ButtonName DOWN = new ButtonName("D");
   public static final ButtonName LEFT = new ButtonName("L");
   public static final ButtonName RIGHT = new ButtonName("R");
   public static final ButtonName BACK_SPACE = new ButtonName();
   public static final ButtonName DELETE = new ButtonName();
   public static final ButtonName KEY_NUM0 = new ButtonName("0");
   public static final ButtonName KEY_NUM1 = new ButtonName("1");
   public static final ButtonName KEY_NUM2 = new ButtonName("2");
   public static final ButtonName KEY_NUM3 = new ButtonName("3");
   public static final ButtonName KEY_NUM4 = new ButtonName("4");
   public static final ButtonName KEY_NUM5 = new ButtonName("5");
   public static final ButtonName KEY_NUM6 = new ButtonName("6");
   public static final ButtonName KEY_NUM7 = new ButtonName("7");
   public static final ButtonName KEY_NUM8 = new ButtonName("8");
   public static final ButtonName KEY_NUM9 = new ButtonName("9");
   public static final ButtonName KEY_STAR = new ButtonName(new String[]{"*", "STAR", "ASTERISK"});
   public static final ButtonName KEY_POUND = new ButtonName(new String[]{"#", "POUND"});
   private String b = "n/a";
   private static Class c;

   public static ButtonName getButtonName(String var0) {
      String var1 = var0.toUpperCase();

      try {
         Field var2;
         if ((var2 = (c == null ? (c = a("org.microemu.device.impl.ButtonName")) : c).getField(var1)).getType() == (c == null ? (c = a("org.microemu.device.impl.ButtonName")) : c)) {
            return (ButtonName)var2.get((Object)null);
         }
      } catch (NoSuchFieldException var3) {
      } catch (IllegalAccessException var4) {
      }

      ButtonName var5;
      if ((var5 = (ButtonName)a.get(var1)) == null) {
         (var5 = new ButtonName()).b = var0;
      }

      return var5;
   }

   private ButtonName() {
   }

   private ButtonName(String var1) {
      a.put(var1, this);
   }

   private ButtonName(String[] var1) {
      for(int var2 = 0; var2 < var1.length; ++var2) {
         a.put(var1[var2], this);
      }

   }

   public final String getName() {
      return this.b;
   }

   public final String toString() {
      return this.b;
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      Field[] var0 = (c == null ? (c = a("org.microemu.device.impl.ButtonName")) : c).getDeclaredFields();

      for(int var1 = 0; var1 < var0.length; ++var1) {
         if (var0[var1].getType() == (c == null ? (c = a("org.microemu.device.impl.ButtonName")) : c)) {
            try {
               ((ButtonName)var0[var1].get((Object)null)).b = var0[var1].getName();
            } catch (IllegalAccessException var2) {
            }
         }
      }

   }
}
