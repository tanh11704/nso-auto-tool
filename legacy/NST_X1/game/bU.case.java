public final class bU extends cp implements ca {
   // $FF: synthetic field
   private static String $s_JH6ZMx;
   public boolean m;
   private int b;
   private int f;
   private int e;
   // $FF: synthetic field
   private static int $op_hNqWgb;
   // $FF: synthetic field
   private static String $s_LWDJQK;
   // $FF: synthetic field
   private static int[] $np_dcGWJP;
   public int[] aI;
   private static bU a;
   public String[] bi;
   public int[] U;
   public int bT;
   public String[] bh;
   private int c;
   // $FF: synthetic field
   private static String $s_V8C9K9;
   private int d;
   private bY as;
   // $FF: synthetic field
   private static String $s_7ix1i1;
   public byte[] u;
   public static String hz;
   private int bP;
   public int[] L;
   public int[] S;
   public int[] T;

   public bU() {
      this.m = (boolean)$np_dcGWJP[0];
      this.b = $np_dcGWJP[1];
      this.c = $np_dcGWJP[2];
      if (a.h < $np_dcGWJP[3]) {
         this.b = $np_dcGWJP[4];
      }

      this.d = $np_dcGWJP[5];
      this.e = (a.h - $np_dcGWJP[6] * this.b >> $np_dcGWJP[0]) - $np_dcGWJP[7];
      this.f = a.k - (this.c >> $np_dcGWJP[0]) + $np_dcGWJP[8];
      if (a.f && a.h > $np_dcGWJP[9]) {
         this.b = $np_dcGWJP[10];
         this.d = $np_dcGWJP[11];
         this.c = $np_dcGWJP[12];
         this.e = (a.h - $np_dcGWJP[6] * this.b >> $np_dcGWJP[0]) - $np_dcGWJP[13];
         this.f = a.k - (this.c >> $np_dcGWJP[0]);
         if (a.h < $np_dcGWJP[14]) {
            this.d = $np_dcGWJP[15];
            this.e = (a.h - $np_dcGWJP[6] * this.b >> $np_dcGWJP[0]) - $np_dcGWJP[15];
         }
      }

      super.ay = null;
      this.as = new bY(bL.bH, this, $np_dcGWJP[16], (Object)null);
      super.az = new bY("", this, $np_dcGWJP[16], (Object)null);
      super.aw = new bY(bL.aQ, this, $np_dcGWJP[17], (Object)null);
      super.ay = this.as;
      if (a.f) {
         super.az = null;
         super.ay = null;
      }

      if (a.f && a.h >= $np_dcGWJP[14]) {
         super.aw.cc = a.h / $np_dcGWJP[18] + $np_dcGWJP[19];
         super.aw.bS = a.i - $np_dcGWJP[20];
      }

   }

   static {
      $init_Ygwmlo();
      $npi_2hIDRT();
      hz = "";
   }

   public final void a(int var1, Object var2) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      switch (var1) {
         case 1000:
            this.hU();
            return;
         case 1001:
            bC.a().cT();
            a.a.p();
         default:
      }
   }

   public final void dG() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      if ((bO.bY += $np_dcGWJP[0]) > a.h * $np_dcGWJP[6] + $np_dcGWJP[24]) {
         bO.bY = $np_dcGWJP[24];
      }

      bt.a(this);
      if (this.bP > 0) {
         this.bP -= $np_dcGWJP[0];
         if (this.bP == 0 && this.bT >= 0) {
            this.hU();
         }
      }

   }

   public final void dH() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      super.dH();
      if (a.a[$np_dcGWJP[15]]) {
         this.bT += $np_dcGWJP[0];
         if (this.bT >= $np_dcGWJP[6]) {
            this.bT = $np_dcGWJP[21];
         }
      }

      if (a.a[$np_dcGWJP[22]]) {
         this.bT -= $np_dcGWJP[0];
         if (this.bT < 0) {
            this.bT = $np_dcGWJP[18];
         }
      }

      if (a.l && a.b(this.e, this.f, $np_dcGWJP[6] * (this.b + this.d), this.c)) {
         int var1;
         if ((var1 = (a.b - this.e) / (this.b + this.d)) > $np_dcGWJP[18]) {
            var1 = $np_dcGWJP[18];
         }

         if (var1 < 0) {
            var1 = $np_dcGWJP[21];
         }

         this.bT = var1;
      }

      if (a.n) {
         if (a.b(this.e, this.f, $np_dcGWJP[6] * (this.b + this.d), this.c)) {
            this.bP = $np_dcGWJP[7];
         } else {
            this.bT = $np_dcGWJP[23];
         }
      }

      a.i();
      a.h();
   }

   // $FF: synthetic method
   private static void $init_Ygwmlo() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      $s_LWDJQK = $d_8auReCIk(new byte[]{19, 2, -43, 42, 103, -82, 46, 42, 74, 62, 66, 31, 53, 27, 44, -48, 6, -94, 6, 17, 38, -106, 95, -108, 32});
      $s_7ix1i1 = $d_8auReCIk(new byte[]{-44, -49, 104, -20, 54, -58, -8, 31, 91, 123, 66, 43, -105, -84, -64, -52, -6, -82, 46, 26, 49, 47, 31, 81});
      $s_JH6ZMx = $d_8auReCIk(new byte[]{43, 20, -46, 45, 103, -102, -52, 61, 63, 31, 109, 88, -71});
      $s_V8C9K9 = $d_8auReCIk(new byte[]{-10, -17, 14, 97, -96, -26, 109, -56, -9, -34, -33, 8, 42, -60, 95, 124, -122, 63, -2, -74, 112, -74, 61, -120, -84, -18, 15, 119, 39, 20, 111, 18, 89, 79, -82, -122, 94, 70, -51, 88, -48, 54, 127, 7, -118, 106, -65, -30, -122, -72, -98, -42, 48, -124, -99, 104, 71, 90, -81, -41, 69, 52, -49, -78, -74, -107, 78, 38, -25, -23, 69, 56, 55, 29, -94, -100, 106, -124, 31, 124, -26, -1, 62, -50, -48, -10, 125, -30, -25, 46, -49, -73, 26, -44, 47, -82, 91, 78, -85, -121, -57, 69, -56, -39, -41, -2, 63, -5, -54, -28, 127, -38, 70, 95, -34, -26, 112, 86, -35, -105, -121, -114, 111, -13, -6, 52, -113, 24, 118, 111, -114, -128, 114, -28});
   }

   // $FF: synthetic method
   private static void $npi_2hIDRT() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      String var0 = $s_V8C9K9;
      int var1 = var0.length() / 4;
      $np_dcGWJP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_dcGWJP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(aK var1) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      a.a(var1);

      for(int var2 = $np_dcGWJP[21]; var2 < $np_dcGWJP[6]; ++var2) {
         if (this.bT == var2) {
            aE.d(this.e + var2 * (this.b + this.d), this.f, this.b, this.c, var1);
         } else {
            aE.c(this.e + var2 * (this.b + this.d), this.f, this.b, this.c, var1);
         }

         aE.b(this.e + var2 * (this.b + this.d), this.f, this.b, this.c, var1);
      }

      for(int var9 = $np_dcGWJP[21]; var9 < $np_dcGWJP[6]; ++var9) {
         if (this.bh[var9] != null) {
            aF var3 = bO.a[this.T[var9]];
            aF var4 = bO.a[this.S[var9]];
            aF var5 = bO.a[this.U[var9]];
            aF var6 = bO.a[this.aI[var9]];
            if (var3.a != null && var3.a.length >= $np_dcGWJP[25]) {
               for(int var7 = $np_dcGWJP[21]; var7 < var3.a.length; ++var7) {
                  if (var3.a[var7] == null || !aI.l(var3.a[var7].e)) {
                     aL.f();
                     var3 = aL.a(this.u[var9]);
                     break;
                  }
               }
            } else {
               aL.f();
               var3 = aL.a(this.u[var9]);
            }

            int var10 = this.e + var9 * (this.b + this.d) + this.b / $np_dcGWJP[18];
            if (!a.f) {
               int var8 = this.f + this.c / $np_dcGWJP[18] + $np_dcGWJP[26];
               aI.a(var1, var6.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[0]] + var6.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[21]]].n, var8 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[18]] + var6.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               aI.a(var1, var4.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[0]] + var4.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[21]]].n, var8 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[18]] + var4.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               aI.a(var1, var5.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[0]] + var5.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[21]]].n, var8 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[18]] + var5.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               aI.a(var1, var3.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[0]] + var3.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[21]]].n, var8 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[18]] + var3.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               if (this.bT == var9) {
                  aJ.o.a(var1, bL.aC[$np_dcGWJP[21]] + ": " + this.bh[var9], a.j, this.f - $np_dcGWJP[27], $np_dcGWJP[18]);
                  aJ.e.a(var1, bL.aC[$np_dcGWJP[0]] + ": " + this.L[var9], a.j, this.f - $np_dcGWJP[28], $np_dcGWJP[18], aJ.b);
                  aJ.e.a(var1, this.bi[var9], a.j, this.f - $np_dcGWJP[26], $np_dcGWJP[18], aJ.b);
               }
            } else {
               int var11 = this.f + this.c / $np_dcGWJP[18] - $np_dcGWJP[7];
               aI.a(var1, var6.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[0]] + var6.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[21]]].n, var11 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[18]] + var6.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[6]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               aI.a(var1, var4.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[0]] + var4.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[21]]].n, var11 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[18]] + var4.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[0]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               aI.a(var1, var5.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[0]] + var5.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[21]]].n, var11 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[18]] + var5.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[18]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               aI.a(var1, var3.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[21]]].e, var10 + aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[0]] + var3.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[21]]].n, var11 - aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[18]] + var3.a[aL.a[$np_dcGWJP[21]][$np_dcGWJP[21]][$np_dcGWJP[21]]].o, $np_dcGWJP[21], $np_dcGWJP[21]);
               aJ.o.a(var1, this.bh[var9], var10, this.f + this.c / $np_dcGWJP[18] + $np_dcGWJP[7], $np_dcGWJP[18]);
               aJ.e.a(var1, bL.aC[$np_dcGWJP[0]] + ": " + this.L[var9], var10, this.f + this.c / $np_dcGWJP[18] + $np_dcGWJP[29], $np_dcGWJP[18]);
               if (a.h > $np_dcGWJP[9]) {
                  aJ.e.a(var1, this.bi[var9], var10, this.f + this.c / $np_dcGWJP[18] + $np_dcGWJP[30], $np_dcGWJP[18]);
               }
            }
         }
      }

      super.a(var1);
   }

   private void hU() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      if (this.bh[this.bT] != null) {
         cq.ap($s_LWDJQK + this.bh[this.bT] + $s_7ix1i1);
         F.u($s_JH6ZMx);
         bz.cw = (boolean)$np_dcGWJP[21];
         hz = this.bh[this.bT];
         bJ.a().J(this.bh[this.bT]);
         a.d(bL.W);
         a.e = (boolean)$np_dcGWJP[0];
      } else {
         bM.a().bM();
      }
   }

   public final void bM() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      cE.iB();
      System.gc();
      super.bM();

      for(int var1 = $np_dcGWJP[21]; var1 < this.bh.length; ++var1) {
         if (this.bh[var1] != null) {
            this.m = (boolean)$np_dcGWJP[21];
            break;
         }
      }

      if (this.m) {
         bM.a().bM();
      }

   }

   // $FF: synthetic method
   private static String $d_8auReCIk(byte[] var0) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{69, -33, -53, -77, 106, -106, 49, -55, -14, 96, 61, 109, 127, 18, 127, -2};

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

   public static bU a() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      if (a == null) {
         a = new bU();
      }

      return a;
   }
}
