import java.util.Calendar;
import java.util.TimeZone;
import nso.GameMidlet;

public final class bV extends cp implements ca {
   // $FF: synthetic field
   private static String $s_IU6Koc;
   // $FF: synthetic field
   private static String $s_SwLOun;
   // $FF: synthetic field
   private static String $s_arhtUC;
   public static String L;
   // $FF: synthetic field
   private static String $s_fmYxQE;
   private int bX;
   // $FF: synthetic field
   private static String $s_byJNZy;
   // $FF: synthetic field
   private static String $s_ijcyc3;
   public static String v;
   // $FF: synthetic field
   private static String $s_vkwlv7;
   // $FF: synthetic field
   private static String $s_SiKFca;
   // $FF: synthetic field
   private static String $s_u2ReEJ;
   // $FF: synthetic field
   private static String $s_m1Tai7;
   // $FF: synthetic field
   private static int[] $np_3oAhV1;
   private int bY;
   // $FF: synthetic field
   private static String $s_RYhEXJ;
   // $FF: synthetic field
   private static String $s_e9iqWD;
   private static bY au;
   // $FF: synthetic field
   private static String $s_byr1Rp;
   private static bY ap;
   // $FF: synthetic field
   private static String $s_gMuWTA;
   private int bW;
   // $FF: synthetic field
   private static int $op_QrKdsB;
   public static String o;
   private int ce;
   private static String[] j;
   private static bY[][] a;
   // $FF: synthetic field
   private static String $s_1DavBw;
   private static int g;
   private static bY at;
   private int cf;
   private static bY av;
   public static String w;

   public bV() {
      this.bY = $np_3oAhV1[0];
   }

   static {
      $init_aV8eUs();
      $npi_j0YfVH();
      L = bF.g($s_1DavBw);
      o = bF.g($s_byr1Rp);
      v = "";
      w = "";
      at = null;
      au = null;
      av = null;
      ap = null;
      a = null;
      if (L == null) {
         L = "";
      }

      if (o == null) {
         o = "";
      }

   }

