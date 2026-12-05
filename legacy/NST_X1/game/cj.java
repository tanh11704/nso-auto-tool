public final class cj extends bZ {
   private int bT;
   public int bR;
   // $FF: synthetic field
   private static String $s_4aDZVF;
   private String[] n;
   private int bS;
   // $FF: synthetic field
   private static int[] $np_BDP1zA;
   public boolean a;
   // $FF: synthetic field
   private static int $op_j0wVtD;

   public cj() {
      this.bT = $np_BDP1zA[0];
      if (a.h <= $np_BDP1zA[1]) {
         this.bT = $np_BDP1zA[2];
      }

   }

   static {
      $init_aLxtar();
      $npi_7QRhdM();
   }

   // $FF: synthetic method
   private static void $npi_7QRhdM() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      String var0 = $s_4aDZVF;
      int var1 = var0.length() / 4;
      $np_BDP1zA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_BDP1zA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(aK var1) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      int var2 = a.i - this.bS - $np_BDP1zA[14];
      aE.a(this.bT, var2, a.h - (this.bT << $np_BDP1zA[3]), this.bS, var1);
      var2 = var2 + (this.bS - this.n.length * aJ.o.v()) / $np_BDP1zA[5] - $np_BDP1zA[5];
      if (this.a) {
         var2 += 8;
         a.a(a.j, var2 - $np_BDP1zA[15], var1, (boolean)$np_BDP1zA[11]);
      }

      for(int var3 = $np_BDP1zA[11]; var3 < this.n.length; var2 += aJ.o.v()) {
         aJ.o.a(var1, this.n[var3], a.j, var2, $np_BDP1zA[5]);
         ++var3;
      }

      super.a(var1);
   }

   public final void a(String var1, bY var2, bY var3, bY var4) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      this.n = aJ.o.a(var1, a.h - ((this.bT << $np_BDP1zA[3]) + $np_BDP1zA[4]));
      super.aw = var2;
      super.b = var3;
      super.a = var4;
      if (var3 != null) {
         super.b.cc = a.h / $np_BDP1zA[5] - $np_BDP1zA[6];
         super.b.bS = a.i - $np_BDP1zA[7];
         if (var2 != null) {
            super.aw.cc = a.h / $np_BDP1zA[5] - $np_BDP1zA[8];
            super.aw.bS = a.i - $np_BDP1zA[7];
         }

         if (var4 != null) {
            super.a.cc = a.h / $np_BDP1zA[5] + $np_BDP1zA[9];
            super.a.bS = a.i - $np_BDP1zA[7];
         }
      } else {
         if (var2 != null) {
            super.aw.cc = a.h / $np_BDP1zA[5] - $np_BDP1zA[10];
            super.aw.bS = a.i - $np_BDP1zA[7];
         }

         if (var4 != null) {
            super.a.cc = a.h / $np_BDP1zA[5] + $np_BDP1zA[2];
            super.a.bS = a.i - $np_BDP1zA[7];
         }
      }

      this.a = (boolean)$np_BDP1zA[11];
      this.bS = $np_BDP1zA[10];
      if (this.n.length >= $np_BDP1zA[12]) {
         this.bS = this.n.length * aJ.o.v() + $np_BDP1zA[13];
      }

   }

   // $FF: synthetic method
   private static void $init_aLxtar() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      $s_4aDZVF = $d_yQ8LkXtc(new byte[]{-83, -61, 81, -17, 81, 126, -90, -12, -126, -54, -72, 86, 28, -122, 78, -43, 124, 19, -95, 25, 57, 46, -10, -58, -92, -6, 104, -122, 23, 86, 126, -123, 103, 99, -15, 41, 34, -34, 6, 22, 97, -86, 24, -10, 114, 102, -82, 117, -35, -77, -63, 121, -60, -114, 86, 38, 86, 90, -56, 38, 104, 54, -34, 37, -15, 65, -3});
   }

   public final void bM() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      if (this.bR > 0) {
         this.bR -= $np_BDP1zA[3];
         if (this.bR == $np_BDP1zA[3]) {
            a.k();
            this.bR = $np_BDP1zA[11];
         }
      }

      super.bM();
   }

   public final void id() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      this.a(bL.W, (bY)null, (bY)null, (bY)null);
      a.a = this;
   }

   // $FF: synthetic method
   private static String $d_yQ8LkXtc(byte[] var0) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-88, 81, 26, 5, 24, 123, 68, -11, -21, -91, -97, 113, 107, -84, -125, 125};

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
