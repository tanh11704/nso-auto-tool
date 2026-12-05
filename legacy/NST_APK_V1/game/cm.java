public final class cm {
   // $FF: synthetic field
   private static String $s_cAD0of;
   // $FF: synthetic field
   private static int $op_FUV1Qj;
   public boolean b;
   public boolean a;
   // $FF: synthetic field
   private static int[] $np_LyysoA;
   public int bR;

   public cm() {
      this.bR = $np_LyysoA[0];
      this.b = (boolean)$np_LyysoA[1];
   }

   static {
      $init_eVFfgi();
      $npi_N3KNqz();
   }

   // $FF: synthetic method
   private static String $d_nOGiQgAE(byte[] var0) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-68, 110, 74, -114, -123, -34, 96, 38, -12, -71, 13, -74, -67, -114, 108, 27};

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
   private static void $npi_N3KNqz() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      String var0 = $s_cAD0of;
      int var1 = var0.length() / 4;
      $np_LyysoA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_LyysoA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_eVFfgi() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      $s_cAD0of = $d_nOGiQgAE(new byte[]{-15, 45, 121, -98, 103, -68, -29, 59, 42, -122, 54, -123, 63, 112});
   }
}
