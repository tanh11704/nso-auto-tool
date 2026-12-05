final class bw implements Runnable {
   // $FF: synthetic field
   private static String $s_RYIicz;
   // $FF: synthetic field
   private static int[] $np_NhiOZ5;
   // $FF: synthetic field
   private static int $op_5o1mF4;

   static {
      $init_9avfBS();
      $npi_tCgOWW();
   }

   public final void run() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      try {
         Thread.sleep(20000L);
      } catch (InterruptedException var1) {
      }

      if (aC()) {
         bC.b.a.cX();
      }

   }

   // $FF: synthetic method
   private static String $d_ZdVwI8No(byte[] var0) {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-122, 102, -44, -119, -47, -63, 31, -97, 124, -65, -3, 35, -88, 74, -55, 54};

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
   private static void $npi_tCgOWW() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      String var0 = $s_RYIicz;
      int var1 = var0.length() / 4;
      $np_NhiOZ5 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_NhiOZ5[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   static boolean aC() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      if (!bC.b.f) {
         return (boolean)$np_NhiOZ5[0];
      } else {
         bC.cz = (boolean)$np_NhiOZ5[1];

         try {
            bC.b.a.close();
         } catch (Exception var0) {
         }

         bC.b.f = (boolean)$np_NhiOZ5[0];
         bC.b.e = (boolean)$np_NhiOZ5[0];
         return (boolean)$np_NhiOZ5[1];
      }
   }

   // $FF: synthetic method
   private static void $init_9avfBS() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      $s_RYIicz = $d_ZdVwI8No(new byte[]{15, -106, -88, -46, -45, -97, 27, 42, 0, 1});
   }
}
