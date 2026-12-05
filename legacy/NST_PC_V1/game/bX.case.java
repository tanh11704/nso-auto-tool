public final class bX extends cq {
   private static long aP;
   public static int hM;
   // $FF: synthetic field
   private static int[] $np_uGWoE2;
   // $FF: synthetic field
   private static String $s_rfNbEW;
   // $FF: synthetic field
   private static String $s_erk1Qm;
   // $FF: synthetic field
   private static String $s_dXoJ04;
   // $FF: synthetic field
   private static String $s_nqNduh;
   // $FF: synthetic field
   private static String $s_oztZdx;
   // $FF: synthetic field
   private static int $op_19O5yL;

   static {
      $init_Pc3Lty();
      $npi_RPpN1y();
   }

   // $FF: synthetic method
   private static String $d_swRjiIgp(byte[] var0) {
      if ($op_19O5yL != $op_19O5yL) {
         int var10000 = $op_19O5yL;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-38, 110, -75, -124, 26, -95, -104, -30, 13, 111, -6, -125, -38, -113, -64, -15};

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

   private static String v() {
      if ($op_19O5yL != $op_19O5yL) {
         int var10000 = $op_19O5yL;
      }

      switch ((int)(System.currentTimeMillis() / 400L % 4L)) {
         case 1:
            return ".";
         case 2:
            return "..";
         case 3:
            return $s_nqNduh;
         default:
            return "";
      }
   }

   public final void dH() {
      if ($op_19O5yL != $op_19O5yL) {
         int var10000 = $op_19O5yL;
      }

      if (aP == 0L) {
         aP = System.currentTimeMillis();
      }

      if (System.currentTimeMillis() - aP >= 2000L) {
         a.b();
         bT.a().bN();
      }
   }

   // $FF: synthetic method
   private static void $npi_RPpN1y() {
      if ($op_19O5yL != $op_19O5yL) {
         int var10000 = $op_19O5yL;
      }

      String var0 = $s_rfNbEW;
      int var1 = var0.length() / 4;
      $np_uGWoE2 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_uGWoE2[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(aL var1) {
      if ($op_19O5yL != $op_19O5yL) {
         int var10000 = $op_19O5yL;
      }

      var1.u($np_uGWoE2[0]);
      var1.f($np_uGWoE2[0], $np_uGWoE2[0], a.h, a.i);
      aK.d.a(var1, $s_erk1Qm, a.j, a.k - $np_uGWoE2[1], $np_uGWoE2[2]);
      int var2 = a.j - (aK.e.c($s_oztZdx) >> $np_uGWoE2[3]);
      aK.e.a(var1, $s_dXoJ04 + v(), var2, a.k + $np_uGWoE2[4], $np_uGWoE2[0]);
   }

   // $FF: synthetic method
   private static void $init_Pc3Lty() {
      if ($op_19O5yL != $op_19O5yL) {
         int var10000 = $op_19O5yL;
      }

      $s_erk1Qm = $d_swRjiIgp(new byte[]{-86, -72, 27, 13, 70, 24, -55, 11, -99, -14, 73, -92, -124, -104, -74, -78, 41, -5, 81, 2, 14, -46, -88, 122, -4, 127, 85, 115, -57, -70, 14, 31, 108, -53, -52, 57, -94, -47, -9});
      $s_oztZdx = $d_swRjiIgp(new byte[]{26, 9, 98, -40, 68, 24, -60, -126, 35, -50, -9, -65, 69, -107, 50, 6, 92, -69, -26, 70});
      $s_dXoJ04 = $d_swRjiIgp(new byte[]{26, 9, 98, -40, 68, 24, -60, -126, 35, -50, -9, -65, 69, -107, 50, 27, 40});
      $s_nqNduh = $d_swRjiIgp(new byte[]{-116, 107, -105, -78, 110});
      $s_rfNbEW = $d_swRjiIgp(new byte[]{94, -103, -63, -82, -33, 120, 89, -81, -26, -81, 23, -48, -92, -26, -41, -21, -114, 73, 49, 112, 67, -107});
   }
}
