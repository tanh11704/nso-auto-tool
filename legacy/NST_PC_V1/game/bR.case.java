import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public final class bR extends cq implements cb {
   private int fw;
   private int k;
   private String[] be;
   public static String hy;
   private bZ aq;
   // $FF: synthetic field
   private static String $s_eUoTqU;
   private int h;
   private int hD;
   private boolean bc;
   // $FF: synthetic field
   private static String $s_wKB7Gd;
   // $FF: synthetic field
   private static String $s_LYgYLd;
   private int bY;
   // $FF: synthetic field
   private static String $s_2zEzHR;
   // $FF: synthetic field
   private static String $s_EPH2bA;
   // $FF: synthetic field
   private static String $s_9lCDts;
   // $FF: synthetic field
   private static String $s_CgaPAC;
   private int cf;
   private bZ ap;
   private String hx;
   private int cd;
   // $FF: synthetic field
   private static String $s_JtgrBP;
   private cn g;
   private bZ as;
   public static Image h;
   // $FF: synthetic field
   private static String $s_pvwN6y;
   private int bP;
   // $FF: synthetic field
   private static String $s_DhYTr4;
   // $FF: synthetic field
   private static String $s_9kHm1S;
   // $FF: synthetic field
   private static int[] $np_910f3S;
   // $FF: synthetic field
   private static String $s_eA8gzg;
   // $FF: synthetic field
   private static int $op_tisAej;
   private boolean dS;
   private bZ ar;
   private int j;
   // $FF: synthetic field
   private static String $s_chaGHH;
   private cn d;
   private cn e;
   // $FF: synthetic field
   private static String $s_4ahlhV;
   // $FF: synthetic field
   private static String $s_671Bd8;
   private cn f;
   private static bR b;
   private int i;
   // $FF: synthetic field
   private static String $s_GhbyhU;

   public bR() {
      this.bc = (boolean)$np_910f3S[1];
      this.dS = (boolean)$np_910f3S[1];
      this.h = $np_910f3S[6];
      this.i = $np_910f3S[2];
      this.j = $np_910f3S[1];
      this.k = $np_910f3S[7];
      this.hD = $np_910f3S[4];
      this.hx = "";
      b = this;
      this.dS = (boolean)$np_910f3S[1];
      if ((cF.Z = (byte)((int)(System.currentTimeMillis() % 9L))) == $np_910f3S[8] || cF.Z == $np_910f3S[9]) {
         cF.Z = (byte)$np_910f3S[10];
      }

      bP.h((boolean)$np_910f3S[4]);
      bP.bY = $np_910f3S[11];
      if (a.i > $np_910f3S[12]) {
         this.cd = a.k - $np_910f3S[13];
      } else {
         this.cd = a.k - $np_910f3S[14];
      }

      this.fw = $np_910f3S[0];
      this.bY = a.h - $np_910f3S[15];
      if (this.bY < $np_910f3S[16]) {
         this.bY = $np_910f3S[16];
      }

      if (this.bY > $np_910f3S[17]) {
         this.bY = $np_910f3S[17];
      }

      this.bP = a.k - cq.ca - $np_910f3S[8];
      if (a.i <= $np_910f3S[18]) {
         this.bP = $np_910f3S[19];
      }

      this.d = new cn();
      this.d.w = bM.aT;
      this.d.E = a.j - $np_910f3S[19] - $np_910f3S[20];
      this.d.bR = this.bP;
      this.d.a = this.bY;
      this.d.ca = cq.ca + $np_910f3S[2];
      this.d.d = (boolean)$np_910f3S[4];
      this.d.aJ($np_910f3S[21]);
      cn.b = GameMidlet.a;
      cn.b = cj.a;
      this.e = new cn();
      this.e.w = bM.aU;
      this.e.E = a.j - $np_910f3S[19] - $np_910f3S[20];
      this.e.bR = this.bP += $np_910f3S[22];
      this.e.a = this.bY;
      this.e.ca = cq.ca + $np_910f3S[2];
      this.e.d = (boolean)$np_910f3S[1];
      this.e.aJ($np_910f3S[2]);
      this.f = new cn();
      this.f.w = bM.ba;
      this.f.E = a.j - $np_910f3S[19] - $np_910f3S[20];
      this.f.bR = this.bP += $np_910f3S[22];
      this.f.a = this.bY;
      this.f.ca = cq.ca + $np_910f3S[2];
      this.f.d = (boolean)$np_910f3S[1];
      this.f.aJ($np_910f3S[2]);
      this.g = new cn();
      this.g.w = $s_wKB7Gd;
      this.g.E = a.j - $np_910f3S[19] - $np_910f3S[20];
      this.g.bR = this.bP += $np_910f3S[22];
      this.g.a = this.bY;
      this.g.ca = cq.ca + $np_910f3S[2];
      this.g.d = (boolean)$np_910f3S[1];
      this.g.aJ($np_910f3S[21]);
      this.bc = (boolean)$np_910f3S[4];
      if (bW.L != null) {
         if (bW.L.startsWith($s_9lCDts)) {
            this.d.ah("");
            this.e.ah("");
         } else {
            this.d.ah(bW.L);
            this.e.ah(bW.o);
         }
      }

      this.cf = $np_910f3S[1];
      this.ap = new bZ(bM.aS, this, $np_910f3S[23], (Object)null);
      this.aq = new bZ(bM.bb, this, $np_910f3S[24], (Object)null);
      this.ar = new bZ(bM.bd, this, $np_910f3S[25], (Object)null);
      new bZ(bM.be, this, $np_910f3S[26], (Object)null);
      if (!this.dS) {
         super.ay = this.as = new bZ(bM.be, this, $np_910f3S[3], (Object)null);
      } else {
         super.ay = this.as = new bZ(bM.bw, this, $np_910f3S[5], (Object)null);
      }

      if (a.f && a.h >= $np_910f3S[27]) {
         super.az = null;
         super.aw = this.ap;
      } else {
         super.az = this.ap;
         super.aw = this.d.ax;
      }
   }

   static {
      $init_fbHPtJ();
      $npi_KKubeH();
      hy = $s_GhbyhU;
   }

   public final void bN() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      if (bG.f($s_JtgrBP) == null) {
         bG.e($s_JtgrBP, bW.u());
      }

      this.fw = $np_910f3S[0];
      this.dS = (boolean)$np_910f3S[1];
      bP.bZ = a.i;
      if (a.z == $np_910f3S[2]) {
         a.b($np_910f3S[1]);
      } else {
         a.b(cF.Z);
      }

      super.bN();
      if (bP.b != null) {
         bP.b = null;
      }

      if (a.a != null) {
         a.a = new ci();
      }

      a.c = (boolean)$np_910f3S[1];
      super.ay = this.as = new bZ(bM.be, this, $np_910f3S[3], (Object)null);
      bP.I.removeAllElements();
   }

   public final void a(aL var1) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      var1.u($np_910f3S[1]);
      var1.f($np_910f3S[1], $np_910f3S[1], a.h, a.i);
      int var2 = this.d.bR - $np_910f3S[29];
      if (a.i <= $np_910f3S[30]) {
         var2 += 5;
      }

      if (a.a == null) {
         if (this.dS) {
            aF.a(a.j - $np_910f3S[31], this.d.bR - $np_910f3S[32], $np_910f3S[33], $np_910f3S[34], var1);
         } else {
            aF.a(a.j - $np_910f3S[31], this.d.bR - $np_910f3S[32], $np_910f3S[33], $np_910f3S[35], var1);
         }

         if (a.i > $np_910f3S[18] && h != null) {
            var1.a(h, a.j, var2 - $np_910f3S[2], $np_910f3S[21]);
         }

         this.d.at(var1);
         this.e.at(var1);
         if (this.dS) {
            this.f.at(var1);
            this.g.at(var1);
         }

         var1.g($np_910f3S[1], $np_910f3S[1], a.h, a.i);
         if (a.h > $np_910f3S[12]) {
            if (this.d.w().equals("")) {
               if (!this.d.d) {
                  aK.e.a(var1, bM.aT, this.d.E + $np_910f3S[8], this.d.bR + $np_910f3S[36], $np_910f3S[1]);
               } else {
                  aK.k.a(var1, bM.aT, this.d.E + $np_910f3S[8], this.d.bR + $np_910f3S[36], $np_910f3S[1]);
               }
            }

            if (this.e.w().equals("")) {
               if (!this.e.d) {
                  aK.e.a(var1, bM.aU, this.e.E + $np_910f3S[8], this.e.bR + $np_910f3S[36], $np_910f3S[1]);
               } else {
                  aK.k.a(var1, bM.aU, this.e.E + $np_910f3S[8], this.e.bR + $np_910f3S[36], $np_910f3S[1]);
               }
            }

            if (this.dS) {
               if (this.f.w().equals("")) {
                  if (!this.f.d) {
                     aK.e.a(var1, bM.aV, this.f.E + $np_910f3S[8], this.f.bR + $np_910f3S[36], $np_910f3S[1]);
                     aK.e.a(var1, bM.aU, this.f.E + $np_910f3S[37], this.f.bR + $np_910f3S[36], $np_910f3S[1]);
                  } else {
                     aK.k.a(var1, bM.aV, this.f.E + $np_910f3S[8], this.f.bR + $np_910f3S[36], $np_910f3S[1]);
                     aK.k.a(var1, bM.aU, this.f.E + $np_910f3S[37], this.f.bR + $np_910f3S[36], $np_910f3S[1]);
                  }
               }

               if (this.g.w().equals("")) {
                  if (!this.g.d) {
                     aK.e.a(var1, $s_pvwN6y, this.g.E + $np_910f3S[8], this.g.bR + $np_910f3S[8], $np_910f3S[1]);
                  } else {
                     aK.k.a(var1, $s_pvwN6y, this.g.E + $np_910f3S[8], this.g.bR + $np_910f3S[8], $np_910f3S[1]);
                  }
               }
            }
         } else {
            if (this.d.w().equals("")) {
               aK.e.a(var1, bM.aW, this.d.E - $np_910f3S[22], this.d.bR + $np_910f3S[36], $np_910f3S[1]);
            }

            if (this.e.w().equals("")) {
               aK.e.a(var1, bM.aX, this.e.E - $np_910f3S[22], this.e.bR + $np_910f3S[36], $np_910f3S[1]);
            }

            if (this.dS) {
               aK.e.a(var1, bM.aY, this.f.E - $np_910f3S[22], this.f.bR - $np_910f3S[4], $np_910f3S[1]);
               aK.e.a(var1, bM.aX, this.f.E - $np_910f3S[22], this.f.bR + $np_910f3S[38], $np_910f3S[1]);
               aK.e.a(var1, $s_pvwN6y, this.g.E - $np_910f3S[22], this.g.bR + $np_910f3S[8], $np_910f3S[1]);
            }
         }
      } else if (this.be != null) {
         for(int var3 = $np_910f3S[1]; var3 < this.be.length; ++var3) {
            aK.i.a(var1, this.be[var3], a.h / $np_910f3S[2], this.d.bR - $np_910f3S[32] + var3 * $np_910f3S[39], $np_910f3S[2], aK.k);
         }
      }

      aK.k.a(var1, $s_2zEzHR, a.h - $np_910f3S[8], $np_910f3S[8], $np_910f3S[4]);
      super.a(var1);
   }

   // $FF: synthetic method
   private static void $init_fbHPtJ() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      $s_JtgrBP = $d_Fg5w2s87(new byte[]{121, -60, 51, -121, 111, -95, -28, -61});
      $s_eUoTqU = $d_Fg5w2s87(new byte[]{83, 68, -2, -54, 85, -74, 116});
      $s_wKB7Gd = $d_Fg5w2s87(new byte[]{78, -80, 36, -116, 98, -25, -85, -45, -100, -115, 124, -35, 95, -67, -117, -115, 58, -66, 44, 65, 87, 99, 121});
      $s_9lCDts = $d_Fg5w2s87(new byte[]{127, -80, 53, -104, 107, -86, -39, 29});
      $s_671Bd8 = $d_Fg5w2s87(new byte[]{114, -74, 10, -77, 12, -53, -27, 20});
      $s_pvwN6y = $d_Fg5w2s87(new byte[]{78, -80, 36, -116, 98, -25, 75, -45, -100, -115, 124, -35, 95, -67, -117, -115, 58, -66, 44, 65, 87, -85, -103});
      $s_2zEzHR = $d_Fg5w2s87(new byte[]{-71, -15, 120, 81, 45, 76, -4});
      $s_EPH2bA = $d_Fg5w2s87(new byte[]{115, -73, 57, -109, 20, -25, -113, 92, 46, -88, 54, -48, 81, -8, -17, 107, -92, 111, -125, 73, 80, 26, -70});
      $s_9kHm1S = $d_Fg5w2s87(new byte[]{119, -78, 58, -86, 108, -43, 78, 90, 46, -65, 0, -12});
      $s_DhYTr4 = $d_Fg5w2s87(new byte[]{-72, -38, 114, -70, 101, -34, 81, 85, -16});
      $s_eA8gzg = $d_Fg5w2s87(new byte[]{76, -45, 23, -74, 124, -22});
      $s_LYgYLd = $d_Fg5w2s87(new byte[]{73, 68, -1, -60, 96, 20, 91, 90, -109, 106, 63, 17, 84, -11, 104, -92, -26, 99, -107, 120, 81, -123, 1, 46, 56, -97, 111, 102, -121, 109, -37, 37, 11, -57, 116, -28, 115, 45, -20, -11, 13, -102, -13, 68, -121, 18, 19, -117, 8, 52, 110, 68, -82, 40, -95, -126, 37, 29, -49, -58, -1, -65, 126, -54, 44, -4, -58, -99, 46, -44, -104, 19, 95, -67, 74, 81, 26, 58, -63, 113, 18, 19, 1, 20, -28, -123, 65, 34, 58, -51, -42, -76, 98, -83, -126, 98, 10, -115, 12, -72, 30, -61, 54, 59, 89, -119, 95, 87, -125, 41, 7, 9, 90, -35, 32, 103, -18, 19, -26, -125, -17, 53, -77, -66, -108});
      $s_4ahlhV = $d_Fg5w2s87(new byte[]{115, -73, 57, -109, 20, -25, -113, 86, 53, -24, 10, -40, 84, -13, -24, 111, -72, 107, -62, 66, 82, -74, 20, 44, 56, -115, -36, 49, -27, 34, -59, 46, -50, 11, -45, 115, -122, 4, 31, -12, 72, -52, -5, 124, -20, 22, 21, -50, -35, -73, -94, 16, -4, 41, -69, -57, -107, 58, 79, -98, -63, -50, 106});
      $s_chaGHH = $d_Fg5w2s87(new byte[]{73, 68, -1, -60, 96, 20, 91, -15, -28, -6, 11, -20, -89, 64, -40, 104, 123, 101, -40, 70, 73, -8, -50, 47, -26, 100, 27, 61, 22, 32, -33, -83, 97, -36, -104, -93, -125, 124, -101, 38, 75, -61, -3, 86, -6});
      $s_GhbyhU = $d_Fg5w2s87(new byte[]{-70, -15, 119, -67, -75});
      $s_CgaPAC = $d_Fg5w2s87(new byte[]{-56, 98, -122, 34, -101, 119, 59, -68, 89, 26, -100, 113, -58, -99, 71, 28, 91, -13, -70, -10, 121, 100, -82, 66, 6, 42, 76, 19, -63, -120, -74, -113, 100, -58, 34, -58, 127, -37, -97, 81, -8, 63, 125, 30, -50, 125, -89, -70, -2, 83, -43, -45, 72, -60, 14, -94, -27, -118, -20, 1, -78, 45, -41, -22, -120, -37, 5, 35, -98, 4, 62, -14, -103, 29, -36, 49, -122, -1, 7, -38, -101, 117, -6, 115, -82, 36, 40, -103, 73, -22, -116, -81, 86, -115, 55, 10, 127, -61, -91, 67, 53, 84, -98, 82, 116, 58, 124, -111, 1, -67, 103, 115, 120, 35, -107, -109, 23, -53, -39, 98, 41, 83, 97, 63, 22, 109, -98, 111, -97, -93, -59, -28, -98, -76, 126, -78, -15, -102, 28, -15, -101, 29, -57, -102, -104, -33, 53, 51, 110, 25, 46, -62, -119, -69, -52, 33, -74, 11, 1, -54, -85, 3, -89, -103, -66, 20, -34, 72, -71, -6, -68, 90, -26, -3, 39, 12, 123, -45, 85, 64, -50, 68, -114, 40, 105, 10, 108, -119, -42, -83, 62, 65, 75, -29, -86, -100, 30, 116, -41, 72, 25, 90, 81, 126, 84, 93, -121, 95, 88, -28, -11, -13, 51, -22, -106, -126, -55, 119, 78, 56, 118, 13, -34, -39, -21, 67, 7, -123, 12, -44, 30, -35, 55, -38, -4, 17, -107, -5, 8, -6, -69, -31, 92, 19, -114, -10, -102, -30, -87, 44, -18, -100, -106, -24, 5, -17, 46, 35, 70, 113, -101, -98, 123, 96});
   }

   // $FF: synthetic method
   private static String $d_Fg5w2s87(byte[] var0) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-56, 91, 4, 67, 105, -42, -93, 0, 7, 107, 117, 54, 90, 19, 39, -125};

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

   public final void b() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      super.b();
   }

   public final void j(boolean var1) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      this.dS = (boolean)$np_910f3S[4];
      this.fw = $np_910f3S[0];
      bP.bZ = a.i;
      if (a.z == $np_910f3S[2]) {
         a.b($np_910f3S[1]);
      } else {
         a.b(cF.Z);
      }

      super.bN();
      if (bP.b != null) {
         bP.b = null;
      }

      if (a.a != null) {
         a.a = new ci();
      }

      a.c = (boolean)$np_910f3S[1];
      super.ay = this.as = new bZ($s_eUoTqU, this, $np_910f3S[5], (Object)null);
   }

   public final void dI() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      if (a.a[$np_910f3S[2]]) {
         this.cf -= $np_910f3S[4];
         if (this.cf < 0) {
            this.cf = $np_910f3S[21];
         }
      } else if (a.a[$np_910f3S[40]]) {
         this.cf += $np_910f3S[4];
         if (this.cf > $np_910f3S[21]) {
            this.cf = $np_910f3S[1];
         }
      }

      if (a.a[$np_910f3S[2]] || a.a[$np_910f3S[40]]) {
         a.h();
         if (this.cf == $np_910f3S[4]) {
            this.d.d = (boolean)$np_910f3S[1];
            this.e.d = (boolean)$np_910f3S[4];
            this.f.d = (boolean)$np_910f3S[1];
            this.g.d = (boolean)$np_910f3S[1];
            super.aw = this.e.ax;
         } else if (this.cf == 0) {
            this.d.d = (boolean)$np_910f3S[4];
            this.e.d = (boolean)$np_910f3S[1];
            this.f.d = (boolean)$np_910f3S[1];
            this.g.d = (boolean)$np_910f3S[1];
            super.aw = this.d.ax;
         } else {
            this.d.d = (boolean)$np_910f3S[1];
            this.e.d = (boolean)$np_910f3S[1];
            if (this.dS) {
               if (this.cf == $np_910f3S[2]) {
                  this.f.d = (boolean)$np_910f3S[4];
                  this.g.d = (boolean)$np_910f3S[1];
                  super.aw = this.f.ax;
               } else if (this.cf == $np_910f3S[21]) {
                  this.g.d = (boolean)$np_910f3S[4];
                  this.f.d = (boolean)$np_910f3S[1];
                  super.aw = this.g.ax;
               }
            }
         }
      }

      if (a.n) {
         if (a.b(this.d.E, this.d.bR, this.d.a, this.d.ca)) {
            this.cf = $np_910f3S[1];
         } else if (a.b(this.e.E, this.e.bR, this.e.a, this.e.ca)) {
            this.cf = $np_910f3S[4];
         } else {
            if (this.dS) {
               if (a.b(this.f.E, this.f.bR, this.f.a, this.f.ca)) {
                  this.cf = $np_910f3S[2];
               } else if (a.b(this.g.E, this.g.bR, this.g.a, this.g.ca)) {
                  this.cf = $np_910f3S[21];
               }
            } else if (a.b(this.d.E - $np_910f3S[19], a.k + $np_910f3S[28], $np_910f3S[13], $np_910f3S[19])) {
               this.bc = (boolean)(!this.bc ? $np_910f3S[4] : $np_910f3S[1]);
            }

            this.cf = $np_910f3S[2];
         }
      }

      super.dI();
      a.h();
   }

   public final void dH() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      if ((bP.bY += $np_910f3S[4]) > a.h * $np_910f3S[21] + $np_910f3S[11]) {
         bP.bY = $np_910f3S[11];
      }

      this.d.il();
      this.e.il();
      if (this.dS) {
         this.f.il();
         this.g.il();
      }

      if (this.cd != this.fw) {
         this.fw += this.cd - this.fw >> $np_910f3S[4];
      }

      if (a.f) {
         super.az = null;
         if (this.dS) {
            super.aw = this.ar;
         } else {
            super.aw = this.ap;
         }
      } else if (this.dS) {
         super.az = this.ar;
      } else if (this.cf == $np_910f3S[2]) {
         super.az = this.aq;
         if (this.bc) {
            super.az.u = bM.bc;
         } else {
            super.az.u = bM.bb;
         }
      } else {
         super.az = this.ap;
      }

      if (this.j >= 0) {
         this.k += this.hD * this.j;
         this.j += this.hD * this.i;
         if (this.j <= 0) {
            this.hD = -this.hD;
         }

         if (this.k > 0) {
            this.hD = -this.hD;
            this.j -= $np_910f3S[2] * this.i;
         }
      }

      if (this.h >= 0 && a.f % $np_910f3S[11] == 0) {
         this.h += $np_910f3S[4];
         if (this.h >= bM.o.length) {
            this.h = $np_910f3S[1];
         }

         this.be = aK.i.a(bM.o[this.h], a.h - $np_910f3S[28]);
      }

   }

   private static void k(boolean var0) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      a.c = var0;
      bG.c($s_671Bd8, var0 ? $np_910f3S[4] : $np_910f3S[2]);
   }

   private void af(String var1) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      GameMidlet.a = GameMidlet.b[$np_910f3S[1]];
      a.d(bM.bC);
      a.a($np_910f3S[21]);
      a.d(bM.bD);
      bK.a().cZ();
      bK.a().c(var1, this.e.w(), this.g.w());
   }

   // $FF: synthetic method
   private static void $npi_KKubeH() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      String var0 = $s_CgaPAC;
      int var1 = var0.length() / 4;
      $np_910f3S = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_910f3S[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(int var1, Object var2) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      switch (var1) {
         case 1002:
            this.dS = (boolean)$np_910f3S[4];
            this.f.d = (boolean)$np_910f3S[1];
            this.g.d = (boolean)$np_910f3S[1];
            this.e.d = (boolean)$np_910f3S[1];
            this.d.d = (boolean)$np_910f3S[4];
            super.aw = this.d.ax;
            super.ay = new bZ(bM.bw, this, $np_910f3S[41], (Object)null);
            return;
         case 1003:
            try {
               GameMidlet.a.platformRequest($s_EPH2bA);
               return;
            } catch (Exception var6) {
               var6.printStackTrace();
               return;
            }
         case 1004:
            cu var4 = new cu();
            int var7 = bG.f($s_9kHm1S);
            if (!a.f) {
               if (var7 == $np_910f3S[4]) {
                  var4.addElement(new bZ(bM.bf, this, $np_910f3S[42], (Object)null));
               } else {
                  var4.addElement(new bZ(bM.bg, this, $np_910f3S[43], (Object)null));
               }
            }

            var4.addElement(new bZ(bM.Z, this, $np_910f3S[44], (Object)null));
            if (a.a == this) {
               var4.addElement(new bZ(bM.aa, this, $np_910f3S[45], (Object)null));
            }

            a.a.b(var4);
            return;
         case 1005:
            a.a(bM.bn, new bZ($s_DhYTr4, this, $np_910f3S[46], (Object)null), new bZ($s_eA8gzg, this, $np_910f3S[47], (Object)null));
            return;
         case 1006:
            a.a(bM.ab, new bZ(bM.bv, this, $np_910f3S[48], (Object)null), new bZ(bM.aP, a.a(), $np_910f3S[49], (Object)null));
            return;
         case 1009:
            bG.cX();
            return;
         case 2000:
            if (!this.d.w().equals("") && !this.e.w().equals("")) {
               bW.v = this.d.w();
               bW.w = this.e.w();
            }

            a.a.bN();
            return;
         case 2001:
            if (this.bc) {
               this.bc = (boolean)$np_910f3S[1];
               return;
            }

            this.bc = (boolean)$np_910f3S[4];
            return;
         case 2002:
            if (this.d.w().equals("")) {
               a.c(bM.bh);
               return;
            } else {
               char[] var8 = this.d.w().toCharArray();

               for(int var3 = $np_910f3S[1]; var3 < var8.length; ++var3) {
                  if (!cn.a(var8[var3])) {
                     a.c(bM.bi);
                     return;
                  }
               }

               if (this.e.w().equals("")) {
                  a.c(bM.bj);
                  return;
               } else if (this.f.w().equals("")) {
                  a.c(bM.bk);
                  return;
               } else {
                  this.f.w().equals("");
                  if (this.d.w().length() < $np_910f3S[8]) {
                     a.c(bM.bl);
                     return;
                  } else if (!this.e.w().equals(this.f.w())) {
                     a.c(bM.bm);
                     return;
                  } else {
                     if (!this.g.w().equals("")) {
                        a.a.a(bM.q[$np_910f3S[1]] + " " + this.d.w() + ", " + bM.q[$np_910f3S[4]], new bZ(bM.bv, this, $np_910f3S[50], (Object)null), (bZ)null, new bZ(bM.aP, a.a, $np_910f3S[49], (Object)null));
                        a.a = a.a;
                        return;
                     }

                     a.a($s_LYgYLd, new bZ(bM.at, this, $np_910f3S[51], (Object)null), new bZ(bM.aP, a.a, $np_910f3S[49], (Object)null));
                     return;
                  }
               }
            }
         case 2003:
            GameMidlet.a($s_4ahlhV);
            return;
         case 2004:
            a.a.a(bM.dS, new bZ(bM.aS, this, $np_910f3S[52], (Object)null), $np_910f3S[1]);
            return;
         case 2005:
            a.a($s_chaGHH, new bZ(bM.aS, this, $np_910f3S[53], (Object)null), new bZ(bM.aP, a.a, $np_910f3S[49], (Object)null));
            return;
         case 3000:
            k((boolean)$np_910f3S[1]);
            a.k();
            return;
         case 3001:
            k((boolean)$np_910f3S[4]);
            a.k();
            return;
         case 4000:
            this.af(this.d.w());
            return;
         case 4001:
            this.af(this.d.w());
            return;
         case 10021:
            this.dS = (boolean)$np_910f3S[1];
            this.f.d = (boolean)$np_910f3S[1];
            this.e.d = (boolean)$np_910f3S[1];
            this.d.d = (boolean)$np_910f3S[4];
            super.aw = this.d.ax;
            super.ay = this.as;
            return;
         case 10041:
            bG.c($s_9kHm1S, $np_910f3S[1]);
            a.a(bM.aZ, $np_910f3S[54], (Object)null);
            return;
         case 10042:
            bG.c($s_9kHm1S, $np_910f3S[4]);
            a.a(bM.aZ, $np_910f3S[54], (Object)null);
            return;
         case 10061:
            a.k();
            bQ.aE($np_910f3S[6]);
            GameMidlet.a.notifyDestroyed();
            return;
         case 20041:
            this.hx = a.a.a.w().toString();
            a.k();
            if (this.hx.equals("")) {
               a.c(bM.bh);
               return;
            }

            a.a(bM.bo, new bZ(bM.aC, this, $np_910f3S[55], (Object)null), new bZ(bM.aP, this, $np_910f3S[56], (Object)null));
            return;
         case 20051:
            bP.a().bN();
            return;
         case 20052:
            GameMidlet.a($s_4ahlhV);
            return;
         case 200421:
            a.k();
            String var5 = this.hx;
            GameMidlet.a = GameMidlet.b[$np_910f3S[1]];
            a.d(bM.bC);
            a.a($np_910f3S[4]);
            a.d(bM.W);
            bK.a().I(var5);
            return;
         case 200422:
            a.c(bM.a(bM.fO, this.hx));
            return;
         default:
      }
   }

   public final void a(int var1) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      if (this.d.d) {
         this.d.m(var1);
      } else if (this.e.d) {
         this.e.m(var1);
      } else if (this.dS && this.f.d) {
         this.f.m(var1);
      } else if (this.dS && this.g.d) {
         this.g.m(var1);
      }

      super.a(var1);
   }

   public static bR a() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      return b;
   }
}
