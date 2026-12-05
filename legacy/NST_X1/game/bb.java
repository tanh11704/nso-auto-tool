public final class bb {
   private int cb;
   private aL h;
   private int a;
   private int ca;
   // $FF: synthetic field
   private static int $op_uKyIgk;
   // $FF: synthetic field
   private static int[] $np_jjjyHZ;
   private int[] T;
   private int bS;
   private int bR;
   private int E;
   // $FF: synthetic field
   private static String $s_eDowt4;
   private int[] U;
   private int[] S;
   private int cc;

   public bb(int var1, int var2, aL var3) {
      this.E = var1;
      this.bR = var2;
      this.a = var1;
      this.ca = var2 - (cv.A($np_jjjyHZ[0]) + $np_jjjyHZ[1]);
      this.cb = $np_jjjyHZ[2];
      this.bS = $np_jjjyHZ[2];
      this.h = var3;
   }

   public bb(int var1, int var2) {
      this.cb = $np_jjjyHZ[2];
      this.bS = $np_jjjyHZ[3];
      this.a = var1;
      this.ca = var2;
      this.T = new int[$np_jjjyHZ[4]];
      this.S = new int[$np_jjjyHZ[4]];
      this.U = new int[$np_jjjyHZ[4]];
      this.cc = $np_jjjyHZ[5];

      for(int var3 = $np_jjjyHZ[6]; var3 < this.T.length; ++var3) {
         this.T[var3] = cv.e(var1 - $np_jjjyHZ[1], var1 + $np_jjjyHZ[1]);
         this.S[var3] = var2 - $np_jjjyHZ[7];
         this.U[var3] = var3 % $np_jjjyHZ[3] == 0 ? $np_jjjyHZ[2] : $np_jjjyHZ[8];
      }

   }

   static {
      $init_O4GrxV();
      $npi_8jW3Tk();
   }

   public final void cE() {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      if (this.bS == $np_jjjyHZ[2]) {
         if (this.h == null) {
            bO.I.removeElement(this);
            return;
         }

         if (this.cb == $np_jjjyHZ[2]) {
            if (this.bR > this.ca) {
               this.bR -= $np_jjjyHZ[3];
               this.E += $np_jjjyHZ[2] - a.f % $np_jjjyHZ[9];
            } else {
               this.cb = $np_jjjyHZ[3];
            }

            this.cc = $np_jjjyHZ[10];
            return;
         }

         this.cc -= $np_jjjyHZ[2];
         if (cv.k(this.h.ck - this.E) >= $np_jjjyHZ[11] && cv.k(this.h.cl - this.bR) >= $np_jjjyHZ[11]) {
            this.E += (this.h.ck - this.E) / $np_jjjyHZ[7];
            this.bR += (this.h.cl - this.bR) / $np_jjjyHZ[7];
         } else {
            this.E += (this.h.ck - this.E) / $np_jjjyHZ[12];
            this.bR += (this.h.cl - this.bR) / $np_jjjyHZ[12];
         }

         if (this.cc < 0) {
            this.E = this.h.ck;
            this.bR = this.h.cl - this.h.l / $np_jjjyHZ[3];
            if (this.cc < $np_jjjyHZ[13]) {
               bO.I.removeElement(this);
               return;
            }
         } else if (cv.k(this.h.ck - this.E) < $np_jjjyHZ[7] && cv.k(this.h.cl - this.bR) < $np_jjjyHZ[7]) {
            bO.I.removeElement(this);
            return;
         }
      } else if (this.bS == $np_jjjyHZ[3]) {
         for(int var1 = $np_jjjyHZ[6]; var1 < this.T.length; ++var1) {
            int[] var2 = this.S;
            var2[var1] -= a.f % $np_jjjyHZ[4];
            if (this.U[var1] == $np_jjjyHZ[8]) {
               var2 = this.T;
               var2[var1] -= $np_jjjyHZ[2];
            } else {
               var2 = this.T;
               var2[var1] += $np_jjjyHZ[2];
            }

            if (this.T[var1] <= this.a - $np_jjjyHZ[1] || this.T[var1] >= this.a + $np_jjjyHZ[1]) {
               int[] var10002 = this.U;
               var10002[var1] = -var10002[var1];
            }

            if (this.S[var1] < 0) {
               bO.I.removeElement(this);
            }
         }
      }

   }

   public final void o(aK var1) {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      if (this.bS == $np_jjjyHZ[2]) {
         if (a.f % $np_jjjyHZ[4] > $np_jjjyHZ[3]) {
            aI.a(var1, $np_jjjyHZ[14], this.E, this.bR, $np_jjjyHZ[6], $np_jjjyHZ[9]);
         } else {
            aI.a(var1, $np_jjjyHZ[15], this.E, this.bR, $np_jjjyHZ[6], $np_jjjyHZ[9]);
         }
      } else {
         for(int var2 = $np_jjjyHZ[6]; var2 < this.T.length; ++var2) {
            if (a.f % $np_jjjyHZ[4] > $np_jjjyHZ[3]) {
               aI.a(var1, $np_jjjyHZ[14], this.T[var2], this.S[var2], $np_jjjyHZ[6], $np_jjjyHZ[9]);
            } else {
               aI.a(var1, $np_jjjyHZ[15], this.T[var2], this.S[var2], $np_jjjyHZ[6], $np_jjjyHZ[9]);
            }
         }

      }
   }

   // $FF: synthetic method
   private static void $npi_8jW3Tk() {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      String var0 = $s_eDowt4;
      int var1 = var0.length() / 4;
      $np_jjjyHZ = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_jjjyHZ[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_O4GrxV() {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      $s_eDowt4 = $d_fGSjDfB8(new byte[]{-122, 1, 37, -66, 5, 29, 119, -72, 33, -70, 126, -122, -96, -71, -61, 51, 86, -47, -43, 13, 53, 77, 36, 32, 113, -118, -82, 81, 80, 105, -13, 123, -37, -30, -40, -57, 32, -4, 18, 71, 65, -38, -34, 36, 0, 89, 35, 53, -10, 113, -75, 0, -107, -19, -121, 56, -42, -23, 49, 48, 119, -58, -112, 10, -58, 65, 122, 96, -18, -35, -73, 105, -89, -28, -1, -109});
   }

   // $FF: synthetic method
   private static String $d_fGSjDfB8(byte[] var0) {
      if ($op_uKyIgk != $op_uKyIgk) {
         int var10000 = $op_uKyIgk;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-99, 114, 77, 27, -103, -51, -111, 102, -38, -126, 126, -109, 90, -88, -72, -88};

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
