public class S extends c {
   private int[] G;
   // $FF: synthetic field
   private static int[] $np_1AbptF;
   // $FF: synthetic field
   private static String $s_4fZHcR;
   private static int bt;
   // $FF: synthetic field
   private static int $op_v2gLig;
   private int[] D;
   // $FF: synthetic field
   private static String $s_swZ2PU;
   // $FF: synthetic field
   private static String $s_azuNxq;
   private static int bs;
   private int[] F;
   private int[] E;

   public S() {
      int[] var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[2];
      var10001[$np_1AbptF[3]] = $np_1AbptF[4];
      this.D = var10001;
      var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[5];
      var10001[$np_1AbptF[3]] = $np_1AbptF[6];
      this.E = var10001;
      var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[7];
      var10001[$np_1AbptF[3]] = $np_1AbptF[8];
      this.F = var10001;
      var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[5];
      var10001[$np_1AbptF[3]] = $np_1AbptF[9];
      this.G = var10001;
   }

   static {
      $init_yg1o0O();
      $npi_WxQMxx();
      bs = $np_1AbptF[1];
   }

   protected void F() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      if (c.c()) {
         a((boolean)$np_1AbptF[3]);
      } else {
         if (super.F == cF.W) {
            if (aM.i($np_1AbptF[11]) >= $np_1AbptF[12]) {
               B.m($s_swZ2PU);
               B.c = null;
               return;
            }

            if (aM.f().ck != this.D[bs] || aM.f().cl != this.E[bs]) {
               aM.g(this.D[bs], this.E[bs]);
               return;
            }

            this.by();
            if (aM.i($np_1AbptF[11]) > bt) {
               bt = aM.i($np_1AbptF[11]);
               if ((bs += $np_1AbptF[3]) >= this.D.length) {
                  bs = $np_1AbptF[1];
                  super.G += $np_1AbptF[3];
                  if (super.G > $np_1AbptF[13]) {
                     super.G = $np_1AbptF[1];
                  }

                  this.f(super.G);
                  return;
               }
            }
         } else {
            this.a($np_1AbptF[10], $np_1AbptF[14], $np_1AbptF[14], $np_1AbptF[14]);
         }

      }
   }

   // $FF: synthetic method
   private static void $npi_WxQMxx() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      String var0 = $s_4fZHcR;
      int var1 = var0.length() / 4;
      $np_1AbptF = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_1AbptF[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void run() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      super.s();
      super.F = $np_1AbptF[10];
      super.G = $np_1AbptF[1];
      bt = aM.i($np_1AbptF[11]);
   }

   // $FF: synthetic method
   private static String $d_uD4W2d7I(byte[] var0) {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-96, -8, 106, -69, 71, -60, 59, -93, -114, -117, 63, -46, 54, -58, -8, 42};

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
   private static void $init_yg1o0O() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      $s_swZ2PU = $d_uD4W2d7I(new byte[]{67, 85, 58, -117, 118, 51, 17});
      $s_azuNxq = $d_uD4W2d7I(new byte[]{90, 95, 60, -125, 121, 104, 25, -33, 121, -95, 78, 101});
      $s_4fZHcR = $d_uD4W2d7I(new byte[]{27, -54, -120, 20, 89, -66, -77, -65, 52, -108, 72, -58, 9, -105, -118, -34, -53, 26, 126, 7, -47, -18, -29, -55, 116, -92, -26, 44, 54, -1, -70, -113, -70, 41, 99, -14, -71, 28, -42, -16, 84, -12, -23, 26, 73, 119, 106, 127, 1, -70, 24, -91, 44, 78, 67, 47, -5, 4, 70, -115, -4, 104, 85, -24, -92, -55, -117, -105, 88, 92, -106});
   }

   public String toString() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      return $s_azuNxq;
   }

   void by() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      for(int var1 = $np_1AbptF[1]; var1 < bP.S.size(); ++var1) {
         cA var2;
         if ((var2 = (cA)bP.S.elementAt(var1)) != null && !var2.be && var2.a.L == $np_1AbptF[11] && var2.hS == this.F[bs] && var2.hT == this.G[bs]) {
            aM.f().a = var2;
            bK.a().Q(var2.hW);
         }
      }

   }
}
