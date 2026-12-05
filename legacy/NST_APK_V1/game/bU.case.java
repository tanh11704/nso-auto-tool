public final class bU extends cq implements cb {
   private int bV;
   // $FF: synthetic field
   private static String $s_z8rVeq;
   // $FF: synthetic field
   private static String $s_eYsFPY;
   // $FF: synthetic field
   private static String $s_en5KtC;
   private int bW;
   // $FF: synthetic field
   private static String $s_yrrlUS;
   // $FF: synthetic field
   private static String $s_pCdcyG;
   private cn[] a;
   // $FF: synthetic field
   private static String $s_RexEfs;
   private String[] bf;
   private String[] be;
   private int ce;
   private int bX;
   public cl c;
   private int bZ;
   // $FF: synthetic field
   private static String $s_w8Ivbj;
   // $FF: synthetic field
   private static int $op_hNqWgb;
   private int bY;
   private int cf;
   // $FF: synthetic field
   private static String $s_wxI4Fu;
   public static bU b;
   // $FF: synthetic field
   private static int[] $np_dcGWJP;
   // $FF: synthetic field
   private static String $s_pd5Z7d;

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
      this.be = var10001;
      var10001 = new String[$np_dcGWJP[1]];
      var10001[$np_dcGWJP[2]] = "";
      var10001[$np_dcGWJP[3]] = "";
      var10001[$np_dcGWJP[4]] = "";
      var10001[$np_dcGWJP[5]] = "";
      var10001[$np_dcGWJP[6]] = "";
      var10001[$np_dcGWJP[7]] = "";
      var10001[$np_dcGWJP[8]] = "";
      var10001[$np_dcGWJP[0]] = "";
      this.bf = var10001;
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
         this.a[var1].w = this.be[var1];
         this.a[var1].E = this.cf;
         this.a[var1].bR = (var1 + $np_dcGWJP[3]) * $np_dcGWJP[13];
         this.a[var1].a = this.ce;
         this.a[var1].ca = cq.ca + $np_dcGWJP[4];
         this.a[var1].d = (boolean)$np_dcGWJP[2];
         this.a[var1].aJ($np_dcGWJP[5]);
         this.a[var1].ah(this.bf[var1]);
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

   public final void dI() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      if (a.a[$np_dcGWJP[4]]) {
         this.bY -= $np_dcGWJP[3];
         if (this.bY < 0) {
            this.bY = this.be.length;
         }

         this.c.aG(this.bY * this.c.bT);
      } else if (a.a[$np_dcGWJP[1]]) {
         this.bY += $np_dcGWJP[3];
         if (this.bY > this.be.length) {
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

   // $FF: synthetic method
   private static void $init_Ygwmlo() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      $s_en5KtC = $d_8auReCIk(new byte[]{5, -39, 93, -34, -101, 17, -1, -68, 55, 21, 34, -79, -3, -66, -43});
      $s_wxI4Fu = $d_8auReCIk(new byte[]{15, 95, -91, -83, 48, 78, -128, 100, 82, 96, -119, -52, -68, 51, 106, -117, -72, 72, -27, 50, 117, 83, -110, -104});
      $s_z8rVeq = $d_8auReCIk(new byte[]{-127, 8, -121, -80, 38, 58, 92, 99, -17, -96, 58, -18, -77, 61, -114, 78, 125, 9, -83, 126, 117, 80, 12, -32, -75, 114, -27, -90, -15});
      $s_eYsFPY = $d_8auReCIk(new byte[]{2, 69, 48, 9, -97, -96});
      $s_yrrlUS = $d_8auReCIk(new byte[]{15, 95, -91, -83, 48, 123, -97, -3, 93, 100, -113, 15, -9, 77, -61, -15, -72, 117, -17, 34, 0, 66, 5, -48, 11});
      $s_RexEfs = $d_8auReCIk(new byte[]{15, 62, 71, -30, -101, 4, 29, -38, -80, 17, 25, 7});
      $s_w8Ivbj = $d_8auReCIk(new byte[]{18, -39, 93, -38, -101, -89, -83, 101, 116, 90, -26, -11, -77, 61, -114, -9, 76, -30, -73, 50, -73, 43, -96, -3, 36, 106, 58, 22, 67, -98, -66, 53, 26, -95, 102, 25, -93, 1, 108, -100, 51, 16, 36, -26, -114, -54, 100, -124, 1, -87, -51, 14, 11, -77, 122, 109, -19, -50, -128, 119, 102, 94, -55, -35, 111, 13, 49});
      $s_pd5Z7d = $d_8auReCIk(new byte[]{43, -104, 42, -121, 11, -70, -57, -69, -20, -31, 76, 63, -77, 61, -101, 101, 106, -35, -1, -3, 110, 83, 77, -85, -36, -47, 82, 120, -42, 81, -86, -68, 60, -109, -59, -51, -66, -93, 82, 29, -116, -127, -20, -97, 3, -47, -42, -107, -83, 22, -103, 56, -117, -30, -123, -40});
      $s_pCdcyG = $d_8auReCIk(new byte[]{-3, -8, -26, 68, -69, -101, 60, 4, 23, -127, 127, 103, -109, -95, 22, 5, 45, 40, 22, -101, -117, -53, 108, 115, 71, -79, -81, -69, 99, 113, 38, 89, 93, 88, 70, -89, 91, 59, -100, -64, 119, -31, -33, -79, 51, 65, -10, -21, 53, -120, 118, -3, 19, 107, -52, -116, -107, -46, 78, -40, -62, 94, -59, -69, -2, -72, -90, 13, -48, 91, -4, -36, -56, 108, -61});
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

   public final void bN() {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      super.bN();
      this.c.if();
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
      this.c.a(this.be.length, $np_dcGWJP[13], this.bZ, this.bV + $np_dcGWJP[15], this.bW, this.bX - $np_dcGWJP[15], (boolean)$np_dcGWJP[3], $np_dcGWJP[2]);
      this.c.c(var1, this.bZ, this.bV + $np_dcGWJP[15], this.bW, this.bX - $np_dcGWJP[15]);

      for(int var2 = $np_dcGWJP[2]; var2 < this.be.length; ++var2) {
         if (var2 != this.be.length - $np_dcGWJP[3]) {
            aK.j.a(var1, this.be[var2], a.j, (var2 + $np_dcGWJP[3]) * $np_dcGWJP[13] - $np_dcGWJP[16], $np_dcGWJP[4]);
         } else {
            aK.l.a(var1, this.be[var2], a.j, (var2 + $np_dcGWJP[3]) * $np_dcGWJP[13] - $np_dcGWJP[16], $np_dcGWJP[4]);
         }
      }

      for(int var3 = $np_dcGWJP[2]; var3 < this.a.length; ++var3) {
         this.a[var3].au(var1);
      }

      super.a(var1);
   }

   // $FF: synthetic method
   private static String $d_8auReCIk(byte[] var0) {
      if ($op_hNqWgb != $op_hNqWgb) {
         int var10000 = $op_hNqWgb;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-34, -72, 68, 35, 73, 126, -92, 14, 73, -80, 77, 54, 1, -42, -34, -58};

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
}
