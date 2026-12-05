public final class am {
   // $FF: synthetic field
   private static int[] $np_nlu9Cy;
   public short b;
   public int a;
   public bo a;
   public static bo[] a;
   // $FF: synthetic field
   private static String $s_DEnhvE;
   // $FF: synthetic field
   private static int $op_GpIY4Q;
   public int bR;

   public am(byte var1, int var2, int var3, short var4) {
      this.a = a[var1];
      this.bR = var2;
      this.a = var3 / $np_nlu9Cy[0];
      this.b = var4;
   }

   static {
      $init_zW1Gk5();
      $npi_f6a8ml();
   }

   // $FF: synthetic method
   private static String $d_mUnyDfvR(byte[] var0) {
      if ($op_GpIY4Q != $op_GpIY4Q) {
         int var10000 = $op_GpIY4Q;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-68, -114, 19, -38, -75, -92, -59, -81, 42, -114, -36, 16, -115, 22, 101, -75};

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
   private static void $npi_f6a8ml() {
      if ($op_GpIY4Q != $op_GpIY4Q) {
         int var10000 = $op_GpIY4Q;
      }

      String var0 = $s_DEnhvE;
      int var1 = var0.length() / 4;
      $np_nlu9Cy = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_nlu9Cy[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_zW1Gk5() {
      if ($op_GpIY4Q != $op_GpIY4Q) {
         int var10000 = $op_GpIY4Q;
      }

      $s_DEnhvE = $d_mUnyDfvR(new byte[]{102, 95, -126, -112, -36, 35, -120});
   }
}
