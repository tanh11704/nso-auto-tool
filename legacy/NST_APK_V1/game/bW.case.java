import java.util.Calendar;
import java.util.TimeZone;
import nso.GameMidlet;

public final class bW extends cq implements cb {
   private static bZ ap;
   private static int g;
   // $FF: synthetic field
   private static String $s_1IY6KK;
   // $FF: synthetic field
   private static String $s_nGt0VC;
   // $FF: synthetic field
   private static int $op_f80xLR;
   private int bX;
   // $FF: synthetic field
   private static String $s_v7M30m;
   private int bY;
   public static String v;
   // $FF: synthetic field
   private static String $s_DnjB1P;
   public static String o;
   public static String L;
   // $FF: synthetic field
   private static String $s_kWgwL9;
   private static bZ at;
   // $FF: synthetic field
   private static String $s_ch7Seq;
   private static String[] i;
   // $FF: synthetic field
   private static String $s_cTRKqe;
   public static String w;
   // $FF: synthetic field
   private static String $s_PK4lfv;
   // $FF: synthetic field
   private static String $s_6MtQjU;
   private static bZ au;
   // $FF: synthetic field
   private static String $s_LNAafv;
   // $FF: synthetic field
   private static String $s_xYfaB6;
   // $FF: synthetic field
   private static String $s_oRwgDv;
   private int ce;
   // $FF: synthetic field
   private static String $s_dhxubD;
   private int bW;
   // $FF: synthetic field
   private static int[] $np_H4Kf8L;
   // $FF: synthetic field
   private static String $s_qSvh4E;
   private static bZ[][] a;
   private int cf;
   // $FF: synthetic field
   private static String $s_ud6MTD;
   private static bZ av;

   public bW() {
      this.bY = $np_H4Kf8L[0];
   }

   static {
      $init_JkqbnE();
      $npi_ggv79l();
      L = bG.f($s_ud6MTD);
      o = bG.f($s_kWgwL9);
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

   public static void aF(int var0) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (bD.a().aE()) {
         bD.a().cU();
      }

      g = var0;
      bG.c($s_6MtQjU, var0);
      GameMidlet.a = GameMidlet.b[g];
      GameMidlet.a = GameMidlet.a[g];
      GameMidlet.b = GameMidlet.a[g];
      bM.at($np_H4Kf8L[2]);
      a.a.bR = GameMidlet.a[g];
   }

   public final void bN() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      a.t = (boolean)(bG.f($s_dhxubD) == 0 ? $np_H4Kf8L[1] : $np_H4Kf8L[2]);
      bP.bZ = a.i;
      if (a.z == $np_H4Kf8L[3]) {
         a.b($np_H4Kf8L[2]);
      } else {
         a.b(cF.Z);
      }

      super.bN();
      if (bP.b != null) {
         bP.b = null;
      }

      if ((cF.Z = (byte)((int)(System.currentTimeMillis() % 9L))) == $np_H4Kf8L[4] || cF.Z == $np_H4Kf8L[5]) {
         cF.Z = (byte)$np_H4Kf8L[6];
      }

      bP.h((boolean)$np_H4Kf8L[1]);
      bP.bY = $np_H4Kf8L[7];
      this.bW = $np_H4Kf8L[8];
      this.bX = $np_H4Kf8L[9];
      if (a.h == $np_H4Kf8L[10] || a.i <= $np_H4Kf8L[11]) {
         this.bW = $np_H4Kf8L[12];
         this.bX = $np_H4Kf8L[13];
      }

      this.ce = a.h / $np_H4Kf8L[3] - this.bW / $np_H4Kf8L[3];
      this.cf = a.i / $np_H4Kf8L[3] - this.bX / $np_H4Kf8L[3];
      if (a.i <= $np_H4Kf8L[14]) {
         this.cf -= $np_H4Kf8L[15];
      }

      super.aw = new bZ($s_DnjB1P, a.a, $np_H4Kf8L[16], (Object)null);
      super.ay = null;
      this.bY = $np_H4Kf8L[0];
      if (!a.f) {
         this.bY = $np_H4Kf8L[2];
      }

