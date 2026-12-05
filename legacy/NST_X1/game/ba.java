public final class ba {
   private int cc;
   // $FF: synthetic field
   private static int[] $np_cKWQgx;
   // $FF: synthetic field
   private static String $s_BUltMH;
   // $FF: synthetic field
   private static int $op_PZ7gDb;
   private static int[] S;
   private int bT;
   private int bR;
   private int bU;
   private int cb;
   private int a;
   private int bS;
   private int ca;
   private int E;

   static {
      $init_FMG8Od();
      $npi_V01Lz6();
      int[] var10000 = new int[$np_cKWQgx[7]];
      var10000[$np_cKWQgx[5]] = $np_cKWQgx[0];
      var10000[$np_cKWQgx[3]] = $np_cKWQgx[3];
      var10000[$np_cKWQgx[1]] = $np_cKWQgx[0];
      S = var10000;
   }

   // $FF: synthetic method
   private static void $init_FMG8Od() {
      if ($op_PZ7gDb != $op_PZ7gDb) {
         int var10000 = $op_PZ7gDb;
      }

      $s_BUltMH = $d_qPoUGwOe(new byte[]{-56, 41, -95, -10, 116, 22, 92, -84, -65, 55, 71, -71, -84, -46, -108, -51, 24, -7, 81, 35, 68, 70, 12, -64, -46, -40, 80, -88, -103, -61, 121, 46, 104, -119, 1, 21, 42, -118});
   }

   // $FF: synthetic method
   private static String $d_qPoUGwOe(byte[] var0) {
      if ($op_PZ7gDb != $op_PZ7gDb) {
         int var10000 = $op_PZ7gDb;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-30, -74, 13, 42, -71, -48, -121, 76, -1, -112, -110, 21, -71, -107, 47, -7};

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

   public final void cD() {
      if ($op_PZ7gDb != $op_PZ7gDb) {
         int var10000 = $op_PZ7gDb;
      }

      if (this.bU > 0 && this.bU < $np_cKWQgx[0]) {
         this.E += this.a;
         this.bR += this.ca;
         this.ca += $np_cKWQgx[1];
         if (this.a < $np_cKWQgx[2]) {
            this.a += $np_cKWQgx[3];
         }

         if (this.a > $np_cKWQgx[1]) {
            this.a -= $np_cKWQgx[3];
         }

         if (this.ca == $np_cKWQgx[4]) {
            if (this.bU == $np_cKWQgx[1]) {
               this.bU = $np_cKWQgx[5];
            } else {
               this.bU = $np_cKWQgx[0];
            }

            this.bT = $np_cKWQgx[6];
            this.a = cv.h(cv.g(this.cc - this.E, this.bS - this.bR), this.bT);
            this.ca = cv.i(cv.g(this.cc - this.E, this.bS - this.bR), this.bT);
            return;
         }
      } else {
         aL var1 = (aL)bO.Q.elementAt($np_cKWQgx[5]);
         this.cc = var1.ck;
         this.bS = var1.cl - var1.da;
         this.E += this.a;
         this.bR += this.ca;
         this.bT += $np_cKWQgx[3];
         this.a = cv.h(cv.g(this.cc - this.E, this.bS - this.bR), this.bT);
         this.ca = cv.i(cv.g(this.cc - this.E, this.bS - this.bR), this.bT);
         this.cb += $np_cKWQgx[3];
         if (this.cb == S[$np_cKWQgx[5]]) {
            this.cb = $np_cKWQgx[5];
         }

         if (this.E < this.cc + var1.m && this.E > this.cc - var1.m && this.bR < this.bS + var1.da && this.bR > this.bS - var1.da) {
            bO.S.removeElement(this);
         }
      }

   }

   // $FF: synthetic method
   private static void $npi_V01Lz6() {
      if ($op_PZ7gDb != $op_PZ7gDb) {
         int var10000 = $op_PZ7gDb;
      }

      String var0 = $s_BUltMH;
      int var1 = var0.length() / 4;
      $np_cKWQgx = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_cKWQgx[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
