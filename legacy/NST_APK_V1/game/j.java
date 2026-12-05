import java.util.Calendar;
import java.util.TimeZone;

public class j extends c {
   private static boolean H;
   // $FF: synthetic field
   private static String $s_Mp0Os8;
   private int U;
   // $FF: synthetic field
   private static String $s_mSwHxH;
   // $FF: synthetic field
   private static String $s_oHavQf;
   private boolean R;
   private long w;
   private static final int[] m;
   // $FF: synthetic field
   private static String $s_mqlp2o;
   private static boolean I;
   private static final int[] n;
   // $FF: synthetic field
   private static String $s_77uhur;
   private int Y;
   // $FF: synthetic field
   private static int[] $np_cX8pLO;
   private int W;
   public static boolean N;
   // $FF: synthetic field
   private static String $s_nT1VyJ;
   private boolean Q;
   private static boolean K;
   private static boolean G;
   // $FF: synthetic field
   private static String $s_fF1Rq9;
   private static boolean L;
   private static final int[] l;
   private static final String[] c;
   // $FF: synthetic field
   private static String $s_myGzcc;
   // $FF: synthetic field
   private static int $op_ubi8lw;
   // $FF: synthetic field
   private static String $s_o3KOaB;
   private int X;
   private long x;
   // $FF: synthetic field
   private static String $s_xIzYiN;
   // $FF: synthetic field
   private static String $s_bd0g7V;
   // $FF: synthetic field
   private static String $s_rqU5ib;
   // $FF: synthetic field
   private static String $s_n2oFHV;
   // $FF: synthetic field
   private static String $s_jDDV2R;
   // $FF: synthetic field
   private static String $s_htKgKe;
   public static boolean M;
   public static boolean O;
   private static boolean J;
   private int V;
   private long y;
   // $FF: synthetic field
   private static String $s_Twm1D4;
   private boolean P;
   // $FF: synthetic field
   private static String $s_Y9mMiR;
   // $FF: synthetic field
   private static String $s_9oWrI4;

   public j() {
      this.U = $np_cX8pLO[0];
      this.V = $np_cX8pLO[0];
      this.Y = $np_cX8pLO[0];
   }

   static {
      $init_XO6OIV();
      $npi_mYY8vv();
      int[] var10000 = new int[$np_cX8pLO[19]];
      var10000[$np_cX8pLO[1]] = $np_cX8pLO[20];
      var10000[$np_cX8pLO[4]] = $np_cX8pLO[21];
      var10000[$np_cX8pLO[15]] = $np_cX8pLO[22];
      var10000[$np_cX8pLO[23]] = $np_cX8pLO[24];
      var10000[$np_cX8pLO[25]] = $np_cX8pLO[26];
      var10000[$np_cX8pLO[27]] = $np_cX8pLO[28];
      l = var10000;
      var10000 = new int[$np_cX8pLO[19]];
      var10000[$np_cX8pLO[1]] = $np_cX8pLO[29];
      var10000[$np_cX8pLO[4]] = $np_cX8pLO[30];
      var10000[$np_cX8pLO[15]] = $np_cX8pLO[31];
      var10000[$np_cX8pLO[23]] = $np_cX8pLO[32];
      var10000[$np_cX8pLO[25]] = $np_cX8pLO[33];
      var10000[$np_cX8pLO[27]] = $np_cX8pLO[34];
      m = var10000;
      var10000 = new int[$np_cX8pLO[19]];
      var10000[$np_cX8pLO[1]] = $np_cX8pLO[35];
      var10000[$np_cX8pLO[4]] = $np_cX8pLO[36];
      var10000[$np_cX8pLO[15]] = $np_cX8pLO[37];
      var10000[$np_cX8pLO[23]] = $np_cX8pLO[38];
      var10000[$np_cX8pLO[25]] = $np_cX8pLO[39];
      var10000[$np_cX8pLO[27]] = $np_cX8pLO[3];
      n = var10000;
      String[] var2 = new String[$np_cX8pLO[19]];
      var2[$np_cX8pLO[1]] = "35";
      var2[$np_cX8pLO[4]] = "45";
      var2[$np_cX8pLO[15]] = "55";
      var2[$np_cX8pLO[23]] = "65";
      var2[$np_cX8pLO[25]] = "75";
      var2[$np_cX8pLO[27]] = "95";
      c = var2;
   }