      if (a.f && a.h >= $np_H4Kf8L[17]) {
         super.aw.cc = a.h / $np_H4Kf8L[3] + $np_H4Kf8L[18];
      }

      if (at == null) {
         at = new bZ(a.f ? "" : bM.aS, this, $np_H4Kf8L[19], (Object)null);
         au = new bZ(a.f ? "" : bM.aS, this, $np_H4Kf8L[20], (Object)null);
         ap = new bZ(a.f ? "" : bM.aS, this, $np_H4Kf8L[21], (Object)null);
         av = new bZ(a.f ? "" : bM.aS, this, $np_H4Kf8L[22], (Object)null);
         bZ[][] var1 = new bZ[$np_H4Kf8L[3]][];
         int var10002 = $np_H4Kf8L[2];
         bZ[] var10003 = new bZ[$np_H4Kf8L[23]];
         var10003[$np_H4Kf8L[2]] = at;
         var10003[$np_H4Kf8L[1]] = au;
         var10003[$np_H4Kf8L[3]] = ap;
         var1[var10002] = var10003;
         var10002 = $np_H4Kf8L[1];
         var10003 = new bZ[$np_H4Kf8L[6]];
         var10003[$np_H4Kf8L[2]] = av;
         var10003[$np_H4Kf8L[1]] = at;
         var10003[$np_H4Kf8L[3]] = au;
         var10003[$np_H4Kf8L[23]] = ap;
         var1[var10002] = var10003;
         a = var1;
      }

      if ((L == null || L.equals("")) && v.equals("")) {
         String[] var3 = new String[$np_H4Kf8L[23]];
         var3[$np_H4Kf8L[2]] = bM.hj;
         var3[$np_H4Kf8L[1]] = bM.hl;
         var3[$np_H4Kf8L[3]] = bM.hm;
         i = var3;
      } else {
         String[] var2 = new String[$np_H4Kf8L[6]];
         var2[$np_H4Kf8L[2]] = bM.hk;
         var2[$np_H4Kf8L[1]] = bM.hj;
         var2[$np_H4Kf8L[3]] = bM.hl;
         var2[$np_H4Kf8L[23]] = bM.hm;
         i = var2;
      }

      a.a.bR = $np_H4Kf8L[2];
      GameMidlet.a = GameMidlet.b[$np_H4Kf8L[2]];
      if (bG.f($s_6MtQjU) >= 0 && bG.f($s_6MtQjU) < GameMidlet.b.length) {
         a.a.bR = bG.f($s_6MtQjU);
         GameMidlet.a = GameMidlet.b[bG.f($s_6MtQjU)];
      }

