public final class bN extends cq implements cb {
   private static int bV;
   private static int[][] d;
   private bZ g;
   private static int bW;
   private int cd;
   // $FF: synthetic field
   private static int $op_zZEYF9;
   private static int[] V;
   private static bN a;
   // $FF: synthetic field
   private static int[] $np_KM9xgA;
   // $FF: synthetic field
   private static String $s_BHGanC;
   private static int bZ;
   private bZ f;
   private static int[] M;
   private static cn b;
   // $FF: synthetic field
   private static String $s_vo8gUN;

   public bN() {
      this.cd = $np_KM9xgA[0];
      if (a.h == $np_KM9xgA[1]) {
         bP.b($np_KM9xgA[1], $np_KM9xgA[2]);
         bP.gO = (a.h - $np_KM9xgA[1]) / $np_KM9xgA[3];
         bP.gN = $np_KM9xgA[0];
      } else {
         bP.b($np_KM9xgA[4], $np_KM9xgA[5]);
         bP.gO = (a.h - $np_KM9xgA[4]) / $np_KM9xgA[3];
         bP.gN = (a.i - $np_KM9xgA[6]) / $np_KM9xgA[3];
      }

      bZ = $np_KM9xgA[7];
      (b = new cn()).w = bM.bT;
      b.a = $np_KM9xgA[8];
      b.E = bP.gO + $np_KM9xgA[9];
      b.E = bP.gO + bP.gU / $np_KM9xgA[3] - b.a / $np_KM9xgA[3];
      b.bR = bP.gN + $np_KM9xgA[10];
      if (a.h == $np_KM9xgA[1]) {
         b.a = $np_KM9xgA[11];
      }

      b.ca = $np_KM9xgA[12];
      b.d = (boolean)$np_KM9xgA[7];
      b.aJ($np_KM9xgA[0]);
      bZ = $np_KM9xgA[7];
      bV = $np_KM9xgA[0];
      super.az = new bZ(bM.bS, this, $np_KM9xgA[13], (Object)null);
      super.ay = new bZ(bM.bX, this, $np_KM9xgA[14], (Object)null);
      this.f = new bZ("", this, $np_KM9xgA[15], (Object)null, bP.gO + bP.gU / $np_KM9xgA[3] - cq.cb / $np_KM9xgA[3], bP.gN + $np_KM9xgA[16] + $np_KM9xgA[17]);
      this.g = new bZ("", this, $np_KM9xgA[18], (Object)null, bP.gO + bP.gU / $np_KM9xgA[3] - cq.cb / $np_KM9xgA[3], bP.gN + $np_KM9xgA[16] + $np_KM9xgA[16]);
      super.aw = b.ax;
   }

   static {
      $init_j8Dvf5();
      $npi_A9GU20();
      int[][] var10000 = new int[$np_KM9xgA[3]][];
      int var10002 = $np_KM9xgA[0];
      int[] var10003 = new int[$np_KM9xgA[19]];
      var10003[$np_KM9xgA[0]] = $np_KM9xgA[40];
      var10003[$np_KM9xgA[7]] = $np_KM9xgA[12];
      var10003[$np_KM9xgA[3]] = $np_KM9xgA[41];
      var10003[$np_KM9xgA[20]] = $np_KM9xgA[42];
      var10000[var10002] = var10003;
      var10002 = $np_KM9xgA[7];
      var10003 = new int[$np_KM9xgA[19]];
      var10003[$np_KM9xgA[0]] = $np_KM9xgA[3];
      var10003[$np_KM9xgA[7]] = $np_KM9xgA[43];
      var10003[$np_KM9xgA[3]] = $np_KM9xgA[44];
      var10003[$np_KM9xgA[20]] = $np_KM9xgA[45];
      var10000[var10002] = var10003;
      d = var10000;
      var10000 = (int[][])(new int[$np_KM9xgA[3]]);
      var10000[$np_KM9xgA[0]] = (int[])$np_KM9xgA[46];
      var10000[$np_KM9xgA[7]] = (int[])$np_KM9xgA[0];
      M = (int[])var10000;
      var10000 = (int[][])(new int[$np_KM9xgA[3]]);
      var10000[$np_KM9xgA[0]] = (int[])$np_KM9xgA[34];
      var10000[$np_KM9xgA[7]] = (int[])$np_KM9xgA[7];
      V = (int[])var10000;
   }

