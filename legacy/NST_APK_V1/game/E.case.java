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
   private final ChoiceGroup f;
   // $FF: synthetic field
   private static String $s_c6q6oL;
   // $FF: synthetic field
   private static String $s_BJ9afz;
   private final Command f;
   // $FF: synthetic field
   private static String $s_daf2ul;
   private final TextField c;
   // $FF: synthetic field
   private static String $s_NeWBzC;
   // $FF: synthetic field
   private static String $s_ezFLca;
   private static E a;
   // $FF: synthetic field
   private static String $s_23ZPgZ;
   private final Command e;
   // $FF: synthetic field
   private static String $s_i4dvtK;
   // $FF: synthetic field
   private static String $s_yt8INc;
   // $FF: synthetic field
   private static String $s_H41nWh;
   // $FF: synthetic field
   private static int[] $np_IDmgsJ;
   // $FF: synthetic field
   private static int $op_Gc4Kc7;
   // $FF: synthetic field
   private static String $s_qGaigI;
   // $FF: synthetic field
   private static String $s_B8E29p;
   private final TextField d;
   // $FF: synthetic field
   private static String $s_r3gPWZ;
   // $FF: synthetic field
   private static String $s_m551qa;
   // $FF: synthetic field
   private static String $s_1yQaof;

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
      this.f.setSelectedIndex($np_IDmgsJ[4], B.aD);
      this.f.setSelectedIndex($np_IDmgsJ[1], B.aE);
      this.append(this.f);
      this.append(this.c = new TextField($s_H41nWh, b(B.r), $np_IDmgsJ[5], $np_IDmgsJ[4]));
      this.append(this.d = new TextField($s_B8E29p, b(B.s), $np_IDmgsJ[5], $np_IDmgsJ[4]));
      this.addCommand(this.e);
      this.addCommand(this.f);
      this.setCommandListener(this);
   }

   static {
      $init_V3eO6f();
      $npi_aLpys8();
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

   private static String b(int[] var0) {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      return var0.length == 0 ? "" : B.a(var0);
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

   // $FF: synthetic method
   private static String $d_j7JAyy9d(byte[] var0) {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{44, -110, -25, 29, 47, 98, -53, -122, 59, -9, -65, -67, -84, -13, 8, -83};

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

   public void commandAction(Command var1, Displayable var2) {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      if (var1 == this.e) {
         B.r = B.a(this.c.getString());
         B.s = B.a(this.d.getString());
         B.aD = (boolean)(this.f.isSelected($np_IDmgsJ[4]) && B.r.length > 0 ? $np_IDmgsJ[1] : $np_IDmgsJ[4]);
         B.aE = (boolean)(this.f.isSelected($np_IDmgsJ[1]) && B.s.length > 0 ? $np_IDmgsJ[1] : $np_IDmgsJ[4]);
         B.t = B.a(B.r);
         B.u = B.a(B.s);
         bG.e($s_r3gPWZ, $s_ezFLca + (B.aD ? "1" : "0") + ";" + (B.aE ? "1" : "0") + ";" + (B.r.length == 0 ? "-" : B.a(B.r)) + ";" + (B.s.length == 0 ? "-" : B.a(B.s)));
         if (!B.aD) {
            B.aF = (boolean)$np_IDmgsJ[4];
         }

         if (!B.aE) {
            bA.cv = (boolean)$np_IDmgsJ[4];
         }

         B.m($s_BJ9afz + (B.aD ? B.a(B.r) : $s_daf2ul) + $s_yt8INc + (B.aE ? B.a(B.s) : $s_daf2ul));
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   // $FF: synthetic method
   private static void $init_V3eO6f() {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      $s_m551qa = $d_j7JAyy9d(new byte[]{112, -75, -45, -112, -42, 59, -124, -57, 95, -49, 80, -37, -14});
      $s_qGaigI = $d_j7JAyy9d(new byte[]{101, -22, 31, -114, -119, 63});
      $s_NeWBzC = $d_j7JAyy9d(new byte[]{105, -63, 42, -40, 49, -74, 116});
      $s_i4dvtK = $d_j7JAyy9d(new byte[]{112, -75, -45, -112, -42, 59, -124, -63, 95, -49, 80, -60, -80});
      $s_23ZPgZ = $d_j7JAyy9d(new byte[]{105, -63, 41, -54, 4, 8, -113, -101, -55, 32, 41, 126, -31, -32, 6, -88});
      $s_1yQaof = $d_j7JAyy9d(new byte[]{105, -63, 41, -54, 4, 8, -113, -101, -55, 32, 41, 126, -31, -104, -102, -51, -90});
      $s_H41nWh = $d_j7JAyy9d(new byte[]{110, 73, 64, -60, 85, 8, -89, -96, -114, -115, 87, 35, 87, -9, -92, -94, 87, -104, 48, 94, -26, 28, 65, 68, 101, -50, 122, -102, 63, 92, 37, -72});
      $s_B8E29p = $d_j7JAyy9d(new byte[]{110, 73, 64, -60, 85, 8, -89, -72, 84, -123, -110, -125, 117, 53, -65, 122, -127, 98, 55, -78, 13, 88, -62, 99, 112, 62, -111, -82, 50, 109, -90, 69, -54});
      $s_r3gPWZ = $d_j7JAyy9d(new byte[]{-112, -75, -45, -112, -25, 90, -89, -104, 116, -50, -95});
      $s_ezFLca = $d_j7JAyy9d(new byte[]{-65, 118, -86, -63, 63});
      $s_BJ9afz = $d_j7JAyy9d(new byte[]{112, -75, -45, -112, -42, 59, -124, -57, 95, -49, 80, 84, -42, -29, -126, -94, -36, -119});
      $s_daf2ul = $d_j7JAyy9d(new byte[]{-67, -63, 41, -48, 58, -67, -46});
      $s_yt8INc = $d_j7JAyy9d(new byte[]{81, -68, -113, 112, -20, 34, 86, 61, -11});
      $s_c6q6oL = $d_j7JAyy9d(new byte[]{49, 32, 111, 61, -74, -24, 118, -13, -18, 101, -54, 99, -74, 82, -36, -64, -31, -16, -97, -47, -122, -72, 38, -6, -90, 2});
   }
}