   private boolean p() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      return (boolean)(h() != $np_cX8pLO[3] ? $np_cX8pLO[4] : $np_cX8pLO[1]);
   }

   private cC b() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (this.p() && this.Q) {
         if (System.currentTimeMillis() - this.y > 45000L) {
            this.i($s_rqU5ib);
            return null;
         } else if (cF.W == this.U && cF.Y == this.V) {
            if (bP.U.size() == 0) {
               return null;
            } else {
               cC var1 = null;
               int var2 = $np_cX8pLO[0];

               for(int var3 = $np_cX8pLO[1]; var3 < bP.U.size(); ++var3) {
                  cC var4;
                  if ((var4 = (cC)bP.U.elementAt(var3)) != null && var4.dU > 0 && var4.id != 0 && var4.id != $np_cX8pLO[4] && var4.eh == this.P && var4.b == this.Y && (this.P || !I.a(var4))) {
                     int var5 = Math.abs(var4.hY - this.W);
                     int var6 = Math.abs(var4.hZ - this.X);
                     if (var5 <= $np_cX8pLO[5] && var6 <= $np_cX8pLO[6]) {
                        int var7 = var5 > var6 ? var5 : var6;
                        if (var1 == null || var7 < var2) {
                           var1 = var4;
                           var2 = var7;
                        }
                     }
                  }
               }

               if (var1 == null) {
                  System.out.println($s_htKgKe + cF.W + $s_bd0g7V + cF.Y + $s_mqlp2o + this.W + "," + this.X + $s_Y9mMiR + this.Y);
                  this.i($s_nT1VyJ);
                  return null;
               } else {
                  System.out.println($s_oHavQf + cF.W + $s_bd0g7V + cF.Y + $s_mSwHxH + var1.S + "/S" + var1.b + $s_9oWrI4 + var1.hY + "," + var1.hZ + ")");
                  return var1;
               }
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void i(String var1) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (this.Q) {
         System.out.println($s_o3KOaB.concat(String.valueOf(var1)));
      }

      this.M();
   }

   public static void P() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (N && !M) {
         B.az();
         y.b(1000L);
         bA.cN();
         N = (boolean)$np_cX8pLO[1];
      }

   }

   // $FF: synthetic method
   private static String $d_mwAOUNyb(byte[] var0) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-24, 58, 71, 17, 106, 63, 96, -86, 3, 7, -123, 39, 36, -120, 104, 79};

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

   public static int a(int var0, int var1, int var2, int var3) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var4;
      if ((var4 = (var0 - var2) * (var0 - var2) + (var1 - var3) * (var1 - var3)) <= 0) {
         return $np_cX8pLO[1];
      } else {
         int var5 = (var4 + $np_cX8pLO[4]) / $np_cX8pLO[15];

         int var6;
         do {
            var6 = var5;
            var5 = var5 / $np_cX8pLO[15] + var4 / (var5 << $np_cX8pLO[4]);
         } while(Math.abs(var6 - var5) > $np_cX8pLO[4]);

         return var5;
      }
   }

   protected void F() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (a(aM.f())) {
         this.K();
         a((boolean)$np_cX8pLO[1]);
      } else {
         this.R = (boolean)$np_cX8pLO[1];
         if (bP.L.size() > $np_cX8pLO[4]) {
            bK.a().dr();
         }

         if (h() == $np_cX8pLO[3]) {
            this.N();
         } else if (cF.W == super.F) {
            int var1 = this.a(aM.bG, aM.bH, aM.bI);
            cC var2;
            if ((var2 = this.b()) != null) {
               long var3 = this.a();
               this.a($np_cX8pLO[0], var1, var2);
               if (this.a() > var3) {
                  this.L();
               }

            } else {
               this.d($np_cX8pLO[0], var1);
            }
         } else {
            this.a(super.F, super.G, $np_cX8pLO[0], $np_cX8pLO[0]);
         }
      }
   }

   private static int g() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var0 = aM.f().cw;

      for(int var1 = $np_cX8pLO[1]; var1 < l.length; ++var1) {
         if (var0 >= l[var1] && var0 <= m[var1]) {
            return var1;
         }
      }

      return $np_cX8pLO[0];
   }

   void e(int var1, int var2) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      aM var3 = aM.f();
      if (this.p() && var3 != null && a(var3) && var1 != cF.W) {
         this.K();
      }
   }

   public static void Q() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var0 = $np_cX8pLO[17];
      cA var1 = null;
      aM var2 = aM.f();

      for(int var3 = $np_cX8pLO[1]; var3 < bP.S.size(); ++var3) {
         cA var4 = (cA)bP.S.elementAt(var3);
         int var5 = a(var2.ck, var2.cl, var4.hS, var4.hT);
         if ((var0 == $np_cX8pLO[0] || var5 < var0) && (B.b(var4.a) || var2.a.E == $np_cX8pLO[4] && var4.a.L == $np_cX8pLO[18]) && (B.j() > $np_cX8pLO[15] || var4.a.y == $np_cX8pLO[16] || var4.a.cl && B.e(var4.a.L))) {
            var0 = var5;
            var1 = var4;
         }
      }

      if (var1 != null) {
         bK.a().Q(var1.hW);
      }

   }

   // $FF: synthetic method
   private static void $npi_mYY8vv() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      String var0 = $s_myGzcc;
      int var1 = var0.length() / 4;
      $np_cX8pLO = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_cX8pLO[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   void e(cC var1) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (this.p() && !this.Q && var1 != null && var1.dU > 0 && var1.id != 0 && var1.id != $np_cX8pLO[4] && cF.q(cF.W)) {
         this.U = cF.W;
         this.V = cF.Y;
         this.W = var1.hY;
         this.X = var1.hZ;
         this.Y = var1.b;
         this.P = var1.eh;
         this.x = System.currentTimeMillis();
      }
   }

   public static boolean q() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      for(int var0 = $np_cX8pLO[1]; var0 < bP.S.size(); ++var0) {
         if (((cA)bP.S.elementAt(var0)).a.y == $np_cX8pLO[16]) {
            return (boolean)$np_cX8pLO[4];
         }
      }

      return (boolean)$np_cX8pLO[1];
   }

   private void N() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var1 = b($np_cX8pLO[7]);
      int var2 = b($np_cX8pLO[8]);
      if ((cF.W == $np_cX8pLO[3] || cF.W == $np_cX8pLO[9] || cF.W == $np_cX8pLO[10]) && aM.dr == 0 && (G || H || I || J || K || L)) {
         G = (boolean)$np_cX8pLO[1];
         H = (boolean)$np_cX8pLO[1];
         I = (boolean)$np_cX8pLO[1];
         J = (boolean)$np_cX8pLO[1];
         K = (boolean)$np_cX8pLO[1];
         L = (boolean)$np_cX8pLO[1];
         super.F = $np_cX8pLO[3];
      }

      if (!G && !H && !I) {
         if (cF.W != $np_cX8pLO[3]) {
            this.a($np_cX8pLO[3], $np_cX8pLO[2], $np_cX8pLO[0], $np_cX8pLO[0]);
            return;
         }

         if (!q() && J) {
            G = (boolean)$np_cX8pLO[4];
            y.b(250L);
            return;
         }

         if (!J && !q()) {
            this.d($np_cX8pLO[11], $np_cX8pLO[0]);
            return;
         }

         if (q()) {
            J = (boolean)$np_cX8pLO[4];
            Q();
            return;
         }
      } else if (G && !H && !I) {
         if (cF.W != $np_cX8pLO[9]) {
            this.a($np_cX8pLO[9], $np_cX8pLO[2], $np_cX8pLO[0], $np_cX8pLO[0]);
            return;
         }

         if (!q() && K) {
            H = (boolean)$np_cX8pLO[4];
            y.b(250L);
            return;
         }

         if (!K && !q()) {
            this.d($np_cX8pLO[12], $np_cX8pLO[0]);
            return;
         }

         if (q()) {
            K = (boolean)$np_cX8pLO[4];
            Q();
            return;
         }
      } else if (G && H && !I) {
         if (cF.W != $np_cX8pLO[10]) {
            this.a($np_cX8pLO[10], $np_cX8pLO[2], $np_cX8pLO[0], $np_cX8pLO[0]);
            return;
         }

         if (L && !q()) {
            I = (boolean)$np_cX8pLO[4];
            y.b(250L);
            return;
         }

         if (!L && !q()) {
            if (var1 == N.bp || var1 == N.bp + $np_cX8pLO[4] && var2 < N.bo) {
               if (aM.dr < $np_cX8pLO[14]) {
                  this.d($np_cX8pLO[13], $np_cX8pLO[0]);
                  return;
               }

               if (System.currentTimeMillis() - this.w >= 30000L) {
                  B.m($s_Twm1D4);
                  this.w = System.currentTimeMillis();
                  O();
                  P();
               }
            } else {
               this.d($np_cX8pLO[13], $np_cX8pLO[0]);
            }
         }

         if (q()) {
            L = (boolean)$np_cX8pLO[4];
            Q();
            return;
         }
      } else if (G && H && I) {
         if (cF.W != $np_cX8pLO[3] && cF.W != $np_cX8pLO[9] && cF.W != $np_cX8pLO[10]) {
            this.a($np_cX8pLO[3], $np_cX8pLO[2], $np_cX8pLO[0], $np_cX8pLO[0]);
            return;
         }

         if (System.currentTimeMillis() - this.w >= 30000L) {
            B.m($s_77uhur);
            this.w = System.currentTimeMillis();
            O();
            P();
         }
      }

   }

   public void J() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      super.s();
      super.F = h();
      super.w = cF.q(h());
      super.G = $np_cX8pLO[2];
      G = (boolean)$np_cX8pLO[1];
      H = (boolean)$np_cX8pLO[1];
      I = (boolean)$np_cX8pLO[1];
      J = (boolean)$np_cX8pLO[1];
      K = (boolean)$np_cX8pLO[1];
      L = (boolean)$np_cX8pLO[1];
      if (O) {
         O = (boolean)$np_cX8pLO[1];
      }

      this.M();
   }

   public String toString() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      return $s_n2oFHV + b();
   }

   private void L() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (this.Q) {
         this.Q = (boolean)$np_cX8pLO[1];
         this.y = 0L;
         System.out.println($s_fF1Rq9);
      }
   }

   // $FF: synthetic method
   private static void $init_XO6OIV() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      $s_xIzYiN = $d_mwAOUNyb(new byte[]{56, 37, -112, 86, -30, -90, 9, 56, 9, 93, 107, -31, 71, 48, 95, 80, 21, -60});
      $s_Mp0Os8 = $d_mwAOUNyb(new byte[]{82, 10, -85, 26, -57, -91, 117, -50, 31, 126, 103, 32, 65, 8, 55, 115, -55, -1, 120, 117, -20, -45, 30});
      $s_bd0g7V = $d_mwAOUNyb(new byte[]{25, 45, -113, -94, -36, 40, -91});
      $s_mqlp2o = $d_mwAOUNyb(new byte[]{25, 58, -32, 106, -23, 74, 108});
      $s_Y9mMiR = $d_mwAOUNyb(new byte[]{0, -46, -102, 106, 41, -127});
      $s_jDDV2R = $d_mwAOUNyb(new byte[]{25, 20, -106, -96, -90, 93, 70, 80});
      $s_rqU5ib = $d_mwAOUNyb(new byte[]{72, 39, -120, 26, -87, -127, 8, 23, -123});
      $s_htKgKe = $d_mwAOUNyb(new byte[]{82, 10, -85, 26, -57, -91, 117, -50, 31, 126, 103, 32, 71, 16, 50, 69, -55, -1, 120, 117, -20, -58, -1});
      $s_nT1VyJ = $d_mwAOUNyb(new byte[]{72, 39, -120, 94, -20, -125, 19, -26, 33, 93, 113, -14, -67, 116, 66, 89, -105, -41, -26});
      $s_oHavQf = $d_mwAOUNyb(new byte[]{82, 10, -85, 26, -57, -91, 117, -50, 31, 126, 103, 32, 90, 16, 53, -120, -108, -61, 103, -70, 119, -76});
      $s_mSwHxH = $d_mwAOUNyb(new byte[]{25, 38, -120, -89, -86, -123, 18, -42, 31, 57, 33});
      $s_9oWrI4 = $d_mwAOUNyb(new byte[]{25, 19, -101, 106, -23, -61, 30});
      $s_fF1Rq9 = $d_mwAOUNyb(new byte[]{82, 10, -85, 26, -57, -91, 117, -50, 31, 126, 103, 32, 81, 21, 36, 119, -5, 2, 105, -126, -128, -61, 89, 89, 95, 105, -77, -29, 77, -20, 104, -53, -3, -127, 53, -6, 85, 33, -88, -125, -122, 99});
      $s_o3KOaB = $d_mwAOUNyb(new byte[]{82, 10, -85, 26, -57, -91, 117, -50, 31, 126, 103, 32, 81, 21, 36, 119, -5, 2, 105, -126, -128, -61, 89, 89, 95, 54, -128});
      $s_Twm1D4 = $d_mwAOUNyb(new byte[]{81, 33, -107, 92, -15, 83, 70, 61, 61, 72, 125, 47, 115, -109, -22});
      $s_77uhur = $d_mwAOUNyb(new byte[]{81, 33, -107, 92, -15, 83, 70, 61, 61, 72, 125, -6, 74});
      $s_n2oFHV = $d_mwAOUNyb(new byte[]{56, 39, -101, -92, -15, -122, 7, 41, 37, 21, -52, -33, 51, -126, -120, 90, -114, 2, -33, 50});
      $s_myGzcc = $d_mwAOUNyb(new byte[]{-70, 113, 42, -12, 86, -33, -27, 88, 76, 53, 0, 64, -47, -122, -94, -23, 106, -95, -38, 59, 33, 78, -10, 45, -65, 5, -48, -112, -29, -103, -47, -8, 27, -58, -57, -43, -15, 34, 6, 59, 44, 64, -96, -32, -78, -75, 1, 8, -119, 4, 85, -123, -127, -18, 20, -24, -4, -91, 112, -3, 13, -7, 113, 88, -6, 10, 39, 117, 81, -29, -32, 91, -116, -11, 7, 0, 82, 9, -93, 104, -23, -94, 74, 37, 97, 14, 5, -85, 92, -59, -35, -74, 34, 89, -111, -94, 25, 82, -121, 43, 49, 126, -58, -125, 108, 21, -32, -34, -14, 105, -63, -43, 73, 2, -73, -103, -63, -82, 22, -49, 60, 101, -80, -70, -62, -71, 49, 3, 121, 50, -25, -49, -111, -98, 38, 96, -52, -75, -128, -65, -110, -55, 97, -19, -87, -30, 23, 34, -95, -50, 118, -62, 29, 72, -111, -35, -91, -38, 30, 120, -39, -110, -94, 85, 113, 62, 88, -69, -84, -43, 75, 96, 50, 41, 51, -120, 9, 66, -12, -29, 12});
   }

   public static String b() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var0;
      return (var0 = g()) < 0 ? "" : c[var0];
   }

   private void K() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      if (!this.R) {
         this.R = (boolean)$np_cX8pLO[4];
         long var1 = System.currentTimeMillis();
         if (this.p() && cF.q(cF.W) && this.x > 0L && var1 - this.x <= 15000L && this.U == cF.W && this.V == cF.Y) {
            this.Q = (boolean)$np_cX8pLO[4];
            this.y = var1;
            System.out.println($s_Mp0Os8 + this.U + $s_bd0g7V + this.V + $s_mqlp2o + this.W + "," + this.X + $s_Y9mMiR + this.Y + $s_jDDV2R + this.P);
         }
      }
   }

   public static void O() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var0 = b($np_cX8pLO[7]);
      int var1 = b($np_cX8pLO[8]);
      if (M && !N && var0 == N.bp + $np_cX8pLO[4] && var1 == $np_cX8pLO[4]) {
         cu var2;
         (var2 = new cu()).addElement(aM.f());
         bK.a().a(new cu(), var2, $np_cX8pLO[15]);
         M = (boolean)$np_cX8pLO[1];
         B.az();
      }

   }

   public static int h() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      int var0;
      return (var0 = g()) < 0 ? $np_cX8pLO[0] : n[var0];
   }

   private void M() {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      this.U = $np_cX8pLO[0];
      this.V = $np_cX8pLO[0];
      this.W = $np_cX8pLO[1];
      this.X = $np_cX8pLO[1];
      this.Y = $np_cX8pLO[0];
      this.P = (boolean)$np_cX8pLO[1];
      this.x = 0L;
      this.y = 0L;
      this.Q = (boolean)$np_cX8pLO[1];
      this.R = (boolean)$np_cX8pLO[1];
   }

   public static int b(int var0) {
      if ($op_ubi8lw != $op_ubi8lw) {
         int var10000 = $op_ubi8lw;
      }

      Calendar var1;
      (var1 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_xIzYiN));
      return var1.get(var0);
   }
}
