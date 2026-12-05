import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public class bS extends cp {
   private static String a;
   // $FF: synthetic field
   private static String $s_Dm5Eh6;
   // $FF: synthetic field
   private static String $s_eL4C5Z;
   public static ct ac;
   // $FF: synthetic field
   private static int[] $np_G8W1Cw;
   // $FF: synthetic field
   private static int $op_TvqZct;
   // $FF: synthetic field
   private static String $s_yHC9x3;
   // $FF: synthetic field
   private static String $s_EzD0du;
   // $FF: synthetic field
   private static String $s_ssq8RG;
   private static bS a;
   // $FF: synthetic field
   private static String $s_j45cVS;

   static {
      $init_v86J4l();
      $npi_i52cSN();
      a = null;
      ac = new ct();
   }

   private static byte[] a(String var0, int var1) {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      if (GameMidlet.a(var0) == null) {
         return null;
      } else {
         String[] var2;
         byte[] var3 = new byte[(var2 = GameMidlet.a(var0).split($s_ssq8RG)[var1].split(",")).length];

         for(int var4 = $np_G8W1Cw[1]; var4 < var2.length; ++var4) {
            if (!var2[var4].equals("")) {
               try {
                  var3[var4] = Byte.parseByte(var2[var4]);
               } catch (Exception var5) {
               }
            }
         }

         return var3;
      }
   }

   public final void dG() {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      super.dG();
   }

   public final void a(aK var1) {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      var1.j(-var1.w(), -var1.x());
      var1.g($np_G8W1Cw[1], $np_G8W1Cw[1], a.h, a.i + $np_G8W1Cw[0]);
      var1.v($np_G8W1Cw[1]);
      var1.f($np_G8W1Cw[1], $np_G8W1Cw[1], a.h, a.i);
   }

   // $FF: synthetic method
   private static void $npi_i52cSN() {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      String var0 = $s_EzD0du;
      int var1 = var0.length() / 4;
      $np_G8W1Cw = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_G8W1Cw[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void bM() {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      bO.bZ = a.i;
      if (a.z == $np_G8W1Cw[2]) {
         a.b($np_G8W1Cw[1]);
      } else {
         a.b(cE.Z);
      }

      super.bM();
      if (bO.b != null) {
         bO.b = null;
      }

      if ((cE.Z = (byte)((int)(System.currentTimeMillis() % 9L))) == $np_G8W1Cw[3] || cE.Z == $np_G8W1Cw[4]) {
         cE.Z = (byte)$np_G8W1Cw[5];
      }

      bO.h((boolean)$np_G8W1Cw[0]);
      bO.bY = $np_G8W1Cw[6];
      if (a == null) {
         a = $s_yHC9x3;
      }

      bu.cJ();
   }

   public static bS a() {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      bQ.h = b(a($s_Dm5Eh6, $np_G8W1Cw[0]));
      ac = new ct();
      if (a == null) {
         a = new bS();
      }

      return a;
   }

   private static Image b(byte[] var0) {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      ByteArrayInputStream var1 = new ByteArrayInputStream(var0);

      try {
         return Image.createImage(var1);
      } catch (Exception var2) {
         return null;
      }
   }

   // $FF: synthetic method
   private static void $init_v86J4l() {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      $s_Dm5Eh6 = $d_KXSfnWhB(new byte[]{58, -79, -61, -96, -87, -44, -47, -103, 6, -23, -47});
      $s_ssq8RG = $d_KXSfnWhB(new byte[]{-35, -12, -97, -89, -87, -23, -84, -103, 30, -18, -106});
      $s_yHC9x3 = $d_KXSfnWhB(new byte[]{-20, -1, -125, -128, -90, -19, -41, 79, -21, -95, -35, -102});
      $s_j45cVS = $d_KXSfnWhB(new byte[]{-42, -63, -98, -107, -36, -21, -84, -92, -40, 74});
      $s_eL4C5Z = $d_KXSfnWhB(new byte[]{-20, -54, 49, -6, 98, 22, 97, -102, 24, -92, -117, 110, -118, 101, 2, 3, 66, 26, 115, -59, 71, 113, -115, 28, 4});
      $s_EzD0du = $d_KXSfnWhB(new byte[]{-78, 98, 18, 53, 61, -122, 65, 47, -65, 59, -85, 7, -55, 54, -31, -18, 98, -78, -30, -98, 13, -42, 17, 67, -17, 11, 123, -75, 57, -57, -7, -7, -125, 109, -126});
   }

   // $FF: synthetic method
   private static String $d_KXSfnWhB(byte[] var0) {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-120, 117, 125, 58, -39, -109, 84, -83, 41, 51, 26, -2, -8, 91, -60, -48};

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

   public final void hT() {
      if ($op_TvqZct != $op_TvqZct) {
         int var10000 = $op_TvqZct;
      }

      if (bF.a($s_j45cVS) != null) {
         bu.a.cK();
      } else {
         a.a.b($s_eL4C5Z, new bY("OK", a.a, $np_G8W1Cw[7], (Object)null), $np_G8W1Cw[1]);
         a.a.a.ah("");
      }
   }
}
