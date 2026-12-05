public final class bU extends cq implements cb {
   private int cf;
   // $FF: synthetic field
   private static int $op_hNqWgb;
   // $FF: synthetic field
   private static String $s_pd5Z7d;
   public cl c;
   private int ce;
   // $FF: synthetic field
   private static int[] $np_dcGWJP;
   // $FF: synthetic field
   private static String $s_en5KtC;
   // $FF: synthetic field
   private static String $s_eYsFPY;
   // $FF: synthetic field
   private static String $s_RexEfs;
   private String[] bg;
   // $FF: synthetic field
   private static String $s_wxI4Fu;
   private int bY;
   private int bX;
   // $FF: synthetic field
   private static String $s_z8rVeq;
   // $FF: synthetic field
   private static String $s_pCdcyG;
   private String[] bf;
   private int bW;
   private cn[] a;
   // $FF: synthetic field
   private static String $s_w8Ivbj;
   private int bZ;
   // $FF: synthetic field
   private static String $s_yrrlUS;
   public static bU b;
   private int bV;

   public bU() {
      this.a = new cn[$np_dcGWJP[0]];
      String[] var10001 = new String[$np_dcGWJP[1]];
      var10001[$np_dcGWJP[2]] = $s_en5KtC;
      var10001[$np_dcGWJP[3]] = $s_wxI4Fu;
      var10001[$np_dcGWJP[4]] = $s_z8rVeq;
      var10001[$np_dcGWJP[5]] = $s_eYsFPY;
      var10001[$np_dcGWJP[6]] = $s_yrrlUS;
      var10001[$np_dcGWJP[7]] = $s_RexEfs;
      var10001[$np_dcGWJP[8]] = $s_w8Ivbj;
      var10001[$np_dcGWJP[0]] = $s_pd5Z7d;
      this.bf = var10001;
      var10001 = new String[$np_dcGWJP[1]];
      var10001[$np_dcGWJP[2]] = "";
      var10001[$np_dcGWJP[3]] = "";
      var10001[$np_dcGWJP[4]] = "";
      var10001[$np_dcGWJP[5]] = "";
      var10001[$np_dcGWJP[6]] = "";
      var10001[$np_dcGWJP[7]] = "";
      var10001[$np_dcGWJP[8]] = "";
      var10001[$np_dcGWJP[0]] = "";
      this.bg = var10001;
      this.c = new cl();
      b = this;
      this.bZ = a.j - $np_dcGWJP[9];
      this.bV = $np_dcGWJP[10];
      this.bW = $np_dcGWJP[11];
      this.bX = a.i - $np_dcGWJP[12];
      this.ce = this.bW - $np_dcGWJP[12];
      this.cf = a.j - this.ce / $np_dcGWJP[4];

      for(int var1 = $np_dcGWJP[2]; var1 < this.a.length; ++var1) {
         this.a[var1] = new cn();
         this.a[var1].w = this.bf[var1];
         this.a[var1].E = this.cf;
         this.a[var1].bR = (var1 + $np_dcGWJP[3]) * $np_dcGWJP[13];
         this.a[var1].a = this.ce;
         this.a[var1].ca = cq.ca + $np_dcGWJP[4];
         this.a[var1].d = (boolean)$np_dcGWJP[2];
         this.a[var1].aJ($np_dcGWJP[5]);
         this.a[var1].ah(this.bg[var1]);
         if (var1 == 0) {
            this.a[var1].d = (boolean)$np_dcGWJP[3];
         }
      }

      super.ay = new bZ(bM.bd, this, $np_dcGWJP[3], (Object)null);
   }

   static {
      $init_Ygwmlo();
      $npi_2hIDRT();
   }

   // $FF: synthetic method
   private static void $init_Ygwmlo() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      $s_en5KtC = $d_8auReCIk(new byte[]{59, 111, 37, -70, -24, -62, -17, 102, -59, -68, -121, -75, -25, -66, -43});
      $s_wxI4Fu = $d_8auReCIk(new byte[]{53, -27, 29, -87, 49, -119, 94, 94, 32, 105, -14, -16, 36, 114, 102, -52, -58, 124, -99, -114, 14, -28, -110, -104});
      $s_z8rVeq = $d_8auReCIk(new byte[]{-65, -36, -1, -116, 67, -67, -118, 35, -115, 41, -65, -42, 17, 72, -54, -119, 3, -65, -43, 122, 14, -29, -38, 34, 39, 127, 110, -90, -15});
      $s_eYsFPY = $d_8auReCIk(new byte[]{64, -101, -110, 117, -97, -96});
      $s_yrrlUS = $d_8auReCIk(new byte[]{53, -27, 29, -87, 49, 124, 79, -91, 63, 109, -12, 55, -35, 120, 15, -46, -58, 107, -105, -98, 1, -107, -63, -48, 11});
      $s_RexEfs = $d_8auReCIk(new byte[]{53, 2, 63, 94, -24, -65, -55, -116, 66, -72, 25, 7});
      $s_w8Ivbj = $d_8auReCIk(new byte[]{48, 111, 37, -90, -24, 16, 57, 93, 6, 119, -53, -7, 17, 72, -54, -48, 114, -26, -49, -114, -52, 44, -66, 5, 86, 71, 31, -34, -31, -87, -6, 62, 104, 103, 96, -91, -64, -78, -70, 70, 65, -7, 77, 46, 10, -67, 44, -113, 127, 31, -75, 42, 120, -124, -92, 53, -113, -37, -119, 63, 66, -87, 1, -26, 21, 13, 49});
      $s_pd5Z7d = $d_8auReCIk(new byte[]{89, -84, -100, -13, 120, 61, -25, 107, -114, -24, 53, 39, 17, 72, -41, 110, 24, 3, -121, -7, 27, -28, -103, -5, 62, -40, 55, 124, 82, 116, -26, -121, 2, -87, -3, -55, -53, 20, 76, -59, -18, -120, -107, -121, -127, -108, -30, -66, 19, -118, -23, 68, -8, 53, -123, -40});
      $s_pCdcyG = $d_8auReCIk(new byte[]{-125, 76, -32, 48, -56, 92, -86, -2, -27, 8, 68, 111, 113, -60, 34, 78, 83, -100, 16, -25, -8, 12, -6, -77, -75, 56, -108, -125, -127, 20, 18, 26, 35, -20, 64, -45, 40, -4, 10, -126, -123, 104, -28, -11, -47, 36, -62, 44, -117, 60, 112, 121, 112, -84, 90, 86, 7, -33, -13, -36, 38, -87, 13, 124, -124, 12, -96, -119, -111, -100, 106, 6, 42, 108, -61});
   }

   public final void dH() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      super.dH();
      if ((bP.bY += $np_dcGWJP[3]) > a.h * $np_dcGWJP[5] + $np_dcGWJP[9]) {
         bP.bY = $np_dcGWJP[9];
      }

      for(int var1 = $np_dcGWJP[2]; var1 < this.a.length; ++var1) {
         this.a[var1].il();
      }

      new cm();
      cm var2;
      if ((var2 = this.c.a()).a || var2.b) {
         this.bY = (byte)var2.bR;
      }

      this.c.ig();
      var2.getClass();
      if (this.bY == $np_dcGWJP[14]) {
         for(int var3 = $np_dcGWJP[2]; var3 < this.a.length; ++var3) {
            this.a[var3].d = (boolean)$np_dcGWJP[2];
         }
      }

   }

   public final void a(aL var1) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      var1.u($np_dcGWJP[2]);
      var1.f($np_dcGWJP[2], $np_dcGWJP[2], a.h, a.i);
      a.a(var1);
      aF.a(this.bZ, this.bV, this.bW, this.bX, var1);
      aK.e.a(var1, bM.bd, a.j, this.bV + $np_dcGWJP[10], $np_dcGWJP[4]);
      this.c.a(this.bf.length, $np_dcGWJP[13], this.bZ, this.bV + $np_dcGWJP[15], this.bW, this.bX - $np_dcGWJP[15], (boolean)$np_dcGWJP[3], $np_dcGWJP[2]);
      this.c.c(var1, this.bZ, this.bV + $np_dcGWJP[15], this.bW, this.bX - $np_dcGWJP[15]);

      for(int var2 = $np_dcGWJP[2]; var2 < this.bf.length; ++var2) {
         if (var2 != this.bf.length - $np_dcGWJP[3]) {
            aK.j.a(var1, this.bf[var2], a.j, (var2 + $np_dcGWJP[3]) * $np_dcGWJP[13] - $np_dcGWJP[16], $np_dcGWJP[4]);
         } else {
            aK.l.a(var1, this.bf[var2], a.j, (var2 + $np_dcGWJP[3]) * $np_dcGWJP[13] - $np_dcGWJP[16], $np_dcGWJP[4]);
         }
      }

      for(int var3 = $np_dcGWJP[2]; var3 < this.a.length; ++var3) {
         this.a[var3].au(var1);
      }

      super.a(var1);
   }

   public final void dI() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      if (a.a[$np_dcGWJP[4]]) {
         this.bY -= $np_dcGWJP[3];
         if (this.bY < 0) {
            this.bY = this.bf.length;
         }

         this.c.aG(this.bY * this.c.bT);
      } else if (a.a[$np_dcGWJP[1]]) {
         this.bY += $np_dcGWJP[3];
         if (this.bY > this.bf.length) {
            this.bY = $np_dcGWJP[2];
         }

         this.c.aG(this.bY * this.c.bT);
      }

      if (a.a[$np_dcGWJP[4]] || a.a[$np_dcGWJP[1]]) {
         a.h();

         for(int var1 = $np_dcGWJP[2]; var1 < this.a.length; ++var1) {
            this.a[var1].d = (boolean)$np_dcGWJP[2];
         }

         if (this.bY < this.a.length) {
            this.a[this.bY].d = (boolean)$np_dcGWJP[3];
         }

         this.c.aG(this.bY * this.c.bT);
      }

      if (a.b(this.bZ, this.bV, this.bW, this.bX) && a.n) {
         for(int var2 = $np_dcGWJP[2]; var2 < this.a.length; ++var2) {
            if (a.b(this.a[var2].E, this.a[var2].bR, this.a[var2].a, this.a[var2].ca)) {
               this.bY = var2;
            }
         }
      }

      super.dI();
      a.h();
   }

   public final void bN() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      super.bN();
      this.c.if();
   }

   public final void a(int var1) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      super.a(var1);

      for(int var2 = $np_dcGWJP[2]; var2 < this.a.length; ++var2) {
         if (this.a[var2].d) {
            this.a[var2].m(var1);
         }
      }

   }

   public final void a(int var1, Object var2) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      switch (var1) {
         case 1:
            bK.a().a(this.a[$np_dcGWJP[2]].w(), this.a[$np_dcGWJP[3]].w(), this.a[$np_dcGWJP[4]].w(), this.a[$np_dcGWJP[5]].w(), this.a[$np_dcGWJP[6]].w(), this.a[$np_dcGWJP[7]].w(), this.a[$np_dcGWJP[8]].w());
            a.u = (boolean)$np_dcGWJP[2];
            bP.a().bN();
         default:
      }
   }

   // $FF: synthetic method
   private static void $npi_2hIDRT() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      String var0 = $s_pCdcyG;
      int var1 = var0.length() / 4;
      $np_dcGWJP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_dcGWJP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_8auReCIk(byte[] var0) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-4, 101, -97, 127, 68, 84, 73, -39, -111, -30, 36, 28, 52, -83, -64, -72};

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
