import java.util.Calendar;
import java.util.TimeZone;
import nso.GameMidlet;

public final class bW extends cq implements cb {
   private int bW;
   // $FF: synthetic field
   private static String $s_xYfaB6;
   private static bZ at;
   // $FF: synthetic field
   private static String $s_v7M30m;
   // $FF: synthetic field
   private static int $op_f80xLR;
   private int cf;
   // $FF: synthetic field
   private static String $s_dhxubD;
   // $FF: synthetic field
   private static String $s_DnjB1P;
   private static int g;
   private int bY;
   private static bZ[][] a;
   private static bZ au;
   private static String[] j;
   // $FF: synthetic field
   private static String $s_LNAafv;
   public static String o;
   public static String L;
   private static bZ av;
   public static String v;
   // $FF: synthetic field
   private static String $s_nGt0VC;
   // $FF: synthetic field
   private static String $s_ch7Seq;
   private int ce;
   // $FF: synthetic field
   private static String $s_qSvh4E;
   // $FF: synthetic field
   private static String $s_ud6MTD;
   // $FF: synthetic field
   private static String $s_cTRKqe;
   public static String w;
   // $FF: synthetic field
   private static String $s_PK4lfv;
   // $FF: synthetic field
   private static String $s_6MtQjU;
   // $FF: synthetic field
   private static String $s_1IY6KK;
   // $FF: synthetic field
   private static String $s_kWgwL9;
   private int bX;
   private static bZ ap;
   // $FF: synthetic field
   private static String $s_oRwgDv;
   // $FF: synthetic field
   private static int[] $np_H4Kf8L;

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

   // $FF: synthetic method
   private static String $d_l9QqI0UT(byte[] var0) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{19, 85, -113, -22, -125, -65, -1, 69, 98, -24, 42, -67, -53, -8, 125, -126};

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

   public final void dI() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (!a.a[$np_H4Kf8L[3]] && !a.a[$np_H4Kf8L[6]]) {
         if (a.a[$np_H4Kf8L[28]] || a.a[$np_H4Kf8L[5]]) {
            this.bY += $np_H4Kf8L[1];
            if (this.bY > j.length - $np_H4Kf8L[1]) {
               this.bY = $np_H4Kf8L[2];
            }
         }
      } else {
         this.bY -= $np_H4Kf8L[1];
         if (this.bY < 0) {
            this.bY = j.length - $np_H4Kf8L[1];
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

      for(int var3 = $np_H4Kf8L[2]; var3 < j.length; ++var3) {
         var1.u(aF.a);
         var1.f(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27]);
         aF.b(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27], var1);
         if (var3 == this.bY) {
            var1.u(aF.bR);
            var1.f(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27]);
            aF.b(this.ce + $np_H4Kf8L[15], var2 + var3 * $np_H4Kf8L[25], this.bW - $np_H4Kf8L[26], $np_H4Kf8L[27], var1);
         }

