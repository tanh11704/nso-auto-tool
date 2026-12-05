public class S implements Runnable {
   // $FF: synthetic field
   private static int[] $np_1AbptF;
   // $FF: synthetic field
   private static int $op_v2gLig;
   private long aa;
   // $FF: synthetic field
   private static String $s_RPHzQ4;
   private aS b;

   S(aS var1) {
      this.b = var1;
   }

   static {
      $init_yg1o0O();
      $npi_WxQMxx();
   }

   // $FF: synthetic method
   private static String $d_uD4W2d7I(byte[] var0) {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-69, -84, 109, 8, 1, 16, 104, 84, 74, 21, 80, 112, -77, -13, -69, -104};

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
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      try {
         int var1 = $np_1AbptF[0];

         do {
            if (!(a.a instanceof bO)) {
               return;
            }

            if (System.currentTimeMillis() - this.aa >= n.x) {
               bJ.a().G(this.b.eQ);
               Thread.sleep(n.x);
               this.aa = System.currentTimeMillis();
               ++var1;
               if (var1 >= this.b.eR) {
                  break;
               }
            }
         } while(B.k() > 0);

      } catch (InterruptedException var2) {
      }
   }

   // $FF: synthetic method
   private static void $init_yg1o0O() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      $s_RPHzQ4 = $d_uD4W2d7I(new byte[]{-77, -15, -37, 101, 0, 0});
   }

   // $FF: synthetic method
   private static void $npi_WxQMxx() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      String var0 = $s_RPHzQ4;
      int var1 = var0.length() / 4;
      $np_1AbptF = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_1AbptF[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