   public final void a(int var1, Object var2) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (var1 >= $np_3oAhV1[36]) {
         if (bC.a().aF()) {
            bC.a().cT();
         }

         int var6 = var1 - $np_3oAhV1[36];
         a.a.a = (boolean)$np_3oAhV1[2];
         GameMidlet.a = GameMidlet.b[var6];
         GameMidlet.a = GameMidlet.a[var6];
         GameMidlet.b = GameMidlet.a[var6];
         bF.b($s_ijcyc3, var6);
         a.a.bR = var6;
      } else {
         switch (var1) {
            case 1000:
               if (aQ() && !L.equals("")) {
                  a.a(bL.hi, new bY(bL.hk, this, $np_3oAhV1[37], (Object)null), new bY(bL.aP, a.a, $np_3oAhV1[38], (Object)null));
                  return;
               }

               this.hW();
               bJ.a().b("-1", $s_SiKFca, $s_byJNZy);
               return;
            case 1001:
               if (aQ() && !L.equals("") && v.equals("")) {
                  a.a(bL.hi, new bY(bL.hn, this, $np_3oAhV1[39], (Object)null), new bY(bL.aP, a.a, $np_3oAhV1[38], (Object)null));
                  return;
               }

               a.a.bM();
               return;
            case 1002:
               bV var3 = this;
               ct var4 = new ct();

               for(int var5 = $np_3oAhV1[2]; var5 < GameMidlet.a.length; ++var5) {
                  var4.addElement(new bY(GameMidlet.a[var5], var3, var5 + $np_3oAhV1[36], (Object)null));
               }

               a.a.b(var4);
               if (bF.e($s_ijcyc3) != $np_3oAhV1[0] && !a.f) {
                  a.a.bR = GameMidlet.a[bF.e($s_ijcyc3)];
               }

               return;
            case 1003:
               bz.cw = (boolean)$np_3oAhV1[2];
               this.hW();
               if (!v.equals("")) {
                  L = v;
                  o = w;
                  v = "";
                  w = "";
                  bF.e($s_1DavBw, L);
                  bF.e($s_byr1Rp, o);
               }

               cq.ap($s_e9iqWD + L + $s_vkwlv7 + bC.a().aF());
               bJ.a().b(L, o, $s_byJNZy);
               return;
            case 10001:
               bz.cw = (boolean)$np_3oAhV1[2];
               this.hW();
               bJ.a().b("-1", $s_SiKFca, $s_byJNZy);
               if (!v.equals("")) {
                  L = v;
                  o = w;
                  v = "";
                  w = "";
                  bF.e($s_1DavBw, L);
                  bF.e($s_byr1Rp, o);
                  return;
               }
            default:
               return;
            case 10004:
               a.a = null;
               a.a.bM();
         }
      }
   }

   // $FF: synthetic method
   private static String $d_xUTwBmjf(byte[] var0) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-103, -4, -119, 58, 37, 45, 49, -128, -66, -117, 77, -116, 119, -47, -113, -22};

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

   private static String e(int var0) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      return var0 < $np_3oAhV1[15] ? "0".concat(String.valueOf(var0)) : String.valueOf(var0);
   }

   private void hW() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (!bC.a().e) {
         a.a($np_3oAhV1[4]);
      }

      a.l();
   }

   public final void bM() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      a.t = (boolean)(bF.e($s_fmYxQE) == 0 ? $np_3oAhV1[1] : $np_3oAhV1[2]);
      bO.bZ = a.i;
      if (a.z == $np_3oAhV1[3]) {
         a.b($np_3oAhV1[2]);
      } else {
         a.b(cE.Z);
      }

      super.bM();
      if (bO.b != null) {
         bO.b = null;
      }

      if ((cE.Z = (byte)((int)(System.currentTimeMillis() % 9L))) == $np_3oAhV1[4] || cE.Z == $np_3oAhV1[5]) {
         cE.Z = (byte)$np_3oAhV1[6];
      }

      bO.h((boolean)$np_3oAhV1[1]);
      bO.bY = $np_3oAhV1[7];
      this.bW = $np_3oAhV1[8];
      this.bX = $np_3oAhV1[9];
      if (a.h == $np_3oAhV1[10] || a.i <= $np_3oAhV1[11]) {
         this.bW = $np_3oAhV1[12];
         this.bX = $np_3oAhV1[13];
      }

      this.ce = a.h / $np_3oAhV1[3] - this.bW / $np_3oAhV1[3];
      this.cf = a.i / $np_3oAhV1[3] - this.bX / $np_3oAhV1[3];
      if (a.i <= $np_3oAhV1[14]) {
         this.cf -= $np_3oAhV1[15];
      }

      super.aw = new bY($s_SwLOun, a.a, $np_3oAhV1[16], (Object)null);
      super.ay = null;
      this.bY = $np_3oAhV1[0];
      if (!a.f) {
         this.bY = $np_3oAhV1[2];
      }

      if (a.f && a.h >= $np_3oAhV1[17]) {
         super.aw.cc = a.h / $np_3oAhV1[3] + $np_3oAhV1[18];
      }

      if (at == null) {
         at = new bY(a.f ? "" : bL.aS, this, $np_3oAhV1[19], (Object)null);
         au = new bY(a.f ? "" : bL.aS, this, $np_3oAhV1[20], (Object)null);
         ap = new bY(a.f ? "" : bL.aS, this, $np_3oAhV1[21], (Object)null);
         av = new bY(a.f ? "" : bL.aS, this, $np_3oAhV1[22], (Object)null);
         bY[][] var1 = new bY[$np_3oAhV1[3]][];
         int var10002 = $np_3oAhV1[2];
         bY[] var10003 = new bY[$np_3oAhV1[23]];
         var10003[$np_3oAhV1[2]] = at;
         var10003[$np_3oAhV1[1]] = au;
         var10003[$np_3oAhV1[3]] = ap;
         var1[var10002] = var10003;
         var10002 = $np_3oAhV1[1];
         var10003 = new bY[$np_3oAhV1[6]];
         var10003[$np_3oAhV1[2]] = av;
         var10003[$np_3oAhV1[1]] = at;
         var10003[$np_3oAhV1[3]] = au;
         var10003[$np_3oAhV1[23]] = ap;
         var1[var10002] = var10003;
         a = var1;
      }

      if ((L == null || L.equals("")) && v.equals("")) {
         String[] var3 = new String[$np_3oAhV1[23]];
         var3[$np_3oAhV1[2]] = bL.hj;
         var3[$np_3oAhV1[1]] = bL.hl;
         var3[$np_3oAhV1[3]] = bL.hm;
         j = var3;
      } else {
         String[] var2 = new String[$np_3oAhV1[6]];
         var2[$np_3oAhV1[2]] = bL.hk;
         var2[$np_3oAhV1[1]] = bL.hj;
         var2[$np_3oAhV1[3]] = bL.hl;
         var2[$np_3oAhV1[23]] = bL.hm;
         j = var2;
      }

      a.a.bR = $np_3oAhV1[2];
      GameMidlet.a = GameMidlet.b[$np_3oAhV1[2]];
      if (bF.e($s_ijcyc3) >= 0 && bF.e($s_ijcyc3) < GameMidlet.b.length) {
         a.a.bR = bF.e($s_ijcyc3);
         GameMidlet.a = GameMidlet.b[bF.e($s_ijcyc3)];
      }

      if (bF.g($s_IU6Koc) == null) {
         bF.e($s_IU6Koc, u());
      }

   }

   public static void hV() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if ((g = bF.e($s_ijcyc3)) >= 0 && g <= GameMidlet.a.length - $np_3oAhV1[1]) {
         aG(g);
      } else {
         aG($np_3oAhV1[2]);
      }
   }

   // $FF: synthetic method
   private static void $npi_j0YfVH() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      String var0 = $s_RYhEXJ;
      int var1 = var0.length() / 4;
      $np_3oAhV1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_3oAhV1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static String u() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      String var0 = "";

      for(int var1 = $np_3oAhV1[2]; var1 < $np_3oAhV1[30]; ++var1) {
         String var2 = Integer.toString(cv.e($np_3oAhV1[2], $np_3oAhV1[35]));
         var0 = var0 + var2;
      }

      return var0;
   }

   // $FF: synthetic method
   private static void $init_aV8eUs() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      $s_ijcyc3 = $d_xUTwBmjf(new byte[]{56, 42, 11, 20, 84, -17, 56, -101, -44, 16, 2});
      $s_fmYxQE = $d_xUTwBmjf(new byte[]{56, 47, 50, 58, 84, -22, 10, -117, -45, 12, -56, -37, -25});
      $s_SwLOun = $d_xUTwBmjf(new byte[]{-41, 36, 30, 100, 24, -47, 5, -69});
      $s_IU6Koc = $d_xUTwBmjf(new byte[]{49, 29, 17, 7, 74, -22, -28, -61});
      $s_gMuWTA = $d_xUTwBmjf(new byte[]{55, 41, 31, 54, 70, -17, -39, 29});
      $s_m1Tai7 = $d_xUTwBmjf(new byte[]{-38, 9, 59, -4, -126, -58, 26});
      $s_arhtUC = $d_xUTwBmjf(new byte[]{-32, 49, 27, 48, -101, 9, 63, -103, -61, 5, -114, -70, 6, -34});
      $s_u2ReEJ = $d_xUTwBmjf(new byte[]{-31, -1, -51, 42, -101, -28, 5, 31, -99, -44, 100, -18, 38, 87, 82, -66, 121, -24});
      $s_SiKFca = $d_xUTwBmjf(new byte[]{-16, 110, 90, -9, -124, 0, 51});
      $s_byJNZy = $d_xUTwBmjf(new byte[]{-15, 106, 88, -15, -120, 76, -4});
      $s_1DavBw = $d_xUTwBmjf(new byte[]{-64, 31, 10, 120, -127});
      $s_byr1Rp = $d_xUTwBmjf(new byte[]{51, 29, 26, 52, 100, 17});
      $s_e9iqWD = $d_xUTwBmjf(new byte[]{-50, 8, 62, 24, -80, 11, 17, -34, -42, 16, -49, -70, -60, 18, 105, -109, 81, -107, -63});
      $s_vkwlv7 = $d_xUTwBmjf(new byte[]{-127, 92, 25, 6, 73, 26, -4, -48, 23, 69, 119, -70, -58, 102, 102, -20, 20, -49, -21, -42, 103, 74, 54, 48});
      $s_RYhEXJ = $d_xUTwBmjf(new byte[]{102, -5, -86, 96, 54, -100, 107, 65, 90, 119, 68, -101, 107, -9, 20, 94, 115, 108, -97, 117, -53, 13, -2, -117, 10, 71, -108, 84, -101, 39, 36, 10, 3, 28, -49, -25, 27, -3, 14, -100, -20, 23, -28, 58, -123, 70, -12, -2, -45, -114, 127, 19, 107, -83, -101, -2, -22, -25, 52, 108, -5, 71, -124, -24, 67, -4, 47, -29, 118, 87, 110, 62, -102, -87, 4, -38, -59, -11, -97, -98, -77, -83, 31, -77, -117, 77, 6, -50, 74, -126, 9, 50, 91, -25, 121, 9, -104, 92, -113, -124, 22, -57, -50, -98, 5, -110, 17, 122, -117, -41, 41, 62, 19, 12, -115, 83, 43, -19, 123, -82, 42, 39, -40, 42, -69, 7, -32, -18, 35, 60, -9, 35, 123, -35, 35, 126, -38, -9, -48, 26, -21, 119, -121, -34, -13, -20, 12, -13, 75, -115, 34, 14, -118, -57, 35, -54, 27, -89, -77, -114, -125, 42, 111, -61, -101, 4, -3, -34, -70, -79, 38, 8, 75, -105, 77, 106, -128, -7});
   }

   public final void a(aK var1) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      var1.v($np_3oAhV1[2]);
      var1.f($np_3oAhV1[2], $np_3oAhV1[2], a.h, a.i);
      var1.a(bQ.h, a.j - bQ.h.getWidth() / $np_3oAhV1[3], this.cf + $np_3oAhV1[15] - bQ.h.getHeight() / $np_3oAhV1[3], $np_3oAhV1[2]);
      if (!a.f && a.a.bR == $np_3oAhV1[0]) {
         a.a.bR = $np_3oAhV1[2];
      }

      int var2 = this.cf + $np_3oAhV1[24];

      for(int var3 = $np_3oAhV1[2]; var3 < j.length; ++var3) {
         var1.v(aE.a);
         var1.f(this.ce + $np_3oAhV1[15], var2 + var3 * $np_3oAhV1[25], this.bW - $np_3oAhV1[26], $np_3oAhV1[27]);
         aE.b(this.ce + $np_3oAhV1[15], var2 + var3 * $np_3oAhV1[25], this.bW - $np_3oAhV1[26], $np_3oAhV1[27], var1);
         if (var3 == this.bY) {
            var1.v(aE.bR);
            var1.f(this.ce + $np_3oAhV1[15], var2 + var3 * $np_3oAhV1[25], this.bW - $np_3oAhV1[26], $np_3oAhV1[27]);
            aE.b(this.ce + $np_3oAhV1[15], var2 + var3 * $np_3oAhV1[25], this.bW - $np_3oAhV1[26], $np_3oAhV1[27], var1);
         }

         if (var3 < j.length) {
            if (L.equals("") && v.equals("")) {
               if (var3 == $np_3oAhV1[3]) {
                  String var6 = GameMidlet.a[bF.e($s_ijcyc3)];
                  aJ.e.a(var1, j[var3] + var6, this.ce + this.bW / $np_3oAhV1[3], var2 + var3 * $np_3oAhV1[25] + $np_3oAhV1[28], $np_3oAhV1[3]);
               } else {
                  aJ.e.a(var1, j[var3], this.ce + this.bW / $np_3oAhV1[3], var2 + var3 * $np_3oAhV1[25] + $np_3oAhV1[28], $np_3oAhV1[3]);
               }
            } else if (var3 == 0) {
               aJ.e.a(var1, j[var3] + (!v.equals("") ? ": " + v : (L.startsWith($s_gMuWTA) ? "" : ": " + L)), this.ce + this.bW / $np_3oAhV1[3], var2 + var3 * $np_3oAhV1[25] + $np_3oAhV1[28], $np_3oAhV1[3]);
            } else if (var3 == $np_3oAhV1[23]) {
               String var4 = GameMidlet.a[bF.e($s_ijcyc3)];
               aJ.e.a(var1, j[var3] + var4, this.ce + this.bW / $np_3oAhV1[3], var2 + var3 * $np_3oAhV1[25] + $np_3oAhV1[28], $np_3oAhV1[3]);
            } else {
               aJ.e.a(var1, j[var3], this.ce + this.bW / $np_3oAhV1[3], var2 + var3 * $np_3oAhV1[25] + $np_3oAhV1[28], $np_3oAhV1[3]);
            }
         }
      }

      if (B.aF && B.aH && B.w.length > 0 && a.a == null) {
         Calendar var5;
         (var5 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_m1Tai7));
         String var7 = e(var5.get($np_3oAhV1[29])) + ":" + e(var5.get($np_3oAhV1[30])) + ":" + e(var5.get($np_3oAhV1[31]));
         aJ.j.a(var1, $s_arhtUC + B.c(), $np_3oAhV1[4], $np_3oAhV1[4], $np_3oAhV1[2], aJ.k);
         aJ.j.a(var1, $s_u2ReEJ.concat(String.valueOf(var7)), $np_3oAhV1[4], $np_3oAhV1[32], $np_3oAhV1[2], aJ.k);
      }

      if (a.a == null) {
         aE.a(var1, super.ay, super.az, super.aw);
      }

      super.a(var1);
   }

   public final void dG() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (L.equals("") && v.equals("")) {
         if (this.bY >= 0 && this.bY < a[$np_3oAhV1[2]].length) {
            super.az = a[$np_3oAhV1[2]][this.bY];
         }
      } else if (this.bY >= 0 && this.bY < a[$np_3oAhV1[1]].length) {
         super.az = a[$np_3oAhV1[1]][this.bY];
      }

      if ((bO.bY += $np_3oAhV1[1]) > a.h * $np_3oAhV1[23] + $np_3oAhV1[7]) {
         bO.bY = $np_3oAhV1[7];
      }

      super.dG();
      if (B.aF && B.w.length > 0 && B.c != null) {
         if (!B.aH) {
            B.aH = (boolean)$np_3oAhV1[1];
            B.y = B.a(B.w);
         }

         Calendar var1;
         (var1 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_m1Tai7));
         int var2 = var1.get($np_3oAhV1[4]);
         int var3 = var1.get($np_3oAhV1[29]) * $np_3oAhV1[33] + var1.get($np_3oAhV1[30]);

         for(int var4 = $np_3oAhV1[2]; var4 < B.w.length; ++var4) {
            if (B.y[var4] != var2 && var3 >= B.w[var4]) {
               B.y[var4] = var2;
               if (!B.aG || !B.a(B.x, B.w[var4])) {
                  B.aH = (boolean)$np_3oAhV1[2];
                  bz.cx = (boolean)$np_3oAhV1[2];
                  bz.cw = (boolean)$np_3oAhV1[2];
                  bz.K();
                  break;
               }
            }
         }
      } else if (B.aH) {
         B.aH = (boolean)$np_3oAhV1[2];
      }

      bt.a(this);
   }

   public final void dH() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (!a.a[$np_3oAhV1[3]] && !a.a[$np_3oAhV1[6]]) {
         if (a.a[$np_3oAhV1[28]] || a.a[$np_3oAhV1[5]]) {
            this.bY += $np_3oAhV1[1];
            if (this.bY > j.length - $np_3oAhV1[1]) {
               this.bY = $np_3oAhV1[2];
            }
         }
      } else {
         this.bY -= $np_3oAhV1[1];
         if (this.bY < 0) {
            this.bY = j.length - $np_3oAhV1[1];
         }
      }

      if (a.n && a.b(this.ce + $np_3oAhV1[15], this.cf + $np_3oAhV1[34], this.bW - $np_3oAhV1[15], $np_3oAhV1[8])) {
         if (a.m) {
            this.bY = (a.c - (this.cf + $np_3oAhV1[34])) / $np_3oAhV1[25];
         }

         if (L.equals("") && v.equals("")) {
            if (this.bY >= 0 && this.bY < a[$np_3oAhV1[2]].length) {
               a[$np_3oAhV1[2]][this.bY].hX();
            }
         } else if (this.bY >= 0 && this.bY < a[$np_3oAhV1[1]].length) {
            a[$np_3oAhV1[1]][this.bY].hX();
         }
      }

      super.dH();
      a.h();
   }

   public static void aG(int var0) {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      if (bC.a().aF()) {
         bC.a().cT();
      }

      g = var0;
      bF.b($s_ijcyc3, var0);
      GameMidlet.a = GameMidlet.b[g];
      GameMidlet.a = GameMidlet.a[g];
      GameMidlet.b = GameMidlet.a[g];
      bL.au($np_3oAhV1[2]);
      a.a.bR = GameMidlet.a[g];
   }

   public static boolean aQ() {
      if ($op_QrKdsB != $op_QrKdsB) {
         int var10000 = $op_QrKdsB;
      }

      return (boolean)(L == null || !L.startsWith($s_gMuWTA) && !L.equals("") ? $np_3oAhV1[2] : $np_3oAhV1[1]);
   }
}
