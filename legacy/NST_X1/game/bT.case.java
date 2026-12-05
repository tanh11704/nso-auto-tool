public final class bT extends cp implements ca {
   // $FF: synthetic field
   private static String $s_KveOLI;
   private cm[] a;
   // $FF: synthetic field
   private static String $s_rvNK9p;
   // $FF: synthetic field
   private static int[] $np_B1rJRa;
   public static bT b;
   // $FF: synthetic field
   private static String $s_lSn5dE;
   private String[] bf;
   public ck c;
   private String[] bg;
   private int ce;
   private int bY;
   private int bX;
   // $FF: synthetic field
   private static int $op_WMOOOP;
   // $FF: synthetic field
   private static String $s_HC6ACS;
   private int bW;
   // $FF: synthetic field
   private static String $s_ngCwns;
   // $FF: synthetic field
   private static String $s_O5xSBF;
   private int cf;
   private int bZ;
   private int bV;
   // $FF: synthetic field
   private static String $s_L00IxA;
   // $FF: synthetic field
   private static String $s_qzOAmB;
   // $FF: synthetic field
   private static String $s_XtsQle;

   public bT() {
      this.a = new cm[$np_B1rJRa[0]];
      String[] var10001 = new String[$np_B1rJRa[1]];
      var10001[$np_B1rJRa[2]] = $s_lSn5dE;
      var10001[$np_B1rJRa[3]] = $s_ngCwns;
      var10001[$np_B1rJRa[4]] = $s_O5xSBF;
      var10001[$np_B1rJRa[5]] = $s_HC6ACS;
      var10001[$np_B1rJRa[6]] = $s_L00IxA;
      var10001[$np_B1rJRa[7]] = $s_KveOLI;
      var10001[$np_B1rJRa[8]] = $s_qzOAmB;
      var10001[$np_B1rJRa[0]] = $s_XtsQle;
      this.bf = var10001;
      var10001 = new String[$np_B1rJRa[1]];
      var10001[$np_B1rJRa[2]] = "";
      var10001[$np_B1rJRa[3]] = "";
      var10001[$np_B1rJRa[4]] = "";
      var10001[$np_B1rJRa[5]] = "";
      var10001[$np_B1rJRa[6]] = "";
      var10001[$np_B1rJRa[7]] = "";
      var10001[$np_B1rJRa[8]] = "";
      var10001[$np_B1rJRa[0]] = "";
      this.bg = var10001;
      this.c = new ck();
      b = this;
      this.bZ = a.j - $np_B1rJRa[9];
      this.bV = $np_B1rJRa[10];
      this.bW = $np_B1rJRa[11];
      this.bX = a.i - $np_B1rJRa[12];
      this.ce = this.bW - $np_B1rJRa[12];
      this.cf = a.j - this.ce / $np_B1rJRa[4];

      for(int var1 = $np_B1rJRa[2]; var1 < this.a.length; ++var1) {
         this.a[var1] = new cm();
         this.a[var1].w = this.bf[var1];
         this.a[var1].E = this.cf;
         this.a[var1].bR = (var1 + $np_B1rJRa[3]) * $np_B1rJRa[13];
         this.a[var1].a = this.ce;
         this.a[var1].ca = cp.ca + $np_B1rJRa[4];
         this.a[var1].d = (boolean)$np_B1rJRa[2];
         this.a[var1].aK($np_B1rJRa[5]);
         this.a[var1].ah(this.bg[var1]);
         if (var1 == 0) {
            this.a[var1].d = (boolean)$np_B1rJRa[3];
         }
      }

      super.ay = new bY(bL.bd, this, $np_B1rJRa[3], (Object)null);
   }

   static {
      $init_p0lEpa();
      $npi_Tajc71();
   }

   public final void dH() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      if (a.a[$np_B1rJRa[4]]) {
         this.bY -= $np_B1rJRa[3];
         if (this.bY < 0) {
            this.bY = this.bf.length;
         }

         this.c.aH(this.bY * this.c.bT);
      } else if (a.a[$np_B1rJRa[1]]) {
         this.bY += $np_B1rJRa[3];
         if (this.bY > this.bf.length) {
            this.bY = $np_B1rJRa[2];
         }

         this.c.aH(this.bY * this.c.bT);
      }

      if (a.a[$np_B1rJRa[4]] || a.a[$np_B1rJRa[1]]) {
         a.h();

         for(int var1 = $np_B1rJRa[2]; var1 < this.a.length; ++var1) {
            this.a[var1].d = (boolean)$np_B1rJRa[2];
         }

         if (this.bY < this.a.length) {
            this.a[this.bY].d = (boolean)$np_B1rJRa[3];
         }

         this.c.aH(this.bY * this.c.bT);
      }

      if (a.b(this.bZ, this.bV, this.bW, this.bX) && a.n) {
         for(int var2 = $np_B1rJRa[2]; var2 < this.a.length; ++var2) {
            if (a.b(this.a[var2].E, this.a[var2].bR, this.a[var2].a, this.a[var2].ca)) {
               this.bY = var2;
            }
         }
      }

      super.dH();
      a.h();
   }

   public final void a(int var1, Object var2) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      switch (var1) {
         case 1:
            bJ.a().a(this.a[$np_B1rJRa[2]].w(), this.a[$np_B1rJRa[3]].w(), this.a[$np_B1rJRa[4]].w(), this.a[$np_B1rJRa[5]].w(), this.a[$np_B1rJRa[6]].w(), this.a[$np_B1rJRa[7]].w(), this.a[$np_B1rJRa[8]].w());
            a.u = (boolean)$np_B1rJRa[2];
            bO.a().bM();
         default:
      }
   }

   // $FF: synthetic method
   private static String $d_uRSv45Y2(byte[] var0) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{114, 103, -111, -95, -99, 89, -90, 36, 94, 126, -81, 87, -13, -65, 119, 58};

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

   public final void a(int var1) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      super.a(var1);

      for(int var2 = $np_B1rJRa[2]; var2 < this.a.length; ++var2) {
         if (this.a[var2].d) {
            this.a[var2].o(var1);
         }
      }

   }

   public final void a(aK var1) {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      var1.v($np_B1rJRa[2]);
      var1.f($np_B1rJRa[2], $np_B1rJRa[2], a.h, a.i);
      a.a(var1);
      aE.a(this.bZ, this.bV, this.bW, this.bX, var1);
      aJ.e.a(var1, bL.bd, a.j, this.bV + $np_B1rJRa[10], $np_B1rJRa[4]);
      this.c.a(this.bf.length, $np_B1rJRa[13], this.bZ, this.bV + $np_B1rJRa[15], this.bW, this.bX - $np_B1rJRa[15], (boolean)$np_B1rJRa[3], $np_B1rJRa[2]);
      this.c.c(var1, this.bZ, this.bV + $np_B1rJRa[15], this.bW, this.bX - $np_B1rJRa[15]);

      for(int var2 = $np_B1rJRa[2]; var2 < this.bf.length; ++var2) {
         if (var2 != this.bf.length - $np_B1rJRa[3]) {
            aJ.j.a(var1, this.bf[var2], a.j, (var2 + $np_B1rJRa[3]) * $np_B1rJRa[13] - $np_B1rJRa[16], $np_B1rJRa[4]);
         } else {
            aJ.l.a(var1, this.bf[var2], a.j, (var2 + $np_B1rJRa[3]) * $np_B1rJRa[13] - $np_B1rJRa[16], $np_B1rJRa[4]);
         }
      }

      for(int var3 = $np_B1rJRa[2]; var3 < this.a.length; ++var3) {
         this.a[var3].au(var1);
      }

      super.a(var1);
   }

   public final void bM() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      super.bM();
      this.c.ie();
   }

   // $FF: synthetic method
   private static void $npi_Tajc71() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      String var0 = $s_rvNK9p;
      int var1 = var0.length() / 4;
      $np_B1rJRa = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_B1rJRa[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void dG() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      super.dG();
      if ((bO.bY += $np_B1rJRa[3]) > a.h * $np_B1rJRa[5] + $np_B1rJRa[9]) {
         bO.bY = $np_B1rJRa[9];
      }

      for(int var1 = $np_B1rJRa[2]; var1 < this.a.length; ++var1) {
         this.a[var1].ik();
      }

      new cl();
      cl var2;
      if ((var2 = this.c.a()).a || var2.b) {
         this.bY = (byte)var2.bR;
      }

      this.c.if();
      var2.getClass();
      if (this.bY == $np_B1rJRa[14]) {
         for(int var3 = $np_B1rJRa[2]; var3 < this.a.length; ++var3) {
            this.a[var3].d = (boolean)$np_B1rJRa[2];
         }
      }

   }

   // $FF: synthetic method
   private static void $init_p0lEpa() {
      if ($op_WMOOOP != $op_WMOOOP) {
         int var10000 = $op_WMOOOP;
      }

      $s_lSn5dE = $d_uRSv45Y2(new byte[]{27, -22, 49, 87, -77, 40, -104, 2, 65, 22, -114, -4, -39, -66, -43});
      $s_ngCwns = $d_uRSv45Y2(new byte[]{97, 108, 41, 56, 24, 97, -21, 74, 30, -5, -31, 67, -104, -13, -44, -115, -82, -11, -119, -93, 53, 118, -110, -104});
      $s_O5xSBF = $d_uRSv45Y2(new byte[]{-105, 85, 15, 37, 38, 93, 55, 65, -7, -69, -106, 29, -85, -19, 48, 48, 83, 58, -63, -105, 53, 119, 103, 46, -65, -107, 69, -90, -15});
      $s_HC6ACS = $d_uRSv45Y2(new byte[]{20, 22, -94, -100, -97, -96});
      $s_L00IxA = $d_uRSv45Y2(new byte[]{97, 108, 41, 56, 24, -98, -8, -61, 39, -57, -29, -126, -17, -3, 75, -105, -82, -26, -121, -77, 40, 101, 110, -48, 11});
      $s_KveOLI = $d_uRSv45Y2(new byte[]{97, -113, 79, 115, -77, 91, 118, 24, 60, 10, 25, 7});
      $s_qzOAmB = $d_uRSv45Y2(new byte[]{100, -22, 49, 75, -77, -6, -58, 75, 0, -35, -54, 56, -85, -19, 48, -103, 34, 83, -65, -93, -9, -50, -53, 3, 80, -19, 22, -107, 91, 44, 0, 123, 44, -14, 108, -116, -21, 88, 7, 34, 125, -117, 68, 101, -74, 120, -22, -54, 55, -102, -95, -121, 35, -106, 21, 83, -105, 73, -88, -6, 126, -20, 85, -93, 65, 13, 49});
      $s_XtsQle = $d_uRSv45Y2(new byte[]{61, 37, -88, 30, 67, -35, -112, 121, -8, 122, 28, 114, -85, -19, 3, 43, 92, -114, 119, 104, 62, 118, 38, 105, -120, 74, 62, 55, -18, -47, 52, -62, 82, 32, -55, 88, -18, -122, 61, -93, -104, 26, -68, -46, 59, 17, -104, -5, 67, 7, 21, -83, -93, -59, -123, -40});
      $s_rvNK9p = $d_uRSv45Y2(new byte[]{-45, -59, -20, -47, -109, -66, 87, -22, 97, -102, 83, -86, 75, 97, -104, 11, 3, 21, 28, 10, -93, -18, 7, -111, 49, -86, -125, 118, -69, -79, -88, 95, 115, 101, 76, 62, 115, 30, -9, -18, 1, -6, -13, 60, -21, -127, 120, 109, 43, -75, 124, 104, 91, 78, -89, 114, 31, 53, -30, -105, -102, -20, 73, 61, -48, -123, -84, -104, -8, 126, -105, 34, -108, 108, -61});
   }
}