         if (var3 < j.length) {
            if (L.equals("") && v.equals("")) {
               if (var3 == $np_H4Kf8L[3]) {
                  String var6 = GameMidlet.a[bG.f($s_6MtQjU)];
                  aK.e.a(var1, j[var3] + var6, this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
               } else {
                  aK.e.a(var1, j[var3], this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
               }
            } else if (var3 == 0) {
               aK.e.a(var1, j[var3] + (!v.equals("") ? ": " + v : (L.startsWith($s_cTRKqe) ? "" : ": " + L)), this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
            } else if (var3 == $np_H4Kf8L[23]) {
               String var4 = GameMidlet.a[bG.f($s_6MtQjU)];
               aK.e.a(var1, j[var3] + var4, this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
            } else {
               aK.e.a(var1, j[var3], this.ce + this.bW / $np_H4Kf8L[3], var2 + var3 * $np_H4Kf8L[25] + $np_H4Kf8L[28], $np_H4Kf8L[3]);
            }
         }
      }

      if (B.aD && B.aF && B.w.length > 0 && a.a == null) {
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

   private static String e(int var0) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      return var0 < $np_H4Kf8L[15] ? "0".concat(String.valueOf(var0)) : String.valueOf(var0);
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
         j = var3;
      } else {
         String[] var2 = new String[$np_H4Kf8L[6]];
         var2[$np_H4Kf8L[2]] = bM.hk;
         var2[$np_H4Kf8L[1]] = bM.hj;
         var2[$np_H4Kf8L[3]] = bM.hl;
         var2[$np_H4Kf8L[23]] = bM.hm;
         j = var2;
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
      if (B.aD && B.w.length > 0 && B.c != null) {
         if (!B.aF) {
            B.aF = (boolean)$np_H4Kf8L[1];
            B.y = B.a(B.w);
         }

         Calendar var1;
         (var1 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_xYfaB6));
         int var2 = var1.get($np_H4Kf8L[4]);
         int var3 = var1.get($np_H4Kf8L[29]) * $np_H4Kf8L[33] + var1.get($np_H4Kf8L[30]);

         for(int var4 = $np_H4Kf8L[2]; var4 < B.w.length; ++var4) {
            if (B.y[var4] != var2 && var3 >= B.w[var4]) {
               B.y[var4] = var2;
               if (!B.aE || !B.a(B.x, B.w[var4])) {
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

   private void hX() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (!bD.a().e) {
         a.a($np_H4Kf8L[4]);
      }

      a.l();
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
   private static void $init_JkqbnE() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      $s_6MtQjU = $d_l9QqI0UT(new byte[]{-106, -28, -68, 120, 94, -113, -61, 114, 1, 16, 2});
      $s_dhxubD = $d_l9QqI0UT(new byte[]{-106, -17, -107, 22, 94, -110, -43, 98, 14, -73, -12, -37, -25});
      $s_DnjB1P = $d_l9QqI0UT(new byte[]{-115, -102, -79, -24, -110, -115, 5, -69});
      $s_PK4lfv = $d_l9QqI0UT(new byte[]{111, -111, -78, 11, 68, -110, -28, -61});
      $s_cTRKqe = $d_l9QqI0UT(new byte[]{109, -27, -80, 26, 64, -113, -39, 29});
      $s_xYfaB6 = $d_l9QqI0UT(new byte[]{-80, -123, -84, 80, 12, -58, 26});
      $s_nGt0VC = $d_l9QqI0UT(new byte[]{-66, -19, 76, 28, 21, -75, -40, 116, 30, -84, 14, 65, 6, -34});
      $s_1IY6KK = $d_l9QqI0UT(new byte[]{-65, 63, 126, 38, 21, -104, -34, -2, -56, 127, 32, -75, 87, 76, -66, -86, 121, -24});
      $s_oRwgDv = $d_l9QqI0UT(new byte[]{-82, -96, -115, 91, 14, 0, 51});
      $s_ch7Seq = $d_l9QqI0UT(new byte[]{-81, -92, -117, 93, 2, 76, -4});
      $s_ud6MTD = $d_l9QqI0UT(new byte[]{-98, -97, -67, 120, -127});
      $s_kWgwL9 = $d_l9QqI0UT(new byte[]{105, -111, 77, 24, 100, 17});
      $s_LNAafv = $d_l9QqI0UT(new byte[]{-124, -122, -111, 116, 122, -77, -22, -67, 3, -77, -55, 65, -11, -113, -23, -73, 15, -107, -63});
      $s_qSvh4E = $d_l9QqI0UT(new byte[]{-33, 82, 74, 10, 67, 66, -121, -85, 66, -20, 49, 65, -9, -77, -30, -8, 66, 79, -68, -38, 97, 18, 54, 48});
      $s_v7M30m = $d_l9QqI0UT(new byte[]{60, 51, 29, -20, -16, -64, 116, -36, -73, 18, 64, 34, 18, 44, 116, -118, 41, -94, 48, 121, 5, 81, 25, -30, -25, 34, -112, -113, -30, -4, 68, -34, 89, -46, 96, -21, -43, -95, -23, 127, -71, 114, -32, -127, -12, -109, -108, 42, -119, 64, -48, 31, -91, -15, -124, -99, 7, -126, 48, -41, -126, -100, -28, -68, 25, 50, -128, -17, -80, 7, -119, 93, 119, -56, 0, 97, 116, 46, 123, 74, -23, 97, -80, -65, 69, 17, -15, -83, -89, -31, -105, -23, 34, 60, -7, 93, -74, -110, 32, -120, -48, -73, 41, -3, -112, 113, 95, -63, -14, 12, -87, -22, 73, -62, 94, 95, -27, -79, 36, -51, -57, 66, -28, -111, -62, -36, 64, 58, 121, -14, 88, 47, -75, -127, 60, 29, 55, -110, -36, -95, -110, -84, 3, 10, -87, 34, -97, -1, -123, -47, 93, 109, 103, -94, 109, 113, 98, 124, 63, 90, -39, -92, -64, -49, 85, 120, -122, -67, 87, 16, -90, -45, 50, 76, -51, -66, -128, -7});
   }
}
