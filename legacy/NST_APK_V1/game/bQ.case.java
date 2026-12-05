public final class bQ extends cq implements cb {
   // $FF: synthetic field
   private static String $s_jbHVv7;
   private int bU;
   private int bZ;
   // $FF: synthetic field
   private static int $op_SDnkRc;
   // $FF: synthetic field
   private static String $s_dHdFYS;
   private int bV;
   // $FF: synthetic field
   private static int[] $np_OeW58L;
   private int bT;
   private int bW;

   public bQ() {
      this.bW = $np_OeW58L[0];
   }

   static {
      $init_EdGxhw();
      $npi_Sss5MQ();
   }

   public static void aE(int var0) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      bG.c($s_dHdFYS, var0);
   }

   public final void bN() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      bP.bZ = a.i;
      if (a.z == $np_OeW58L[1]) {
         a.b($np_OeW58L[2]);
      } else {
         a.b(cF.Z);
      }

      super.bN();
      if (bP.b != null) {
         bP.b = null;
      }

      if ((cF.Z = (byte)((int)(System.currentTimeMillis() % 9L))) == $np_OeW58L[3] || cF.Z == $np_OeW58L[4]) {
         cF.Z = (byte)$np_OeW58L[5];
      }

      bP.h((boolean)$np_OeW58L[6]);
      bP.bY = $np_OeW58L[7];
      this.bT = $np_OeW58L[8];
      this.bU = $np_OeW58L[9];
      if (a.h == $np_OeW58L[10] || a.i <= $np_OeW58L[11]) {
         this.bT = $np_OeW58L[12];
         this.bU = $np_OeW58L[13];
      }

      this.bZ = a.h / $np_OeW58L[1] - this.bT / $np_OeW58L[1];
      this.bV = a.i / $np_OeW58L[1] - this.bU / $np_OeW58L[1];
      if (a.i <= $np_OeW58L[14]) {
         this.bV -= $np_OeW58L[15];
      }

      super.az = new bZ(a.f ? "" : bM.aS, this, $np_OeW58L[16], (Object)null);
      super.aw = new bZ(bM.aQ, a.a, $np_OeW58L[17], (Object)null);
      this.bW = $np_OeW58L[0];
      if (!a.f) {
         this.bW = $np_OeW58L[2];
      }

      if (a.f && a.h >= $np_OeW58L[18]) {
         super.az.cc = a.h / $np_OeW58L[1] - $np_OeW58L[19];
         super.aw.cc = a.h / $np_OeW58L[1] + $np_OeW58L[20];
         super.az.bS = super.aw.bS = a.i - $np_OeW58L[21];
      }

   }

   public final void a(aL var1) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      var1.u($np_OeW58L[2]);
      var1.f($np_OeW58L[2], $np_OeW58L[2], a.h, a.i);
      a.a(var1);
      aF.a(this.bZ, this.bV, this.bT, this.bU, var1);
      var1.u(aF.a);
      var1.b(a.j - aK.o.c(bM.Z) / $np_OeW58L[1] - $np_OeW58L[22], this.bV + $np_OeW58L[23], aK.o.c(bM.Z) + $np_OeW58L[24], $np_OeW58L[25], $np_OeW58L[4], $np_OeW58L[4]);
      var1.u(aF.bR);
      var1.a(a.j - aK.o.c(bM.Z) / $np_OeW58L[1] - $np_OeW58L[22], this.bV + $np_OeW58L[23], aK.o.c(bM.Z) + $np_OeW58L[24], $np_OeW58L[25], $np_OeW58L[4], $np_OeW58L[4]);
      aK.o.a(var1, bM.Z, a.j, this.bV + $np_OeW58L[22], $np_OeW58L[1]);
      String[] var2 = bM.o;
      int var3 = this.bV + $np_OeW58L[26];

      for(int var4 = $np_OeW58L[2]; var4 < var2.length; ++var4) {
         var1.u(aF.a);
         var1.f(this.bZ + $np_OeW58L[15], var3 + var4 * $np_OeW58L[19], this.bT - $np_OeW58L[27], $np_OeW58L[28]);
         var1.u($np_OeW58L[29]);
         var1.e(this.bZ + $np_OeW58L[15], var3 + var4 * $np_OeW58L[19], this.bT - $np_OeW58L[27], $np_OeW58L[28]);
         if (var4 == this.bW) {
            var1.u(aF.bR);
            var1.f(this.bZ + $np_OeW58L[15], var3 + var4 * $np_OeW58L[19], this.bT - $np_OeW58L[27], $np_OeW58L[28]);
            var1.u($np_OeW58L[30]);
            var1.e(this.bZ + $np_OeW58L[15], var3 + var4 * $np_OeW58L[19], this.bT - $np_OeW58L[27], $np_OeW58L[28]);
         }

         aK.e.a(var1, var2[var4], this.bZ + this.bT / $np_OeW58L[1], var3 + var4 * $np_OeW58L[19] + $np_OeW58L[31], $np_OeW58L[1]);
      }

      super.a(var1);
      aF.a(var1, super.ay, super.az, super.aw);
   }

   // $FF: synthetic method
   private static void $init_EdGxhw() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      $s_dHdFYS = $d_5U41sccG(new byte[]{-119, -71, -81, -124, 52, 40, -16, -101, 94, -75, 15, 64, 87});
      $s_jbHVv7 = $d_5U41sccG(new byte[]{99, 104, 14, 17, -42, -103, -108, -47, -1, 82, -86, 75, -10, 96, 67, 67, -10, -5, -61, -113, -91, 10, 57, 122, -81, 98, 122, -107, 6, -80, 115, 16, -122, -117, -109, 92, 117, -6, -55, 110, 113, 50, 10, -23, 20, 83, -93, -29, 86, 21, 35, -32, 5, -86, 100, 16, 79, -62, -38, -65, 102, -48, -45, -15, 6, 107, 115, 16, -106, 92, -87, -48, 63, -88, -22, 9, -69, -25, 107, -125, 54, 21, 61, -1, -27, 74, 122, 96, -17, -94, -70, 52, -58, 112, 51, -117, -58, -53, -45, 106, -75, 58, 9, 100, -33, 114, 74, -96, 22, 64, 99, 61, -106, -101, -29, -72, 69, -22, -39, 14, -113, 2, 26, -27, 38, -112, -109, -41, -90, 80, 4, 27, 21, 20, 49, 78, -105, -112, 66, -55, 118, -32, -53, -61, 118, 123, -66, 0, 37, -118, -18, -32, 47, -30, 60, 72, -70});
   }

   public final void dI() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      if (a.a[$np_OeW58L[1]] || a.a[$np_OeW58L[5]] || a.a[$np_OeW58L[4]] || a.a[$np_OeW58L[31]]) {
         this.bW = this.bW == 0 ? $np_OeW58L[6] : $np_OeW58L[2];
      }

      if (a.n && a.b(this.bZ + $np_OeW58L[15], this.bV + $np_OeW58L[33], this.bT - $np_OeW58L[15], $np_OeW58L[34])) {
         if (a.m) {
            this.bW = (a.c - (this.bV + $np_OeW58L[33])) / $np_OeW58L[19];
         }

         this.a($np_OeW58L[16], (Object)null);
      }

      super.dI();
      a.h();
   }

   public final void a(int var1, Object var2) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      switch (var1) {
         case 1000:
            a.a = null;
            bG.cX();
            a.b();
            bW.aF($np_OeW58L[2]);
            a.a.bN();
         default:
      }
   }

   public final void dH() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      if ((bP.bY += $np_OeW58L[6]) > a.h * $np_OeW58L[32] + $np_OeW58L[7]) {
         bP.bY = $np_OeW58L[7];
      }

      super.dH();
   }

   // $FF: synthetic method
   private static void $npi_Sss5MQ() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      String var0 = $s_jbHVv7;
      int var1 = var0.length() / 4;
      $np_OeW58L = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_OeW58L[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_5U41sccG(byte[] var0) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-29, -42, -1, -59, -28, -122, -99, -81, -78, -40, -16, 37, -59, -70, 115, 69};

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
