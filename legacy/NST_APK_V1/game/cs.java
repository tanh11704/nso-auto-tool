public final class cs {
   private static int hQ;
   private static final int[] aG;
   // $FF: synthetic field
   private static String $s_ARautT;
   private static long aR;
   private static final boolean[] f;
   private static int hR;
   private static final long[] e;
   private static int hP;
   // $FF: synthetic field
   private static int[] $np_BnIpSb;
   // $FF: synthetic field
   private static int $op_ZrvNYq;

   static {
      $init_j3AF4P();
      $npi_7E0SXE();
      aG = new int[$np_BnIpSb[2]];
      e = new long[$np_BnIpSb[2]];
      f = new boolean[$np_BnIpSb[2]];
      hP = $np_BnIpSb[0];
      hQ = $np_BnIpSb[0];
      hR = $np_BnIpSb[0];
      aR = 0L;
   }

   // $FF: synthetic method
   private static void $init_j3AF4P() {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      $s_ARautT = $d_Vc9IE5FE(new byte[]{112, -67, 98, -98, 37, -68, 127, -57, 106, -76, -117, 92, 23, -119});
   }

   private static void f(long var0) {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      while(hQ > 0 && var0 - e[hP] > 3000L) {
         hP = (hP + $np_BnIpSb[1]) % $np_BnIpSb[2];
         hQ -= $np_BnIpSb[1];
      }

   }

   public static synchronized void aL(int var0) {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      hR = var0;
      aR = System.currentTimeMillis();
   }

   public static synchronized void aM(int var0) {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      long var1 = System.currentTimeMillis();
      int var3 = $np_BnIpSb[0];
      if (aR != 0L && var1 - aR <= 1000L) {
         var3 = $np_BnIpSb[1];
         var0 = hR;
      }

      aR = 0L;
      hR = $np_BnIpSb[0];
      if (hQ == $np_BnIpSb[2]) {
         hP = (hP + $np_BnIpSb[1]) % $np_BnIpSb[2];
         hQ -= $np_BnIpSb[1];
      }

      int var4 = (hP + hQ) % $np_BnIpSb[2];
      aG[var4] = var0;
      e[var4] = var1;
      f[var4] = (boolean)var3;
      hQ += $np_BnIpSb[1];
   }

   public static synchronized int W() {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      f(System.currentTimeMillis());
      if (hQ == 0) {
         return $np_BnIpSb[0];
      } else {
         int var0 = aG[hP];
         boolean var1 = f[hP];
         hP = (hP + $np_BnIpSb[1]) % $np_BnIpSb[2];
         hQ -= $np_BnIpSb[1];
         if (var1 && var0 > 0) {
            aM var2;
            aM var3 = var2 = aM.f();
            var3.cx += var0;
            if (var2.cx > var2.cy) {
               var2.cx = var2.cy;
            }
         }

         return var0;
      }
   }

   public static synchronized int V() {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      f(System.currentTimeMillis());
      if (hQ == 0) {
         return $np_BnIpSb[0];
      } else {
         int var0 = f[hP] ? $np_BnIpSb[0] : aG[hP];
         hP = (hP + $np_BnIpSb[1]) % $np_BnIpSb[2];
         hQ -= $np_BnIpSb[1];
         return var0;
      }
   }

   // $FF: synthetic method
   private static void $npi_7E0SXE() {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      String var0 = $s_ARautT;
      int var1 = var0.length() / 4;
      $np_BnIpSb = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_BnIpSb[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_Vc9IE5FE(byte[] var0) {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{101, -99, -27, 21, -89, -28, 25, 58, -84, 36, 45, -82, 127, 40, 20, -74};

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

   public static synchronized void s() {
      if ($op_ZrvNYq != $op_ZrvNYq) {
         int var10000 = $op_ZrvNYq;
      }

      hP = $np_BnIpSb[0];
      hQ = $np_BnIpSb[0];
      aR = 0L;
      hR = $np_BnIpSb[0];
   }
}
