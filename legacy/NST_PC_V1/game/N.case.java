import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public class N extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_HVdEhk;
   public static boolean aS;
   public static boolean aR;
   // $FF: synthetic field
   private static String $s_WDWbZR;
   // $FF: synthetic field
   private static String $s_6Fev5o;
   private ChoiceGroup j;
   private TextField n;
   // $FF: synthetic field
   private static String $s_zakgtv;
   // $FF: synthetic field
   private static String $s_OiRuJT;
   // $FF: synthetic field
   private static String $s_3ogAGq;
   // $FF: synthetic field
   private static int[] $np_TgbbsF;
   // $FF: synthetic field
   private static String $s_PtgMso;
   private TextField l;
   // $FF: synthetic field
   private static String $s_YFUBCF;
   // $FF: synthetic field
   private static String $s_GaAa4b;
   public static int br;
   public static int bq;
   // $FF: synthetic field
   private static String $s_HexKYc;
   // $FF: synthetic field
   private static int $op_RAId9c;
   // $FF: synthetic field
   private static String $s_WYi3aN;
   // $FF: synthetic field
   private static String $s_ZjGxeH;
   // $FF: synthetic field
   private static String $s_RFSONF;
   // $FF: synthetic field
   private static String $s_hL1toW;
   // $FF: synthetic field
   private static String $s_Eio8iJ;
   private Command n;
   // $FF: synthetic field
   private static String $s_WNjQZg;
   private TextField m;
   // $FF: synthetic field
   private static String $s_bEZqLr;
   public static int bp;
   // $FF: synthetic field
   private static String $s_BhNEpG;
   private TextField k;
   public static int bo;

   public N() {
      super($s_HexKYc);
      String var10004 = $s_zakgtv;
      int var10005 = $np_TgbbsF[0];
      String[] var10006 = new String[$np_TgbbsF[1]];
      var10006[$np_TgbbsF[2]] = $s_WYi3aN;
      var10006[$np_TgbbsF[3]] = $s_BhNEpG;
      var10006[$np_TgbbsF[0]] = $s_hL1toW;
      this.append(this.j = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.k = new TextField($s_bEZqLr, String.valueOf(bp), $np_TgbbsF[4], $np_TgbbsF[0]));
      this.append(this.l = new TextField($s_PtgMso, String.valueOf(bo), $np_TgbbsF[4], $np_TgbbsF[0]));
      this.append(this.m = new TextField($s_YFUBCF, String.valueOf(br), $np_TgbbsF[4], $np_TgbbsF[0]));
      this.append(this.n = new TextField($s_OiRuJT, String.valueOf(bq), $np_TgbbsF[4], $np_TgbbsF[0]));
      this.append($s_RFSONF);
      this.addCommand(this.n = new Command($s_6Fev5o, $np_TgbbsF[5], $np_TgbbsF[2]));
      this.addCommand(new Command($s_3ogAGq, $np_TgbbsF[6], $np_TgbbsF[2]));
      this.setCommandListener(this);
      this.j.setSelectedIndex($np_TgbbsF[2], B.aw);
      this.j.setSelectedIndex($np_TgbbsF[3], aR);
      this.j.setSelectedIndex($np_TgbbsF[0], aS);
   }

   static {
      $init_7u2dJi();
      $npi_0dU8QF();
      bq = $np_TgbbsF[8];
      br = $np_TgbbsF[0];
      aR = (boolean)(bG.f($s_Eio8iJ) == $np_TgbbsF[7] ? $np_TgbbsF[2] : (bG.f($s_Eio8iJ) == $np_TgbbsF[3] ? $np_TgbbsF[3] : $np_TgbbsF[2]));
      aS = (boolean)(bG.f($s_GaAa4b) == $np_TgbbsF[3] ? $np_TgbbsF[3] : $np_TgbbsF[2]);
   }

   // $FF: synthetic method
   private static String $d_30hWTZYu(byte[] var0) {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{6, -59, 101, -67, -57, 52, 67, -39, 86, 29, -116, 32, 52, 46, -116, -20};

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
   private static void $init_7u2dJi() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      $s_HexKYc = $d_30hWTZYu(new byte[]{-12, 9, -38, 87, 63, -6, -76, 38, 88, -60, -97, -55, -39, -86, 120, -92, 75, -40, -39, 63, 106, -97, -127, -84, 112, -29});
      $s_zakgtv = $d_30hWTZYu(new byte[]{-6, -69, 6, 93, 81, -49});
      $s_WYi3aN = $d_30hWTZYu(new byte[]{119, -44, 25, 90, 65, 121});
      $s_BhNEpG = $d_30hWTZYu(new byte[]{-13, -89, 12, 85, 63, -6, -76, 38, 89, -90, 101, 14, 36, 29});
      $s_hL1toW = $d_30hWTZYu(new byte[]{-17, 39, -1, 53, -19, -98, 3, -89, 81, -83, 106, -55, -39, -73, -109, 13});
      $s_bEZqLr = $d_30hWTZYu(new byte[]{-16, -81, -103, 9, -68, 86, -53, -90, -116, -108, 51, 109, -128, 42, -59, 114, 25, 125, -86, 28});
      $s_PtgMso = $d_30hWTZYu(new byte[]{-21, -84, -9, 6, -29, 86, -53, -90, -116, -108, 51, 109, -128, 42, -59, 114, 25, 125, 10, 88});
      $s_YFUBCF = $d_30hWTZYu(new byte[]{-16, -81, -103, 9, -68, 86, -53, -90, -116, -108, 51, 109, -128, 42, -59, 114, 25, 125, -86, 68, -37, 71, -50, -116, -36, -91, -29, -37, 66, 59, 71, -78, -125, 94});
      $s_OiRuJT = $d_30hWTZYu(new byte[]{-21, -84, -9, 6, -29, 86, -53, -90, -116, -108, 51, 109, -128, 42, -59, 114, 25, 125, -86, 68, -37, 71, -50, -116, -36, -91, -29, -37, 66, 59, 71, -78, -54, -102});
      $s_RFSONF = $d_30hWTZYu(new byte[]{-17, 10, -54, 67, 63, -11, 96, -113, 62, -107, 111, -48, -23, 107, 109, 88, -53, 127, -86, -112, -40, -13, -104, 21, -38, -34, 9, -98, 23, -69, 12, -85, 100, -121, 96, -21, -33, 53, -58, 69, -105, 77, -57, -54, 49, -117, -36, 3, -6, 11, -102, 28, -61, 55, -76, -104, 33, -67, -65, 72, 72, -37, -84, 11, -113, 103, -128, 85, -83, 5, 107});
      $s_6Fev5o = $d_30hWTZYu(new byte[]{-28, -89, 4, 83, 53, -99});
      $s_3ogAGq = $d_30hWTZYu(new byte[]{-12, -89, 12, 81, -12, -94, 26, -102});
      $s_ZjGxeH = $d_30hWTZYu(new byte[]{-38, -69, 6, 93, -13, -105, -47, 19, -126});
      $s_Eio8iJ = $d_30hWTZYu(new byte[]{-38, -69, 6, 93, -9, -102, 58, -21});
      $s_GaAa4b = $d_30hWTZYu(new byte[]{-38, -69, 6, 93, -9, -102, -62, -39, -16, -107, 111, 45, -58});
      $s_HVdEhk = $d_30hWTZYu(new byte[]{-28, -85, 6, 64, -24, -96, -54, -128, -1, -125, 110, -3, -35});
      $s_WDWbZR = $d_30hWTZYu(new byte[]{-17, 10, -54, 67, 63, -107, 102, -27, -9, 45, -49, 56, 80, -51, -63, -105, 75, 104, -30, 33, -113, -16, -101, 21, -95, -64, 15, -41, 46, 27, -1});
      $s_WNjQZg = $d_30hWTZYu(new byte[]{-69, 68, -70, -50, 31, 54, 35, 64, 30, 13, 19, -87, 113, 11, 14, 26, 107, -108, 74, 103, 47, 102, 115, 49, 78, 61, -61, 126, 66, 24, -3, 12, -44, -91, 87, -19, -1, -106, -125, -44, -82, -103});
   }

   // $FF: synthetic method
   private static void $npi_0dU8QF() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      String var0 = $s_WNjQZg;
      int var1 = var0.length() / 4;
      $np_TgbbsF = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_TgbbsF[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void bj() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      Display.getDisplay(GameMidlet.a).setCurrent(this);
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      if (var1 == this.n) {
         try {
            bp = Integer.parseInt(this.k.getString());
            bo = Integer.parseInt(this.l.getString());
            br = Integer.parseInt(this.m.getString());
            bq = Integer.parseInt(this.n.getString());
            B.aw = this.j.isSelected($np_TgbbsF[2]);
            aR = this.j.isSelected($np_TgbbsF[3]);
            aS = this.j.isSelected($np_TgbbsF[0]);
            bG.c($s_ZjGxeH, B.aw ? $np_TgbbsF[3] : $np_TgbbsF[7]);
            bG.c($s_Eio8iJ, aR ? $np_TgbbsF[3] : $np_TgbbsF[7]);
            bG.c($s_GaAa4b, aS ? $np_TgbbsF[3] : $np_TgbbsF[7]);
            bG.e($s_HVdEhk, bp + ";" + bo + ";" + br + ";" + bq);
            B.m($s_WDWbZR);
         } catch (NumberFormatException var3) {
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }
}
