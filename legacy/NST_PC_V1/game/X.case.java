import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public class X extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_4bcHwO;
   // $FF: synthetic field
   private static String $s_zLFHHT;
   // $FF: synthetic field
   private static int[] $np_2Puz0I;
   // $FF: synthetic field
   private static int $op_ynv2lW;
   // $FF: synthetic field
   private static String $s_CtHFH4;
   // $FF: synthetic field
   private static String $s_x3Ocxg;
   // $FF: synthetic field
   private static String $s_uzPxbo;
   private ChoiceGroup q;
   // $FF: synthetic field
   private static String $s_LO28Ie;
   private Command q;
   // $FF: synthetic field
   private static String $s_7cVKL7;
   // $FF: synthetic field
   private static String $s_mXDDJJ;
   // $FF: synthetic field
   private static String $s_jNsubt;
   // $FF: synthetic field
   private static String $s_xhVUVd;
   // $FF: synthetic field
   private static String $s_W02mca;
   // $FF: synthetic field
   private static String $s_T6sbxL;
   // $FF: synthetic field
   private static String $s_UQLVy3;
   // $FF: synthetic field
   private static String $s_5bp60V;
   // $FF: synthetic field
   private static String $s_Tefwmz;
   private ChoiceGroup p;
   // $FF: synthetic field
   private static String $s_cWHZZB;
   // $FF: synthetic field
   private static String $s_0p4F8m;
   // $FF: synthetic field
   private static String $s_NqEm7z;
   // $FF: synthetic field
   private static String $s_UIYPN1;

   public X() {
      super($s_Tefwmz);
      String var10004 = $s_T6sbxL;
      int var10005 = $np_2Puz0I[0];
      String[] var10006 = new String[$np_2Puz0I[1]];
      var10006[$np_2Puz0I[2]] = $s_T6sbxL;
      var10006[$np_2Puz0I[0]] = $s_4bcHwO;
      this.append(this.p = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_uzPxbo;
      var10005 = $np_2Puz0I[0];
      var10006 = new String[$np_2Puz0I[1]];
      var10006[$np_2Puz0I[2]] = $s_mXDDJJ;
      var10006[$np_2Puz0I[0]] = $s_LO28Ie;
      this.append(this.q = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.addCommand(this.q = new Command($s_5bp60V, $np_2Puz0I[3], $np_2Puz0I[2]));
      this.addCommand(new Command($s_x3Ocxg, $np_2Puz0I[4], $np_2Puz0I[2]));
      this.setCommandListener(this);
      this.p.setSelectedIndex(B.aC ? $np_2Puz0I[2] : $np_2Puz0I[0], (boolean)$np_2Puz0I[0]);
      this.q.setSelectedIndex(B.aR, (boolean)$np_2Puz0I[0]);
   }

   static {
      $init_vJkY0V();
      $npi_eJeyuR();
   }

   // $FF: synthetic method
   private static String $d_EnzDSAV6(byte[] var0) {
      if ($op_ynv2lW != $op_ynv2lW) {
         int var10000 = $op_ynv2lW;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{20, 46, 28, 121, 65, 10, -120, 26, 41, -20, -90, 17, -5, 105, -6, 13};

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
   private static void $npi_eJeyuR() {
      if ($op_ynv2lW != $op_ynv2lW) {
         int var10000 = $op_ynv2lW;
      }

      String var0 = $s_jNsubt;
      int var1 = var0.length() / 4;
      $np_2Puz0I = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_2Puz0I[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_ynv2lW != $op_ynv2lW) {
         int var10000 = $op_ynv2lW;
      }

      if (var1 == this.q) {
         int var3 = this.p.getSelectedIndex();
         int var4 = this.q.getSelectedIndex();
         if (var3 == $np_2Puz0I[0]) {
            if (B.aC) {
               B.aC = (boolean)$np_2Puz0I[2];
               B.m($s_zLFHHT);
               B.o($s_NqEm7z);
            }
         } else {
            if (B.c instanceof w) {
               B.m($s_xhVUVd);
               B.c = null;
               B.o($s_7cVKL7);
            }

            B.aC = (boolean)$np_2Puz0I[0];
            B.aR = var4;
            B.T = 0L;
            B.U = 0L;
            B.V = System.currentTimeMillis();
            String var5 = var4 == 0 ? $s_0p4F8m : $s_W02mca;
            B.m($s_UIYPN1 + var5 + ")");
            B.o($s_UQLVy3 + var5 + $s_CtHFH4 + cF.W + $s_cWHZZB + aM.f().ck + "," + aM.f().cl + ")");
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   // $FF: synthetic method
   private static void $init_vJkY0V() {
      if ($op_ynv2lW != $op_ynv2lW) {
         int var10000 = $op_ynv2lW;
      }

      $s_Tefwmz = $d_EnzDSAV6(new byte[]{44, 8, -92, -26, 88, -104, -42, -31, -99, -14, -88, -57, 90, 112, 5, -71, -99, 7, 57, -22, -37, -22, -44, -5});
      $s_T6sbxL = $d_EnzDSAV6(new byte[]{47, -92, -30, 40, -116, 38, 98});
      $s_4bcHwO = $d_EnzDSAV6(new byte[]{17, -92, -30, 38, -116, -51, -78});
      $s_uzPxbo = $d_EnzDSAV6(new byte[]{46, 61, -55, 61, 57, -29, 107, -79, 115, -50, 81, 124, -45});
      $s_mXDDJJ = $d_EnzDSAV6(new byte[]{17, -92, -30, 20, -109, -29, -52, -104, 115, -50, 83, 21, 109});
      $s_LO28Ie = $d_EnzDSAV6(new byte[]{30, 36, -66, -18, 88, -66, -50, -112, 48, 125, 118, -31, 56, 64, -44, 76, -99, -38, 86, 71, -91, -26, -127, 17, -69, 76, 24, 92});
      $s_5bp60V = $d_EnzDSAV6(new byte[]{25, 95, -8, -32, -119, 63});
      $s_x3Ocxg = $d_EnzDSAV6(new byte[]{17, 61, -65, 50, -37, -73, 5, -69});
      $s_zLFHHT = $d_EnzDSAV6(new byte[]{17, -92, -30, 38, -116, -29, -50, -107, -28, 50, -88, -29, -30, 25, 9, -124, -99, -30, 57, -19, 9, -25, -33, -30, 35, -2, -119, 49, 67, 105});
      $s_NqEm7z = $d_EnzDSAV6(new byte[]{22, -34, 83, -55, -89, -29, -30, 77, 31, 101, -108, 105, 51, 68, -14, 21, -8, 16, -99, -20, -101});
      $s_xhVUVd = $d_EnzDSAV6(new byte[]{17, -92, -30, 38, -116, -29, -37, -57, -80, 51, -88, 31, 56, 89, -46, -71, 24});
      $s_7cVKL7 = $d_EnzDSAV6(new byte[]{22, -34, 83, -55, -89, -29, -5, -31, -102, -14, 116, -86, -23, 127, 38, 67, -99, -38, 27, -60, -68, -77, -57, -19, -73, 57, -91, 57, 17, 10, -45, -19, -82, -111, 5, 2, 115, 16, 113, -7, 13, 89});
      $s_0p4F8m = $d_EnzDSAV6(new byte[]{-15, -92, -30, 20, -109, -29, -52, -104, 115, -50, 83, 109, -115});
      $s_W02mca = $d_EnzDSAV6(new byte[]{-2, 36, -66, -18, 88, -66, -50, -112, 86, 67});
      $s_UIYPN1 = $d_EnzDSAV6(new byte[]{47, -92, -30, 40, -116, -29, -50, -107, -28, 50, -88, -29, -30, 25, 9, -124, -99, -30, 57, -19, 9, -25, -33, -30, 35, -2, -119, 49, 109, 18, -34, -127});
      $s_UQLVy3 = $d_EnzDSAV6(new byte[]{22, -34, 83, -55, -89, -29, -30, 77, 31, 101, -122, 105, 51, 70, -14, 21, -8, 16, -99, 71, -89, -32, -101, 21, 79, 23, -27});
      $s_CtHFH4 = $d_EnzDSAV6(new byte[]{77, 48, 73, -25, -77, -121, -30, -113, -58});
      $s_cWHZZB = $d_EnzDSAV6(new byte[]{77, 53, -65, -30, 71, -5, -120, -65});
      $s_jNsubt = $d_EnzDSAV6(new byte[]{109, -123, 40, 116, 120, -61, -81, 6, 80, -123, -56, -118, 125, 58, 70, 41, -67, 85, -40, 94, 73, 14});
   }
}
