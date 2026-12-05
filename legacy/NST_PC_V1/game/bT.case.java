import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public class bT extends cq {
   // $FF: synthetic field
   private static String $s_79x51A;
   private static String a;
   // $FF: synthetic field
   private static int[] $np_B1rJRa;
   private static bT a;
   // $FF: synthetic field
   private static String $s_M2Sshm;
   // $FF: synthetic field
   private static String $s_VFMYz1;
   // $FF: synthetic field
   private static int $op_WMOOOP;
   // $FF: synthetic field
   private static String $s_CilWAd;
   // $FF: synthetic field
   private static String $s_XUweh0;
   // $FF: synthetic field
   private static String $s_lguzgW;
   public static cu ad;

   static {
      $init_p0lEpa();
      $npi_Tajc71();
      a = null;
      ad = new cu();
   }

   public final void hU() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      if (bG.a($s_CilWAd) != null) {
         bv.a.cL();
      } else {
         a.a.b($s_VFMYz1, new bZ("OK", a.a, $np_B1rJRa[7], (Object)null), $np_B1rJRa[1]);
         a.a.a.ah("");
      }
   }

   public final void bN() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      bP.bZ = a.i;
      if (a.z == $np_B1rJRa[2]) {
         a.b($np_B1rJRa[1]);
      } else {
         a.b(cF.Z);
      }

      super.bN();
      if (bP.b != null) {
         bP.b = null;
      }

      if ((cF.Z = (byte)((int)(System.currentTimeMillis() % 9L))) == $np_B1rJRa[3] || cF.Z == $np_B1rJRa[4]) {
         cF.Z = (byte)$np_B1rJRa[5];
      }

      bP.h((boolean)$np_B1rJRa[0]);
      bP.bY = $np_B1rJRa[6];
      if (a == null) {
         a = $s_lguzgW;
      }

      bv.cK();
   }

   private static Image b(byte[] var0) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      ByteArrayInputStream var1 = new ByteArrayInputStream(var0);

      try {
         return Image.createImage(var1);
      } catch (Exception var2) {
         return null;
      }
   }

   public final void dH() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      super.dH();
   }

   private static byte[] a(String var0, int var1) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      if (GameMidlet.a(var0) == null) {
         return null;
      } else {
         String[] var2;
         byte[] var3 = new byte[(var2 = GameMidlet.a(var0).split($s_M2Sshm)[var1].split(",")).length];

         for(int var4 = $np_B1rJRa[1]; var4 < var2.length; ++var4) {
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

   public final void a(aL var1) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      var1.j(-var1.s(), -var1.t());
      var1.g($np_B1rJRa[1], $np_B1rJRa[1], a.h, a.i + $np_B1rJRa[0]);
      var1.u($np_B1rJRa[1]);
      var1.f($np_B1rJRa[1], $np_B1rJRa[1], a.h, a.i);
   }

   // $FF: synthetic method
   private static void $init_p0lEpa() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      $s_79x51A = $d_uRSv45Y2(new byte[]{81, -107, -45, -105, 86, 75, 63, 124, 40, -23, -47});
      $s_M2Sshm = $d_uRSv45Y2(new byte[]{104, 80, 23, -112, 86, -122, 40, 124, -48, -18, -106});
      $s_lguzgW = $d_uRSv45Y2(new byte[]{123, 87, 19, -73, 93, -126, 33, -50, -33, 50, -35, -102});
      $s_CilWAd = $d_uRSv45Y2(new byte[]{109, -91, 22, -94, 75, -120, 40, 119, -40, 74});
      $s_VFMYz1 = $d_uRSv45Y2(new byte[]{123, -86, -123, -51, -103, -115, 111, 1, 46, 49, 8, 76, 105, 89, -85, -122, -7, 122, -29, -14, -100, -82, 107, 28, 4});
      $s_XUweh0 = $d_uRSv45Y2(new byte[]{-55, -62, -94, 2, -22, 29, -113, -18, -77, -88, 40, -69, 42, -76, 54, 25, 25, 18, 82, -87, -38, 77, -33, -102, -29, -104, -8, -123, -38, 123, 94, -116, 30, 109, -126});
   }

   // $FF: synthetic method
   private static void $npi_Tajc71() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      String var0 = $s_XUweh0;
      int var1 = var0.length() / 4;
      $np_B1rJRa = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_B1rJRa[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_uRSv45Y2(byte[] var0) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-13, 19, -85, 58, 103, 61, 97, -46, 30, 118, -36, -59, 100, -96, -67, -71};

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

   public static bT a() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      bR.h = b(a($s_79x51A, $np_B1rJRa[0]));
      ad = new cu();
      if (a == null) {
         a = new bT();
      }

      return a;
   }
}
