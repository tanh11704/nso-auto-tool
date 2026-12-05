public final class bk {
   // $FF: synthetic field
   private static int $op_ceU5yA;
   public int E;
   // $FF: synthetic field
   private static String $s_eb74U2;
   public bs a;
   private String A;
   // $FF: synthetic field
   private static int[] $np_DulYHo;

   static {
      $init_AGH2hT();
      $npi_qf9U2Y();
   }

   // $FF: synthetic method
   private static void $init_AGH2hT() {
      if ($op_ceU5yA != $op_ceU5yA) {
         int var10000 = $op_ceU5yA;
      }

      $s_eb74U2 = $d_qGQjjSP4(new byte[]{29, -46, 88, -53, 101, 78, -112, 49, 29, 14, 100, -121, -62, -60});
   }

   public final String n() {
      if ($op_ceU5yA != $op_ceU5yA) {
         int var10000 = $op_ceU5yA;
      }

      if (this.A == null) {
         if (this.a.E != $np_DulYHo[0] && this.a.E != $np_DulYHo[1] && this.a.E != $np_DulYHo[2]) {
            this.A = cv.a(this.a.n, "#", String.valueOf(this.E));
         } else {
            float var1 = (float)this.E / 1000.0F;
            this.A = cv.a(this.a.n, "#", String.valueOf(var1));
         }
      }

      return this.A;
   }

   // $FF: synthetic method
   private static void $npi_qf9U2Y() {
      if ($op_ceU5yA != $op_ceU5yA) {
         int var10000 = $op_ceU5yA;
      }

      String var0 = $s_eb74U2;
      int var1 = var0.length() / 4;
      $np_DulYHo = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_DulYHo[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_qGQjjSP4(byte[] var0) {
      if ($op_ceU5yA != $op_ceU5yA) {
         int var10000 = $op_ceU5yA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-64, -89, -27, -35, -64, -3, -14, 106, -9, -98, 120, -126, 23, 44, -34, -111};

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
}
