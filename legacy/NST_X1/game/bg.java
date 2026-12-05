public final class bg {
   public int E;
   // $FF: synthetic field
   private static String $s_Jl1Gvk;
   // $FF: synthetic field
   private static int $op_xTo7hO;
   public int cb;
   public int cc;
   // $FF: synthetic field
   private static int[] $np_IqfmLR;
   public int bR;
   public int a;
   public int ca;

   public bg(int var1, int var2) {
      this.cb = $np_IqfmLR[0];
      this.E = var1;
      this.bR = var2;
   }

   static {
      $init_ckkv1d();
      $npi_wB99sI();
   }

   // $FF: synthetic method
   private static void $init_ckkv1d() {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      $s_Jl1Gvk = $d_LP976isE(new byte[]{-94, 72, 27, 53, 0, 0});
   }

   // $FF: synthetic method
   private static String $d_LP976isE(byte[] var0) {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{20, 89, 88, -74, -73, -83, 4, -16, -92, -112, 28, -39, 117, -60, 7, 110};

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
   private static void $npi_wB99sI() {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      String var0 = $s_Jl1Gvk;
      int var1 = var0.length() / 4;
      $np_IqfmLR = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_IqfmLR[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
