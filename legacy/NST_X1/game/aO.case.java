public final class aO {
   public String u = "";
   public ct k;
   // $FF: synthetic field
   private static String $s_AXat5L;
   // $FF: synthetic field
   private static int $op_ASPCTg;
   public short g;
   public byte n;
   public long aD;
   public int bT;
   // $FF: synthetic field
   private static int[] $np_RvkxXY;
   public String z;
   public int bU;
   public int cb;
   public short b;

   public aO(String var1, byte var2, short var3, short var4, int var5, String var6, ct var7, int var8, int var9) {
      this.cb = $np_RvkxXY[0];
      this.z = "";
      this.k = new ct();
      this.bT = $np_RvkxXY[0];
      this.bU = $np_RvkxXY[0];
      this.u = var1;
      this.g = var3;
      this.b = var4;
      this.cb = var5;
      this.z = var6;
      this.k = var7;
      this.bT = var8;
      this.bU = var9;
      this.aD = System.currentTimeMillis();
      this.n = var2;
   }

   static {
      $init_thVlXJ();
      $npi_ilkTHt();
   }

   // $FF: synthetic method
   private static String $d_2hUGbp9e(byte[] var0) {
      if ($op_ASPCTg != $op_ASPCTg) {
         int var10000 = $op_ASPCTg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{28, 10, 90, -78, -63, -54, 75, 33, 114, 43, -83, -40, -92, 107, -3, 108};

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
   private static void $init_thVlXJ() {
      if ($op_ASPCTg != $op_ASPCTg) {
         int var10000 = $op_ASPCTg;
      }

      $s_AXat5L = $d_2hUGbp9e(new byte[]{109, 105, 13, 36, -36, -125, 43, 122, 119, 112});
   }

   // $FF: synthetic method
   private static void $npi_ilkTHt() {
      if ($op_ASPCTg != $op_ASPCTg) {
         int var10000 = $op_ASPCTg;
      }

      String var0 = $s_AXat5L;
      int var1 = var0.length() / 4;
      $np_RvkxXY = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_RvkxXY[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
