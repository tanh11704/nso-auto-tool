public class ab implements Runnable {
   // $FF: synthetic field
   private static int[] $np_P911rw;
   // $FF: synthetic field
   private static String $s_FuJM4T;
   private final int bL;
   // $FF: synthetic field
   private static int $op_Lx55kI;

   public ab(int var1) {
      this.bL = var1;
   }

   static {
      $init_q2yALC();
      $npi_mIzSk8();
   }

   // $FF: synthetic method
   private static void $npi_mIzSk8() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      String var0 = $s_FuJM4T;
      int var1 = var0.length() / 4;
      $np_P911rw = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_P911rw[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void run() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      try {
         cF.r(this.bL);
      } catch (Exception var1) {
         var1.printStackTrace();
      }

      System.gc();
      if (bD.a().e) {
         bP.a().bN();
      }

      a.k();
      a.e = (boolean)$np_P911rw[0];
   }

   // $FF: synthetic method
   private static void $init_q2yALC() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      $s_FuJM4T = $d_07c2UyBL(new byte[]{18, -56, -73, -61, 0, 0});
   }

   // $FF: synthetic method
   private static String $d_07c2UyBL(byte[] var0) {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-118, 86, -5, -104, 80, 12, 18, -33, 124, -73, -109, 126, 11, 68, 73, 40};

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
}