   // $FF: synthetic method
   private static void $init_j8Dvf5() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      $s_BHGanC = $d_T7QoTBed(new byte[]{-94, 54, -114, -114, 121, 110, -121, 50, 67, 127, -103, -107, 14, 54, -13, 82, -120, -30, 15, -123, 62, 9, 56, -118, 36, 9});
      $s_vo8gUN = $d_T7QoTBed(new byte[]{-31, -124, 99, 109, -11, 3, 72, 104, -92, -51, -54, 104, 20, 24, 67, -13, 51, 84, -109, -67, -121, -7, 24, -38, 116, -65, -36, -72, 108, -56, 54, 71, 65, 36, -61, -114, 21, -93, -24, -106, 68, -83, 106, -5, 60, -8, -93, 21, -111, -12, -13, 17, 101, -13, -72, 16, -108, 93, -35, -40, 12, -88, 50, 66, -95, -60, 4, -17, -75, -61, -120, 20, -28, 13, -118, 10, -36, 88, -30, 112, -15, -108, 83, 121, -123, 19, 88, -103, 52, 61, -37, -72, -84, 8, 51, 33, -31, 100, -125, 77, 40, 99, 40, -54, 92, -19, 42, -120, 68, 56, 99, -109, 87, 52, -77, -99, 58, -77, -8, -6, 19, -99, 122, -40, 20, -24, -109, 67, 117, 4, -29, -19, -121, 64, -117, -23, 101, 14, -115, -75, -41, -104, -61, 112, 114, 51, 19, 61, 69, -39, -104, 90, -12, 98, -102, 56, -20, -124, -13, 35, -63, -75, 67, 13, -107, 94, 104, -118, -60, -17, -22, 72, -68, 115, 35, -45, 17, 17, 115, 93, -27, 87, 56, -70, 20, 50, 58, -104, -116, 16, 83, -125, 33, 47, -93, -83, 53, 74, -10, 19});
   }

   public final void bN() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      bZ = a.f % $np_KM9xgA[3];
      bV = a.f % $np_KM9xgA[19];
      super.bN();
   }

   public final void a(aL var1) {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      try {
         a.a(var1);
         aF.a(bP.gO, bP.gN, bP.gU, bP.gV, var1);
         int var3 = $np_KM9xgA[29];
         if (a.h == $np_KM9xgA[1]) {
            var3 = $np_KM9xgA[30];
         }

         int var4 = d[bZ][bV];
         int var5 = M[bZ];
         int var6 = V[bZ];
         aG var7 = bP.a[var4];
         aG var8 = bP.a[var5];
         aG var9 = bP.a[var6];
         int var10 = a.h / $np_KM9xgA[3];
         int var11 = bP.gN + $np_KM9xgA[31];
         aJ.a(var1, var8.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[7]][$np_KM9xgA[0]]].e, var10 + aM.a[$np_KM9xgA[0]][$np_KM9xgA[7]][$np_KM9xgA[7]] + var8.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[7]][$np_KM9xgA[0]]].n, var11 - aM.a[$np_KM9xgA[0]][$np_KM9xgA[7]][$np_KM9xgA[3]] + var8.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[7]][$np_KM9xgA[0]]].o, $np_KM9xgA[0], $np_KM9xgA[0]);
         aJ.a(var1, var9.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[3]][$np_KM9xgA[0]]].e, var10 + aM.a[$np_KM9xgA[0]][$np_KM9xgA[3]][$np_KM9xgA[7]] + var9.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[3]][$np_KM9xgA[0]]].n, var11 - aM.a[$np_KM9xgA[0]][$np_KM9xgA[3]][$np_KM9xgA[3]] + var9.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[3]][$np_KM9xgA[0]]].o, $np_KM9xgA[0], $np_KM9xgA[0]);
         aJ.a(var1, var7.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[0]][$np_KM9xgA[0]]].e, var10 + aM.a[$np_KM9xgA[0]][$np_KM9xgA[0]][$np_KM9xgA[7]] + var7.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[0]][$np_KM9xgA[0]]].n, var11 - aM.a[$np_KM9xgA[0]][$np_KM9xgA[0]][$np_KM9xgA[3]] + var7.a[aM.a[$np_KM9xgA[0]][$np_KM9xgA[0]][$np_KM9xgA[0]]].o, $np_KM9xgA[0], $np_KM9xgA[0]);
         if (!a.f) {
            for(int var13 = $np_KM9xgA[0]; var13 < bM.an.length; ++var13) {
               if (bW == var13) {
                  var5 = var13 > 0 ? $np_KM9xgA[32] : $np_KM9xgA[0];
                  aJ.a(var1, $np_KM9xgA[33], bP.gO + $np_KM9xgA[34] + (a.f % $np_KM9xgA[35] > $np_KM9xgA[20] ? $np_KM9xgA[7] : $np_KM9xgA[0]), bP.gN + $np_KM9xgA[36] + var13 * var3 + var5, $np_KM9xgA[3], cE.bS);
                  aJ.a(var1, $np_KM9xgA[33], bP.gO + bP.gU - $np_KM9xgA[37] - (a.f % $np_KM9xgA[35] > $np_KM9xgA[20] ? $np_KM9xgA[7] : $np_KM9xgA[0]), bP.gN + $np_KM9xgA[36] + var13 * var3 + var5, $np_KM9xgA[0], cE.bS);
               }
            }
         }

         if (a.f) {
            this.f.u = bM.ao[bZ];
            this.f.aq(var1);
            this.g.u = bM.b[bZ][bV];
            this.g.aq(var1);
         } else {
            aF.b(this.f.cc, this.f.bS, this.f.bT, this.f.bU, var1);
            if (bW == $np_KM9xgA[7]) {
               var1.u(aF.bR);
               var1.f(this.f.cc, this.f.bS, this.f.bT, this.f.bU);
               aF.b(this.f.cc, this.f.bS, this.f.bT, this.f.bU, var1);
            }

            aF.b(this.g.cc, this.g.bS, this.g.bT, this.g.bU, var1);
            if (bW == $np_KM9xgA[3]) {
               var1.u(aF.bR);
               var1.f(this.g.cc, this.g.bS, this.g.bT, this.g.bU);
               aF.b(this.g.cc, this.g.bS, this.g.bT, this.g.bU, var1);
            }

            aK.e.a(var1, bM.ao[bZ], bP.gO + $np_KM9xgA[38], bP.gN + $np_KM9xgA[39] + var3, $np_KM9xgA[3]);
            aK.e.a(var1, bM.b[bZ][bV], bP.gO + $np_KM9xgA[38], bP.gN + $np_KM9xgA[39] + (var3 << $np_KM9xgA[7]), $np_KM9xgA[3]);
         }

         b.E = bP.gO + bP.gU / $np_KM9xgA[3] - b.a / $np_KM9xgA[3];
         b.bR = bP.gN + $np_KM9xgA[10];
         b.E = bM.bT;
         b.at(var1);
         super.a(var1);
         var1.u($np_KM9xgA[0]);
      } catch (Exception var12) {
         System.out.println($s_BHGanC);
         var12.printStackTrace();
      }
   }

   // $FF: synthetic method
   private static String $d_T7QoTBed(byte[] var0) {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-88, 45, 84, 73, 109, -108, -42, -100, 3, -20, -92, 79, -100, -48, 97, -84};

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

   public static bN a() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      if (a == null) {
         a = new bN();
      }

      return a;
   }

   public final void dI() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      if (a.a[$np_KM9xgA[3]] && (bW -= $np_KM9xgA[7]) < 0) {
         bW = bM.an.length - $np_KM9xgA[7];
      }

      if (a.a[$np_KM9xgA[25]] && (bW += $np_KM9xgA[7]) >= bM.an.length) {
         bW = $np_KM9xgA[0];
      }

      if (bW == 0) {
         super.aw = b.ax;
         b.il();
      }

      if (bW == $np_KM9xgA[7]) {
         if (a.a[$np_KM9xgA[19]] && (bZ -= $np_KM9xgA[7]) < 0) {
            bZ = bM.ao.length - $np_KM9xgA[7];
         }

         if (a.a[$np_KM9xgA[26]] && (bZ += $np_KM9xgA[7]) > bM.ao.length - $np_KM9xgA[7]) {
            bZ = $np_KM9xgA[0];
         }

         super.aw = null;
      }

      if (bW == $np_KM9xgA[3]) {
         if (a.a[$np_KM9xgA[19]] && (bV -= $np_KM9xgA[7]) < 0) {
            bV = bM.b[$np_KM9xgA[0]].length - $np_KM9xgA[7];
         }

         if (a.a[$np_KM9xgA[26]] && (bV += $np_KM9xgA[7]) > bM.b[$np_KM9xgA[0]].length - $np_KM9xgA[7]) {
            bV = $np_KM9xgA[0];
         }
      }

      if (a.n && a.b(bP.gO + $np_KM9xgA[27], bP.gN + $np_KM9xgA[28], bP.gU - $np_KM9xgA[27], cq.ca)) {
         bW = $np_KM9xgA[0];
      }

      super.dI();
      a.i();
      a.h();
   }

   public final void a(int var1) {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      b.m(var1);
   }

   public final void a(int var1, Object var2) {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      switch (var1) {
         case 8000:
            bK.a().a(b.w(), bZ, d[bZ][bV]);
            return;
         case 8001:
            if (bV.a().m) {
               a.a.bN();
               return;
            }

            bV.a().bN();
            return;
         case 8002:
            this.cd = $np_KM9xgA[7];
            bW = $np_KM9xgA[7];
            if (this.cd == bW && (bZ -= $np_KM9xgA[7]) < 0) {
               bZ = bM.ao.length - $np_KM9xgA[7];
               return;
            }
            break;
         case 8003:
            this.cd = $np_KM9xgA[3];
            bW = $np_KM9xgA[3];
            if (this.cd == bW && (bV += $np_KM9xgA[7]) > bM.b[$np_KM9xgA[0]].length - $np_KM9xgA[7]) {
               bV = $np_KM9xgA[0];
            }
      }

   }

   public final void dH() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      if ((bP.bY += $np_KM9xgA[7]) > a.h * $np_KM9xgA[20] + $np_KM9xgA[8]) {
         bP.bY = $np_KM9xgA[8];
      }

      if (a.f && a.h >= $np_KM9xgA[21]) {
         if (super.ay != null) {
            super.ay.cc = a.h / $np_KM9xgA[3] - $np_KM9xgA[22];
            super.ay.bS = a.i - $np_KM9xgA[12];
         }

         if (super.az != null) {
            super.az.cc = a.h / $np_KM9xgA[3] - $np_KM9xgA[23];
            super.az.bS = a.i - $np_KM9xgA[12];
         }

         if (super.aw != null) {
            super.aw.cc = a.h / $np_KM9xgA[3] + $np_KM9xgA[24];
            super.aw.bS = a.i - $np_KM9xgA[12];
         }
      }

      if (this.g != null) {
         this.g.hZ();
      }

      if (this.f != null) {
         this.f.hZ();
      }

   }

   // $FF: synthetic method
   private static void $npi_A9GU20() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      String var0 = $s_vo8gUN;
      int var1 = var0.length() / 4;
      $np_KM9xgA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_KM9xgA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