      if (bG.f($s_PK4lfv) == null) {
         bG.e($s_PK4lfv, u());
      }

   }

   private static String e(int var0) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      return var0 < $np_H4Kf8L[15] ? "0".concat(String.valueOf(var0)) : String.valueOf(var0);
   }

   public static void hW() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if ((g = bG.f($s_6MtQjU)) >= 0 && g <= GameMidlet.a.length - $np_H4Kf8L[1]) {
         aF(g);
      } else {
         aF($np_H4Kf8L[2]);
      }
   }

   public static String u() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      String var0 = "";

      for(int var1 = $np_H4Kf8L[2]; var1 < $np_H4Kf8L[30]; ++var1) {
         String var2 = Integer.toString(cw.e($np_H4Kf8L[2], $np_H4Kf8L[35]));
         var0 = var0 + var2;
      }

      return var0;
   }

   private void hX() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (!bD.a().e) {
         a.a($np_H4Kf8L[4]);
      }

      a.l();
   }

   // $FF: synthetic method
   private static void $init_JkqbnE() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      $s_6MtQjU = $d_l9QqI0UT(new byte[]{-75, 44, 44, 29, 112, -13, 114, 5, -28, 16, 2});
      $s_dhxubD = $d_l9QqI0UT(new byte[]{-75, 41, 83, 43, 112, -8, 68, 53, -19, 46, -15, -37, -25});
      $s_DnjB1P = $d_l9QqI0UT(new byte[]{-104, 38, 55, -115, 44, -15, 5, -69});
      $s_PK4lfv = $d_l9QqI0UT(new byte[]{-70, 31, 54, 46, 122, -8, -28, -61});
      $s_cTRKqe = $d_l9QqI0UT(new byte[]{-72, 35, 56, 63, 126, -13, -39, 29});
      $s_xYfaB6 = $d_l9QqI0UT(new byte[]{-105, 3, 92, -11, 66, -58, 26});
      $s_nGt0VC = $d_l9QqI0UT(new byte[]{-115, 43, 60, 49, -83, 25, 75, 3, -3, 33, -49, -68, 6, -34});
      $s_1IY6KK = $d_l9QqI0UT(new byte[]{-118, -7, -22, 59, -83, -2, 65, -103, -81, 118, 37, 0, -127, -81, -28, 59, 121, -24});
      $s_oRwgDv = $d_l9QqI0UT(new byte[]{-3, 104, 123, -2, 64, 0, 51});
      $s_ch7Seq = $d_l9QqI0UT(new byte[]{-6, 108, 125, -16, -68, 76, -4});
      $s_ud6MTD = $d_l9QqI0UT(new byte[]{-83, 25, 43, 120, -127});
      $s_kWgwL9 = $d_l9QqI0UT(new byte[]{-68, 31, 59, 61, 100, 17});
      $s_LNAafv = $d_l9QqI0UT(new byte[]{-93, 2, 87, 9, 84, 23, 93, -38, -26, 50, -114, -68, 127, 108, 61, 28, 58, -107, -63});
      $s_qSvh4E = $d_l9QqI0UT(new byte[]{-22, 94, 62, 47, 127, 8, -74, -52, 41, -31, 54, -68, 97, -112, 48, 77, 121, -55, -52, -1, 65, 88, 54, 48});
      $s_v7M30m = $d_l9QqI0UT(new byte[]{11, -3, -53, -127, -50, -122, 39, 123, 82, -45, 5, -97, -36, 15, -94, -37, 28, 110, 120, 28, -67, 21, -88, -43, 2, -29, -43, 74, 44, -33, -110, -121, 108, 30, 40, -50, 109, -27, 88, -40, -36, -77, -91, 60, 62, 48, 66, 123, -68, -120, -104, 114, 29, -75, -41, -70, -30, 67, 117, 98, 76, -65, 50, 105, 44, -2, -56, -126, -114, 75, 56, 122, -110, 5, 69, -36, 126, -115, 47, 27, -36, -81, 120, -46, -3, 85, 64, -118, 66, 60, 80, 84, -20, 31, -83, -122, -107, 94, 104, -19, -18, -37, -104, -38, 119, -84, 88, 124, 60, 47, -3, -69, 124, 14, -86, 50, 93, -11, 55, -22, 34, -125, -95, 44, 12, -1, 22, 107, 76, 62, 16, 66, 13, -59, 111, 58, -46, 83, -103, 28, 92, -113, 87, 91, -100, -18, -23, -110, 61, -107, 108, 74, -126, 99, 106, -52, -84, 95, 107, 11, -20, 44, 72, -94, -19, 30, -55, -102, -78, 13, 103, 110, -4, 111, -103, 7, -128, -7});
   }

   public final void dI() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (!a.a[$np_H4Kf8L[3]] && !a.a[$np_H4Kf8L[6]]) {
         if (a.a[$np_H4Kf8L[28]] || a.a[$np_H4Kf8L[5]]) {
            this.bY += $np_H4Kf8L[1];
            if (this.bY > i.length - $np_H4Kf8L[1]) {
               this.bY = $np_H4Kf8L[2];
            }
         }
      } else {
         this.bY -= $np_H4Kf8L[1];
         if (this.bY < 0) {
            this.bY = i.length - $np_H4Kf8L[1];
         }
      }

      if (a.n && a.b(this.ce + $np_H4Kf8L[15], this.cf + $np_H4Kf8L[34], this.bW - $np_H4Kf8L[15], $np_H4Kf8L[8])) {
         if (a.m) {
            this.bY = (a.c - (this.cf + $np_H4Kf8L[34])) / $np_H4Kf8L[25];
         }

         if (L.equals("") && v.equals("")) {
            if (this.bY >= 0 && this.bY < a[$np_H4Kf8L[2]].length) {
               a[$np_H4Kf8L[2]][this.bY].hY();
            }
         } else if (this.bY >= 0 && this.bY < a[$np_H4Kf8L[1]].length) {
            a[$np_H4Kf8L[1]][this.bY].hY();
         }
      }

      super.dI();
      a.h();
   }

   public final void dH() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (L.equals("") && v.equals("")) {
         if (this.bY >= 0 && this.bY < a[$np_H4Kf8L[2]].length) {
            super.az = a[$np_H4Kf8L[2]][this.bY];
         }
      } else if (this.bY >= 0 && this.bY < a[$np_H4Kf8L[1]].length) {
         super.az = a[$np_H4Kf8L[1]][this.bY];
      }

      if ((bP.bY += $np_H4Kf8L[1]) > a.h * $np_H4Kf8L[23] + $np_H4Kf8L[7]) {
         bP.bY = $np_H4Kf8L[7];
      }

      super.dH();
      if (B.aD && B.r.length > 0 && B.c != null) {
         if (!B.aF) {
            B.aF = (boolean)$np_H4Kf8L[1];
            B.t = B.a(B.r);
         }

         Calendar var1;
         (var1 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_xYfaB6));
         int var2 = var1.get($np_H4Kf8L[4]);
         int var3 = var1.get($np_H4Kf8L[29]) * $np_H4Kf8L[33] + var1.get($np_H4Kf8L[30]);

         for(int var4 = $np_H4Kf8L[2]; var4 < B.r.length; ++var4) {
            if (B.t[var4] != var2 && var3 >= B.r[var4]) {
               B.t[var4] = var2;
               if (!B.aE || !B.a(B.s, B.r[var4])) {
                  B.aF = (boolean)$np_H4Kf8L[2];
                  bA.cv = (boolean)$np_H4Kf8L[2];
                  bA.cu = (boolean)$np_H4Kf8L[2];
                  bA.J();
                  break;
               }
            }
         }
      } else if (B.aF) {
         B.aF = (boolean)$np_H4Kf8L[2];
      }

      bu.a(this);
   }

   public final void a(int var1, Object var2) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (var1 >= $np_H4Kf8L[36]) {
         if (bD.a().aE()) {
            bD.a().cU();
         }

         int var6 = var1 - $np_H4Kf8L[36];
         a.a.a = (boolean)$np_H4Kf8L[2];
         GameMidlet.a = GameMidlet.b[var6];
         GameMidlet.a = GameMidlet.a[var6];
         GameMidlet.b = GameMidlet.a[var6];
         bG.c($s_6MtQjU, var6);
         a.a.bR = var6;
      } else {
         switch (var1) {
            case 1000:
               if (aP() && !L.equals("")) {
                  a.a(bM.hi, new bZ(bM.hk, this, $np_H4Kf8L[37], (Object)null), new bZ(bM.aP, a.a, $np_H4Kf8L[38], (Object)null));
                  return;
               }

               this.hX();
               bK.a().b("-1", $s_oRwgDv, $s_ch7Seq);
               return;
            case 1001:
               if (aP() && !L.equals("") && v.equals("")) {
                  a.a(bM.hi, new bZ(bM.hn, this, $np_H4Kf8L[39], (Object)null), new bZ(bM.aP, a.a, $np_H4Kf8L[38], (Object)null));
                  return;
               }

               a.a.bN();
               return;
            case 1002:
               bW var3 = this;
               cu var4 = new cu();

               for(int var5 = $np_H4Kf8L[2]; var5 < GameMidlet.a.length; ++var5) {
                  var4.addElement(new bZ(GameMidlet.a[var5], var3, var5 + $np_H4Kf8L[36], (Object)null));
               }

               a.a.b(var4);
               if (bG.f($s_6MtQjU) != $np_H4Kf8L[0] && !a.f) {
                  a.a.bR = GameMidlet.a[bG.f($s_6MtQjU)];
               }

               return;
            case 1003:
               bA.cu = (boolean)$np_H4Kf8L[2];
               this.hX();
               if (!v.equals("")) {
                  L = v;
                  o = w;
                  v = "";
                  w = "";
                  bG.e($s_ud6MTD, L);
                  bG.e($s_kWgwL9, o);
               }

               cr.ap($s_LNAafv + L + $s_qSvh4E + bD.a().aE());
               bK.a().b(L, o, $s_ch7Seq);
               return;
            case 10001:
               bA.cu = (boolean)$np_H4Kf8L[2];
               this.hX();
               bK.a().b("-1", $s_oRwgDv, $s_ch7Seq);
               if (!v.equals("")) {
                  L = v;
                  o = w;
                  v = "";
                  w = "";
                  bG.e($s_ud6MTD, L);
                  bG.e($s_kWgwL9, o);
                  return;
               }
            default:
               return;
            case 10004:
               a.a = null;
               a.a.bN();
         }
      }
   }

   public static boolean aP() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      return (boolean)(L == null || !L.startsWith($s_cTRKqe) && !L.equals("") ? $np_H4Kf8L[2] : $np_H4Kf8L[1]);
   }

   public final void a(aL var1) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      var1.u($np_H4Kf8L[2]);
      var1.f($np_H4Kf8L[2], $np_H4Kf8L[2], a.h, a.i);
      var1.a(bR.h, a.j - bR.h.getWidth() / $np_H4Kf8L[3], this.cf + $np_H4Kf8L[15] - bR.h.getHeight() / $np_H4Kf8L[3], $np_H4Kf8L[2]);
      if (!a.f && a.a.bR == $np_H4Kf8L[0]) {
         a.a.bR = $np_H4Kf8L[2];
      }

      int var2 = this.cf + $np_H4Kf8L[24];

      for(int var3 = $np_H4Kf8L[2]; var3 < i.length; ++var3) {
         var1.u(aF.a);
         var1.f(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27]);
         aF.b(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27], var1);
         if (var3 == this.bY) {
            var1.u(aF.bR);
            var1.f(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27]);
            aF.b(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27], var1);
         }

         if (var3 < i.length) {
            if (L.equals("") && v.equals("")) {
               if (var3 == $np_H4Kf8L[3]) {
                  String var6 = GameMidlet.a[bG.f($s_6MtQjU)];
                  aK.e.a(var1, i[var3] + var6, this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
               } else {
                  aK.e.a(var1, i[var3], this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
               }
            } else if (var3 == 0) {
               aK.e.a(var1, i[var3] + (!v.equals("") ? ": " + v : (L.startsWith($s_cTRKqe) ? "" : ": " + L)), this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
            } else if (var3 == $np_H4Kf8L[23]) {
               String var4 = GameMidlet.a[bG.f($s_6MtQjU)];
               aK.e.a(var1, i[var3] + var4, this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
            } else {
               aK.e.a(var1, i[var3], this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
            }
         }
      }

      if (B.aD && B.aF && B.r.length > 0 && a.a == null) {
         Calendar var5;
         (var5 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_xYfaB6));
         String var7 = e(var5.get($np_H4Kf8L[29])) + ":" + e(var5.get($np_H4Kf8L[30])) + ":" + e(var5.get($np_H4Kf8L[31]));
         aK.j.a(var1, $s_nGt0VC + B.c(), $np_H4Kf8L[4], $np_H4Kf8L[4], $np_H4Kf8L[2], aK.k);
         aK.j.a(var1, $s_1IY6KK.concat(String.valueOf(var7)), $np_H4Kf8L[4], $np_H4Kf8L[32], $np_H4Kf8L[2], aK.k);
      }

      if (a.a == null) {
         aF.a(var1, super.ay, super.az, super.aw);
      }

      super.a(var1);
   }

   // $FF: synthetic method
   private static void $npi_ggv79l() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      String var0 = $s_v7M30m;
      int var1 = var0.length() / 4;
      $np_H4Kf8L = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_H4Kf8L[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_l9QqI0UT(byte[] var0) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-118, 122, -24, 70, 76, 42, 46, -83, -93, 78, -55, -103, -19, -104, 62, -11};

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
