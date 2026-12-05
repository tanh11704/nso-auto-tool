public final class ce {
   aK b;
   public String u;
   public int a;
   // $FF: synthetic field
   private static int $op_GA3fTC;
   // $FF: synthetic field
   private static String $s_QiXonO;
   // $FF: synthetic field
   private static int[] $np_2Mz9se;

   public ce(String var1) {
      this.b = aK.i;
      this.u = var1;
      this.a = $np_2Mz9se[0];
   }

   public ce(String var1, aK var2, int var3) {
      this.b = var2;
      this.u = var1;
      this.a = var3;
   }

   static {
      $init_z0TkKV();
      $npi_FVJ3WB();
   }

   // $FF: synthetic method
   private static String $d_iR1j62ic(byte[] var0) {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{97, -86, -112, 122, -86, 46, 27, 17, 127, -118, -78, 40, -71, -23, 42, -79};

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
   private static void $init_z0TkKV() {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      $s_QiXonO = $d_iR1j62ic(new byte[]{27, 21, 32, -42, 0, 20});
   }

   // $FF: synthetic method
   private static void $npi_FVJ3WB() {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      String var0 = $s_QiXonO;
      int var1 = var0.length() / 4;
      $np_2Mz9se = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_2Mz9se[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
