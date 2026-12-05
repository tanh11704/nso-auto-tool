public final class bb {
   private static int[] N;
   // $FF: synthetic field
   private static int[] $np_jjjyHZ;
   private int cc;
   private int bR;
   private int bU;
   // $FF: synthetic field
   private static int $op_uKyIgk;
   private int ca;
   private int cb;
   private int bS;
   private int a;
   private int E;
   private int bT;
   // $FF: synthetic field
   private static String $s_JkCGFS;

   static {
      $init_O4GrxV();
      $npi_8jW3Tk();
      int[] var10000 = new int[$np_jjjyHZ[7]];
      var10000[$np_jjjyHZ[5]] = $np_jjjyHZ[0];
      var10000[$np_jjjyHZ[3]] = $np_jjjyHZ[3];
      var10000[$np_jjjyHZ[1]] = $np_jjjyHZ[0];
      N = var10000;
   }

   public final void cE() {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      if (this.bU > 0 && this.bU < $np_jjjyHZ[0]) {
         this.E += this.a;
         this.bR += this.ca;
         this.ca += $np_jjjyHZ[1];
         if (this.a < $np_jjjyHZ[2]) {
            this.a += $np_jjjyHZ[3];
         }

         if (this.a > $np_jjjyHZ[1]) {
            this.a -= $np_jjjyHZ[3];
         }

         if (this.ca == $np_jjjyHZ[4]) {
            if (this.bU == $np_jjjyHZ[1]) {
               this.bU = $np_jjjyHZ[5];
            } else {
               this.bU = $np_jjjyHZ[0];
            }

            this.bT = $np_jjjyHZ[6];
            this.a = cw.h(cw.g(this.cc - this.E, this.bS - this.bR), this.bT);
            this.ca = cw.i(cw.g(this.cc - this.E, this.bS - this.bR), this.bT);
            return;
         }
      } else {
         aM var1 = (aM)bP.R.elementAt($np_jjjyHZ[5]);
         this.cc = var1.ck;
         this.bS = var1.cl - var1.da;
         this.E += this.a;
         this.bR += this.ca;
         this.bT += $np_jjjyHZ[3];
         this.a = cw.h(cw.g(this.cc - this.E, this.bS - this.bR), this.bT);
         this.ca = cw.i(cw.g(this.cc - this.E, this.bS - this.bR), this.bT);
         this.cb += $np_jjjyHZ[3];
         if (this.cb == N[$np_jjjyHZ[5]]) {
            this.cb = $np_jjjyHZ[5];
         }

         if (this.E < this.cc + var1.m && this.E > this.cc - var1.m && this.bR < this.bS + var1.da && this.bR > this.bS - var1.da) {
            bP.T.removeElement(this);
         }
      }

   }

   // $FF: synthetic method
   private static void $npi_8jW3Tk() {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      String var0 = $s_JkCGFS;
      int var1 = var0.length() / 4;
      $np_jjjyHZ = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_jjjyHZ[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_fGSjDfB8(byte[] var0) {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-19, -128, 48, -47, 26, 18, -10, 82, 14, 119, 110, -17, 21, -68, -2, 5};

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
   private static void $init_O4GrxV() {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      $s_JkCGFS = $d_fGSjDfB8(new byte[]{60, -29, -86, -4, 43, -91, 4, 21, 86, 115, -60, -52, 22, 44, 101, 21, -20, 51, 90, 43, 27, -11, 84, 105, -39, 2, 75, 93, 43, 59, 106, -106, -100, 67, 10, 29, 42, -118});
   }
}
