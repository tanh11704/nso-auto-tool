import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public class M extends Form implements CommandListener {
   public static int bm;
   // $FF: synthetic field
   private static String $s_WvM8KA;
   // $FF: synthetic field
   private static String $s_tHTeVh;
   // $FF: synthetic field
   private static String $s_THCkE8;
   private Command m;
   // $FF: synthetic field
   private static String $s_AVQuuX;
   private TextField i;
   // $FF: synthetic field
   private static int[] $np_LEgh6C;
   public static int bn;
   // $FF: synthetic field
   private static String $s_Vh6Jg1;
   // $FF: synthetic field
   private static String $s_kADxHv;
   // $FF: synthetic field
   private static String $s_mce8Wv;
   public static int bo;
   private TextField j;
   // $FF: synthetic field
   private static String $s_R2jy59;
   public static boolean aS;
   // $FF: synthetic field
   private static String $s_NeHgGl;
   // $FF: synthetic field
   private static String $s_EtjxLF;
   private ChoiceGroup j;
   private TextField l;
   // $FF: synthetic field
   private static String $s_06H8L2;
   // $FF: synthetic field
   private static String $s_cjcAOu;
   // $FF: synthetic field
   private static int $op_PZXaed;
   public static int bp;
   // $FF: synthetic field
   private static String $s_PD30LQ;
   // $FF: synthetic field
   private static String $s_6s4Yfd;
   // $FF: synthetic field
   private static String $s_vuxpry;
   public static boolean aT;
   // $FF: synthetic field
   private static String $s_iQ7Hos;
   // $FF: synthetic field
   private static String $s_ZddluE;
   // $FF: synthetic field
   private static String $s_ntlPnQ;
   private TextField k;

   public M() {
      super($s_vuxpry);
      String var10004 = $s_cjcAOu;
      int var10005 = $np_LEgh6C[0];
      String[] var10006 = new String[$np_LEgh6C[1]];
      var10006[$np_LEgh6C[2]] = $s_ZddluE;
      var10006[$np_LEgh6C[3]] = $s_tHTeVh;
      var10006[$np_LEgh6C[0]] = $s_Vh6Jg1;
      this.append(this.j = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.i = new TextField($s_mce8Wv, String.valueOf(bn), $np_LEgh6C[4], $np_LEgh6C[0]));
      this.append(this.j = new TextField($s_6s4Yfd, String.valueOf(bm), $np_LEgh6C[4], $np_LEgh6C[0]));
      this.append(this.k = new TextField($s_AVQuuX, String.valueOf(bp), $np_LEgh6C[4], $np_LEgh6C[0]));
      this.append(this.l = new TextField($s_WvM8KA, String.valueOf(bo), $np_LEgh6C[4], $np_LEgh6C[0]));
      this.append($s_NeHgGl);
      this.addCommand(this.m = new Command($s_kADxHv, $np_LEgh6C[5], $np_LEgh6C[2]));
      this.addCommand(new Command($s_06H8L2, $np_LEgh6C[6], $np_LEgh6C[2]));
      this.setCommandListener(this);
      this.j.setSelectedIndex($np_LEgh6C[2], B.ay);
      this.j.setSelectedIndex($np_LEgh6C[3], aS);
      this.j.setSelectedIndex($np_LEgh6C[0], aT);
   }

   static {
      $init_i0Y7EY();
      $npi_UoNIWR();
      bo = $np_LEgh6C[8];
      bp = $np_LEgh6C[0];
      aS = (boolean)(bF.e($s_THCkE8) == $np_LEgh6C[7] ? $np_LEgh6C[2] : (bF.e($s_THCkE8) == $np_LEgh6C[3] ? $np_LEgh6C[3] : $np_LEgh6C[2]));
      aT = (boolean)(bF.e($s_PD30LQ) == $np_LEgh6C[3] ? $np_LEgh6C[3] : $np_LEgh6C[2]);
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      if (var1 == this.m) {
         try {
            bn = Integer.parseInt(this.i.getString());
            bm = Integer.parseInt(this.j.getString());
            bp = Integer.parseInt(this.k.getString());
            bo = Integer.parseInt(this.l.getString());
            B.ay = this.j.isSelected($np_LEgh6C[2]);
            aS = this.j.isSelected($np_LEgh6C[3]);
            aT = this.j.isSelected($np_LEgh6C[0]);
            bF.b($s_R2jy59, B.ay ? $np_LEgh6C[3] : $np_LEgh6C[7]);
            bF.b($s_THCkE8, aS ? $np_LEgh6C[3] : $np_LEgh6C[7]);
            bF.b($s_PD30LQ, aT ? $np_LEgh6C[3] : $np_LEgh6C[7]);
            bF.e($s_iQ7Hos, bn + ";" + bm + ";" + bp + ";" + bo);
            B.o($s_EtjxLF);
         } catch (NumberFormatException var3) {
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   public void bl() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      Display.getDisplay(GameMidlet.a).setCurrent(this);
   }

   // $FF: synthetic method
   private static void $npi_UoNIWR() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      String var0 = $s_ntlPnQ;
      int var1 = var0.length() / 4;
      $np_LEgh6C = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_LEgh6C[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_jzQFoL1T(byte[] var0) {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-11, -116, -74, -100, 73, -43, 79, -120, 32, -66, -72, -127, -40, -102, 59, 85};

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
   private static void $init_i0Y7EY() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      $s_vuxpry = $d_jzQFoL1T(new byte[]{-92, -6, -64, 2, 8, -105, 52, 123, 51, -74, 16, -37, 84, 105, -54, -89, 89, 53, 33, -86, 85, 48, 57, -115, 112, -29});
      $s_cjcAOu = $d_jzQFoL1T(new byte[]{-86, -76, -68, 12, 81, -49});
      $s_ZddluE = $d_jzQFoL1T(new byte[]{37, -87, -127, 13, 65, 121});
      $s_tHTeVh = $d_jzQFoL1T(new byte[]{-95, 88, -78, 4, 8, -105, 52, 123, 50, -108, 26, -110, 36, 29});
      $s_Vh6Jg1 = $d_jzQFoL1T(new byte[]{-35, -40, -25, 36, -42, 51, -69, -8, 10, -99, 29, -37, 84, 108, -109, 13});
      $s_mce8Wv = $d_jzQFoL1T(new byte[]{-96, 64, 1, 80, -121, -5, 99, -5, 103, -26, -28, 63, 125, -23, -107, -11, 47, -106, -86, 28});
      $s_6s4Yfd = $d_jzQFoL1T(new byte[]{-39, 65, -17, 81, -36, -5, 99, -5, 103, -26, -28, 63, 125, -23, -107, -11, 47, -106, 10, 88});
      $s_AVQuuX = $d_jzQFoL1T(new byte[]{-96, 64, 1, 80, -121, -5, 99, -5, 103, -26, -28, 63, 125, -23, -107, -11, 47, -106, -80, 19, -28, -24, -114, 109, 55, -43, 52, 73, 127, 120, -9, 53, -125, 94});
      $s_WvM8KA = $d_jzQFoL1T(new byte[]{-39, 65, -17, 81, -36, -5, 99, -5, 103, -26, -28, 63, 125, -23, -107, -11, 47, -106, -80, 19, -28, -24, -114, 109, 55, -43, 52, 73, 127, 120, -9, 53, -54, -102});
      $s_NeHgGl = $d_jzQFoL1T(new byte[]{-35, -25, -16, 22, 8, -106, -40, -48, -87, -27, 32, -64, 68, 40, -3, 3, -39, -112, -80, -57, -29, 28, 48, -54, 53, 108, -98, -126, -94, -8, 62, 62, 84, 120, 70, -66, -24, -106, 102, -102, 0, 125, -72, -98, -52, -56, -18, 6, -54, 4, 32, 11, -4, -104, 20, -63, -6, -115, 48, 24, -59, -104, -98, -98, -67, -104, -90, 4, -106, 5, 107});
      $s_kADxHv = $d_jzQFoL1T(new byte[]{-44, 88, -70, 6, 53, -99});
      $s_06H8L2 = $d_jzQFoL1T(new byte[]{-92, 88, -78, -8, -49, 79, 26, -102});
      $s_R2jy59 = $d_jzQFoL1T(new byte[]{-54, -76, -68, 12, -52, 56, 105, 19, -126});
      $s_THCkE8 = $d_jzQFoL1T(new byte[]{-54, -76, -68, 12, -48, 55, 58, -21});
      $s_PD30LQ = $d_jzQFoL1T(new byte[]{-54, -76, -68, 12, -48, 55, 122, -26, 107, -27, 32, 45, -58});
      $s_iQ7Hos = $d_jzQFoL1T(new byte[]{-44, 68, -68, 23, -45, 77, 98, -39, 104, -9, 33, -3, -35});
      $s_EtjxLF = $d_jzQFoL1T(new byte[]{-35, -25, -16, 22, 8, 54, -58, 58, 96, 29, 64, 104, -83, -58, -111, -46, 89, 101, 120, -120, -72, 29, 51, -54, 58, 114, -128, 69, -37, 27, -1});
      $s_ntlPnQ = $d_jzQFoL1T(new byte[]{105, 57, 32, -103, 40, -37, -101, -103, -55, 125, -124, -5, -52, 8, 88, 77, -71, -23, -48, 114, 24, -117, -53, -18, -103, 77, 84, 34, 127, 27, -83, 95, -124, 94, 79, -68, -56, 123, 59, 37, -82, -103});
   }
}
