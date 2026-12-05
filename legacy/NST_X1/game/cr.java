public final class cr {
   private static final boolean[] f;
   private static int hR;
   private static long aS;
   // $FF: synthetic field
   private static int[] $np_kak07f;
   private static int hP;
   // $FF: synthetic field
   private static String $s_SPyZQ2;
   // $FF: synthetic field
   private static int $op_XzyG7T;
   private static final long[] h;
   private static final int[] aL;
   private static int hQ;

   static {
      $init_TB8HrV();
      $npi_N2EPVV();
      aL = new int[$np_kak07f[2]];
      h = new long[$np_kak07f[2]];
      f = new boolean[$np_kak07f[2]];
      hP = $np_kak07f[0];
      hQ = $np_kak07f[0];
      hR = $np_kak07f[0];
      aS = 0L;
   }

   // $FF: synthetic method
   private static void $init_TB8HrV() {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      $s_SPyZQ2 = $d_wVfs9zV9(new byte[]{42, -29, -85, 74, -111, -121, -20, -42, -14, -89, 15, 90, 23, -119});
   }

   // $FF: synthetic method
   private static String $d_wVfs9zV9(byte[] var0) {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-54, -106, 39, -32, -115, 83, -107, -1, -115, -11, 120, 23, -109, 55, 42, 40};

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

   public static synchronized void aM(int var0) {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      hR = var0;
      aS = System.currentTimeMillis();
   }

   public static synchronized void aN(int var0) {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      long var1 = System.currentTimeMillis();
      int var3 = $np_kak07f[0];
      if (aS != 0L && var1 - aS <= 1000L) {
         var3 = $np_kak07f[1];
         var0 = hR;
      }

      aS = 0L;
      hR = $np_kak07f[0];
      if (hQ == $np_kak07f[2]) {
         hP = (hP + $np_kak07f[1]) % $np_kak07f[2];
         hQ -= $np_kak07f[1];
      }

      int var4 = (hP + hQ) % $np_kak07f[2];
      aL[var4] = var0;
      h[var4] = var1;
      f[var4] = (boolean)var3;
      hQ += $np_kak07f[1];
   }

   private static void f(long var0) {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      while(hQ > 0 && var0 - h[hP] > 3000L) {
         hP = (hP + $np_kak07f[1]) % $np_kak07f[2];
         hQ -= $np_kak07f[1];
      }

   }

   // $FF: synthetic method
   private static void $npi_N2EPVV() {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      String var0 = $s_SPyZQ2;
      int var1 = var0.length() / 4;
      $np_kak07f = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_kak07f[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static synchronized int Z() {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      f(System.currentTimeMillis());
      if (hQ == 0) {
         return $np_kak07f[0];
      } else {
         int var0 = f[hP] ? $np_kak07f[0] : aL[hP];
         hP = (hP + $np_kak07f[1]) % $np_kak07f[2];
         hQ -= $np_kak07f[1];
         return var0;
      }
   }

   public static synchronized void s() {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      hP = $np_kak07f[0];
      hQ = $np_kak07f[0];
      aS = 0L;
      hR = $np_kak07f[0];
   }

   public static synchronized int aa() {
      if ($op_XzyG7T != $op_XzyG7T) {
         int var10000 = $op_XzyG7T;
      }

      f(System.currentTimeMillis());
      if (hQ == 0) {
         return $np_kak07f[0];
      } else {
         int var0 = aL[hP];
         boolean var1 = f[hP];
         hP = (hP + $np_kak07f[1]) % $np_kak07f[2];
         hQ -= $np_kak07f[1];
         if (var1 && var0 > 0) {
            aL var2;
            aL var3 = var2 = aL.f();
            var3.cx += var0;
            if (var2.cx > var2.cy) {
               var2.cx = var2.cy;
            }
         }

         return var0;
      }
   }
}
