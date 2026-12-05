public class S extends c {
   private int[] z;
   // $FF: synthetic field
   private static String $s_azuNxq;
   private int[] B;
   private int[] y;
   // $FF: synthetic field
   private static int[] $np_1AbptF;
   // $FF: synthetic field
   private static int $op_v2gLig;
   // $FF: synthetic field
   private static String $s_swZ2PU;
   private static int bs;
   private static int bt;
   private int[] A;
   // $FF: synthetic field
   private static String $s_4fZHcR;

   public S() {
      int[] var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[2];
      var10001[$np_1AbptF[3]] = $np_1AbptF[4];
      this.y = var10001;
      var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[5];
      var10001[$np_1AbptF[3]] = $np_1AbptF[6];
      this.z = var10001;
      var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[7];
      var10001[$np_1AbptF[3]] = $np_1AbptF[8];
      this.A = var10001;
      var10001 = new int[$np_1AbptF[0]];
      var10001[$np_1AbptF[1]] = $np_1AbptF[5];
      var10001[$np_1AbptF[3]] = $np_1AbptF[9];
      this.B = var10001;
   }

   static {
      $init_yg1o0O();
      $npi_WxQMxx();
      bs = $np_1AbptF[1];
   }

   // $FF: synthetic method
   private static void $init_yg1o0O() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      $s_swZ2PU = $d_uD4W2d7I(new byte[]{19, -98, 57, -29, 103, 51, 17});
      $s_azuNxq = $d_uD4W2d7I(new byte[]{40, -104, 51, -21, 100, 12, 94, 126, -34, 65, 78, 101});
      $s_4fZHcR = $d_uD4W2d7I(new byte[]{107, 15, -113, 126, -124, 66, 36, 30, -95, 12, 106, -99, 44, -97, -23, -123, -69, -33, 125, -17, -4, 18, 116, 108, -31, 60, -68, -93, 31, 7, -39, -42, -56, -22, 80, -104, 100, -32, 65, 71, -63, 108, -53, -111, 44, 127, 9, 38, 49, 127, 31, -55, -79, -78, -44, -114, -68, -100, 28, 2, -111, 106, 56, 11, -22, 10, -120, 127, -123, 92, -106});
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

   public String toString() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      return $s_azuNxq;
   }

   // $FF: synthetic method
   private static String $d_uD4W2d7I(byte[] var0) {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{17, -15, 100, 122, 109, 16, 19, 40, 37, 29, -13, -20, -104, 121, 79, -35};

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

            if (aM.f().ck != this.y[bs] || aM.f().cl != this.z[bs]) {
               aM.g(this.y[bs], this.z[bs]);
               return;
            }

            this.by();
            if (aM.i($np_1AbptF[11]) > bt) {
               bt = aM.i($np_1AbptF[11]);
               if ((bs += $np_1AbptF[3]) >= this.y.length) {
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

   void by() {
      if ($op_v2gLig != $op_v2gLig) {
         int var10000 = $op_v2gLig;
      }

      for(int var1 = $np_1AbptF[1]; var1 < bP.S.size(); ++var1) {
         cA var2;
         if ((var2 = (cA)bP.S.elementAt(var1)) != null && !var2.be && var2.a.L == $np_1AbptF[11] && var2.hS == this.A[bs] && var2.hT == this.B[bs]) {
            aM.f().a = var2;
            bK.a().Q(var2.hW);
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
}
