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
   private static int[] $np_2Puz0I;
   private ChoiceGroup q;
   // $FF: synthetic field
   private static String $s_4bcHwO;
   // $FF: synthetic field
   private static String $s_7cVKL7;
   // $FF: synthetic field
   private static String $s_UQLVy3;
   // $FF: synthetic field
   private static String $s_T6sbxL;
   // $FF: synthetic field
   private static String $s_mXDDJJ;
   // $FF: synthetic field
   private static int $op_ynv2lW;
   // $FF: synthetic field
   private static String $s_xhVUVd;
   // $FF: synthetic field
   private static String $s_W02mca;
   // $FF: synthetic field
   private static String $s_Tefwmz;
   // $FF: synthetic field
   private static String $s_x3Ocxg;
   // $FF: synthetic field
   private static String $s_5bp60V;
   // $FF: synthetic field
   private static String $s_LO28Ie;
   // $FF: synthetic field
   private static String $s_CtHFH4;
   private Command q;
   // $FF: synthetic field
   private static String $s_0p4F8m;
   // $FF: synthetic field
   private static String $s_UIYPN1;
   // $FF: synthetic field
   private static String $s_uzPxbo;
   private ChoiceGroup p;
   // $FF: synthetic field
   private static String $s_NqEm7z;
   // $FF: synthetic field
   private static String $s_zLFHHT;
   // $FF: synthetic field
   private static String $s_cWHZZB;
   // $FF: synthetic field
   private static String $s_jNsubt;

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
   private static String $d_EnzDSAV6(byte[] var0) {
      if ($op_ynv2lW != $op_ynv2lW) {
         int var10000 = $op_ynv2lW;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{2, 2, 92, -93, 89, 48, 48, 86, 49, 101, 104, -108, 83, -112, -122, -34};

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
   private static void $init_vJkY0V() {
      if ($op_ynv2lW != $op_ynv2lW) {
         int var10000 = $op_ynv2lW;
      }

      $s_Tefwmz = $d_EnzDSAV6(new byte[]{-32, 18, -56, 4, -109, 6, 71, 53, 16, 61, 111, 82, -2, 101, -61, -62, 81, -27, -43, -104, 48, -72, -44, -5});
      $s_T6sbxL = $d_EnzDSAV6(new byte[]{-25, -122, 14, 70, 39, 38, 98});
      $s_4bcHwO = $d_EnzDSAV6(new byte[]{-11, -122, 14, 68, 39, -51, -78});
      $s_uzPxbo = $d_EnzDSAV6(new byte[]{-26, 15, 37, 75, -14, 33, 42, -27, -18, 9, -26, 124, -45});
      $s_mXDDJJ = $d_EnzDSAV6(new byte[]{-11, -122, 14, 82, 40, 33, 77, -68, -18, 9, 24, 21, 109});
      $s_LO28Ie = $d_EnzDSAV6(new byte[]{-10, 6, -46, 28, -109, -20, 79, -60, -83, -92, 61, 112, -36, 21, 114, -43, 81, -64, 58, 5, 30, -124, 16, -59, 54, -105, 24, 92});
      $s_5bp60V = $d_EnzDSAV6(new byte[]{-19, -83, 20, 14, -119, 63});
      $s_x3Ocxg = $d_EnzDSAV6(new byte[]{-11, 15, -45, 112, 16, -43, 5, -69});
      $s_zLFHHT = $d_EnzDSAV6(new byte[]{-11, -122, 14, 68, 39, 33, 79, -55, 89, -3, 111, 118, 118, 94, -57, 29, 81, -40, -43, -101, -62, -123, -34, -74, -66, 57, -50, -96, 67, 105});
      $s_NqEm7z = $d_EnzDSAV6(new byte[]{-2, 44, -65, -25, 92, 33, -77, -111, -110, -84, 91, -8, -57, 17, 92, 110, 76, -118, 113, -20, -101});
      $s_xhVUVd = $d_EnzDSAV6(new byte[]{-11, -122, 14, 68, 39, 33, 122, 27, 45, -6, 111, -118, -36, 30, 124, -71, 24});
      $s_7cVKL7 = $d_EnzDSAV6(new byte[]{-2, 44, -65, -25, 92, 33, 90, 53, 23, 61, 59, 57, 13, 124, -96, -36, 81, -64, -9, -126, 23, 113, -42, -79, 10, -64, -22, -88, -123, 79, 93, -106, 102, -85, 105, -32, -56, 78, -32, -35, 13, 89});
      $s_0p4F8m = $d_EnzDSAV6(new byte[]{-43, -122, 14, 82, 40, 33, 77, -68, -18, 9, 24, 109, -115});
      $s_W02mca = $d_EnzDSAV6(new byte[]{-42, 6, -46, 28, -109, -20, 79, -60, 86, 67});
      $s_UIYPN1 = $d_EnzDSAV6(new byte[]{-25, -122, 14, 70, 39, 33, 79, -55, 89, -3, 111, 118, 118, 94, -57, 29, 81, -40, -43, -101, -62, -123, -34, -74, -66, 57, -50, -96, 73, 71, -34, -127});
      $s_UQLVy3 = $d_EnzDSAV6(new byte[]{-2, 44, -65, -25, 92, 33, -77, -111, -110, -84, 77, -8, -57, 19, 92, 110, 76, -118, 113, 5, 28, -66, 26, -55, -62, 23, -27});
      $s_CtHFH4 = $d_EnzDSAV6(new byte[]{-127, 10, -91, 5, 72, 5, -77, -113, -58});
      $s_cWHZZB = $d_EnzDSAV6(new byte[]{-127, 23, -45, 0, 124, 41, -120, -65});
      $s_jNsubt = $d_EnzDSAV6(new byte[]{-95, 103, 68, -78, -77, 65, -18, 90, -51, 76, -113, 25, -103, -65, 0, 114, 113, -73, -76, 108, 73, 14});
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
}
