import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public final class bR extends cq implements cb {
   // $FF: synthetic field
   private static String $s_chaGHH;
   private bZ ap;
   // $FF: synthetic field
   private static String $s_GhbyhU;
   private int k;
   private bZ as;
   private int hD;
   // $FF: synthetic field
   private static int[] $np_910f3S;
   private int bP;
   private int cf;
   private int j;
   private int i;
   // $FF: synthetic field
   private static String $s_9lCDts;
   // $FF: synthetic field
   private static String $s_eUoTqU;
   // $FF: synthetic field
   private static int $op_tisAej;
   private bZ aq;
   private int fw;
   // $FF: synthetic field
   private static String $s_wKB7Gd;
   private int cd;
   private static bR b;
   // $FF: synthetic field
   private static String $s_LYgYLd;
   public static Image h;
   // $FF: synthetic field
   private static String $s_JtgrBP;
   // $FF: synthetic field
   private static String $s_9kHm1S;
   private int bY;
   // $FF: synthetic field
   private static String $s_671Bd8;
   // $FF: synthetic field
   private static String $s_CgaPAC;
   private int h;
   // $FF: synthetic field
   private static String $s_2zEzHR;
   // $FF: synthetic field
   private static String $s_DhYTr4;
   private String hx;
   public static String hy;
   // $FF: synthetic field
   private static String $s_4ahlhV;
   // $FF: synthetic field
   private static String $s_eA8gzg;
   private cn d;
   // $FF: synthetic field
   private static String $s_EPH2bA;
   private cn e;
   private cn f;
   private bZ ar;
   // $FF: synthetic field
   private static String $s_pvwN6y;
   private cn g;
   private boolean dS;
   private String[] bd;
   private boolean bc;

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

   private static void k(boolean var0) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      a.c = var0;
      bG.c($s_671Bd8, var0 ? $np_910f3S[4] : $np_910f3S[2]);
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
         if (this.h >= bM.n.length) {
            this.h = $np_910f3S[1];
         }

         this.bd = aK.i.a(bM.n[this.h], a.h - $np_910f3S[28]);
      }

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

   // $FF: synthetic method
   private static void $init_fbHPtJ() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      $s_JtgrBP = $d_Fg5w2s87(new byte[]{70, -88, 83, -100, -35, -83, -28, -61});
      $s_eUoTqU = $d_Fg5w2s87(new byte[]{60, 40, -18, 95, -57, -74, 116});
      $s_wKB7Gd = $d_Fg5w2s87(new byte[]{49, -92, 64, -103, -38, -17, -94, 65, -18, 66, 121, 51, 89, 54, 61, 75, 5, -122, -8, -74, -27, 99, 121});
      $s_9lCDts = $d_Fg5w2s87(new byte[]{64, -92, 81, 109, -63, -94, -39, 29});
      $s_671Bd8 = $d_Fg5w2s87(new byte[]{93, -98, 122, -128, -96, -125, -27, 20});
      $s_pvwN6y = $d_Fg5w2s87(new byte[]{49, -92, 64, -103, -38, -17, 66, 65, -18, 66, 121, 51, 89, 54, 61, 75, 5, -122, -8, -74, -27, -85, -103});
      $s_2zEzHR = $d_Fg5w2s87(new byte[]{6, -27, -108, -90, -97, 76, -4});
      $s_EPH2bA = $d_Fg5w2s87(new byte[]{92, -97, 85, 96, -120, -17, -122, -44, -68, 101, 15, 54, 79, 117, -103, 109, -117, 119, 99, -66, -20, 26, -70});
      $s_9kHm1S = $d_Fg5w2s87(new byte[]{88, -102, 42, -65, -64, -79, 71, -50, -68, 112, 0, -12});
      $s_DhYTr4 = $d_Fg5w2s87(new byte[]{7, -62, -110, -113, -41, -74, 76, 85, -16});
      $s_eA8gzg = $d_Fg5w2s87(new byte[]{51, -69, 119, -125, 124, -22});
      $s_LYgYLd = $d_Fg5w2s87(new byte[]{54, 40, -17, 81, -36, -16, -78, -50, 25, -93, 54, 119, 84, 126, 30, 32, 73, 75, 113, 109, -21, -31, 28, -70, 50, 80, 102, 12, -63, -26, -83, 35, -76, -17, -112, -15, -23, -39, -23, 111, 31, 83, -14, -86, -63, -97, 117, 13, 55, 88, 126, -15, -2, 68, -68, 22, -89, -46, -58, -84, -71, -56, 8, 74, 19, -32, -90, 106, -98, 48, 117, -127, 45, 114, 75, 55, 22, -73, -121, -9, 93, -5, 109, 1, 120, 97, 92, -74, -80, 2, -49, -38, 126, 38, -28, 98, 53, -79, -8, 77, 78, -53, 47, -87, 83, 70, 86, 61, -3, 66, 65, 15, 101, -31, -52, -100, -66, 27, -1, 17, -99, -6, -78, -66, -108});
      $s_4ahlhV = $d_Fg5w2s87(new byte[]{92, -97, 85, 96, -120, -17, -122, -62, -73, 37, 11, 14, 84, 124, -98, 105, -121, 115, -94, -73, -22, -66, 17, -92, 50, 66, -39, -41, 99, -81, -93, 38, -15, 51, 51, -128, 54, 0, 54, 108, -62, 1, -6, -110, -20, -109, 115, -58, 98, -33, -62, 5, 80, 69, -78, 93, 23, -13, 70, 116, -33, -50, 106});
      $s_chaGHH = $d_Fg5w2s87(new byte[]{54, 40, -17, 81, -36, -16, -78, 35, -26, 51, 10, 2, -31, -83, -18, 108, -60, 73, -76, -77, -29, -12, -89, -91, 100, -87, 26, -45, 82, -83, -87, -85, 46, -64, -12, 48, 57, 8, -78, -78, -63, 12, -8, 86, -6});
      $s_GhbyhU = $d_Fg5w2s87(new byte[]{5, -27, -105, -67, -75});
      $s_CgaPAC = $d_Fg5w2s87(new byte[]{-73, 74, -26, 55, 49, 31, 18, -12, 83, -45, -103, -105, -62, 22, 1, -40, 36, -37, 74, -29, -45, -128, -121, 22, 4, -29, 73, -7, -97, 5, -16, 73, 43, -18, 66, -45, -19, -77, -74, -125, 114, -16, 120, 116, -118, -10, -31, 122, -127, 123, 49, 64, -28, 32, 39, -10, -25, 67, -23, -25, -50, -90, -111, 42, -9, -61, -31, -80, 14, 64, 23, -90, -109, -46, -39, -41, -126, 72, 65, 26, -28, 89, 10, -32, 62, -64, 5, -53, 67, 35, -119, -59, 18, 6, 113, -54, 0, -21, 65, -48, -89, -80, -73, 6, 118, -13, 121, 119, 127, 54, 33, -75, 7, -53, 113, 0, -91, -93, -44, 54, 35, -100, 100, 85, 18, -26, -88, -87, -32, -117, 33, 113, 14, 80, 87, -26, -5, 83, 25, 23, 21, -106, -127, 90, -25, 39, -47, -96, -2, 85, 7, -106, -125, 116, -55, -57, -78, -124, 103, 10, -44, 43, -57, 46, 46, -16, -9, -104, -77, 51, -71, -80, -30, 118, 97, -120, 4, -5, -79, -11, 94, -96, -89, 120, 99, -61, 105, -97, -46, 38, 72, -57, 52, -53, 90, 105, -114, -112, -50, -40, 19, -109, 84, 20, -44, -42, -63, -103, 39, -56, 17, 96, -119, -126, -113, -42, -61, -72, 71, 78, 114, -122, -88, 31, -108, 107, -25, -110, -96, 48, 55, -105, -75, 19, -7, -9, -45, 116, 126, 58, -60, -11, 40, -128, 30, -66, -109, -74, -93, -31, -25, -14, -110, 101, 35, 41, -111, 11, -90, -58, 49, 118, 123, 96});
   }

   // $FF: synthetic method
   private static String $d_Fg5w2s87(byte[] var0) {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-32, 113, -54, 20, -34, -120, 25, -29, -61, 108, 119, -8, -67, -128, 63, -92};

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

   public static bR a() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      return b;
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
                        a.a.a(bM.p[$np_910f3S[1]] + " " + this.d.w() + ", " + bM.p[$np_910f3S[4]], new bZ(bM.bv, this, $np_910f3S[50], (Object)null), (bZ)null, new bZ(bM.aP, a.a, $np_910f3S[49], (Object)null));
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

   public final void b() {
      if ($op_tisAej != $op_tisAej) {
         int var10000 = $op_tisAej;
      }

      super.b();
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
      } else if (this.bd != null) {
         for(int var3 = $np_910f3S[1]; var3 < this.bd.length; ++var3) {
            aK.i.a(var1, this.bd[var3], a.h / $np_910f3S[2], this.d.bR - $np_910f3S[32] + var3 * $np_910f3S[39], $np_910f3S[2], aK.k);
         }
      }

      aK.k.a(var1, $s_2zEzHR, a.h - $np_910f3S[8], $np_910f3S[8], $np_910f3S[4]);
      super.a(var1);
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
}
