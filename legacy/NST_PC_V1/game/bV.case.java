public final class bV extends cq implements cb {
   // $FF: synthetic field
   private static String $s_vfGmbu;
   private int f;
   public boolean m;
   public String[] bi;
   public byte[] u;
   public int[] T;
   // $FF: synthetic field
   private static String $s_6DZcUw;
   // $FF: synthetic field
   private static int $op_QrKdsB;
   public int[] S;
   public String[] bh;
   private int b;
   public int[] L;
   // $FF: synthetic field
   private static int[] $np_3oAhV1;
   public int[] aI;
   private bZ as;
   // $FF: synthetic field
   private static String $s_PUmcwu;
   private int d;
   public int bT;
   public static String hz;
   private int c;
   private int e;
   public int[] U;
   private int bP;
   private static bV a;
   // $FF: synthetic field
   private static String $s_YfWgMg;

   public bV() {
      this.m = (boolean)$np_3oAhV1[0];
      this.b = $np_3oAhV1[1];
      this.c = $np_3oAhV1[2];
      if (a.h < $np_3oAhV1[3]) {
         this.b = $np_3oAhV1[4];
      }

      this.d = $np_3oAhV1[5];
      this.e = (a.h - $np_3oAhV1[6] * this.b >> $np_3oAhV1[0]) - $np_3oAhV1[7];
      this.f = a.k - (this.c >> $np_3oAhV1[0]) + $np_3oAhV1[8];
      if (a.f && a.h > $np_3oAhV1[9]) {
         this.b = $np_3oAhV1[10];
         this.d = $np_3oAhV1[11];
         this.c = $np_3oAhV1[12];
         this.e = (a.h - $np_3oAhV1[6] * this.b >> $np_3oAhV1[0]) - $np_3oAhV1[13];
         this.f = a.k - (this.c >> $np_3oAhV1[0]);
         if (a.h < $np_3oAhV1[14]) {
            this.d = $np_3oAhV1[15];
            this.e = (a.h - $np_3oAhV1[6] * this.b >> $np_3oAhV1[0]) - $np_3oAhV1[15];
         }
      }

      super.ay = null;
      this.as = new bZ(bM.bH, this, $np_3oAhV1[16], (Object)null);
      super.az = new bZ("", this, $np_3oAhV1[16], (Object)null);
      super.aw = new bZ(bM.aQ, this, $np_3oAhV1[17], (Object)null);
      super.ay = this.as;
      if (a.f) {
         super.az = null;
         super.ay = null;
      }

      if (a.f && a.h >= $np_3oAhV1[14]) {
         super.aw.cc = a.h / $np_3oAhV1[18] + $np_3oAhV1[19];
         super.aw.bS = a.i - $np_3oAhV1[20];
      }

   }

   static {
      $init_aV8eUs();
      $npi_j0YfVH();
      hz = "";
   }

   public final void dI() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      super.dI();
      if (a.a[$np_3oAhV1[15]]) {
         this.bT += $np_3oAhV1[0];
         if (this.bT >= $np_3oAhV1[6]) {
            this.bT = $np_3oAhV1[21];
         }
      }

      if (a.a[$np_3oAhV1[22]]) {
         this.bT -= $np_3oAhV1[0];
         if (this.bT < 0) {
            this.bT = $np_3oAhV1[18];
         }
      }

      if (a.l && a.b(this.e, this.f, $np_3oAhV1[6] * (this.b + this.d), this.c)) {
         int var1;
         if ((var1 = (a.b - this.e) / (this.b + this.d)) > $np_3oAhV1[18]) {
            var1 = $np_3oAhV1[18];
         }

         if (var1 < 0) {
            var1 = $np_3oAhV1[21];
         }

         this.bT = var1;
      }

      if (a.n) {
         if (a.b(this.e, this.f, $np_3oAhV1[6] * (this.b + this.d), this.c)) {
            this.bP = $np_3oAhV1[7];
         } else {
            this.bT = $np_3oAhV1[23];
         }
      }

      a.i();
      a.h();
   }

   // $FF: synthetic method
   private static String $d_xUTwBmjf(byte[] var0) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{106, 125, -76, 100, -88, 84, 32, 22, 82, 69, 14, -117, 78, -75, -17, -70};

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
   private static void $init_aV8eUs() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      $s_6DZcUw = $d_xUTwBmjf(new byte[]{-95, -45, -98, -59, 101, -3, -102, -101, 76, -92, -74, 22, -91, 54, -98, -91, 62, 51, -117, 96, -92, 69, -23, -108, 32});
      $s_YfWgMg = $d_xUTwBmjf(new byte[]{-24, -98, -15, -97, -76, 21, 104, -120, 93, 107, -74, 26, 27, 91, -78, -95, 10, 63, -109, 117, -73, -4, 31, 81});
      $s_vfGmbu = $d_xUTwBmjf(new byte[]{-39, -63, 103, -36, 101, -55, -124, -86, 121, 71, -89, 88, -71});
      $s_PUmcwu = $d_xUTwBmjf(new byte[]{14, 126, -45, 16, 38, 53, -37, -75, -79, -124, -55, 5, -60, -13, 13, -15, -66, -82, 35, -63, 118, 101, -117, -107, -22, -76, 25, -66, 43, 35, 61, 103, -85, -34, 115, -15, -36, -107, 123, 69, -106, 108, 105, -50, 100, 89, -19, -105, 126, -27, 67, -95, -74, 83, 43, 117, 1, 8, -71, 30, 85, 3, -99, -57, 78, -64, -109, 81, 101, -74, -13, 37, 113, 73, 86, -111, -124, -77, 77, -15, 30, 110, -29, -39, 86, 37, -53, -13, -95, 116, -39, 126, -12, -29, 125, 35, -87, -33, -16, 118, -59, 18, 120, 70, -111, -92, 41, -22, 36, -45, 45, 47, -66, -50, 3, -15, -10, -123, 107, -32, -63, -44, 121, -14, 20, 3, -35, -19, -114, -2, 83, 115, 114, -28});
   }

   public final void a(int var1, Object var2) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      switch (var1) {
         case 1000:
            this.hV();
            return;
         case 1001:
            bD.a().cU();
            a.a.p();
         default:
      }
   }

   // $FF: synthetic method
   private static void $npi_j0YfVH() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      String var0 = $s_PUmcwu;
      int var1 = var0.length() / 4;
      $np_3oAhV1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_3oAhV1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private void hV() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (this.bh[this.bT] != null) {
         cr.ap($s_6DZcUw + this.bh[this.bT] + $s_YfWgMg);
         G.t($s_vfGmbu);
         bA.cu = (boolean)$np_3oAhV1[21];
         hz = this.bh[this.bT];
         bK.a().J(this.bh[this.bT]);
         a.d(bM.W);
         a.e = (boolean)$np_3oAhV1[0];
      } else {
         bN.a().bN();
      }
   }

   public static bV a() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (a == null) {
         a = new bV();
      }

      return a;
   }

   public final void dH() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if ((bP.bY += $np_3oAhV1[0]) > a.h * $np_3oAhV1[6] + $np_3oAhV1[24]) {
         bP.bY = $np_3oAhV1[24];
      }

      bu.a(this);
      if (this.bP > 0) {
         this.bP -= $np_3oAhV1[0];
         if (this.bP == 0 && this.bT >= 0) {
            this.hV();
         }
      }

   }

   public final void bN() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      cF.iC();
      System.gc();
      super.bN();

      for(int var1 = $np_3oAhV1[21]; var1 < this.bh.length; ++var1) {
         if (this.bh[var1] != null) {
            this.m = (boolean)$np_3oAhV1[21];
            break;
         }
      }

      if (this.m) {
         bN.a().bN();
      }

   }

   public final void a(aL var1) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      a.a(var1);

      for(int var2 = $np_3oAhV1[21]; var2 < $np_3oAhV1[6]; ++var2) {
         if (this.bT == var2) {
            aF.d(this.e + var2 * (this.b + this.d), this.f, this.b, this.c, var1);
         } else {
            aF.c(this.e + var2 * (this.b + this.d), this.f, this.b, this.c, var1);
         }

         aF.b(this.e + var2 * (this.b + this.d), this.f, this.b, this.c, var1);
      }

      for(int var9 = $np_3oAhV1[21]; var9 < $np_3oAhV1[6]; ++var9) {
         if (this.bh[var9] != null) {
            aG var3 = bP.a[this.T[var9]];
            aG var4 = bP.a[this.S[var9]];
            aG var5 = bP.a[this.U[var9]];
            aG var6 = bP.a[this.aI[var9]];
            if (var3.a != null && var3.a.length >= $np_3oAhV1[25]) {
               for(int var7 = $np_3oAhV1[21]; var7 < var3.a.length; ++var7) {
                  if (var3.a[var7] == null || !aJ.j(var3.a[var7].e)) {
                     aM.f();
                     var3 = aM.a(this.u[var9]);
                     break;
                  }
               }
            } else {
               aM.f();
               var3 = aM.a(this.u[var9]);
            }

            int var10 = this.e + var9 * (this.b + this.d) + this.b / $np_3oAhV1[18];
            if (!a.f) {
               int var8 = this.f + this.c / $np_3oAhV1[18] + $np_3oAhV1[26];
               aJ.a(var1, var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[0]] + var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].n, var8 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[18]] + var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[0]] + var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].n, var8 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[18]] + var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[0]] + var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].n, var8 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[18]] + var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[0]] + var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].n, var8 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[18]] + var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               if (this.bT == var9) {
                  aK.o.a(var1, bM.aC[$np_3oAhV1[21]] + ": " + this.bh[var9], a.j, this.f - $np_3oAhV1[27], $np_3oAhV1[18]);
                  aK.e.a(var1, bM.aC[$np_3oAhV1[0]] + ": " + this.L[var9], a.j, this.f - $np_3oAhV1[28], $np_3oAhV1[18], aK.b);
                  aK.e.a(var1, this.bi[var9], a.j, this.f - $np_3oAhV1[26], $np_3oAhV1[18], aK.b);
               }
            } else {
               int var11 = this.f + this.c / $np_3oAhV1[18] - $np_3oAhV1[7];
               aJ.a(var1, var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[0]] + var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[18]] + var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[0]] + var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[18]] + var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[0]] + var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[18]] + var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[0]] + var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[18]] + var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aK.o.a(var1, this.bh[var9], var10, this.f + this.c / $np_3oAhV1[18] + $np_3oAhV1[7], $np_3oAhV1[18]);
               aK.e.a(var1, bM.aC[$np_3oAhV1[0]] + ": " + this.L[var9], var10, this.f + this.c / $np_3oAhV1[18] + $np_3oAhV1[29], $np_3oAhV1[18]);
               if (a.h > $np_3oAhV1[9]) {
                  aK.e.a(var1, this.bi[var9], var10, this.f + this.c / $np_3oAhV1[18] + $np_3oAhV1[30], $np_3oAhV1[18]);
               }
            }
         }
      }

      super.a(var1);
   }
}
