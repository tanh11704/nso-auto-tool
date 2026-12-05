package org.microemu.device.j2se;

import java.util.Hashtable;
import java.util.StringTokenizer;
import org.microemu.device.impl.Button;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Shape;

public class J2SEButton implements Button {
   private String b;
   private ButtonName c;
   private Shape d;
   private int[] e;
   private String f;
   private int g;
   private Hashtable h;
   boolean a;
   private static Class i;

   J2SEButton(ButtonName var1) {
      this(20002, var1.getName(), (Shape)null, Integer.MIN_VALUE, (String)null, (String)null, (Hashtable)null, false);
   }

   public J2SEButton(int var1, String var2, Shape var3, int var4, String var5, String var6, Hashtable var7, boolean var8) {
      this.b = var2;
      this.d = var3;
      if (var1 >= 20002) {
         this.c = ButtonName.getButtonName(var2);
      } else {
         this.c = J2SEButtonDefaultKeyCodes.getBackwardCompatibleName(a(var5));
         if (this.c == null) {
            this.c = ButtonName.getButtonName(var2);
         }
      }

      J2SEButton var10000;
      boolean var10001;
      if (var1 >= 20002) {
         var10000 = this;
         var10001 = var8;
      } else {
         var10000 = this;
         var10001 = this.c == ButtonName.KEY_POUND;
      }

      var10000.a = var10001;
      if (var4 == Integer.MIN_VALUE) {
         this.g = ButtonDetaultDeviceKeyCodes.getKeyCode(this.c);
      } else {
         this.g = var4;
      }

      if (var5 != null) {
         StringTokenizer var9 = new StringTokenizer(var5, " ");

         while(var9.hasMoreTokens()) {
            int var10;
            if ((var10 = a(var9.nextToken())) != -1) {
               if (this.e == null) {
                  this.e = new int[1];
               } else {
                  int[] var11 = new int[this.e.length + 1];
                  System.arraycopy(this.e, 0, var11, 0, this.e.length);
                  this.e = var11;
               }

               this.e[this.e.length - 1] = var10;
            }
         }
      }

      if (this.e == null || this.e.length == 0) {
         this.e = J2SEButtonDefaultKeyCodes.getKeyCodes(this.c);
      }

      if (var6 != null) {
         this.f = var6;
      } else {
         this.f = J2SEButtonDefaultKeyCodes.getCharCodes(this.c);
      }

      this.h = var7;
   }

   public int getKeyboardKey() {
      return this.e.length == 0 ? 0 : this.e[0];
   }

   public int getKeyCode() {
      return this.g;
   }

   public ButtonName getFunctionalName() {
      return this.c;
   }

   public int[] getKeyboardKeyCodes() {
      return this.e;
   }

   public char[] getKeyboardCharCodes() {
      return this.f == null ? new char[0] : this.f.toCharArray();
   }

   public boolean isModeChange() {
      return this.a;
   }

   public char[] getChars(int var1) {
      char[] var2 = null;
      switch (var1) {
         case 1:
            var2 = (char[])this.h.get("123");
            break;
         case 2:
            var2 = (char[])this.h.get("ABC");
            break;
         case 3:
            var2 = (char[])this.h.get("abc");
      }

      if (var2 == null) {
         var2 = (char[])this.h.get("common");
      }

      if (var2 == null) {
         var2 = new char[0];
      }

      return var2;
   }

   public boolean isChar(char var1, int var2) {
      if (this.h == null) {
         return false;
      } else {
         var1 = Character.toLowerCase(var1);
         char[] var5;
         if ((var5 = this.getChars(var2)) != null) {
            for(int var3 = 0; var3 < var5.length; ++var3) {
               if (var1 == Character.toLowerCase(var5[var3])) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public String getName() {
      return this.b;
   }

   public Shape getShape() {
      return this.d;
   }

   private static int a(String var0) {
      int var1;
      try {
         var1 = (i == null ? (i = b("java.awt.event.KeyEvent")) : i).getField(var0).getInt((Object)null);
      } catch (Exception var3) {
         try {
            var1 = Integer.parseInt(var0);
         } catch (NumberFormatException var2) {
            var1 = -1;
         }
      }

      return var1;
   }

   private static Class b(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
