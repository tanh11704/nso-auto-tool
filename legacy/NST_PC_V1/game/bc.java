public final class bc {
   private int ca;
   private int[] T;
   private int bS;
   private int cc;
   private int[] U;
   // $FF: synthetic field
   private static int $op_y7gmHz;
   private int bR;
   // $FF: synthetic field
   private static int[] $np_sykAOt;
   private int[] S;
   // $FF: synthetic field
   private static String $s_AyLTqa;
   private int a;
   private aM h;
   private int E;
   private int cb;

   public bc(int var1, int var2, aM var3) {
      this.E = var1;
      this.bR = var2;
      this.a = var1;
      this.ca = var2 - (cw.A($np_sykAOt[0]) + $np_sykAOt[1]);
      this.cb = $np_sykAOt[2];
      this.bS = $np_sykAOt[2];
      this.h = var3;
   }

   public bc(int var1, int var2) {
      this.cb = $np_sykAOt[2];
      this.bS = $np_sykAOt[3];
      this.a = var1;
      this.ca = var2;
      this.T = new int[$np_sykAOt[4]];
      this.S = new int[$np_sykAOt[4]];
      this.U = new int[$np_sykAOt[4]];
      this.cc = $np_sykAOt[5];

      for(int var3 = $np_sykAOt[6]; var3 < this.T.length; ++var3) {
         this.T[var3] = cw.e(var1 - $np_sykAOt[1], var1 + $np_sykAOt[1]);
         this.S[var3] = var2 - $np_sykAOt[7];
         this.U[var3] = var3 % $np_sykAOt[3] == 0 ? $np_sykAOt[2] : $np_sykAOt[8];
      }

   }

   static {
      $init_eQcW8l();
      $npi_aoB5JL();
   }

   public final void o(aL var1) {
      if ($op_y7gmHz != $op_y7gmHz) {
         int var10000 = $op_y7gmHz;
      }

      if (this.bS == $np_sykAOt[2]) {
         if (a.f % $np_sykAOt[4] > $np_sykAOt[3]) {
            aJ.a(var1, $np_sykAOt[14], this.E, this.bR, $np_sykAOt[6], $np_sykAOt[9]);
         } else {
            aJ.a(var1, $np_sykAOt[15], this.E, this.bR, $np_sykAOt[6], $np_sykAOt[9]);
         }
      } else {
         for(int var2 = $np_sykAOt[6]; var2 < this.T.length; ++var2) {
            if (a.f % $np_sykAOt[4] > $np_sykAOt[3]) {
               aJ.a(var1, $np_sykAOt[14], this.T[var2], this.S[var2], $np_sykAOt[6], $np_sykAOt[9]);
            } else {
               aJ.a(var1, $np_sykAOt[15], this.T[var2], this.S[var2], $np_sykAOt[6], $np_sykAOt[9]);
            }
         }

      }
   }

   // $FF: synthetic method
   private static void $init_eQcW8l() {
      if ($op_y7gmHz != $op_y7gmHz) {
         int var10000 = $op_y7gmHz;
      }

      $s_AyLTqa = $d_WH7cgaLk(new byte[]{-57, 93, -51, -12, -51, 106, 73, 6, -87, -93, -45, -79, -8, -90, -107, 33, 23, -115, 61, -57, -3, 58, 6, -114, -7, -109, 3, 98, 8, 118, -91, 73, -92, 60, 42, -67, -16, -115, -76, -55, -55, -61, 115, 23, 88, 70, 117, 99, -73, 45, 93, 122, 93, -102, -71, -122, 90, -12, -18, 3, -81, 89, 72, -104, -121, 29, -120, 26, 106, -86, -119, -41, 43, -7, -1, -109});
   }

   // $FF: synthetic method
   private static void $npi_aoB5JL() {
      if ($op_y7gmHz != $op_y7gmHz) {
         int var10000 = $op_y7gmHz;
      }

      String var0 = $s_AyLTqa;
      int var1 = var0.length() / 4;
      $np_sykAOt = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_sykAOt[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void cF() {
      if ($op_y7gmHz != $op_y7gmHz) {
         int var10000 = $op_y7gmHz;
      }

      if (this.bS == $np_sykAOt[2]) {
         if (this.h == null) {
            bP.J.removeElement(this);
            return;
         }

         if (this.cb == $np_sykAOt[2]) {
            if (this.bR > this.ca) {
               this.bR -= $np_sykAOt[3];
               this.E += $np_sykAOt[2] - a.f % $np_sykAOt[9];
            } else {
               this.cb = $np_sykAOt[3];
            }

            this.cc = $np_sykAOt[10];
            return;
         }

         this.cc -= $np_sykAOt[2];
         if (cw.k(this.h.ck - this.E) >= $np_sykAOt[11] && cw.k(this.h.cl - this.bR) >= $np_sykAOt[11]) {
            this.E += (this.h.ck - this.E) / $np_sykAOt[7];
            this.bR += (this.h.cl - this.bR) / $np_sykAOt[7];
         } else {
            this.E += (this.h.ck - this.E) / $np_sykAOt[12];
            this.bR += (this.h.cl - this.bR) / $np_sykAOt[12];
         }

         if (this.cc < 0) {
            this.E = this.h.ck;
            this.bR = this.h.cl - this.h.l / $np_sykAOt[3];
            if (this.cc < $np_sykAOt[13]) {
               bP.J.removeElement(this);
               return;
            }
         } else if (cw.k(this.h.ck - this.E) < $np_sykAOt[7] && cw.k(this.h.cl - this.bR) < $np_sykAOt[7]) {
            bP.J.removeElement(this);
            return;
         }
      } else if (this.bS == $np_sykAOt[3]) {
         for(int var1 = $np_sykAOt[6]; var1 < this.T.length; ++var1) {
            int[] var2 = this.S;
            var2[var1] -= a.f % $np_sykAOt[4];
            if (this.U[var1] == $np_sykAOt[8]) {
               var2 = this.T;
               var2[var1] -= $np_sykAOt[2];
            } else {
               var2 = this.T;
               var2[var1] += $np_sykAOt[2];
            }

            if (this.T[var1] <= this.a - $np_sykAOt[1] || this.T[var1] >= this.a + $np_sykAOt[1]) {
               int[] var10002 = this.U;
               var10002[var1] = -var10002[var1];
            }

            if (this.S[var1] < 0) {
               bP.J.removeElement(this);
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_WH7cgaLk(byte[] var0) {
      if ($op_y7gmHz != $op_y7gmHz) {
         int var10000 = $op_y7gmHz;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{52, -91, 114, -13, -81, 68, 111, -34, -56, -92, -11, 9, -70, 104, 103, 86};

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
