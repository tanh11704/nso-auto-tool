public final class bM extends cp implements ca {
   private bY f;
   // $FF: synthetic field
   private static String $s_GLHaad;
   private static int[][] d;
   private static bM a;
   private static int bW;
   private int cd;
   // $FF: synthetic field
   private static int $op_CVux0k;
   private static int[] V;
   private static int[] M;
   private bY g;
   private static int bV;
   private static cm b;
   private static int bZ;
   // $FF: synthetic field
   private static int[] $np_1Dl7g6;
   // $FF: synthetic field
   private static String $s_HknxOV;

   public bM() {
      this.cd = $np_1Dl7g6[0];
      if (a.h == $np_1Dl7g6[1]) {
         bO.b($np_1Dl7g6[1], $np_1Dl7g6[2]);
         bO.gO = (a.h - $np_1Dl7g6[1]) / $np_1Dl7g6[3];
         bO.gN = $np_1Dl7g6[0];
      } else {
         bO.b($np_1Dl7g6[4], $np_1Dl7g6[5]);
         bO.gO = (a.h - $np_1Dl7g6[4]) / $np_1Dl7g6[3];
         bO.gN = (a.i - $np_1Dl7g6[6]) / $np_1Dl7g6[3];
      }

      bZ = $np_1Dl7g6[7];
      (b = new cm()).w = bL.bT;
      b.a = $np_1Dl7g6[8];
      b.E = bO.gO + $np_1Dl7g6[9];
      b.E = bO.gO + bO.gU / $np_1Dl7g6[3] - b.a / $np_1Dl7g6[3];
      b.bR = bO.gN + $np_1Dl7g6[10];
      if (a.h == $np_1Dl7g6[1]) {
         b.a = $np_1Dl7g6[11];
      }

      b.ca = $np_1Dl7g6[12];
      b.d = (boolean)$np_1Dl7g6[7];
      b.aK($np_1Dl7g6[0]);
      bZ = $np_1Dl7g6[7];
      bV = $np_1Dl7g6[0];
      super.az = new bY(bL.bS, this, $np_1Dl7g6[13], (Object)null);
      super.ay = new bY(bL.bX, this, $np_1Dl7g6[14], (Object)null);
      this.f = new bY("", this, $np_1Dl7g6[15], (Object)null, bO.gO + bO.gU / $np_1Dl7g6[3] - cp.cb / $np_1Dl7g6[3], bO.gN + $np_1Dl7g6[16] + $np_1Dl7g6[17]);
      this.g = new bY("", this, $np_1Dl7g6[18], (Object)null, bO.gO + bO.gU / $np_1Dl7g6[3] - cp.cb / $np_1Dl7g6[3], bO.gN + $np_1Dl7g6[16] + $np_1Dl7g6[16]);
      super.aw = b.ax;
   }

   static {
      $init_3uXsgQ();
      $npi_7uhdAt();
      int[][] var10000 = new int[$np_1Dl7g6[3]][];
      int var10002 = $np_1Dl7g6[0];
      int[] var10003 = new int[$np_1Dl7g6[19]];
      var10003[$np_1Dl7g6[0]] = $np_1Dl7g6[40];
      var10003[$np_1Dl7g6[7]] = $np_1Dl7g6[12];
      var10003[$np_1Dl7g6[3]] = $np_1Dl7g6[41];
      var10003[$np_1Dl7g6[20]] = $np_1Dl7g6[42];
      var10000[var10002] = var10003;
      var10002 = $np_1Dl7g6[7];
      var10003 = new int[$np_1Dl7g6[19]];
      var10003[$np_1Dl7g6[0]] = $np_1Dl7g6[3];
      var10003[$np_1Dl7g6[7]] = $np_1Dl7g6[43];
      var10003[$np_1Dl7g6[3]] = $np_1Dl7g6[44];
      var10003[$np_1Dl7g6[20]] = $np_1Dl7g6[45];
      var10000[var10002] = var10003;
      d = var10000;
      var10000 = (int[][])(new int[$np_1Dl7g6[3]]);
      var10000[$np_1Dl7g6[0]] = (int[])$np_1Dl7g6[46];
      var10000[$np_1Dl7g6[7]] = (int[])$np_1Dl7g6[0];
      M = (int[])var10000;
      var10000 = (int[][])(new int[$np_1Dl7g6[3]]);
      var10000[$np_1Dl7g6[0]] = (int[])$np_1Dl7g6[34];
      var10000[$np_1Dl7g6[7]] = (int[])$np_1Dl7g6[7];
      V = (int[])var10000;
   }

   public final void a(int var1) {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      b.o(var1);
   }

   public final void a(int var1, Object var2) {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      switch (var1) {
         case 8000:
            bJ.a().a(b.w(), bZ, d[bZ][bV]);
            return;
         case 8001:
            if (bU.a().m) {
               a.a.bM();
               return;
            }

            bU.a().bM();
            return;
         case 8002:
            this.cd = $np_1Dl7g6[7];
            bW = $np_1Dl7g6[7];
            if (this.cd == bW && (bZ -= $np_1Dl7g6[7]) < 0) {
               bZ = bL.ao.length - $np_1Dl7g6[7];
               return;
            }
            break;
         case 8003:
            this.cd = $np_1Dl7g6[3];
            bW = $np_1Dl7g6[3];
            if (this.cd == bW && (bV += $np_1Dl7g6[7]) > bL.b[$np_1Dl7g6[0]].length - $np_1Dl7g6[7]) {
               bV = $np_1Dl7g6[0];
            }
      }

   }

   public final void dG() {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      if ((bO.bY += $np_1Dl7g6[7]) > a.h * $np_1Dl7g6[20] + $np_1Dl7g6[8]) {
         bO.bY = $np_1Dl7g6[8];
      }

      if (a.f && a.h >= $np_1Dl7g6[21]) {
         if (super.ay != null) {
            super.ay.cc = a.h / $np_1Dl7g6[3] - $np_1Dl7g6[22];
            super.ay.bS = a.i - $np_1Dl7g6[12];
         }

         if (super.az != null) {
            super.az.cc = a.h / $np_1Dl7g6[3] - $np_1Dl7g6[23];
            super.az.bS = a.i - $np_1Dl7g6[12];
         }

         if (super.aw != null) {
            super.aw.cc = a.h / $np_1Dl7g6[3] + $np_1Dl7g6[24];
            super.aw.bS = a.i - $np_1Dl7g6[12];
         }
      }

      if (this.g != null) {
         this.g.hY();
      }

      if (this.f != null) {
         this.f.hY();
      }

   }

   public final void bM() {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      bZ = a.f % $np_1Dl7g6[3];
      bV = a.f % $np_1Dl7g6[19];
      super.bM();
   }

   public static bM a() {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      if (a == null) {
         a = new bM();
      }

      return a;
   }

   // $FF: synthetic method
   private static String $d_2FaFjZeB(byte[] var0) {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{65, 125, 41, -22, 94, 29, 53, -81, 10, 82, -5, -4, -10, 13, -29, -1};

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
   private static void $init_3uXsgQ() {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      $s_GLHaad = $d_2FaFjZeB(new byte[]{110, 25, -23, 102, 25, -10, 59, 18, -1, -104, -98, -111, 91, 113, -8, 85, -112, -51, 10, -17, 124, 115, 70, -86, 36, 9});
      $s_HknxOV = $d_2FaFjZeB(new byte[]{-85, -117, 78, -57, -107, 105, 118, 116, 30, 14, 43, 50, 93, 71, 72, -54, 121, 91, -66, 23, -37, -29, 38, -38, -50, 120, -71, -30, 53, -105, 61, -2, 11, 43, -18, 38, 117, -55, -42, -74, -2, 110, -117, 71, 101, -89, -88, -88, -37, -5, -34, -69, 5, -103, -122, 92, 46, -98, -70, -126, 85, -9, 57, -123, -21, -53, 111, 65, -43, -87, -74, 48, 94, -50, 107, -108, -123, 7, -23, -73, -69, -101, 126, -45, -27, 121, 102, -121, -114, -2, 60, -30, -11, 87, 56, -28, -21, 107, -82, -25, 106, 9, 22, -54, -42, 46, -53, -46, 45, 103, 104, -86, 29, 59, -98, 55, 120, -39, -58, -6, -81, 94, -101, -126, -3, -73, -104, 122, 63, 11, -50, 71, -37, 20, 55, -9, -35, -55, -22, -15, 2, -57, -56, -73, -66, -68, 62, -105, 37, -125, -90, 90, 78, -75, 123, 98, -75, 67, -8, 26, -117, 90, 110, -89, -11, 38, 86, -118, 126, 40, 11, 18, -27, 50, 40, -22, 91, -98, 94, -9, -123, 61, 6, -70, -82, 37, -37, -62, -43, 95, 88, -70, 107, -96, -114, 7, 85, 18, -10, 19});
   }

   // $FF: synthetic method
   private static void $npi_7uhdAt() {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      String var0 = $s_HknxOV;
      int var1 = var0.length() / 4;
      $np_1Dl7g6 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_1Dl7g6[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(aK var1) {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      try {
         a.a(var1);
         aE.a(bO.gO, bO.gN, bO.gU, bO.gV, var1);
         int var3 = $np_1Dl7g6[29];
         if (a.h == $np_1Dl7g6[1]) {
            var3 = $np_1Dl7g6[30];
         }

         int var4 = d[bZ][bV];
         int var5 = M[bZ];
         int var6 = V[bZ];
         aF var7 = bO.a[var4];
         aF var8 = bO.a[var5];
         aF var9 = bO.a[var6];
         int var10 = a.h / $np_1Dl7g6[3];
         int var11 = bO.gN + $np_1Dl7g6[31];
         aI.a(var1, var8.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[7]][$np_1Dl7g6[0]]].e, var10 + aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[7]][$np_1Dl7g6[7]] + var8.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[7]][$np_1Dl7g6[0]]].n, var11 - aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[7]][$np_1Dl7g6[3]] + var8.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[7]][$np_1Dl7g6[0]]].o, $np_1Dl7g6[0], $np_1Dl7g6[0]);
         aI.a(var1, var9.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[3]][$np_1Dl7g6[0]]].e, var10 + aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[3]][$np_1Dl7g6[7]] + var9.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[3]][$np_1Dl7g6[0]]].n, var11 - aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[3]][$np_1Dl7g6[3]] + var9.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[3]][$np_1Dl7g6[0]]].o, $np_1Dl7g6[0], $np_1Dl7g6[0]);
         aI.a(var1, var7.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[0]][$np_1Dl7g6[0]]].e, var10 + aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[0]][$np_1Dl7g6[7]] + var7.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[0]][$np_1Dl7g6[0]]].n, var11 - aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[0]][$np_1Dl7g6[3]] + var7.a[aL.a[$np_1Dl7g6[0]][$np_1Dl7g6[0]][$np_1Dl7g6[0]]].o, $np_1Dl7g6[0], $np_1Dl7g6[0]);
         if (!a.f) {
            for(int var13 = $np_1Dl7g6[0]; var13 < bL.an.length; ++var13) {
               if (bW == var13) {
                  var5 = var13 > 0 ? $np_1Dl7g6[32] : $np_1Dl7g6[0];
                  aI.a(var1, $np_1Dl7g6[33], bO.gO + $np_1Dl7g6[34] + (a.f % $np_1Dl7g6[35] > $np_1Dl7g6[20] ? $np_1Dl7g6[7] : $np_1Dl7g6[0]), bO.gN + $np_1Dl7g6[36] + var13 * var3 + var5, $np_1Dl7g6[3], cD.bS);
                  aI.a(var1, $np_1Dl7g6[33], bO.gO + bO.gU - $np_1Dl7g6[37] - (a.f % $np_1Dl7g6[35] > $np_1Dl7g6[20] ? $np_1Dl7g6[7] : $np_1Dl7g6[0]), bO.gN + $np_1Dl7g6[36] + var13 * var3 + var5, $np_1Dl7g6[0], cD.bS);
               }
            }
         }

         if (a.f) {
            this.f.u = bL.ao[bZ];
            this.f.aq(var1);
            this.g.u = bL.b[bZ][bV];
            this.g.aq(var1);
         } else {
            aE.b(this.f.cc, this.f.bS, this.f.bT, this.f.bU, var1);
            if (bW == $np_1Dl7g6[7]) {
               var1.v(aE.bR);
               var1.f(this.f.cc, this.f.bS, this.f.bT, this.f.bU);
               aE.b(this.f.cc, this.f.bS, this.f.bT, this.f.bU, var1);
            }

            aE.b(this.g.cc, this.g.bS, this.g.bT, this.g.bU, var1);
            if (bW == $np_1Dl7g6[3]) {
               var1.v(aE.bR);
               var1.f(this.g.cc, this.g.bS, this.g.bT, this.g.bU);
               aE.b(this.g.cc, this.g.bS, this.g.bT, this.g.bU, var1);
            }

            aJ.e.a(var1, bL.ao[bZ], bO.gO + $np_1Dl7g6[38], bO.gN + $np_1Dl7g6[39] + var3, $np_1Dl7g6[3]);
            aJ.e.a(var1, bL.b[bZ][bV], bO.gO + $np_1Dl7g6[38], bO.gN + $np_1Dl7g6[39] + (var3 << $np_1Dl7g6[7]), $np_1Dl7g6[3]);
         }

         b.E = bO.gO + bO.gU / $np_1Dl7g6[3] - b.a / $np_1Dl7g6[3];
         b.bR = bO.gN + $np_1Dl7g6[10];
         b.E = bL.bT;
         b.at(var1);
         super.a(var1);
         var1.v($np_1Dl7g6[0]);
      } catch (Exception var12) {
         System.out.println($s_GLHaad);
         var12.printStackTrace();
      }
   }

   public final void dH() {
      if ($op_CVux0k != $op_CVux0k) {
         int var10000 = $op_CVux0k;
      }

      if (a.a[$np_1Dl7g6[3]] && (bW -= $np_1Dl7g6[7]) < 0) {
         bW = bL.an.length - $np_1Dl7g6[7];
      }

      if (a.a[$np_1Dl7g6[25]] && (bW += $np_1Dl7g6[7]) >= bL.an.length) {
         bW = $np_1Dl7g6[0];
      }

      if (bW == 0) {
         super.aw = b.ax;
         b.ik();
      }

      if (bW == $np_1Dl7g6[7]) {
         if (a.a[$np_1Dl7g6[19]] && (bZ -= $np_1Dl7g6[7]) < 0) {
            bZ = bL.ao.length - $np_1Dl7g6[7];
         }

         if (a.a[$np_1Dl7g6[26]] && (bZ += $np_1Dl7g6[7]) > bL.ao.length - $np_1Dl7g6[7]) {
            bZ = $np_1Dl7g6[0];
         }

         super.aw = null;
      }

      if (bW == $np_1Dl7g6[3]) {
         if (a.a[$np_1Dl7g6[19]] && (bV -= $np_1Dl7g6[7]) < 0) {
            bV = bL.b[$np_1Dl7g6[0]].length - $np_1Dl7g6[7];
         }

         if (a.a[$np_1Dl7g6[26]] && (bV += $np_1Dl7g6[7]) > bL.b[$np_1Dl7g6[0]].length - $np_1Dl7g6[7]) {
            bV = $np_1Dl7g6[0];
         }
      }

      if (a.n && a.b(bO.gO + $np_1Dl7g6[27], bO.gN + $np_1Dl7g6[28], bO.gU - $np_1Dl7g6[27], cp.ca)) {
         bW = $np_1Dl7g6[0];
      }

      super.dH();
      a.i();
      a.h();
   }
}
