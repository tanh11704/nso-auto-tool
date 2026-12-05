public final class aF {
   public aH[] a;
   // $FF: synthetic field
   private static String $s_pO7FMd;
   // $FF: synthetic field
   private static int[] $np_pjpXXA;
   // $FF: synthetic field
   private static int $op_FmG1id;

   public aF(int var1) {
      if (var1 == 0) {
         this.a = new aH[$np_pjpXXA[0]];
      }

      if (var1 == $np_pjpXXA[1]) {
         this.a = new aH[$np_pjpXXA[2]];
      }

      if (var1 == $np_pjpXXA[3]) {
         this.a = new aH[$np_pjpXXA[4]];
      }

      if (var1 == $np_pjpXXA[5]) {
         this.a = new aH[$np_pjpXXA[3]];
      }

   }

   static {
      $init_km0EBJ();
      $npi_5lHSCi();
   }

   // $FF: synthetic method
   private static void $init_km0EBJ() {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      $s_pO7FMd = $d_dvlHeQ32(new byte[]{45, 30, -109, -68, -75, 28, -104, -125, -125, 120, 21, -40, -50, 86, -62, -59, -3, -50, 99, 110, -123, 76, -56, -15, -56, 42});
   }

   // $FF: synthetic method
   private static String $d_dvlHeQ32(byte[] var0) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-64, -28, 109, -19, -112, 45, 112, 71, 110, 96, -9, -123, 21, -90, 89, 17};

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
   private static void $npi_5lHSCi() {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      String var0 = $s_pO7FMd;
      int var1 = var0.length() / 4;
      $np_pjpXXA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_pjpXXA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
