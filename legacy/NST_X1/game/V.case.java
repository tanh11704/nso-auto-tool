import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public class V extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_BOwX1c;
   // $FF: synthetic field
   private static String $s_5LYpGl;
   private ChoiceGroup q;
   // $FF: synthetic field
   private static String $s_aUoWXr;
   // $FF: synthetic field
   private static int[] $np_Emzi2O;
   // $FF: synthetic field
   private static String $s_jwpxlC;
   // $FF: synthetic field
   private static int $op_4XFARa;
   // $FF: synthetic field
   private static String $s_dfuNPK;
   // $FF: synthetic field
   private static String $s_cIAPBM;
   // $FF: synthetic field
   private static String $s_TG4vEE;
   // $FF: synthetic field
   private static String $s_229sLr;
   private Command p;
   private ChoiceGroup p;
   // $FF: synthetic field
   private static String $s_g2VukD;
   // $FF: synthetic field
   private static String $s_weIg2L;
   // $FF: synthetic field
   private static String $s_dyqLf3;
   // $FF: synthetic field
   private static String $s_xrz4k0;
   // $FF: synthetic field
   private static String $s_xDEkgr;
   // $FF: synthetic field
   private static String $s_IAY0fE;
   // $FF: synthetic field
   private static String $s_XFOwTa;
   // $FF: synthetic field
   private static String $s_5mjBYK;
   // $FF: synthetic field
   private static String $s_It4d9R;
   // $FF: synthetic field
   private static String $s_cFS8g0;
   // $FF: synthetic field
   private static String $s_xoYWa3;

   public V() {
      super($s_5mjBYK);
      String var10004 = $s_5LYpGl;
      int var10005 = $np_Emzi2O[0];
      String[] var10006 = new String[$np_Emzi2O[1]];
      var10006[$np_Emzi2O[2]] = $s_5LYpGl;
      var10006[$np_Emzi2O[0]] = $s_xDEkgr;
      this.append(this.p = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_weIg2L;
      var10005 = $np_Emzi2O[0];
      var10006 = new String[$np_Emzi2O[1]];
      var10006[$np_Emzi2O[2]] = $s_xoYWa3;
      var10006[$np_Emzi2O[0]] = $s_xrz4k0;
      this.append(this.q = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.addCommand(this.p = new Command($s_XFOwTa, $np_Emzi2O[3], $np_Emzi2O[2]));
      this.addCommand(new Command($s_jwpxlC, $np_Emzi2O[4], $np_Emzi2O[2]));
      this.setCommandListener(this);
      this.p.setSelectedIndex(B.aE ? $np_Emzi2O[2] : $np_Emzi2O[0], (boolean)$np_Emzi2O[0]);
      this.q.setSelectedIndex(B.aR, (boolean)$np_Emzi2O[0]);
   }

   static {
      $init_jxH9Z1();
      $npi_N455jq();
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      if (var1 == this.p) {
         int var3 = this.p.getSelectedIndex();
         int var4 = this.q.getSelectedIndex();
         if (var3 == $np_Emzi2O[0]) {
            if (B.aE) {
               B.aE = (boolean)$np_Emzi2O[2];
               B.o($s_IAY0fE);
               B.p($s_g2VukD);
            }
         } else {
            if (B.c instanceof w) {
               B.o($s_It4d9R);
               B.c = null;
               B.p($s_cIAPBM);
            }

            B.aE = (boolean)$np_Emzi2O[0];
            B.aR = var4;
            B.R = 0L;
            B.S = 0L;
            B.T = System.currentTimeMillis();
            String var5 = var4 == 0 ? $s_BOwX1c : $s_dyqLf3;
            B.o($s_TG4vEE + var5 + ")");
            B.p($s_229sLr + var5 + $s_dfuNPK + cE.W + $s_cFS8g0 + aL.f().ck + "," + aL.f().cl + ")");
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   // $FF: synthetic method
   private static void $init_jxH9Z1() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      $s_5mjBYK = $d_3OiOA4an(new byte[]{28, 30, 91, -86, -39, 13, 64, -93, -25, 105, 102, 113, -128, -126, 72, -44, -17, 23, 30, -82, -104, 35, -44, -5});
      $s_5LYpGl = $d_3OiOA4an(new byte[]{29, -78, -123, 108, -115, 38, 98});
      $s_xDEkgr = $d_3OiOA4an(new byte[]{11, -78, -123, 106, -115, -51, -78});
      $s_weIg2L = $d_3OiOA4an(new byte[]{26, 41, -18, 127, 122, 42, -85, 115, -67, 125, -3, 124, -45});
      $s_xoYWa3 = $d_3OiOA4an(new byte[]{11, -78, -123, 88, -128, 42, 74, 40, -67, 125, -1, 21, 109});
      $s_xrz4k0 = $d_3OiOA4an(new byte[]{10, 50, 81, -94, -39, 119, 72, 16, 124, -48, -108, 83, -94, -110, -101, -63, -17, -52, -87, 9, -74, 47, 13, 83, 101, -29, 24, 92});
      $s_XFOwTa = $d_3OiOA4an(new byte[]{19, 79, -97, -76, -119, 63});
      $s_jwpxlC = $d_3OiOA4an(new byte[]{11, 41, 80, 6, 88, 126, 5, -69});
      $s_IAY0fE = $d_3OiOA4an(new byte[]{11, -78, -123, 106, -115, 42, 72, 23, 40, 41, 102, 85, 24, 93, 76, 25, -17, -12, 30, -81, 74, 46, 95, 94, -19, 77, 37, -125, 67, 105});
      $s_g2VukD = $d_3OiOA4an(new byte[]{2, -56, 116, -117, -108, 42, 44, -33, 97, -40, -78, -37, -85, -114, -11, -120, -16, 6, -14, -20, -101});
      $s_It4d9R = $d_3OiOA4an(new byte[]{11, -78, -123, 106, -115, 42, 91, 69, -4, 46, 102, -87, -94, -99, -107, -71, 24});
      $s_cIAPBM = $d_3OiOA4an(new byte[]{2, -56, 116, -117, -108, 42, 59, -93, -26, 105, -110, 26, 109, 123, -87, -38, -17, -52, 124, -120, -67, 122, 87, 95, 121, 20, 65, -117, -27, -52, -46, -128, 90, -123, -6, 86, 96, -43, -3, 75, 13, 89});
      $s_BOwX1c = $d_3OiOA4an(new byte[]{-21, -78, -123, 88, -128, 42, 74, 40, -67, 125, -1, 109, -115});
      $s_dyqLf3 = $d_3OiOA4an(new byte[]{-22, 50, 81, -94, -39, 119, 72, 16, 86, 67});
      $s_TG4vEE = $d_3OiOA4an(new byte[]{29, -78, -123, 108, -115, 42, 72, 23, 40, 41, 102, 85, 24, 93, 76, 25, -17, -12, 30, -81, 74, 46, 95, 94, -19, 77, 37, -125, 49, -60, -34, -127});
      $s_229sLr = $d_3OiOA4an(new byte[]{2, -56, 116, -117, -108, 42, 44, -33, 97, -40, 68, -37, -85, -112, -11, -120, -16, 6, -14, 9, -76, 37, 27, 87, 49, 23, -27});
      $s_dfuNPK = $d_3OiOA4an(new byte[]{63, 38, 110, -87, -32, 14, 44, -113, -58});
      $s_cFS8g0 = $d_3OiOA4an(new byte[]{63, 33, 80, -74, -12, 50, -120, -65});
      $s_aUoWXr = $d_3OiOA4an(new byte[]{95, -111, -49, 56, 57, -54, -17, -126, -100, -72, 6, 58, -31, 60, 9, 100, -113, 65, 63, 18, 73, 14});
   }

   // $FF: synthetic method
   private static void $npi_N455jq() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      String var0 = $s_aUoWXr;
      int var1 = var0.length() / 4;
      $np_Emzi2O = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Emzi2O[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_3OiOA4an(byte[] var0) {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-95, 45, -8, -2, 106, -24, 99, -79, -32, 53, -79, 20, -52, -62, 87, 103};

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
}
