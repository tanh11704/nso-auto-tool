public final class Y {
   // $FF: synthetic field
   private static String $s_bSuLFP;
   private static long ag;
   // $FF: synthetic field
   private static int[] $np_KGRxoC;
   private static final long[] e;
   private static int bI;
   private static final long[] c;
   private static long af;
   // $FF: synthetic field
   private static int $op_WXj3tc;
   private static boolean aY;
   private static long ah;
   private static int bJ;
   private static final long[] d;

   static {
      $init_zJohJ6();
      $npi_Vhd6ye();
      c = new long[$np_KGRxoC[1]];
      d = new long[$np_KGRxoC[1]];
      long[] var10000 = new long[$np_KGRxoC[1]];
      var10000[$np_KGRxoC[0]] = -1L;
      var10000[$np_KGRxoC[3]] = -1L;
      e = var10000;
      bI = $np_KGRxoC[2];
      aY = (boolean)$np_KGRxoC[3];
   }

   public static long a(long var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      aL var2 = aL.f();
      long[] var3 = bO.f;
      return var2 != null && var3 != null && var2.cw >= 0 && var2.cw < var3.length && var3[var2.cw] > 0L ? (long)((double)var0 * (double)10000.0F / (double)var3[var2.cw]) : 0L;
   }

   static long c() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return 0L != 0L ? 0L : System.currentTimeMillis();
   }

   public static int r() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (int)((d[$np_KGRxoC[0]] + d[$np_KGRxoC[3]]) / 1000L);
   }

   public static long d() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return af;
   }

   public static void t(int var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      if (var0 > 0) {
         af += (long)var0;
      }

   }

   public static long g() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      int var0 = q();
      return a(c[var0], d[var0]);
   }

   private static long a(long var0, long var2) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return var2 > 0L ? (long)((double)var0 * (double)3600000.0F / (double)var2) : 0L;
   }

   public static int s() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (int)(d[q()] / 1000L);
   }

   // $FF: synthetic method
   private static String $d_8jLlCkR3(byte[] var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-92, -39, -56, 71, -115, 5, 48, -32, -38, 47, -40, -111, -47, 1, -102, -103};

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

   public static long h() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return a(g());
   }

   public static long e() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return a(af, d[$np_KGRxoC[0]] + d[$np_KGRxoC[3]]);
   }

   // $FF: synthetic method
   private static void $npi_Vhd6ye() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      String var0 = $s_bSuLFP;
      int var1 = var0.length() / 4;
      $np_KGRxoC = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_KGRxoC[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_zJohJ6() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      $s_bSuLFP = $d_8jLlCkR3(new byte[]{-29, 12, 11, -70, 32, 116, 127, 52, 100, 83, 54, 123, -24, -13, -18, 74, 51, -36, -5, 101, 76, 115});
   }

   private static int a(aL var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return var0.ac() ? $np_KGRxoC[0] : $np_KGRxoC[3];
   }

   public static void a(c var0, boolean var1) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      long var2 = c();
      if (var0 == null) {
         if (ah == 0L) {
            ah = var2;
         } else if (var2 - ah > 1000L) {
            aY = (boolean)$np_KGRxoC[3];
         }

         ag = 0L;
      } else {
         ah = 0L;
         if (aY) {
            aY = (boolean)$np_KGRxoC[0];
            s();
         }

         aL var4 = aL.f();
         if (var1 && var4 != null) {
            int var5;
            if ((var5 = a(var4)) == bI) {
               long var6 = var2 - ag;
               if (ag != 0L && var6 > 0L) {
                  long[] var8 = d;
                  var8[var5] += var6;
               }

               if (e[var5] >= 0L) {
                  long[] var9 = c;
                  var9[var5] += var4.as - e[var5];
               }
            }

            e[var5] = var4.as;
            bI = var5;
            ag = var2;
         } else {
            ag = 0L;
            bI = $np_KGRxoC[2];
         }
      }
   }

   private static int q() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      aL var0;
      return (var0 = aL.f()) == null ? $np_KGRxoC[0] : a(var0);
   }

   private static void s() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      af = 0L;

      for(int var0 = $np_KGRxoC[0]; var0 < $np_KGRxoC[1]; ++var0) {
         c[var0] = 0L;
         d[var0] = 0L;
         e[var0] = -1L;
      }

      bI = $np_KGRxoC[2];
      ag = 0L;
      bJ += $np_KGRxoC[3];
   }

   public static long f() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return c[q()];
   }
}
