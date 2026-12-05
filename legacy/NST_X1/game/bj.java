public final class bj {
   // $FF: synthetic field
   private static int $op_cTeYhr;
   private String A;
   public br a;
   // $FF: synthetic field
   private static String $s_wKAUpB;
   // $FF: synthetic field
   private static int[] $np_atjATc;
   public int E;

   static {
      $init_NyppTq();
      $npi_xm4aZZ();
   }

   // $FF: synthetic method
   private static String $d_WfDD3E1D(byte[] var0) {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-111, 102, 93, -9, 23, 127, 28, 9, -27, -20, 0, -122, 4, -100, 71, -36};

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

   public final String n() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      if (this.A == null) {
         if (this.a.E != $np_atjATc[0] && this.a.E != $np_atjATc[1] && this.a.E != $np_atjATc[2]) {
            this.A = cu.a(this.a.n, "#", String.valueOf(this.E));
         } else {
            float var1 = (float)this.E / 1000.0F;
            this.A = cu.a(this.a.n, "#", String.valueOf(var1));
         }
      }

      return this.A;
   }

   // $FF: synthetic method
   private static void $init_NyppTq() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      $s_wKAUpB = $d_WfDD3E1D(new byte[]{102, 107, 33, -9, -1, 34, -50, 5, 11, -60, 110, -46, -62, -60});
   }

   // $FF: synthetic method
   private static void $npi_xm4aZZ() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      String var0 = $s_wKAUpB;
      int var1 = var0.length() / 4;
      $np_atjATc = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_atjATc[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
