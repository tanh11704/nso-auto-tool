final class bx implements Runnable {
   // $FF: synthetic field
   private static int $op_fGHLoJ;
   // $FF: synthetic field
   private static String $s_49LMl2;
   // $FF: synthetic field
   private static int[] $np_dARNGV;

   static {
      $init_eL8lFH();
      $npi_UB6ygb();
   }

   static boolean aB() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      if (!bD.b.f) {
         return (boolean)$np_dARNGV[0];
      } else {
         bD.cx = (boolean)$np_dARNGV[1];

         try {
            bD.b.a.close();
         } catch (Exception var0) {
         }

         bD.b.f = (boolean)$np_dARNGV[0];
         bD.b.e = (boolean)$np_dARNGV[0];
         return (boolean)$np_dARNGV[1];
      }
   }

   // $FF: synthetic method
   private static void $init_eL8lFH() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      $s_49LMl2 = $d_ccoXSBBL(new byte[]{-33, 122, 98, -43, -69, 97, -64, 102, 0, 1});
   }

   // $FF: synthetic method
   private static void $npi_UB6ygb() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      String var0 = $s_49LMl2;
      int var1 = var0.length() / 4;
      $np_dARNGV = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_dARNGV[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_ccoXSBBL(byte[] var0) {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-40, -74, -50, 7, -59, -55, -23, -9, -11, 26, -63, 22, 125, 103, 48, 74};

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

   public final void run() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      try {
         Thread.sleep(20000L);
      } catch (InterruptedException var1) {
      }

      if (aB()) {
         bD.b.a.cY();
      }

   }
}
