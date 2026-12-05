public final class bV extends cq implements cb {
   private int f;
   // $FF: synthetic field
   private static int[] $np_3oAhV1;
   public int bT;
   public int[] G;
   public byte[] u;
   // $FF: synthetic field
   private static String $s_6DZcUw;
   public String[] bg;
   public int[] P;
   public int[] aD;
   private bZ as;
   private static bV a;
   // $FF: synthetic field
   private static String $s_PUmcwu;
   // $FF: synthetic field
   private static String $s_YfWgMg;
   // $FF: synthetic field
   private static String $s_vfGmbu;
   public static String hz;
   private int bP;
   private int e;
   // $FF: synthetic field
   private static int $op_QrKdsB;
   public int[] O;
   private int b;
   public String[] bh;
   private int c;
   public boolean m;
   public int[] N;
   private int d;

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

   // $FF: synthetic method
   private static void $init_aV8eUs() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      $s_6DZcUw = $d_xUTwBmjf(new byte[]{-108, 83, 72, -70, -118, 79, 50, -102, 56, -77, 65, 84, -88, -4, 46, 70, -113, -77, -101, -111, -119, -9, 5, -108, 32});
      $s_YfWgMg = $d_xUTwBmjf(new byte[]{93, -84, -19, 100, -39, -89, -28, -115, 41, -12, 65, 88, -54, -127, 66, 74, 91, -81, -77, -118, -104, 78, 31, 81});
      $s_vfGmbu = $d_xUTwBmjf(new byte[]{-116, 65, 71, -91, -118, 123, 16, 107, 69, -112, 114, 88, -71});
      $s_PUmcwu = $d_xUTwBmjf(new byte[]{127, -116, -109, -31, 79, -121, 115, 120, -99, 83, -84, -89, -113, 57, -35, 26, 15, 92, 99, 62, 95, -41, 35, 88, -42, 99, 124, 28, 122, -23, -19, -120, -38, 44, 51, 14, -95, 39, -45, -120, -94, -85, 12, 108, 47, -113, 61, 120, 15, -27, 3, 94, -33, -31, -125, -72, 45, -41, -36, -68, 24, -55, 77, 40, 63, -58, -45, -82, 10, 4, 27, -24, 93, -106, -95, 83, -49, 121, -99, 26, 111, -100, -93, -90, 63, -105, 99, 98, -115, -93, -68, -36, -65, 41, -83, -52, -36, 47, 46, 15, 42, -96, -44, -105, -67, 115, 76, 72, 111, 25, -3, -64, -49, 60, 67, 14, -97, 55, -61, 21, -19, 3, 28, 80, 95, -55, 13, 30, -1, 12, 19, 0, 114, -28});
   }

   // $FF: synthetic method
   private static String $d_xUTwBmjf(byte[] var0) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{88, 70, -49, 39, 67, -44, 18, 48, -18, -23, -57, 27, 35, 47, -65, 56};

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

   private void hV() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (this.bg[this.bT] != null) {
         cr.ap($s_6DZcUw + this.bg[this.bT] + $s_YfWgMg);
         G.t($s_vfGmbu);
         bA.cu = (boolean)$np_3oAhV1[21];
         hz = this.bg[this.bT];
         bK.a().J(this.bg[this.bT]);
         a.d(bM.W);
         a.e = (boolean)$np_3oAhV1[0];
      } else {
         bN.a().bN();
      }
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

      for(int var1 = $np_3oAhV1[21]; var1 < this.bg.length; ++var1) {
         if (this.bg[var1] != null) {
            this.m = (boolean)$np_3oAhV1[21];
            break;
         }
      }

      if (this.m) {
         bN.a().bN();
      }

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

   public static bV a() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (a == null) {
         a = new bV();
      }

      return a;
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
         if (this.bg[var9] != null) {
            aG var3 = bP.a[this.O[var9]];
            aG var4 = bP.a[this.N[var9]];
            aG var5 = bP.a[this.P[var9]];
            aG var6 = bP.a[this.aD[var9]];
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
                  aK.o.a(var1, bM.aB[$np_3oAhV1[21]] + ": " + this.bg[var9], a.j, this.f - $np_3oAhV1[27], $np_3oAhV1[18]);
                  aK.e.a(var1, bM.aB[$np_3oAhV1[0]] + ": " + this.G[var9], a.j, this.f - $np_3oAhV1[28], $np_3oAhV1[18], aK.b);
                  aK.e.a(var1, this.bh[var9], a.j, this.f - $np_3oAhV1[26], $np_3oAhV1[18], aK.b);
               }
            } else {
               int var11 = this.f + this.c / $np_3oAhV1[18] - $np_3oAhV1[7];
               aJ.a(var1, var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[0]] + var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[18]] + var6.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[6]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[0]] + var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[18]] + var4.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[0]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[0]] + var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[18]] + var5.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[18]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aJ.a(var1, var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].e, var10 + aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[0]] + var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].n, var11 - aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[18]] + var3.a[aM.a[$np_3oAhV1[21]][$np_3oAhV1[21]][$np_3oAhV1[21]]].o, $np_3oAhV1[21], $np_3oAhV1[21]);
               aK.o.a(var1, this.bg[var9], var10, this.f + this.c / $np_3oAhV1[18] + $np_3oAhV1[7], $np_3oAhV1[18]);
               aK.e.a(var1, bM.aB[$np_3oAhV1[0]] + ": " + this.G[var9], var10, this.f + this.c / $np_3oAhV1[18] + $np_3oAhV1[29], $np_3oAhV1[18]);
               if (a.h > $np_3oAhV1[9]) {
                  aK.e.a(var1, this.bh[var9], var10, this.f + this.c / $np_3oAhV1[18] + $np_3oAhV1[30], $np_3oAhV1[18]);
               }
            }
         }
      }

      super.a(var1);
   }
}
