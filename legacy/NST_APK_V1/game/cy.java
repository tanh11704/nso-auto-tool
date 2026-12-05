public final class cy {
   public short f;
   public String A;
   public boolean c;
   // $FF: synthetic field
   private static int[] $np_ZELwJ3;
   // $FF: synthetic field
   private static int $op_1aDu7w;
   public short e;
   // $FF: synthetic field
   private static String $s_vMjevW;

   public cy(String var1, short var2, short var3) {
      this.c = (boolean)$np_ZELwJ3[0];
      this.e = var2;
      this.f = var3;
      this.A = var1;
   }

   static {
      $init_y8LKGB();
      $npi_sr5xnt();
   }

   // $FF: synthetic method
   private static void $npi_sr5xnt() {
      if ($op_1aDu7w != $op_1aDu7w) {
         int var10000 = $op_1aDu7w;
      }

      String var0 = $s_vMjevW;
      int var1 = var0.length() / 4;
      $np_ZELwJ3 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_ZELwJ3[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_2PSpyW1t(byte[] var0) {
      if ($op_1aDu7w != $op_1aDu7w) {
         int var10000 = $op_1aDu7w;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{72, -12, 75, -51, -28, 39, 14, 91, 120, 53, -68, -78, 9, -16, 108, -69};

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
   private static void $init_y8LKGB() {
      if ($op_1aDu7w != $op_1aDu7w) {
         int var10000 = $op_1aDu7w;
      }

      $s_vMjevW = $d_2PSpyW1t(new byte[]{-123, 69, -91, -110, 0, 0});
   }
}
