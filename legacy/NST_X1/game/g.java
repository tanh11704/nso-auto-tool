public class g extends c {
   // $FF: synthetic field
   private static String $s_doVe3U;
   // $FF: synthetic field
   private static String $s_a34CHj;
   // $FF: synthetic field
   private static String $s_FLt7Ux;
   // $FF: synthetic field
   private static String $s_mtzIZE;
   // $FF: synthetic field
   private static int[] $np_NXGWg1;
   public int S;
   // $FF: synthetic field
   private static int $op_2ccegD;

   static {
      $init_m9CkNN();
      $npi_AuOHMm();
   }

   // $FF: synthetic method
   private static void $init_m9CkNN() {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      $s_mtzIZE = $d_N69Hj3MR(new byte[]{-89, -84, -16, 49, -40, 102, -100, 116, 65, 94, -29, 98, -15, 101, -15, -92, -41, 50, 43, -5, -32, 117, -43});
      $s_FLt7Ux = $d_N69Hj3MR(new byte[]{-78, -100, -120, 47, -73, -54});
      $s_a34CHj = $d_N69Hj3MR(new byte[]{-94, -112, 68, 45, -112, -105, 116, 90, 91, -85, -3, 96, 41});
      $s_doVe3U = $d_N69Hj3MR(new byte[]{-26, 39, 100, -125, 119, 93, -50, 120, -93, -17, 70, 3, -26, 113});
   }

   // $FF: synthetic method
   private static String $d_N69Hj3MR(byte[] var0) {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{0, -81, -47, -26, 102, -32, -125, -122, 67, -116, -123, -51, 125, -58, -31, 106};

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

   protected void G() {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      if (a(aL.f())) {
         a((boolean)$np_NXGWg1[0]);
      } else if (!aL.bY || cE.W == super.F && cE.Y == super.G) {
         this.i(this.S);
      } else {
         this.a(super.F, super.G, $np_NXGWg1[1], $np_NXGWg1[1]);
      }
   }

   public void j(int var1) {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      super.s();
      super.F = cE.W;
      super.G = cE.Y;
      this.S = var1;
   }

   public String toString() {
      if ($op_2ccegD != $op_2ccegD) {
         int var10000 = $op_2ccegD;
      }

      return $s_mtzIZE + (this.S == $np_NXGWg1[0] ? $s_FLt7Ux : $s_a34CHj) + ")";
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
}
