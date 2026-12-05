import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemStateListener;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public final class D extends Form implements CommandListener, ItemStateListener {
   // $FF: synthetic field
   private static String $s_iYhPjK;
   // $FF: synthetic field
   private static String $s_wAZAAW;
   // $FF: synthetic field
   private static String $s_0N4C4v;
   // $FF: synthetic field
   private static String $s_EjjZ03;
   // $FF: synthetic field
   private static String $s_dLEfle;
   private final ChoiceGroup d;
   // $FF: synthetic field
   private static String $s_Db0CsX;
   // $FF: synthetic field
   private static String $s_79RRfR;
   private TextField[] a;
   // $FF: synthetic field
   private static String $s_a3GNxJ;
   // $FF: synthetic field
   private static int[] $np_oKhOMe;
   // $FF: synthetic field
   private static String $s_Y5c9LC;
   // $FF: synthetic field
   private static String $s_O936h7;
   // $FF: synthetic field
   private static String $s_b7Zg96;
   private static D a;
   // $FF: synthetic field
   private static String $s_oCUVv2;
   // $FF: synthetic field
   private static String $s_Z3SSX8;
   private TextField b;
   private final ChoiceGroup e;
   private final Command d;
   // $FF: synthetic field
   private static String $s_owD5t6;
   // $FF: synthetic field
   private static int $op_BHzKJO;
   private final Command c;
   // $FF: synthetic field
   private static String $s_Q4WBRs;

   private D() {
      super($s_EjjZ03);
      this.c = new Command($s_owD5t6, $np_oKhOMe[0], $np_oKhOMe[1]);
      this.d = new Command($s_Db0CsX, $np_oKhOMe[2], $np_oKhOMe[3]);
      String var10003 = $s_79RRfR;
      int var10004 = $np_oKhOMe[1];
      String[] var10005 = new String[$np_oKhOMe[3]];
      var10005[$np_oKhOMe[4]] = $s_Q4WBRs;
      var10005[$np_oKhOMe[1]] = $s_a3GNxJ;
      this.d = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.d.setSelectedIndex(B.ag ? $np_oKhOMe[4] : $np_oKhOMe[1], (boolean)$np_oKhOMe[1]);
      this.append(this.d);
      var10003 = $s_b7Zg96;
      var10004 = $np_oKhOMe[1];
      var10005 = new String[$np_oKhOMe[3]];
      var10005[$np_oKhOMe[4]] = $s_0N4C4v;
      var10005[$np_oKhOMe[1]] = $s_O936h7;
      this.e = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.e.setSelectedIndex(B.at == 0 ? $np_oKhOMe[4] : $np_oKhOMe[1], (boolean)$np_oKhOMe[1]);
      this.append(this.e);
      this.m(B.at);
      this.addCommand(this.c);
      this.addCommand(this.d);
      this.setCommandListener(this);
      this.setItemStateListener(this);
   }

   static {
      $init_2PHrir();
      $npi_Jd5Zax();
   }

   // $FF: synthetic method
   private static String $d_hwTfPPWm(byte[] var0) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-25, 118, -101, -83, 121, 3, 49, -101, 14, -72, -92, -36, 120, 59, 74, 3};

      for(int var3 = 0; var3 < var1; ++var3) {
         int var4 = var0[var3] & 255;
         var4 ^= var3 * 13 & 255;
         var4 ^= var7[var3 * 7 + 3 & 15] & 255;
         var4 = var4 - (var7[var3 & 15] & 255) & 255;
         var2[var3] = (byte)var4;
      }

      int var5 = 0;

      for(int var9 = 0; var9 < var1; ++var9) {
         var5 = var5 * 31 + (var2[var9] & 255) & '\uffff';
      }

      int var6 = (var0[var1] & 255) << 8 | var0[var1 + 1] & 255;
      if (var5 != var6) {
         return "";
      } else {
         try {
            return new String(var2, 0, var1, "UTF-8");
         } catch (Exception var8) {
            return "";
         }
      }
   }

   private void m(int var1) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      while(this.size() > $np_oKhOMe[3]) {
         this.delete(this.size() - $np_oKhOMe[1]);
      }

      this.a = null;
      this.b = null;
      if (var1 == 0) {
         this.a = new TextField[$np_oKhOMe[5]];

         for(int var4 = $np_oKhOMe[4]; var4 < $np_oKhOMe[5]; ++var4) {
            String var3 = var4 < B.g.size() ? (String)B.g.elementAt(var4) : "";
            this.a[var4] = new TextField($s_Y5c9LC + (var4 + $np_oKhOMe[1]) + ":", var3, $np_oKhOMe[6], $np_oKhOMe[4]);
            this.append(this.a[var4]);
         }

      } else {
         String var2 = B.i != null && B.at == $np_oKhOMe[1] ? B.i : "";
         this.b = new TextField($s_iYhPjK, var2, $np_oKhOMe[6], $np_oKhOMe[4]);
         this.append(this.b);
      }
   }

   public void itemStateChanged(Item var1) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      if (var1 == this.e) {
         this.m(this.e.getSelectedIndex());
      }

   }

   // $FF: synthetic method
   private static void $npi_Jd5Zax() {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      String var0 = $s_dLEfle;
      int var1 = var0.length() / 4;
      $np_oKhOMe = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_oKhOMe[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void bl() {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      a = new D();
      Display.getDisplay(GameMidlet.a).setCurrent(a);
   }

   // $FF: synthetic method
   private static void $init_2PHrir() {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      $s_EjjZ03 = $d_hwTfPPWm(new byte[]{-123, 66, 99, 53, -82, 1, -20, 124, 117, -53, -32, -110});
      $s_owD5t6 = $d_hwTfPPWm(new byte[]{-98, -107, 39, 11, -119, 63});
      $s_Db0CsX = $d_hwTfPPWm(new byte[]{-106, 119, 102, 89, 45, 7, 5, -69});
      $s_79RRfR = $d_hwTfPPWm(new byte[]{-106, 65, 16, 78, 45, 1, -19, -103, 54, -50, 93, 21, -26, -106, 85, 64});
      $s_Q4WBRs = $d_hwTfPPWm(new byte[]{-124, -2, 57, 115, -38, 83, -25, 50, 54, -55, -2, 34, -25, 29, 72, -53, -60, -16});
      $s_a3GNxJ = $d_hwTfPPWm(new byte[]{-106, -2, 57, 117, -38, 83, -25, 50, 54, -55, -2, 34, -25, 29, 72, -53, 107, -96});
      $s_b7Zg96 = $d_hwTfPPWm(new byte[]{-112, 126, 104, -28, -38, 5, -127, 111, -4, 22, -21});
      $s_0N4C4v = $d_hwTfPPWm(new byte[]{-103, -2, 58, 99, -43, 83, -46, 124, 26, -55, -2, 34, -25, 29, 72, -53, 100, 44});
      $s_O936h7 = $d_hwTfPPWm(new byte[]{-110, 118, 101, -28, -40, -74, -92, 40, -102, -56, 54, -9, 44, 75, 53, 34});
      $s_Y5c9LC = $d_hwTfPPWm(new byte[]{-106, 119, 50, 100, -48, 27, 36, 51, -61, -107, 116, 34, -97, 47, -95});
      $s_iYhPjK = $d_hwTfPPWm(new byte[]{-106, -112, 41, 50, -82, 7, -42, 67, 10, 119, 101, 19, -31, 65, -33, -54, 50, 64, -46, -29, -76, 56, 110});
      $s_Z3SSX8 = $d_hwTfPPWm(new byte[]{-112, -112, 87, 53, -82, 26, -25, 42, -57, 54, 34, 38, 57, 8, -98, 5, -1, -96, 39, -31, -26, 76, 116, 85, 48, -74, -13, -91, 95});
      $s_oCUVv2 = $d_hwTfPPWm(new byte[]{-121, 119, 13, 116, -19, 83, -22, 33, 91, -100, 107, 36, -97, 76, -72, 22, 40, -17, -109, -26, 56, -109, 55, 4, 73, -8, -31, 68, 17, -112, -120, 93, 89, -98, 104});
      $s_wAZAAW = $d_hwTfPPWm(new byte[]{6, -81, 50, 121, -82, 31, -126, 105, 55, 54, -33, 57, -21, 73, -33, -54, 50, 64, -46, -29, 123, -97});
      $s_dLEfle = $d_hwTfPPWm(new byte[]{74, -33, -9, -104, 78, 115, 68, -66, -70, 86, -98, -73, 127, -40, -1, -66, -102, 15, 7, 84, 126, 35, 20, -14, -22, 102, 78, 68, 70, 47});
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      if (var1 == this.c) {
         B.ag = (boolean)(this.d.getSelectedIndex() == 0 ? $np_oKhOMe[1] : $np_oKhOMe[4]);
         if ((B.at = this.e.getSelectedIndex()) == 0) {
            aL var3;
            if ((var3 = aL.f()) == null || var3.s == null) {
               B.o($s_Z3SSX8);
               return;
            }

            B.i = var3.s;
            B.g.removeAllElements();
            if (this.a != null) {
               for(int var4 = $np_oKhOMe[4]; var4 < this.a.length; ++var4) {
                  String var5;
                  if ((var5 = this.a[var4].getString().trim()).length() > 0) {
                     B.g.addElement(var5);
                  }
               }
            }
         } else {
            if (this.b == null || this.b.getString().trim().length() == 0) {
               B.o($s_oCUVv2);
               return;
            }

            B.i = this.b.getString().trim();
            B.g.removeAllElements();
         }

         B.bf();
         B.bh();
         B.o($s_wAZAAW);
      }

      a = null;
      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }
}
