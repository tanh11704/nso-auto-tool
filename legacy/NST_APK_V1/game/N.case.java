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
   private static String $s_RFSONF;
   // $FF: synthetic field
   private static int $op_RAId9c;
   public static int br;
   // $FF: synthetic field
   private static int[] $np_TgbbsF;
   // $FF: synthetic field
   private static String $s_WNjQZg;
   // $FF: synthetic field
   private static String $s_HexKYc;
   // $FF: synthetic field
   private static String $s_ZjGxeH;
   // $FF: synthetic field
   private static String $s_6Fev5o;
   // $FF: synthetic field
   private static String $s_3ogAGq;
   // $FF: synthetic field
   private static String $s_Eio8iJ;
   // $FF: synthetic field
   private static String $s_GaAa4b;
   // $FF: synthetic field
   private static String $s_BhNEpG;
   private TextField l;
   public static int bp;
   // $FF: synthetic field
   private static String $s_hL1toW;
   public static boolean aS;
   private ChoiceGroup j;
   public static int bo;
   // $FF: synthetic field
   private static String $s_bEZqLr;
   private Command n;
   // $FF: synthetic field
   private static String $s_WDWbZR;
   private TextField m;
   // $FF: synthetic field
   private static String $s_HVdEhk;
   public static boolean aR;
   public static int bq;
   // $FF: synthetic field
   private static String $s_PtgMso;
   // $FF: synthetic field
   private static String $s_zakgtv;
   private TextField k;
   // $FF: synthetic field
   private static String $s_WYi3aN;
   // $FF: synthetic field
   private static String $s_YFUBCF;
   // $FF: synthetic field
   private static String $s_OiRuJT;
   private TextField n;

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

   public void bj() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      Display.getDisplay(GameMidlet.a).setCurrent(this);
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

   // $FF: synthetic method
   private static void $init_7u2dJi() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      $s_HexKYc = $d_30hWTZYu(new byte[]{-100, -21, -19, 30, 56, -72, 85, -125, -74, 18, -114, -74, -27, 17, 66, 102, 115, 58, 44, 86, -29, -65, 90, 125, 112, -29});
      $s_zakgtv = $d_30hWTZYu(new byte[]{-126, -103, -71, 20, 81, -49});
      $s_WYi3aN = $d_30hWTZYu(new byte[]{31, -90, -84, 19, 65, 121});
      $s_BhNEpG = $d_30hWTZYu(new byte[]{-101, 117, -65, 28, 56, -72, 85, -125, -75, 48, -128, -1, 36, 29});
      $s_hL1toW = $d_30hWTZYu(new byte[]{-105, -11, 2, 60, 110, 28, -60, 2, -83, 41, -101, -74, -27, 20, -109, 13});
      $s_bEZqLr = $d_30hWTZYu(new byte[]{-104, -115, 44, -32, -67, 84, 12, 3, 66, -30, -46, 26, -36, -111, -115, 88, -95, 95, -86, 28});
      $s_PtgMso = $d_30hWTZYu(new byte[]{-109, -114, 10, -17, -108, 84, 12, 3, 66, -30, -46, 26, -36, -111, -115, 88, -95, 95, 10, 88});
      $s_YFUBCF = $d_30hWTZYu(new byte[]{-104, -115, 44, -32, -67, 84, 12, 3, 66, -30, -46, 26, -36, -111, -115, 88, -95, 95, -99, -115, 92, -57, 47, 93, 18, -47, 2, 40, 122, -128, 111, -8, -125, 94});
      $s_OiRuJT = $d_30hWTZYu(new byte[]{-109, -114, 10, -17, -108, 84, 12, 3, 66, -30, -46, 26, -36, -111, -115, 88, -95, 95, -99, -115, 92, -57, 47, 93, 18, -47, 2, 40, 122, -128, 111, -8, -54, -102});
      $s_RFSONF = $d_30hWTZYu(new byte[]{-105, -24, -3, 42, 56, -71, 121, 122, 16, -31, -98, -111, -11, -48, 85, 2, -13, 93, -99, -7, 81, 83, 81, 52, 20, 88, -28, -17, 15, 0, 54, -15, -20, 85, -93, 2, -40, -71, -57, 100, 39, -55, 38, -69, 13, 48, -26, -55, -62, 41, 45, -11, 84, 23, 117, 105, -35, 57, 78, 89, 116, 96, -106, 81, 55, -75, 67, -100, 46, 5, 107});
      $s_6Fev5o = $d_30hWTZYu(new byte[]{108, 117, -57, 26, 53, -99});
      $s_3ogAGq = $d_30hWTZYu(new byte[]{-100, 117, -65, 24, 101, 0, 26, -102});
      $s_ZjGxeH = $d_30hWTZYu(new byte[]{98, -103, -71, 20, 100, 23, 10, 19, -126});
      $s_Eio8iJ = $d_30hWTZYu(new byte[]{98, -103, -71, 20, 96, 24, 58, -21});
      $s_GaAa4b = $d_30hWTZYu(new byte[]{98, -103, -71, 20, 96, 24, 27, 8, 78, -31, -98, 45, -58});
      $s_HVdEhk = $d_30hWTZYu(new byte[]{108, -119, -71, 41, 97, 2, 3, 97, 79, -45, -97, -3, -35});
      $s_WDWbZR = $d_30hWTZYu(new byte[]{-105, -24, -3, 42, 56, 25, 103, -60, 71, -87, 62, 41, 108, -66, -119, 117, 115, 74, 69, 40, -120, 82, 92, 52, 29, 54, -98, 20, 22, 27, -1});
      $s_WNjQZg = $d_30hWTZYu(new byte[]{-61, 22, 77, -89, 24, 116, -92, -95, -16, 73, -14, 86, 77, -16, 48, -64, 19, -58, -67, 110, 40, 36, -12, -48, -96, 121, 34, -113, 122, 99, -59, 110, -68, 119, -86, 4, -8, -44, 4, -11, -82, -103});
   }

   // $FF: synthetic method
   private static String $d_30hWTZYu(byte[] var0) {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{46, 29, 74, -19, -116, -123, -80, 115, 111, 118, 6, -9, -94, 90, 3, -96};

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
