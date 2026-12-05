import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public final class bQ extends cp implements ca {
   private bY ap;
   // $FF: synthetic field
   private static int $op_SDnkRc;
   // $FF: synthetic field
   private static String $s_Q9Jp4g;
   // $FF: synthetic field
   private static String $s_JLujV5;
   // $FF: synthetic field
   private static String $s_TeXnUI;
   private int h;
   private int j;
   // $FF: synthetic field
   private static String $s_f5C7wj;
   // $FF: synthetic field
   private static String $s_Zxlonw;
   private cm f;
   // $FF: synthetic field
   private static String $s_IFPrXW;
   private boolean dU;
   // $FF: synthetic field
   private static String $s_JCQogL;
   private bY as;
   // $FF: synthetic field
   private static String $s_CkkNUH;
   // $FF: synthetic field
   private static String $s_iBI4jU;
   private int i;
   private String hx;
   public static Image h;
   // $FF: synthetic field
   private static String $s_POOEnp;
   // $FF: synthetic field
   private static String $s_MXbSTX;
   private bY aq;
   private int k;
   private int cd;
   // $FF: synthetic field
   private static String $s_hNxlDY;
   // $FF: synthetic field
   private static String $s_AkzGyX;
   private int hD;
   private cm e;
   private int bP;
   private int cf;
   private String[] be;
   // $FF: synthetic field
   private static int[] $np_OeW58L;
   private int fw;
   // $FF: synthetic field
   private static String $s_2QoONU;
   private cm d;
   private int bY;
   // $FF: synthetic field
   private static String $s_04MVrB;
   private bY ar;
   public static String hy;
   private static bQ b;
   private cm g;
   // $FF: synthetic field
   private static String $s_dFDeEv;
   private boolean be;

   public bQ() {
      this.be = (boolean)$np_OeW58L[1];
      this.dU = (boolean)$np_OeW58L[1];
      this.h = $np_OeW58L[6];
      this.i = $np_OeW58L[2];
      this.j = $np_OeW58L[1];
      this.k = $np_OeW58L[7];
      this.hD = $np_OeW58L[4];
      this.hx = "";
      b = this;
      this.dU = (boolean)$np_OeW58L[1];
      if ((cE.Z = (byte)((int)(System.currentTimeMillis() % 9L))) == $np_OeW58L[8] || cE.Z == $np_OeW58L[9]) {
         cE.Z = (byte)$np_OeW58L[10];
      }

      bO.h((boolean)$np_OeW58L[4]);
      bO.bY = $np_OeW58L[11];
      if (a.i > $np_OeW58L[12]) {
         this.cd = a.k - $np_OeW58L[13];
      } else {
         this.cd = a.k - $np_OeW58L[14];
      }

      this.fw = $np_OeW58L[0];
      this.bY = a.h - $np_OeW58L[15];
      if (this.bY < $np_OeW58L[16]) {
         this.bY = $np_OeW58L[16];
      }

      if (this.bY > $np_OeW58L[17]) {
         this.bY = $np_OeW58L[17];
      }

      this.bP = a.k - cp.ca - $np_OeW58L[8];
      if (a.i <= $np_OeW58L[18]) {
         this.bP = $np_OeW58L[19];
      }

      this.d = new cm();
      this.d.w = bL.aT;
      this.d.E = a.j - $np_OeW58L[19] - $np_OeW58L[20];
      this.d.bR = this.bP;
      this.d.a = this.bY;
      this.d.ca = cp.ca + $np_OeW58L[2];
      this.d.d = (boolean)$np_OeW58L[4];
      this.d.aK($np_OeW58L[21]);
      cm.b = GameMidlet.a;
      cm.b = ci.a;
      this.e = new cm();
      this.e.w = bL.aU;
      this.e.E = a.j - $np_OeW58L[19] - $np_OeW58L[20];
      this.e.bR = this.bP += $np_OeW58L[22];
      this.e.a = this.bY;
      this.e.ca = cp.ca + $np_OeW58L[2];
      this.e.d = (boolean)$np_OeW58L[1];
      this.e.aK($np_OeW58L[2]);
      this.f = new cm();
      this.f.w = bL.ba;
      this.f.E = a.j - $np_OeW58L[19] - $np_OeW58L[20];
      this.f.bR = this.bP += $np_OeW58L[22];
      this.f.a = this.bY;
      this.f.ca = cp.ca + $np_OeW58L[2];
      this.f.d = (boolean)$np_OeW58L[1];
      this.f.aK($np_OeW58L[2]);
      this.g = new cm();
      this.g.w = $s_dFDeEv;
      this.g.E = a.j - $np_OeW58L[19] - $np_OeW58L[20];
      this.g.bR = this.bP += $np_OeW58L[22];
      this.g.a = this.bY;
      this.g.ca = cp.ca + $np_OeW58L[2];
      this.g.d = (boolean)$np_OeW58L[1];
      this.g.aK($np_OeW58L[21]);
      this.be = (boolean)$np_OeW58L[4];
      if (bV.L != null) {
         if (bV.L.startsWith($s_2QoONU)) {
            this.d.ah("");
            this.e.ah("");
         } else {
            this.d.ah(bV.L);
            this.e.ah(bV.o);
         }
      }

      this.cf = $np_OeW58L[1];
      this.ap = new bY(bL.aS, this, $np_OeW58L[23], (Object)null);
      this.aq = new bY(bL.bb, this, $np_OeW58L[24], (Object)null);
      this.ar = new bY(bL.bd, this, $np_OeW58L[25], (Object)null);
      new bY(bL.be, this, $np_OeW58L[26], (Object)null);
      if (!this.dU) {
         super.ay = this.as = new bY(bL.be, this, $np_OeW58L[3], (Object)null);
      } else {
         super.ay = this.as = new bY(bL.bw, this, $np_OeW58L[5], (Object)null);
      }

      if (a.f && a.h >= $np_OeW58L[27]) {
         super.az = null;
         super.aw = this.ap;
      } else {
         super.az = this.ap;
         super.aw = this.d.ax;
      }
   }

   static {
      $init_EdGxhw();
      $npi_Sss5MQ();
      hy = $s_Q9Jp4g;
   }

   // $FF: synthetic method
   private static void $init_EdGxhw() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      $s_AkzGyX = $d_5U41sccG(new byte[]{12, 24, -107, 25, -96, 69, -28, -61});
      $s_hNxlDY = $d_5U41sccG(new byte[]{-46, -104, 88, -38, -86, -74, 116});
      $s_dFDeEv = $d_5U41sccG(new byte[]{-33, 20, -122, 4, -99, 3, 54, 75, 9, 12, -3, -51, -54, -113, -120, -85, -85, 18, 78, -45, -88, 99, 121});
      $s_2QoONU = $d_5U41sccG(new byte[]{14, 20, -105, 8, -92, 64, -39, 29});
      $s_POOEnp = $d_5U41sccG(new byte[]{-13, 10, -20, 45, -125, 47, -27, 20});
      $s_TeXnUI = $d_5U41sccG(new byte[]{-33, 20, -122, 4, -99, 3, 22, 75, 9, 12, -3, -51, -54, -113, -120, -85, -85, 18, 78, -45, -88, -85, -103});
      $s_iBI4jU = $d_5U41sccG(new byte[]{-52, 85, -46, 67, -30, 76, -4});
      $s_IFPrXW = $d_5U41sccG(new byte[]{-14, 11, -109, 13, -21, 3, -38, -60, -65, -17, 55, -48, -4, -54, -20, 77, -39, -61, 37, -37, -81, 26, -70});
      $s_JCQogL = $d_5U41sccG(new byte[]{-10, 22, -100, 58, -93, 49, 25, -62, -65, -6, 0, -12});
      $s_MXbSTX = $d_5U41sccG(new byte[]{-51, 126, -44, 42, -102, 60, 0, 85, -16});
      $s_f5C7wj = $d_5U41sccG(new byte[]{-47, 119, -15, 46, 124, -22});
      $s_04MVrB = $d_5U41sccG(new byte[]{-36, -104, 89, -36, -97, -14, 6, -62, 28, 45, 62, -111, -57, -57, 107, -128, -25, -57, 55, -24, -82, 97, 80, -74, -43, -38, 110, -22, 18, 95, -40, 35, 26, 91, 22, 124, -116, -55, -69, 109, 26, -35, -78, 100, 114, 36, 16, -83, 125, -24, -56, 92, 65, -50, -16, 26, -94, -100, -50, 74, -118, 113, 125, -54, -79, 80, 32, -9, -31, 50, -57, -117, -56, -4, 11, -47, -123, 12, -62, 119, 19, -73, -69, -116, 27, 97, 16, -70, -85, -116, -105, 20, -51, -97, -127, 98, -101, 33, -82, 40, -15, 39, 97, -93, 86, -64, 94, -37, -18, -5, 4, 47, -53, 113, -102, -7, 1, -9, -79, 27, 120, 116, -14, -66, -108});
      $s_JLujV5 = $d_5U41sccG(new byte[]{-14, 11, -109, 13, -21, 3, -38, -50, -78, -81, 75, -56, -57, -59, -21, 73, 45, -49, 100, -46, -83, 84, 67, -76, -43, -52, -99, 17, 112, 20, -58, 38, 95, -81, 117, -19, 121, -30, -118, 108, -91, -117, -70, 108, 95, 40, 22, -26, -64, 107, 4, -128, 51, -51, -26, 95, 114, 125, 78, -78, 108, -50, 106});
      $s_Zxlonw = $d_5U41sccG(new byte[]{-36, -104, 89, -36, -97, -14, 6, 105, 1, -67, 74, -4, 82, 18, -37, 76, 106, -39, 114, -34, -90, 30, -103, -73, 103, 99, 90, 45, 97, 18, -36, -85, -28, 112, 50, -67, 124, -102, 6, -66, -92, -122, -68, 86, -6});
      $s_Q9Jp4g = $d_5U41sccG(new byte[]{-53, 85, -47, -67, -75});
      $s_CkkNUH = $d_5U41sccG(new byte[]{93, -58, 96, -78, 116, -109, -90, 36, 86, -99, -35, 113, 113, 111, 68, -40, 74, 87, -36, 110, 118, -126, -71, -38, 7, -83, 13, 119, 44, -6, -75, -55, -7, 90, -60, 94, -112, 63, 10, -55, 117, 58, 60, -110, -71, -113, -92, 122, -17, -9, -73, -51, -89, 34, 25, 58, -30, 13, -83, 1, 93, -33, -44, 42, 29, 127, 103, 61, 113, -30, 41, 106, -106, 28, -99, 49, 49, 49, 4, 26, -118, -23, -100, 109, 65, -62, -73, 1, 70, 109, -51, 35, 33, 127, 52, -54, 78, 103, -57, 93, -54, -78, -119, -54, 113, -67, 61, -111, 108, 79, 100, -75, -19, -121, -9, -115, -24, 47, -56, -6, 38, -42, 32, 83, -95, -97, -99, 41, -82, 7, -89, -4, 113, 82, 105, 42, -2, 29, 93, -15, 6, -17, -60, 90, 13, 115, 87, 45, -127, -3, 57, 90, -122, 62, -115, 33, 1, 125, 2, 10, -70, -89, 65, -117, 81, -14, -55, -48, -74, 125, -3, 78, 81, 15, 36, 40, 106, 119, 55, 80, 33, -94, -103, -80, 102, -115, 45, -103, 97, 95, 61, 71, 90, 71, 12, -12, -15, -110, -126, -48, 22, -35, 16, -14, -57, -81, -124, -103, -51, 88, -105, -19, -52, 0, -63, 26, -58, -14, 15, -88, -63, -1, -35, -1, -6, -25, -95, 31, -61, 50, 9, 69, -80, -99, -67, 17, 0, -115, 11, 58, -86, 69, -66, 13, 97, 20, 5, 122, -90, 107, -81, 12, 33, 26, 6, -87, 63, -121, 32, 99, 116, 124, 123, 96});
   }

   public final void dG() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      if ((bO.bY += $np_OeW58L[4]) > a.h * $np_OeW58L[21] + $np_OeW58L[11]) {
         bO.bY = $np_OeW58L[11];
      }

      this.d.ik();
      this.e.ik();
      if (this.dU) {
         this.f.ik();
         this.g.ik();
      }

      if (this.cd != this.fw) {
         this.fw += this.cd - this.fw >> $np_OeW58L[4];
      }

      if (a.f) {
         super.az = null;
         if (this.dU) {
            super.aw = this.ar;
         } else {
            super.aw = this.ap;
         }
      } else if (this.dU) {
         super.az = this.ar;
      } else if (this.cf == $np_OeW58L[2]) {
         super.az = this.aq;
         if (this.be) {
            super.az.u = bL.bc;
         } else {
            super.az.u = bL.bb;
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
            this.j -= $np_OeW58L[2] * this.i;
         }
      }

      if (this.h >= 0 && a.f % $np_OeW58L[11] == 0) {
         this.h += $np_OeW58L[4];
         if (this.h >= bL.o.length) {
            this.h = $np_OeW58L[1];
         }

         this.be = aJ.i.a(bL.o[this.h], a.h - $np_OeW58L[28]);
      }

   }

   public final void a(int var1) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      if (this.d.d) {
         this.d.o(var1);
      } else if (this.e.d) {
         this.e.o(var1);
      } else if (this.dU && this.f.d) {
         this.f.o(var1);
      } else if (this.dU && this.g.d) {
         this.g.o(var1);
      }

      super.a(var1);
   }

   private static void k(boolean var0) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      a.c = var0;
      bF.b($s_POOEnp, var0 ? $np_OeW58L[4] : $np_OeW58L[2]);
   }

   private void af(String var1) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      GameMidlet.a = GameMidlet.b[$np_OeW58L[1]];
      a.d(bL.bC);
      a.a($np_OeW58L[21]);
      a.d(bL.bD);
      bJ.a().cY();
      bJ.a().c(var1, this.e.w(), this.g.w());
   }

   public final void b() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      super.b();
   }

   public final void a(aK var1) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      var1.v($np_OeW58L[1]);
      var1.f($np_OeW58L[1], $np_OeW58L[1], a.h, a.i);
      int var2 = this.d.bR - $np_OeW58L[29];
      if (a.i <= $np_OeW58L[30]) {
         var2 += 5;
      }

      if (a.a == null) {
         if (this.dU) {
            aE.a(a.j - $np_OeW58L[31], this.d.bR - $np_OeW58L[32], $np_OeW58L[33], $np_OeW58L[34], var1);
         } else {
            aE.a(a.j - $np_OeW58L[31], this.d.bR - $np_OeW58L[32], $np_OeW58L[33], $np_OeW58L[35], var1);
         }

         if (a.i > $np_OeW58L[18] && h != null) {
            var1.a(h, a.j, var2 - $np_OeW58L[2], $np_OeW58L[21]);
         }

         this.d.at(var1);
         this.e.at(var1);
         if (this.dU) {
            this.f.at(var1);
            this.g.at(var1);
         }

         var1.g($np_OeW58L[1], $np_OeW58L[1], a.h, a.i);
         if (a.h > $np_OeW58L[12]) {
            if (this.d.w().equals("")) {
               if (!this.d.d) {
                  aJ.e.a(var1, bL.aT, this.d.E + $np_OeW58L[8], this.d.bR + $np_OeW58L[36], $np_OeW58L[1]);
               } else {
                  aJ.k.a(var1, bL.aT, this.d.E + $np_OeW58L[8], this.d.bR + $np_OeW58L[36], $np_OeW58L[1]);
               }
            }

            if (this.e.w().equals("")) {
               if (!this.e.d) {
                  aJ.e.a(var1, bL.aU, this.e.E + $np_OeW58L[8], this.e.bR + $np_OeW58L[36], $np_OeW58L[1]);
               } else {
                  aJ.k.a(var1, bL.aU, this.e.E + $np_OeW58L[8], this.e.bR + $np_OeW58L[36], $np_OeW58L[1]);
               }
            }

            if (this.dU) {
               if (this.f.w().equals("")) {
                  if (!this.f.d) {
                     aJ.e.a(var1, bL.aV, this.f.E + $np_OeW58L[8], this.f.bR + $np_OeW58L[36], $np_OeW58L[1]);
                     aJ.e.a(var1, bL.aU, this.f.E + $np_OeW58L[37], this.f.bR + $np_OeW58L[36], $np_OeW58L[1]);
                  } else {
                     aJ.k.a(var1, bL.aV, this.f.E + $np_OeW58L[8], this.f.bR + $np_OeW58L[36], $np_OeW58L[1]);
                     aJ.k.a(var1, bL.aU, this.f.E + $np_OeW58L[37], this.f.bR + $np_OeW58L[36], $np_OeW58L[1]);
                  }
               }

               if (this.g.w().equals("")) {
                  if (!this.g.d) {
                     aJ.e.a(var1, $s_TeXnUI, this.g.E + $np_OeW58L[8], this.g.bR + $np_OeW58L[8], $np_OeW58L[1]);
                  } else {
                     aJ.k.a(var1, $s_TeXnUI, this.g.E + $np_OeW58L[8], this.g.bR + $np_OeW58L[8], $np_OeW58L[1]);
                  }
               }
            }
         } else {
            if (this.d.w().equals("")) {
               aJ.e.a(var1, bL.aW, this.d.E - $np_OeW58L[22], this.d.bR + $np_OeW58L[36], $np_OeW58L[1]);
            }

            if (this.e.w().equals("")) {
               aJ.e.a(var1, bL.aX, this.e.E - $np_OeW58L[22], this.e.bR + $np_OeW58L[36], $np_OeW58L[1]);
            }

            if (this.dU) {
               aJ.e.a(var1, bL.aY, this.f.E - $np_OeW58L[22], this.f.bR - $np_OeW58L[4], $np_OeW58L[1]);
               aJ.e.a(var1, bL.aX, this.f.E - $np_OeW58L[22], this.f.bR + $np_OeW58L[38], $np_OeW58L[1]);
               aJ.e.a(var1, $s_TeXnUI, this.g.E - $np_OeW58L[22], this.g.bR + $np_OeW58L[8], $np_OeW58L[1]);
            }
         }
      } else if (this.be != null) {
         for(int var3 = $np_OeW58L[1]; var3 < this.be.length; ++var3) {
            aJ.i.a(var1, this.be[var3], a.h / $np_OeW58L[2], this.d.bR - $np_OeW58L[32] + var3 * $np_OeW58L[39], $np_OeW58L[2], aJ.k);
         }
      }

      aJ.k.a(var1, $s_iBI4jU, a.h - $np_OeW58L[8], $np_OeW58L[8], $np_OeW58L[4]);
      super.a(var1);
   }

   public final void a(int var1, Object var2) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      switch (var1) {
         case 1002:
            this.dU = (boolean)$np_OeW58L[4];
            this.f.d = (boolean)$np_OeW58L[1];
            this.g.d = (boolean)$np_OeW58L[1];
            this.e.d = (boolean)$np_OeW58L[1];
            this.d.d = (boolean)$np_OeW58L[4];
            super.aw = this.d.ax;
            super.ay = new bY(bL.bw, this, $np_OeW58L[41], (Object)null);
            return;
         case 1003:
            try {
               GameMidlet.a.platformRequest($s_IFPrXW);
               return;
            } catch (Exception var6) {
               var6.printStackTrace();
               return;
            }
         case 1004:
            ct var4 = new ct();
            int var7 = bF.e($s_JCQogL);
            if (!a.f) {
               if (var7 == $np_OeW58L[4]) {
                  var4.addElement(new bY(bL.bf, this, $np_OeW58L[42], (Object)null));
               } else {
                  var4.addElement(new bY(bL.bg, this, $np_OeW58L[43], (Object)null));
               }
            }

            var4.addElement(new bY(bL.Z, this, $np_OeW58L[44], (Object)null));
            if (a.a == this) {
               var4.addElement(new bY(bL.aa, this, $np_OeW58L[45], (Object)null));
            }

            a.a.b(var4);
            return;
         case 1005:
            a.a(bL.bn, new bY($s_MXbSTX, this, $np_OeW58L[46], (Object)null), new bY($s_f5C7wj, this, $np_OeW58L[47], (Object)null));
            return;
         case 1006:
            a.a(bL.ab, new bY(bL.bv, this, $np_OeW58L[48], (Object)null), new bY(bL.aP, a.a(), $np_OeW58L[49], (Object)null));
            return;
         case 1009:
            bF.cW();
            return;
         case 2000:
            if (!this.d.w().equals("") && !this.e.w().equals("")) {
               bV.v = this.d.w();
               bV.w = this.e.w();
            }

            a.a.bM();
            return;
         case 2001:
            if (this.be) {
               this.be = (boolean)$np_OeW58L[1];
               return;
            }

            this.be = (boolean)$np_OeW58L[4];
            return;
         case 2002:
            if (this.d.w().equals("")) {
               a.c(bL.bh);
               return;
            } else {
               char[] var8 = this.d.w().toCharArray();

               for(int var3 = $np_OeW58L[1]; var3 < var8.length; ++var3) {
                  if (!cm.a(var8[var3])) {
                     a.c(bL.bi);
                     return;
                  }
               }

               if (this.e.w().equals("")) {
                  a.c(bL.bj);
                  return;
               } else if (this.f.w().equals("")) {
                  a.c(bL.bk);
                  return;
               } else {
                  this.f.w().equals("");
                  if (this.d.w().length() < $np_OeW58L[8]) {
                     a.c(bL.bl);
                     return;
                  } else if (!this.e.w().equals(this.f.w())) {
                     a.c(bL.bm);
                     return;
                  } else {
                     if (!this.g.w().equals("")) {
                        a.a.a(bL.q[$np_OeW58L[1]] + " " + this.d.w() + ", " + bL.q[$np_OeW58L[4]], new bY(bL.bv, this, $np_OeW58L[50], (Object)null), (bY)null, new bY(bL.aP, a.a, $np_OeW58L[49], (Object)null));
                        a.a = a.a;
                        return;
                     }

                     a.a($s_04MVrB, new bY(bL.at, this, $np_OeW58L[51], (Object)null), new bY(bL.aP, a.a, $np_OeW58L[49], (Object)null));
                     return;
                  }
               }
            }
         case 2003:
            GameMidlet.a($s_JLujV5);
            return;
         case 2004:
            a.a.a(bL.dS, new bY(bL.aS, this, $np_OeW58L[52], (Object)null), $np_OeW58L[1]);
            return;
         case 2005:
            a.a($s_Zxlonw, new bY(bL.aS, this, $np_OeW58L[53], (Object)null), new bY(bL.aP, a.a, $np_OeW58L[49], (Object)null));
            return;
         case 3000:
            k((boolean)$np_OeW58L[1]);
            a.k();
            return;
         case 3001:
            k((boolean)$np_OeW58L[4]);
            a.k();
            return;
         case 4000:
            this.af(this.d.w());
            return;
         case 4001:
            this.af(this.d.w());
            return;
         case 10021:
            this.dU = (boolean)$np_OeW58L[1];
            this.f.d = (boolean)$np_OeW58L[1];
            this.e.d = (boolean)$np_OeW58L[1];
            this.d.d = (boolean)$np_OeW58L[4];
            super.aw = this.d.ax;
            super.ay = this.as;
            return;
         case 10041:
            bF.b($s_JCQogL, $np_OeW58L[1]);
            a.a(bL.aZ, $np_OeW58L[54], (Object)null);
            return;
         case 10042:
            bF.b($s_JCQogL, $np_OeW58L[4]);
            a.a(bL.aZ, $np_OeW58L[54], (Object)null);
            return;
         case 10061:
            a.k();
            bP.aF($np_OeW58L[6]);
            GameMidlet.a.notifyDestroyed();
            return;
         case 20041:
            this.hx = a.a.a.w().toString();
            a.k();
            if (this.hx.equals("")) {
               a.c(bL.bh);
               return;
            }

            a.a(bL.bo, new bY(bL.aC, this, $np_OeW58L[55], (Object)null), new bY(bL.aP, this, $np_OeW58L[56], (Object)null));
            return;
         case 20051:
            bO.a().bM();
            return;
         case 20052:
            GameMidlet.a($s_JLujV5);
            return;
         case 200421:
            a.k();
            String var5 = this.hx;
            GameMidlet.a = GameMidlet.b[$np_OeW58L[1]];
            a.d(bL.bC);
            a.a($np_OeW58L[4]);
            a.d(bL.W);
            bJ.a().I(var5);
            return;
         case 200422:
            a.c(bL.a(bL.fO, this.hx));
            return;
         default:
      }
   }

   // $FF: synthetic method
   private static void $npi_Sss5MQ() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      String var0 = $s_CkkNUH;
      int var1 = var0.length() / 4;
      $np_OeW58L = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_OeW58L[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void dH() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      if (a.a[$np_OeW58L[2]]) {
         this.cf -= $np_OeW58L[4];
         if (this.cf < 0) {
            this.cf = $np_OeW58L[21];
         }
      } else if (a.a[$np_OeW58L[40]]) {
         this.cf += $np_OeW58L[4];
         if (this.cf > $np_OeW58L[21]) {
            this.cf = $np_OeW58L[1];
         }
      }

      if (a.a[$np_OeW58L[2]] || a.a[$np_OeW58L[40]]) {
         a.h();
         if (this.cf == $np_OeW58L[4]) {
            this.d.d = (boolean)$np_OeW58L[1];
            this.e.d = (boolean)$np_OeW58L[4];
            this.f.d = (boolean)$np_OeW58L[1];
            this.g.d = (boolean)$np_OeW58L[1];
            super.aw = this.e.ax;
         } else if (this.cf == 0) {
            this.d.d = (boolean)$np_OeW58L[4];
            this.e.d = (boolean)$np_OeW58L[1];
            this.f.d = (boolean)$np_OeW58L[1];
            this.g.d = (boolean)$np_OeW58L[1];
            super.aw = this.d.ax;
         } else {
            this.d.d = (boolean)$np_OeW58L[1];
            this.e.d = (boolean)$np_OeW58L[1];
            if (this.dU) {
               if (this.cf == $np_OeW58L[2]) {
                  this.f.d = (boolean)$np_OeW58L[4];
                  this.g.d = (boolean)$np_OeW58L[1];
                  super.aw = this.f.ax;
               } else if (this.cf == $np_OeW58L[21]) {
                  this.g.d = (boolean)$np_OeW58L[4];
                  this.f.d = (boolean)$np_OeW58L[1];
                  super.aw = this.g.ax;
               }
            }
         }
      }

      if (a.n) {
         if (a.b(this.d.E, this.d.bR, this.d.a, this.d.ca)) {
            this.cf = $np_OeW58L[1];
         } else if (a.b(this.e.E, this.e.bR, this.e.a, this.e.ca)) {
            this.cf = $np_OeW58L[4];
         } else {
            if (this.dU) {
               if (a.b(this.f.E, this.f.bR, this.f.a, this.f.ca)) {
                  this.cf = $np_OeW58L[2];
               } else if (a.b(this.g.E, this.g.bR, this.g.a, this.g.ca)) {
                  this.cf = $np_OeW58L[21];
               }
            } else if (a.b(this.d.E - $np_OeW58L[19], a.k + $np_OeW58L[28], $np_OeW58L[13], $np_OeW58L[19])) {
               this.be = (boolean)(!this.be ? $np_OeW58L[4] : $np_OeW58L[1]);
            }

            this.cf = $np_OeW58L[2];
         }
      }

      super.dH();
      a.h();
   }

   public static bQ a() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      return b;
   }

   public final void bM() {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      if (bF.g($s_AkzGyX) == null) {
         bF.e($s_AkzGyX, bV.u());
      }

      this.fw = $np_OeW58L[0];
      this.dU = (boolean)$np_OeW58L[1];
      bO.bZ = a.i;
      if (a.z == $np_OeW58L[2]) {
         a.b($np_OeW58L[1]);
      } else {
         a.b(cE.Z);
      }

      super.bM();
      if (bO.b != null) {
         bO.b = null;
      }

      if (a.a != null) {
         a.a = new ch();
      }

      a.c = (boolean)$np_OeW58L[1];
      super.ay = this.as = new bY(bL.be, this, $np_OeW58L[3], (Object)null);
      bO.H.removeAllElements();
   }

   public final void j(boolean var1) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      this.dU = (boolean)$np_OeW58L[4];
      this.fw = $np_OeW58L[0];
      bO.bZ = a.i;
      if (a.z == $np_OeW58L[2]) {
         a.b($np_OeW58L[1]);
      } else {
         a.b(cE.Z);
      }

      super.bM();
      if (bO.b != null) {
         bO.b = null;
      }

      if (a.a != null) {
         a.a = new ch();
      }

      a.c = (boolean)$np_OeW58L[1];
      super.ay = this.as = new bY($s_hNxlDY, this, $np_OeW58L[5], (Object)null);
   }

   // $FF: synthetic method
   private static String $d_5U41sccG(byte[] var0) {
      if ($op_SDnkRc != $op_SDnkRc) {
         int var10000 = $op_SDnkRc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-110, -33, -30, 8, 113, 85, -58, -128, 82, 10, 85, 108, 109, 97, -89, 116};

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
