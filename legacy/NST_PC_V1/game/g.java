public class g extends c {
   public int T;
   // $FF: synthetic field
   private static String $s_FLt7Ux;
   // $FF: synthetic field
   private static String $s_doVe3U;
   // $FF: synthetic field
   private static int[] $np_NXGWg1;
   // $FF: synthetic field
   private static String $s_mtzIZE;
   // $FF: synthetic field
   private static int $op_2ccegD;
   // $FF: synthetic field
   private static String $s_a34CHj;

   static {
      $init_m9CkNN();
      $npi_AuOHMm();
   }

   protected void F() {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      if (a(aM.f())) {
         a((boolean)$np_NXGWg1[0]);
      } else if (!aM.bW || cF.W == super.F && cF.Y == super.G) {
         this.i(this.T);
      } else {
         this.a(super.F, super.G, $np_NXGWg1[1], $np_NXGWg1[1]);
      }
   }

   public void j(int var1) {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      super.s();
      super.F = cF.W;
      super.G = cF.Y;
      this.T = var1;
   }

   // $FF: synthetic method
   private static String $d_N69Hj3MR(byte[] var0) {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-42, -51, 96, 56, 68, 111, -54, -18, -127, 98, 114, -25, -113, -128, 52, 126};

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
   private static void $init_m9CkNN() {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      $s_mtzIZE = $d_N69Hj3MR(new byte[]{47, 61, 3, 1, 46, -72, -107, -82, -83, -59, 58, 94, -113, 122, 35, 98, 95, 39, -38, -41, 22, 117, -43});
      $s_FLt7Ux = $d_N69Hj3MR(new byte[]{18, 77, 27, 59, -73, -54});
      $s_a34CHj = $d_N69Hj3MR(new byte[]{34, 73, 87, 61, -26, 111, -115, -48, -77, -16, 0, 96, 41});
      $s_doVe3U = $d_N69Hj3MR(new byte[]{-18, -78, -73, -97, 77, -91, 67, -78, -53, 52, -43, -1, -26, 113});
   }

   // $FF: synthetic method
   private static void $npi_AuOHMm() {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      String var0 = $s_doVe3U;
      int var1 = var0.length() / 4;
      $np_NXGWg1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_NXGWg1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public String toString() {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      return $s_mtzIZE + (this.T == $np_NXGWg1[0] ? $s_FLt7Ux : $s_a34CHj) + ")";
   }
}
