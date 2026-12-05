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
   private static String $s_i4dvtK;
   private final ChoiceGroup f;
   private final Command e;
   // $FF: synthetic field
   private static String $s_daf2ul;
   private final TextField c;
   // $FF: synthetic field
   private static String $s_BJ9afz;
   // $FF: synthetic field
   private static String $s_yt8INc;
   // $FF: synthetic field
   private static String $s_r3gPWZ;
   private final TextField d;
   // $FF: synthetic field
   private static int[] $np_IDmgsJ;
   // $FF: synthetic field
   private static String $s_B8E29p;
   // $FF: synthetic field
   private static String $s_ezFLca;
   // $FF: synthetic field
   private static String $s_H41nWh;
   // $FF: synthetic field
   private static String $s_1yQaof;
   private static E a;
   // $FF: synthetic field
   private static String $s_23ZPgZ;
   // $FF: synthetic field
   private static String $s_NeWBzC;
   // $FF: synthetic field
   private static int $op_Gc4Kc7;
   // $FF: synthetic field
   private static String $s_c6q6oL;
   // $FF: synthetic field
   private static String $s_m551qa;
   // $FF: synthetic field
   private static String $s_qGaigI;
   private final Command f;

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
   private static void $init_V3eO6f() {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      $s_m551qa = $d_j7JAyy9d(new byte[]{87, -67, -1, -8, 60, -113, -59, -62, -7, 70, 85, -37, -14});
      $s_qGaigI = $d_j7JAyy9d(new byte[]{90, 18, -69, -10, -119, 63});
      $s_NeWBzC = $d_j7JAyy9d(new byte[]{94, 41, -90, 32, -125, -74, 116});
      $s_i4dvtK = $d_j7JAyy9d(new byte[]{87, -67, -1, -8, 60, -113, -59, -60, -7, 70, 85, -60, -80});
      $s_23ZPgZ = $d_j7JAyy9d(new byte[]{94, 41, -91, 50, -114, -96, -62, 14, -117, 19, -116, 23, -1, -59, 6, -88});
      $s_1yQaof = $d_j7JAyy9d(new byte[]{94, 41, -91, 50, -114, -96, -62, 14, -117, 19, -116, 23, -1, -35, -110, -51, -90});
      $s_H41nWh = $d_j7JAyy9d(new byte[]{81, -79, 76, 76, -65, -96, 58, -29, -54, -124, 82, -76, 81, -16, -80, -9, -88, 96, 60, 38, 12, 52, 24, 47, 31, 105, -33, -37, 41, 121, 37, -72});
      $s_B8E29p = $d_j7JAyy9d(new byte[]{81, -79, 76, 76, -65, -96, 58, -21, -16, -116, 23, 84, 115, 50, -73, -113, -26, 106, 3, 58, -73, -16, -97, 6, 52, 57, 116, -57, 42, 106, 94, 69, -54});
      $s_r3gPWZ = $d_j7JAyy9d(new byte[]{119, -67, -1, -8, -19, 110, 58, 11, 16, -50, -95});
      $s_ezFLca = $d_j7JAyy9d(new byte[]{-128, 126, 38, -63, 63});
      $s_BJ9afz = $d_j7JAyy9d(new byte[]{87, -67, -1, -8, 60, -113, -59, -62, -7, 70, 85, 61, -50, -60, -102, -9, -36, -119});
      $s_daf2ul = $d_j7JAyy9d(new byte[]{-126, 41, -91, 56, -120, -67, -46});
      $s_yt8INc = $d_j7JAyy9d(new byte[]{54, -60, 11, -40, -42, -122, 11, 61, -11});
      $s_c6q6oL = $d_j7JAyy9d(new byte[]{22, 72, 107, -121, 28, -64, 107, -106, -86, -20, 47, -12, -82, -109, 40, 17, -58, -104, -101, 91, 44, -112, 59, 109, -90, 2});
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
         B.aD = (boolean)(this.f.isSelected($np_IDmgsJ[4]) && B.w.length > 0 ? $np_IDmgsJ[1] : $np_IDmgsJ[4]);
         B.aE = (boolean)(this.f.isSelected($np_IDmgsJ[1]) && B.x.length > 0 ? $np_IDmgsJ[1] : $np_IDmgsJ[4]);
         B.y = B.a(B.w);
         B.z = B.a(B.x);
         bG.e($s_r3gPWZ, $s_ezFLca + (B.aD ? "1" : "0") + ";" + (B.aE ? "1" : "0") + ";" + (B.w.length == 0 ? "-" : B.a(B.w)) + ";" + (B.x.length == 0 ? "-" : B.a(B.x)));
         if (!B.aD) {
            B.aF = (boolean)$np_IDmgsJ[4];
         }

         if (!B.aE) {
            bA.cv = (boolean)$np_IDmgsJ[4];
         }

         B.m($s_BJ9afz + (B.aD ? B.a(B.w) : $s_daf2ul) + $s_yt8INc + (B.aE ? B.a(B.x) : $s_daf2ul));
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   // $FF: synthetic method
   private static String $d_j7JAyy9d(byte[] var0) {
      if ($op_Gc4Kc7 != $op_Gc4Kc7) {
         int var10000 = $op_Gc4Kc7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-112, 74, 59, -122, 83, -96, 33, -99, 42, -94, 15, -24, -81, 4, 62, 123};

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
}
