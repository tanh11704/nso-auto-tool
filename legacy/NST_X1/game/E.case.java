import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public final class E extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_qGaigI;
   private static E a;
   private final Command e;
   // $FF: synthetic field
   private static String $s_yt8INc;
   // $FF: synthetic field
   private static int $op_Gc4Kc7;
   // $FF: synthetic field
   private static String $s_m551qa;
   // $FF: synthetic field
   private static String $s_H41nWh;
   // $FF: synthetic field
   private static String $s_i4dvtK;
   // $FF: synthetic field
   private static String $s_B8E29p;
   private final TextField c;
   // $FF: synthetic field
   private static String $s_r3gPWZ;
   private final ChoiceGroup f;
   // $FF: synthetic field
   private static String $s_ezFLca;
   // $FF: synthetic field
   private static String $s_23ZPgZ;
   // $FF: synthetic field
   private static String $s_BJ9afz;
   private final TextField d;
   // $FF: synthetic field
   private static String $s_1yQaof;
   // $FF: synthetic field
   private static String $s_daf2ul;
   private final Command f;
   // $FF: synthetic field
   private static String $s_c6q6oL;
   // $FF: synthetic field
   private static String $s_NeWBzC;
   // $FF: synthetic field
   private static int[] $np_IDmgsJ;

   private E() {
      super($s_m551qa);
      this.e = new Command($s_qGaigI, $np_IDmgsJ[0], $np_IDmgsJ[1]);
      this.f = new Command($s_NeWBzC, $np_IDmgsJ[2], $np_IDmgsJ[3]);
      String var10003 = $s_i4dvtK;
      int var10004 = $np_IDmgsJ[3];
      String[] var10005 = new String[$np_IDmgsJ[3]];
      var10005[$np_IDmgsJ[4]] = $s_23ZPgZ;
      var10005[$np_IDmgsJ[1]] = $s_1yQaof;
      this.f = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.f.setSelectedIndex($np_IDmgsJ[4], B.aF);
      this.f.setSelectedIndex($np_IDmgsJ[1], B.aG);
      this.append(this.f);
      this.append(this.c = new TextField($s_H41nWh, b(B.w), $np_IDmgsJ[5], $np_IDmgsJ[4]));
      this.append(this.d = new TextField($s_B8E29p, b(B.x), $np_IDmgsJ[5], $np_IDmgsJ[4]));
      this.addCommand(this.e);
      this.addCommand(this.f);
      this.setCommandListener(this);
   }

   static {
      $init_V3eO6f();
      $npi_aLpys8();
   }

   // $FF: synthetic method
   private static String $d_j7JAyy9d(byte[] var0) {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-34, -49, 59, 122, -87, 34, -73, -26, 16, 113, 32, -27, 18, -46, -128, -93};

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

   public static E a() {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      if (a == null) {
         a = new E();
      }

      return a;
   }

   private static String b(int[] var0) {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      return var0.length == 0 ? "" : B.a(var0);
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      if (var1 == this.e) {
         B.w = B.a(this.c.getString());
         B.x = B.a(this.d.getString());
         B.aF = (boolean)(this.f.isSelected($np_IDmgsJ[4]) && B.w.length > 0 ? $np_IDmgsJ[1] : $np_IDmgsJ[4]);
         B.aG = (boolean)(this.f.isSelected($np_IDmgsJ[1]) && B.x.length > 0 ? $np_IDmgsJ[1] : $np_IDmgsJ[4]);
         B.y = B.a(B.w);
         B.z = B.a(B.x);
         bF.e($s_r3gPWZ, $s_ezFLca + (B.aF ? "1" : "0") + ";" + (B.aG ? "1" : "0") + ";" + (B.w.length == 0 ? "-" : B.a(B.w)) + ";" + (B.x.length == 0 ? "-" : B.a(B.x)));
         if (!B.aF) {
            B.aH = (boolean)$np_IDmgsJ[4];
         }

         if (!B.aG) {
            bz.cx = (boolean)$np_IDmgsJ[4];
         }

         B.o($s_BJ9afz + (B.aF ? B.a(B.w) : $s_daf2ul) + $s_yt8INc + (B.aG ? B.a(B.x) : $s_daf2ul));
      }

      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   // $FF: synthetic method
   private static void $npi_aLpys8() {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      String var0 = $s_c6q6oL;
      int var1 = var0.length() / 4;
      $np_IDmgsJ = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_IDmgsJ[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_V3eO6f() {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      $s_m551qa = $d_j7JAyy9d(new byte[]{101, 105, 122, -34, 94, -121, -71, -31, -46, -103, 117, -37, -14});
      $s_qGaigI = $d_j7JAyy9d(new byte[]{80, -72, 62, -40, -119, 63});
      $s_NeWBzC = $d_j7JAyy9d(new byte[]{92, -99, 35, 22, -75, -74, 116});
      $s_i4dvtK = $d_j7JAyy9d(new byte[]{101, 105, 122, -34, 94, -121, -71, -25, -46, -103, 117, -60, -80});
      $s_23ZPgZ = $d_j7JAyy9d(new byte[]{92, -99, 32, 4, -128, -76, -126, -67, 124, 98, 78, 84, 27, 9, 6, -88});
      $s_1yQaof = $d_j7JAyy9d(new byte[]{92, -99, 32, 4, -128, -76, -126, -67, 124, 98, 78, 84, 27, 49, 82, -51, -90});
      $s_H41nWh = $d_j7JAyy9d(new byte[]{95, 21, -55, 2, -47, -76, -102, -58, -67, -41, 112, -7, -55, 28, 124, 18, -26, -54, -71, 8, 110, 32, 84, 34, 104, -104, 99, -112, -79, -11, 37, -72});
      $s_B8E29p = $d_j7JAyy9d(new byte[]{95, 21, -55, 2, -47, -76, -102, -34, -37, -33, -69, 25, -81, 90, 119, -38, 84, -64, -122, 60, -71, -28, -41, 69, 23, 104, -74, -124, -76, 2, 30, 69, -54});
      $s_r3gPWZ = $d_j7JAyy9d(new byte[]{69, 105, 122, -34, 111, 102, -102, -66, -5, -50, -95});
      $s_ezFLca = $d_j7JAyy9d(new byte[]{46, 44, -93, -63, 63});
      $s_BJ9afz = $d_j7JAyy9d(new byte[]{101, 105, 122, -34, 94, -121, -71, -31, -46, -103, 117, 78, 72, 8, 90, 18, -36, -119});
      $s_daf2ul = $d_j7JAyy9d(new byte[]{40, -99, 32, 30, -118, -67, -46});
      $s_yt8INc = $d_j7JAyy9d(new byte[]{-124, 102, -114, -2, 120, -98, 75, 61, -11});
      $s_c6q6oL = $d_j7JAyy9d(new byte[]{-92, -30, -18, 73, 62, -44, 43, 21, -99, 63, -45, -71, 104, -5, 20, 116, 116, 50, 30, -99, 14, -124, 123, -36, -90, 2});
   }
}
