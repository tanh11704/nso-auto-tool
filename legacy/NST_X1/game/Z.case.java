final class Z implements Runnable {
   // $FF: synthetic field
   private static int $op_qoxDHc;
   // $FF: synthetic field
   private static String $s_9PaSxN;
   private final int bK;
   // $FF: synthetic field
   private static int[] $np_miCd8Z;

   Z(int var1) {
      this.bK = var1;
   }

   static {
      $init_ukxA7q();
      $npi_8nlZ7g();
   }

   public final void run() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      cC var1 = bO.b($np_miCd8Z[0]);
      int var2 = $np_miCd8Z[1];
      if (var1 != null && var1.co != $np_miCd8Z[2]) {
         if (Math.abs(var1.ck - aL.f().ck) > $np_miCd8Z[3] || Math.abs(var1.cl - aL.f().cl) > $np_miCd8Z[3]) {
            aL.g(var1.ck, var1.cl);
         }
      } else {
         if (cE.W != $np_miCd8Z[4] && cE.W != $np_miCd8Z[5] && cE.W != $np_miCd8Z[6] && cE.W != $np_miCd8Z[7] && cE.W != $np_miCd8Z[8] && cE.W != $np_miCd8Z[9]) {
            return;
         }

         if ((var2 = B.e($np_miCd8Z[10])) < 0 && (var2 = B.e($np_miCd8Z[11])) < 0) {
            return;
         }
      }

      long var3;
      if ((var3 = c.b()) > 0L) {
         y.b(var3);
      }

      bJ.a().m(this.bK, var2);

      try {
         Thread.sleep(100L);
      } catch (InterruptedException var5) {
         var5.printStackTrace();
      }
   }

   // $FF: synthetic method
   private static void $npi_8nlZ7g() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      String var0 = $s_9PaSxN;
      int var1 = var0.length() / 4;
      $np_miCd8Z = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_miCd8Z[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_ddwhJaOH(byte[] var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-19, -87, 23, 113, -44, 103, 30, 48, 27, 104, 93, -47, 16, -58, 93, 105};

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
   private static void $init_ukxA7q() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      $s_9PaSxN = $d_ddwhJaOH(new byte[]{-100, -7, -92, 66, -54, 121, 105, 96, 103, 69, -54, -14, -68, 50, -116, -85, 76, 41, 84, 107, -71, 104, -58, 108, -14, 58, 103, -118, 76, -30, -68, -88, -94, 89, 4, -83, 43, 17, 54, 31, -62, 40, -81, 19, 28, -46, 46, -127, -20, -119, 52, 26, 25, -56, 102, 76, -74, 54});
   }
}
