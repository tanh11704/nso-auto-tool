public class j extends c {
   // $FF: synthetic field
   private static int[] $np_cX8pLO;
   // $FF: synthetic field
   private static String $s_BHMjRc;
   private int R;
   // $FF: synthetic field
   private static String $s_hicwnO;
   // $FF: synthetic field
   private static int $op_ubi8lw;
   private String h;
   private long t;
   // $FF: synthetic field
   private static String $s_cUtHgG;

   public j(String var1, int var2) {
      super.s();
      this.h = var1;
      this.R = var2;
   }

   static {
      $init_XO6OIV();
      $npi_mYY8vv();
   }

   public String toString() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      return $s_hicwnO + this.R + "/" + this.h;
   }

   // $FF: synthetic method
   private static String $d_mwAOUNyb(byte[] var0) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{109, 93, -51, 39, 82, -58, 124, -41, 5, 54, 13, -100, 109, 98, 20, -97};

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
   private static void $npi_mYY8vv() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      String var0 = $s_BHMjRc;
      int var1 = var0.length() / 4;
      $np_cX8pLO = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_cX8pLO[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   protected void G() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (a(aL.f())) {
         a((boolean)$np_cX8pLO[1]);
      } else if (!B.g(this.R)) {
         B.o($s_cUtHgG);
         B.c = null;
      } else {
         aS[] var8 = new aS[$np_cX8pLO[0]];
         aL var2;
         if ((var2 = y.a(this.h)) != null) {
            if (Math.abs(var2.ck - aL.f().ck) <= $np_cX8pLO[2] && Math.abs(var2.cl - aL.f().cl) <= $np_cX8pLO[2]) {
               if (!bO.dw && System.currentTimeMillis() - this.t >= 1000L) {
                  bJ.a().T(var2.cq);
                  this.t = System.currentTimeMillis();
               }
            } else {
               aL.g(var2.ck, var2.cl);
            }
         }

         if (bO.dw) {
            int var3 = B.f(this.R) >= $np_cX8pLO[0] ? $np_cX8pLO[0] : B.f(this.R);
            bO.a().fR = $np_cX8pLO[1];
            aS[] var1;
            bO.I = var1 = this.a(var3, this.R);
            bJ.a().a($np_cX8pLO[1], bO.I);
            bO.a().fP = $np_cX8pLO[3];
            long var4 = System.currentTimeMillis();

            while(System.currentTimeMillis() - var4 < 1000L) {
               y.b(100L);
               if (!bO.dw) {
                  return;
               }
            }

            bJ.a().dg();
            bO.a().fP = $np_cX8pLO[3];
            System.currentTimeMillis();

            for(int var6 = $np_cX8pLO[1]; var6 < $np_cX8pLO[0]; ++var6) {
               if (var1[var6] != null) {
                  int var7 = var1[var6].eQ;
                  aL.f().b[var7] = null;
               }
            }

            while(bO.dw) {
               y.b(200L);
            }
         }

      }
   }

   // $FF: synthetic method
   private static void $init_XO6OIV() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      $s_cUtHgG = $d_mwAOUNyb(new byte[]{22, -19, -41, -24, -39, 16, -55, 49, -128, -18, -59, -97, 99, 80, 7, -87, 122, 21, 25, 19, -118, 87, -32, 52, -47, 74, 54});
      $s_hicwnO = $d_mwAOUNyb(new byte[]{-119, -46, 6, -76, -39, 16, -55, 49, -128, -18, -59, -97, 99, 80, 7, -87, 80, -83, -15, -73});
      $s_BHMjRc = $d_mwAOUNyb(new byte[]{74, 93, -118, 17, -7, -5, 80, -34, -15, -114, -71, 44, 38, -33, 100, 14, -27, 63});
   }

   public aS[] a(int var1, int var2) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      aS[] var3 = aL.f().b;
      aS[] var4 = new aS[$np_cX8pLO[0]];
      int var5 = $np_cX8pLO[1];

      for(int var6 = $np_cX8pLO[1]; var6 < var3.length; ++var6) {
         if (var3[var6] != null && var3[var6].a.L == var2 && !var3[var6].ci && var1 > 0) {
            var4[var5++] = var3[var6];
            --var1;
         }
      }

      return var4;
   }
}
