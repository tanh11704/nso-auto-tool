public class w extends c {
   // $FF: synthetic field
   private static String $s_EG5npg;
   private int al;
   // $FF: synthetic field
   private static String $s_Y0vHT2;
   // $FF: synthetic field
   private static String $s_nMLmef;
   // $FF: synthetic field
   private static String $s_604OxU;
   private int aj;
   private int ai;
   // $FF: synthetic field
   private static String $s_V8B0cA;
   private int ag;
   // $FF: synthetic field
   private static String $s_EO0OY7;
   // $FF: synthetic field
   private static String $s_iEFBC6;
   // $FF: synthetic field
   private static String $s_Q7u8Gh;
   // $FF: synthetic field
   private static String $s_E9sTqV;
   private int ah;
   // $FF: synthetic field
   private static String $s_fzC3VG;
   private int af;
   boolean ac;
   private long A;
   private long B;
   // $FF: synthetic field
   private static String $s_EpjknX;
   // $FF: synthetic field
   private static String $s_oEivKx;
   // $FF: synthetic field
   private static int[] $np_G3G8yH;
   public int ab;
   // $FF: synthetic field
   private static String $s_xvrz8d;
   // $FF: synthetic field
   private static String $s_9JXku4;
   private boolean aa;
   private boolean ab;
   // $FF: synthetic field
   private static String $s_18qv3M;
   private int ad;
   // $FF: synthetic field
   private static String $s_Rbw5Eh;
   // $FF: synthetic field
   private static String $s_Fb7jQ2;
   // $FF: synthetic field
   private static String $s_7gx1Sl;
   private int an;
   // $FF: synthetic field
   private static String $s_UgToOm;
   private long z;
   // $FF: synthetic field
   private static String $s_1uhOxe;
   // $FF: synthetic field
   private static String $s_we5u1H;
   private int ak;
   private int ac;
   // $FF: synthetic field
   private static String $s_QCXXJs;
   // $FF: synthetic field
   private static int $op_itExNg;
   private int am;
   // $FF: synthetic field
   private static String $s_aopfPl;
   private int ae;
   // $FF: synthetic field
   private static String $s_Dyky1o;

   public w() {
      this.ac = $np_G3G8yH[0];
      this.ad = $np_G3G8yH[0];
      this.ag = $np_G3G8yH[1];
      this.ah = $np_G3G8yH[0];
      this.ai = $np_G3G8yH[0];
      this.aj = $np_G3G8yH[0];
      this.am = $np_G3G8yH[1];
      this.an = $np_G3G8yH[0];
   }

   static {
      $init_mj0XJs();
      $npi_ae76ya();
   }

   // $FF: synthetic method
   private static String $d_gBvzO8If(byte[] var0) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-42, 26, -23, 34, 39, 27, -116, -113, 121, -26, -65, 40, -93, 40, 17, -102};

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

   private void an() {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      if (!this.aa) {
         this.aa = (boolean)$np_G3G8yH[3];
         this.n($s_fzC3VG);
      }
   }

   private void n(String var1) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      long var2 = System.currentTimeMillis();
      int var4 = this.b();
      int var5 = this.c();
      long var6;
      int var8 = (var6 = this.B > 0L ? var2 - this.B : -1L) < 0L || var6 > 15000L || this.ai != var4 || var5 >= 0 && this.aj != var5 ? $np_G3G8yH[2] : $np_G3G8yH[3];
      int var9 = cE.W != var4 || var5 >= 0 && cE.Y != var5 ? $np_G3G8yH[2] : $np_G3G8yH[3];
      if (this.e()) {
         this.m($s_9JXku4);
      } else if (var8 == 0 && var9 == 0) {
         this.m($s_18qv3M);
      } else {
         aL var10;
         cB var11 = (var10 = aL.f()).b;
         this.ac = var8 != 0 ? this.ai : cE.W;
         this.ad = var8 != 0 ? this.aj : cE.Y;
         this.ae = var8 != 0 ? this.ak : var10.ck;
         this.af = var8 != 0 ? this.al : var10.cl;
         this.ag = $np_G3G8yH[1];
         this.ah = $np_G3G8yH[0];
         if (var8 != 0) {
            this.ag = this.am;
            this.ah = this.an;
         } else if (var11 != null && var11.dU > 0 && var11.id != 0 && var11.id != $np_G3G8yH[3]) {
            this.ae = var11.hY;
            this.af = var11.hZ;
            this.ag = var11.S;
            this.ah = var11.b;
         }

         this.z = var2;
         this.A = 0L;
         this.ab = (boolean)$np_G3G8yH[3];
         System.out.println($s_aopfPl + var1 + $s_EpjknX + this.ac + $s_UgToOm + this.ad + $s_Rbw5Eh + this.ae + "," + this.af + ")");
      }
   }

   protected void G() {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      if (a(aL.f())) {
         this.an();
         if (aL.bY) {
            a((boolean)$np_G3G8yH[3]);
            return;
         }
      } else {
         this.aa = (boolean)$np_G3G8yH[2];
         if (M.aS) {
            if (k.b($np_G3G8yH[6]) == M.bn && k.b($np_G3G8yH[7]) == M.bm) {
               if (k.i() == $np_G3G8yH[8]) {
                  k.O = (boolean)$np_G3G8yH[3];
                  k.P = (boolean)$np_G3G8yH[2];
               }

               B.a.K();
               B.a((c)B.a);
               return;
            }

            if (k.b($np_G3G8yH[6]) == M.bn + $np_G3G8yH[3] && k.b($np_G3G8yH[7]) == M.bm && k.i() == $np_G3G8yH[8]) {
               k.O = (boolean)$np_G3G8yH[2];
               k.P = (boolean)$np_G3G8yH[3];
               B.a.K();
               B.a((c)B.a);
               return;
            }

            if (M.aT) {
               if (k.Q) {
                  B.a.K();
                  B.a((c)B.a);
                  return;
               }

               if (k.b($np_G3G8yH[6]) == M.bp && k.b($np_G3G8yH[7]) == M.bo && B.g($np_G3G8yH[9]) && !k.Q) {
                  bJ.a().G(B.a($np_G3G8yH[9]).eQ);
                  y.b(200L);
               }
            }
         }

         F.bo();
         if (F.R()) {
            return;
         }

         int var1 = this.b();
         int var2 = this.c();
         if (var1 == cE.W && var2 == cE.Y) {
            if (aL.bU && B.M() && B.k() <= $np_G3G8yH[10] && !cE.q(cE.W)) {
               c.x();
               return;
            }

            if (B.aA && a() != null) {
               aL.f().f = a();
               this.i($np_G3G8yH[0]);
               return;
            }

            cB var3;
            if ((var3 = this.a()) != null && H.a(var3)) {
               var3 = null;
            }

            int var4 = this.a(aL.bI, aL.bJ, aL.bK);
            if (var3 == null && this.ab) {
               cB var6;
               if ((var6 = this.a(this.ab, var4)) != null) {
                  var3 = var6;
                  this.c(var6);
               } else {
                  cB var5;
                  if ((var5 = this.a(var4)) != null) {
                     this.c(var5);
                     var3 = var5;
                  }
               }
            }

            this.a(this.ab, var4, var3);
            this.h($np_G3G8yH[0]);
            return;
         }

         this.a(var1, var2, this.d(), this.e());
      }

   }

   public String toString() {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      String var1 = super.v ? $s_E9sTqV : $s_nMLmef;
      return this.ab > 0 && this.ab < cB.a.length ? var1 + " " + cB.a[this.ab].E : var1;
   }

   void f(cB var1) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      if (var1 != null && var1.dU > 0 && var1.id != 0 && var1.id != $np_G3G8yH[3] && !this.e()) {
         this.ai = cE.W;
         this.aj = cE.Y;
         this.ak = var1.hY;
         this.al = var1.hZ;
         this.am = var1.S;
         this.an = var1.b;
         this.B = System.currentTimeMillis();
      }
   }

   private cB a(int var1) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      if (!this.ab) {
         return null;
      } else if (this.e()) {
         this.m($s_7gx1Sl);
         return null;
      } else {
         long var2;
         if ((var2 = System.currentTimeMillis()) - this.z > 45000L) {
            this.m($s_Fb7jQ2);
            return null;
         } else if (cE.W == this.ac && cE.Y == this.ad) {
            if (this.A == 0L) {
               this.A = var2;
               System.out.println($s_604OxU + cE.W + $s_UgToOm + cE.Y);
            }

            cB var4;
            if ((var4 = this.a(this.ae, this.af, this.ab, var1, $np_G3G8yH[4], $np_G3G8yH[5])) == null) {
               System.out.println($s_we5u1H + cE.W + $s_UgToOm + cE.Y + $s_Rbw5Eh + this.ae + "," + this.af + ")");
               this.m($s_V8B0cA);
               return null;
            } else {
               System.out.println($s_QCXXJs + cE.W + $s_UgToOm + cE.Y + $s_1uhOxe + var4.S + "/S" + var4.b + $s_iEFBC6 + var4.hY + "," + var4.hZ + ")");
               this.m($s_Y0vHT2);
               return var4;
            }
         } else {
            return null;
         }
      }
   }

   public void a(int var1, int var2, int var3) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      super.s();
      this.ac = (boolean)$np_G3G8yH[2];
      super.F = var2;
      super.G = var3;
      this.ab = var1;
      super.w = cE.s(var2);
      this.m($s_xvrz8d);
      this.aa = (boolean)$np_G3G8yH[2];
      this.ai = $np_G3G8yH[0];
      this.aj = $np_G3G8yH[0];
      this.am = $np_G3G8yH[1];
      this.an = $np_G3G8yH[0];
      this.B = 0L;
   }

   public static void f(int var0, int var1) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      try {
         c var2;
         if ((var2 = B.c) instanceof k) {
            ((k)var2).e(var0, var1);
         } else {
            if (var2 instanceof w) {
               ((w)var2).g(var0, var1);
            }

         }
      } catch (Throwable var3) {
         System.out.println($s_Dyky1o + var3.getClass().getName());
      }
   }

   // $FF: synthetic method
   private static void $npi_ae76ya() {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      String var0 = $s_EO0OY7;
      int var1 = var0.length() / 4;
      $np_G3G8yH = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_G3G8yH[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_mj0XJs() {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      $s_xvrz8d = $d_gBvzO8If(new byte[]{102, -51, 96, 17, 52, 77, -103, 126, -94, -55, 73, 111, 105});
      $s_EG5npg = $d_gBvzO8If(new byte[]{19, -34, 46, 43, -46, -91, -73, -112, -39, -75, 111, 52, -9, -62, -100, 108, -55, 25, -84, 31, 11, -59, 123, -69});
      $s_EpjknX = $d_gBvzO8If(new byte[]{-44, 53, 74, -52, -54, -10, -127});
      $s_UgToOm = $d_gBvzO8If(new byte[]{-44, 55, 81, -55, -54, 40, -91});
      $s_Rbw5Eh = $d_gBvzO8If(new byte[]{-44, 32, 98, 1, -31, 74, 108});
      $s_oEivKx = $d_gBvzO8If(new byte[]{-35, -120, 74, -41, 34, -107, 72, -75});
      $s_Dyky1o = $d_gBvzO8If(new byte[]{19, -34, 46, 43, -46, -91, -73, -112, -39, -81, 100, 33, 17, -62, -5, -115, -23, 12, -72, -23, -25, -16, -19, -19, -119, 42, 22});
      $s_Q7u8Gh = $d_gBvzO8If(new byte[]{107, -51, 91, -58, 34, 64, -33, -128, -102, -54, -120, -61, 27, 35, -37, 110, 123, -108});
      $s_9JXku4 = $d_gBvzO8If(new byte[]{97, -51, 86, -38, 34, 64, -33, -119, -88, -50, 79, -50, 9, -38, 68});
      $s_18qv3M = $d_gBvzO8If(new byte[]{99, 48, 88, -50, 32, -123, -119, -126, -26, -44, 68, -56, -61, 51, 43, -89, -56, 29, -26, 29, 2, -31, 51, -80, -11, -21, -100, -105, 86});
      $s_aopfPl = $d_gBvzO8If(new byte[]{19, -34, 46, 43, -46, -91, -73, -112, -39, -91, 100, 39, -5, -16, 40, 108, -51, -29, -96, 9, 7, -59, -52, -3});
      $s_fzC3VG = $d_gBvzO8If(new byte[]{21, 61, 93, -49, -6, 66, -110, -116, -78, -113, 70, -55, 27, 36, -60, -73});
      $s_7gx1Sl = $d_gBvzO8If(new byte[]{97, -51, 86, -38, 34, 64, -33, -119, -88, -50, 79, -50, 9, -19, 40, 108, -71, -21, -89, 7, -72, -6});
      $s_Fb7jQ2 = $d_gBvzO8If(new byte[]{101, 61, 74, 17, 33, -79, -100, 23, -123});
      $s_604OxU = $d_gBvzO8If(new byte[]{19, -34, 46, 43, -46, -91, -73, -112, -39, -69, 117, 35, -1, -58, -5, -66, 4, -27, -70, 28, -6, 107, 127});
      $s_we5u1H = $d_gBvzO8If(new byte[]{19, -34, 46, 43, -46, -91, -73, -112, -39, -81, 108, 34, -27, -16, -45, -101, -76, 53, -31, -70});
      $s_V8B0cA = $d_gBvzO8If(new byte[]{99, 48, 88, -50, 32, -123, -119, -126, -89, -113, 84, -60, 23, 41, -109, 97, -59, -22, -26, 10, 22, 25, 70, 29});
      $s_QCXXJs = $d_gBvzO8If(new byte[]{19, -34, 46, 43, -46, -91, -73, -112, -39, -78, 108, 37, -48, 45, -33, 106, -31, -103, -103});
      $s_1uhOxe = $d_gBvzO8If(new byte[]{-44, 60, 74, -54, 32, 77, 102, -80, -122, 57, 33});
      $s_iEFBC6 = $d_gBvzO8If(new byte[]{-44, -55, 93, 1, -31, -61, 30});
      $s_Y0vHT2 = $d_gBvzO8If(new byte[]{105, 61, 22, -56, 62, 77, -100, -64, -86, -57, 68, -56, -61, 50, -33, 99, -15, 31, -82, 82, -44});
      $s_E9sTqV = $d_gBvzO8If(new byte[]{8, 111, -119, -50, -23, 67, 41, 76, -83, -102, 73, -55, 117, 99, -45, -65, 105});
      $s_nMLmef = $d_gBvzO8If(new byte[]{8, 111, -119, -50, -23, 67, 41, 76, -83, -35, -26});
      $s_EO0OY7 = $d_gBvzO8If(new byte[]{-69, 107, -84, -65, 68, 23, 41, 50, 123, -6, -37, 113, -80, -112, -68, -6, 36, 120, 25, -84, -74, -122, -70, -125, 43, 54, 11, -95, 64, -28, -116, -86, 84, 55, 73, -100, 105, 74, 74, 83, 89, 84, -104, -47, 16, 113, 100, 90, -124, -40, 126, -105, 93});
   }

   private void m(String var1) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      if (this.ab) {
         System.out.println($s_EG5npg + var1 + $s_EpjknX + this.ac + $s_UgToOm + this.ad + $s_Rbw5Eh + this.ae + "," + this.af + $s_oEivKx + (System.currentTimeMillis() - this.z));
      }

      this.ab = (boolean)$np_G3G8yH[2];
      this.ac = $np_G3G8yH[0];
      this.ad = $np_G3G8yH[0];
      this.ag = $np_G3G8yH[1];
      this.ah = $np_G3G8yH[0];
      this.z = 0L;
      this.A = 0L;
   }

   private void g(int var1, int var2) {
      if ($op_itExNg != $op_itExNg) {
         int var10000 = $op_itExNg;
      }

      int var3 = this.b();
      int var4 = this.c();
      if ((cE.W == var3 && (var4 < 0 || cE.Y == var4) && var1 != cE.W ? $np_G3G8yH[3] : $np_G3G8yH[2]) != 0) {
         this.n($s_Q7u8Gh);
      }

   }
}
