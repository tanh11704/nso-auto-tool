final class aa implements Runnable {
   // $FF: synthetic field
   private static int[] $np_hGanif;
   // $FF: synthetic field
   private static int $op_ciCmSO;
   // $FF: synthetic field
   private static String $s_LJR3pm;
   private final int bK;

   aa(int var1) {
      this.bK = var1;
   }

   static {
      $init_bTrtF9();
      $npi_HUc332();
   }

   public final void run() {
      if ($op_ciCmSO != $op_ciCmSO) {
         int var10000 = $op_ciCmSO;
      }

      cD var1 = bP.b($np_hGanif[0]);
      int var2 = $np_hGanif[1];
      if (var1 != null && var1.co != $np_hGanif[2]) {
         if (Math.abs(var1.ck - aM.f().ck) > $np_hGanif[3] || Math.abs(var1.cl - aM.f().cl) > $np_hGanif[3]) {
            aM.g(var1.ck, var1.cl);
         }
      } else {
         if (cF.W != $np_hGanif[4] && cF.W != $np_hGanif[5] && cF.W != $np_hGanif[6] && cF.W != $np_hGanif[7] && cF.W != $np_hGanif[8] && cF.W != $np_hGanif[9]) {
            return;
         }

         if ((var2 = B.e($np_hGanif[10])) < 0 && (var2 = B.e($np_hGanif[11])) < 0) {
            return;
         }
      }

      long var3;
      if ((var3 = c.b()) > 0L) {
         y.b(var3);
      }

      bK.a().m(this.bK, var2);

      try {
         Thread.sleep(100L);
      } catch (InterruptedException var5) {
         var5.printStackTrace();
      }
   }

   // $FF: synthetic method
   private static String $d_RAWfb5nm(byte[] var0) {
      if ($op_ciCmSO != $op_ciCmSO) {
         int var10000 = $op_ciCmSO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{0, 100, -107, -23, -72, 5, 3, -28, 70, -17, 99, 82, 97, -87, -98, -110};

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
   private static void $init_bTrtF9() {
      if ($op_ciCmSO != $op_ciCmSO) {
         int var10000 = $op_ciCmSO;
      }

      $s_LJR3pm = $d_RAWfb5nm(new byte[]{-23, 10, -21, -105, -35, -122, 33, 64, 51, 78, 75, -98, 25, -98, 45, 3, 57, -38, 27, 78, 46, 23, -76, -44, 44, 63, -34, -26, -23, 78, 29, -90, -49, -86, 75, 104, 60, 110, 68, -89, 28, 49, 38, 125, -71, 126, 51, 25, -103, 122, 123, -33, -114, -73, 20, 116, -74, 54});
   }

   // $FF: synthetic method
   private static void $npi_HUc332() {
      if ($op_ciCmSO != $op_ciCmSO) {
         int var10000 = $op_ciCmSO;
      }

      String var0 = $s_LJR3pm;
      int var1 = var0.length() / 4;
      $np_hGanif = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_hGanif[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
