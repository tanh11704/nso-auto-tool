public class i extends c {
   // $FF: synthetic field
   private static String $s_STY7BH;
   // $FF: synthetic field
   private static int $op_X0X416;
   // $FF: synthetic field
   private static String $s_M1xjuT;
   private String h;
   private int S;
   // $FF: synthetic field
   private static String $s_EMff63;
   // $FF: synthetic field
   private static int[] $np_Q6HR4c;
   private long v;

   public i(String var1, int var2) {
      super.s();
      this.h = var1;
      this.S = var2;
   }

   static {
      $init_YihKtV();
      $npi_sh03em();
   }

   public aT[] a(int var1, int var2) {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      aT[] var3 = aM.f().b;
      aT[] var4 = new aT[$np_Q6HR4c[0]];
      int var5 = $np_Q6HR4c[1];

      for(int var6 = $np_Q6HR4c[1]; var6 < var3.length; ++var6) {
         if (var3[var6] != null && var3[var6].a.L == var2 && !var3[var6].cg && var1 > 0) {
            var4[var5++] = var3[var6];
            --var1;
         }
      }

      return var4;
   }

   // $FF: synthetic method
   private static void $init_YihKtV() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      $s_EMff63 = $d_iGkLOcx1(new byte[]{46, -38, -2, 8, -84, 77, -113, 121, 1, 111, 2, 54, -8, 96, -38, -55, 34, 82, 48, 49, 125, 14, -120, 126, 78, 74, 54});
      $s_STY7BH = $d_iGkLOcx1(new byte[]{-109, -73, -81, 92, -84, 77, -113, 121, 1, 111, 2, 54, -8, 96, -38, -55, 68, -102, -15, -73});
      $s_M1xjuT = $d_iGkLOcx1(new byte[]{-46, 42, 35, -65, -116, -46, -8, -104, -18, -113, 102, 105, 69, -99, -89, 102, -27, 63});
   }

   // $FF: synthetic method
   private static void $npi_sh03em() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      String var0 = $s_M1xjuT;
      int var1 = var0.length() / 4;
      $np_Q6HR4c = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Q6HR4c[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public String toString() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      return $s_STY7BH + this.S + "/" + this.h;
   }

   // $FF: synthetic method
   private static String $d_iGkLOcx1(byte[] var0) {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{30, -76, -115, -52, -101, -100, 15, 88, 64, 119, -109, -58, -127, -71, -115, 35};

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

   protected void F() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      if (a(aM.f())) {
         a((boolean)$np_Q6HR4c[1]);
      } else if (!B.e(this.S)) {
         B.m($s_EMff63);
         B.c = null;
      } else {
         aT[] var8 = new aT[$np_Q6HR4c[0]];
         aM var2;
         if ((var2 = y.a(this.h)) != null) {
            if (Math.abs(var2.ck - aM.f().ck) <= $np_Q6HR4c[2] && Math.abs(var2.cl - aM.f().cl) <= $np_Q6HR4c[2]) {
               if (!bP.du && System.currentTimeMillis() - this.v >= 1000L) {
                  bK.a().S(var2.cq);
                  this.v = System.currentTimeMillis();
               }
            } else {
               aM.g(var2.ck, var2.cl);
            }
         }

         if (bP.du) {
            int var3 = B.f(this.S) >= $np_Q6HR4c[0] ? $np_Q6HR4c[0] : B.f(this.S);
            bP.a().fR = $np_Q6HR4c[1];
            aT[] var1;
            bP.I = var1 = this.a(var3, this.S);
            bK.a().a($np_Q6HR4c[1], bP.I);
            bP.a().fP = $np_Q6HR4c[3];
            long var4 = System.currentTimeMillis();

            while(System.currentTimeMillis() - var4 < 1000L) {
               y.b(100L);
               if (!bP.du) {
                  return;
               }
            }

            bK.a().dh();
            bP.a().fP = $np_Q6HR4c[3];
            System.currentTimeMillis();

            for(int var6 = $np_Q6HR4c[1]; var6 < $np_Q6HR4c[0]; ++var6) {
               if (var1[var6] != null) {
                  int var7 = var1[var6].eQ;
                  aM.f().b[var7] = null;
               }
            }

            while(bP.du) {
               y.b(200L);
            }
         }

      }
   }
}
