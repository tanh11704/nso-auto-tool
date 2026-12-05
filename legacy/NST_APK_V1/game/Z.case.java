public final class Z {
   // $FF: synthetic field
   private static String $s_Fz5WBb;
   // $FF: synthetic field
   private static String $s_x8CYeZ;
   private static long af;
   // $FF: synthetic field
   private static String $s_SHCscL;
   // $FF: synthetic field
   private static String $s_fsQ3r5;
   // $FF: synthetic field
   private static String $s_I2tjMp;
   // $FF: synthetic field
   private static String $s_bRCwQ9;
   // $FF: synthetic field
   private static String $s_dIp665;
   // $FF: synthetic field
   private static String $s_V2uTVW;
   private static int bH;
   // $FF: synthetic field
   private static String $s_7vKi31;
   // $FF: synthetic field
   private static String $s_bblXKK;
   // $FF: synthetic field
   private static String $s_h64nSe;
   // $FF: synthetic field
   private static String $s_xdfZFI;
   // $FF: synthetic field
   private static String $s_yj7STt;
   // $FF: synthetic field
   private static String $s_mYM9N5;
   // $FF: synthetic field
   private static int[] $np_miCd8Z;
   // $FF: synthetic field
   private static String $s_wiTfBn;
   private static final long[] b;
   // $FF: synthetic field
   private static String $s_MlW878;
   // $FF: synthetic field
   private static String $s_9CVeKV;
   private static final int[] F;
   // $FF: synthetic field
   private static String $s_WvwPG7;
   // $FF: synthetic field
   private static String $s_UKyBMV;
   private static final int[] D;
   // $FF: synthetic field
   private static String $s_u0lA1u;
   // $FF: synthetic field
   private static String $s_otezIi;
   private static final int[] E;
   private static int bI;
   // $FF: synthetic field
   private static String $s_V6kgCW;
   private static int bG;
   private static boolean aW;
   // $FF: synthetic field
   private static String $s_EmbSDD;
   // $FF: synthetic field
   private static String $s_Xn9BSn;
   // $FF: synthetic field
   private static String $s_3LTvEQ;
   // $FF: synthetic field
   private static String $s_ua8uZv;
   // $FF: synthetic field
   private static String $s_3PEpvx;
   // $FF: synthetic field
   private static String $s_lV8sdC;
   // $FF: synthetic field
   private static String $s_pT08Zc;
   private static long ag;
   // $FF: synthetic field
   private static int $op_qoxDHc;
   // $FF: synthetic field
   private static String $s_qrtoJ9;
   private static int bJ;
   // $FF: synthetic field
   private static String $s_R3kzha;
   // $FF: synthetic field
   private static String $s_91wgzj;
   // $FF: synthetic field
   private static String $s_iC2aYk;
   // $FF: synthetic field
   private static String $s_Uuczfu;
   // $FF: synthetic field
   private static String $s_Uih1FQ;
   // $FF: synthetic field
   private static String $s_K6ov9p;
   // $FF: synthetic field
   private static String $s_fwo01j;
   // $FF: synthetic field
   private static String $s_fhH2oe;
   // $FF: synthetic field
   private static String $s_PIEqHX;
   // $FF: synthetic field
   private static String $s_oi1PsX;
   // $FF: synthetic field
   private static String $s_eVqgte;
   // $FF: synthetic field
   private static String $s_AYng5X;
   // $FF: synthetic field
   private static String $s_V1tt7k;
   private static final String[] g;
   private static long ab;
   // $FF: synthetic field
   private static String $s_UFvh4x;
   // $FF: synthetic field
   private static String $s_bWWc5m;

   static {
      $init_ukxA7q();
      $npi_8nlZ7g();
      D = new int[$np_miCd8Z[2]];
      g = new String[$np_miCd8Z[2]];
      E = new int[$np_miCd8Z[2]];
      F = new int[$np_miCd8Z[2]];
      b = new long[$np_miCd8Z[2]];
   }

   private static int c(int var0, int var1) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      for(int var2 = $np_miCd8Z[1]; var2 < bH; ++var2) {
         if (E[var2] == var0 && F[var2] == var1) {
            return var2;
         }
      }

      return $np_miCd8Z[3];
   }

   public static synchronized void a(int var0, int var1, cu var2) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         int var3 = var2 == null ? $np_miCd8Z[3] : var2.size();
         long var4 = System.currentTimeMillis();
         int var6 = b(var0, var1) > $np_miCd8Z[0] ? $np_miCd8Z[0] : $np_miCd8Z[1];
         int var7;
         int var8 = (var7 = c(var0, var1)) >= 0 ? D[var7] : $np_miCd8Z[3];
         long var9 = var7 >= 0 ? var4 - b[var7] : -1L;
         if (var7 >= 0) {
            r(var7);
         }

         cr.an($s_WvwPG7 + var8 + $s_EmbSDD + var0 + $s_lV8sdC + var1 + $s_bWWc5m + var3 + $s_3LTvEQ + (var7 >= 0 ? $np_miCd8Z[0] : $np_miCd8Z[1]) + $s_7vKi31 + var6 + $s_PIEqHX + var9 + $s_xdfZFI + bH);
      }
   }

   public static synchronized void bG() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         bH();
         cr.an($s_qrtoJ9 + bI + $s_otezIi + bJ);
      }
   }

   public static synchronized int g(int var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (!cr.ea) {
         return $np_miCd8Z[1];
      } else {
         bH();
         bJ += $np_miCd8Z[0];
         cr.an($s_V1tt7k + bI + $s_otezIi + bJ + $s_Uih1FQ + var0 + "s");
         return bJ;
      }
   }

   public static int o() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      int var0 = $np_miCd8Z[1];

      try {
         aM var1 = aM.f();

         for(int var2 = $np_miCd8Z[1]; var2 < $np_miCd8Z[4]; ++var2) {
            if (var1.d[var2] != null && var1.d[var2].F == null) {
               ++var0;
            }
         }

         for(int var4 = $np_miCd8Z[1]; var4 < $np_miCd8Z[5]; ++var4) {
            if (var1.e[var4] != null && var1.e[var4].F == null) {
               ++var0;
            }
         }
      } catch (Throwable var3) {
      }

      return var0;
   }

   // $FF: synthetic method
   private static String $d_ddwhJaOH(byte[] var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{92, -45, -101, -32, 104, -125, 83, 47, -62, -128, 53, 75, 25, -10, -99, 0};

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

   public static synchronized void b(int var0, boolean var1) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         bH();
         cr.an($s_bRCwQ9 + bI + $s_otezIi + bJ + $s_Uih1FQ + var0 + $s_ua8uZv + var1);
      }
   }

   public static synchronized void y(String var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         bH();
         cr.an($s_pT08Zc + bI + $s_otezIi + bJ + $s_oi1PsX + var0);
         if ($s_UFvh4x.equals(var0) || $s_iC2aYk.equals(var0) || $s_9CVeKV.equals(var0)) {
            aW = (boolean)$np_miCd8Z[1];
         }

      }
   }

   private static void r(int var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      for(int var1 = var0; var1 < bH - $np_miCd8Z[0]; ++var1) {
         int[] var10002 = D;
         var10002[var1] = var10002[var1 + $np_miCd8Z[0]];
         String[] var2 = g;
         var2[var1] = var2[var1 + $np_miCd8Z[0]];
         int[] var3 = E;
         var3[var1] = var3[var1 + $np_miCd8Z[0]];
         var3 = F;
         var3[var1] = var3[var1 + $np_miCd8Z[0]];
         long[] var5 = b;
         var5[var1] = var5[var1 + $np_miCd8Z[0]];
      }

      bH -= $np_miCd8Z[0];
   }

   // $FF: synthetic method
   private static void $init_ukxA7q() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      $s_fhH2oe = $d_ddwhJaOH(new byte[]{69, 31, 41, -56, -123, -61, 33, 77, 2, 42, -123, 73, -38, 34, 37, -65, -3, -8, -127, -47});
      $s_dIp665 = $d_ddwhJaOH(new byte[]{-100, 2, -60, -86, -23, -31, 40, 65, -66});
      $s_EmbSDD = $d_ddwhJaOH(new byte[]{-100, 127, -35, -75, -7, -54, 36, 95, 82, -113});
      $s_lV8sdC = $d_ddwhJaOH(new byte[]{-100, 4, -64, -95, -7, -23, 16, 75, -36, 118, 55});
      $s_fwo01j = $d_ddwhJaOH(new byte[]{-100, 7, -35, -63, -29, -46, 127, -110, 0, 0, -106, 126, 59, 97, 52, -65, -7, -38, -58, 112, -50, -70, 82, -27, -3});
      $s_91wgzj = $d_ddwhJaOH(new byte[]{69, 31, 41, -56, -123, -61, 33, 77, 2, 60, 120, 79, -118, 93, 55, -85, -87, 62, 94});
      $s_fsQ3r5 = $d_ddwhJaOH(new byte[]{-100, 126, -61, -80, -18, -12, 0, 95, 55, 98});
      $s_Uuczfu = $d_ddwhJaOH(new byte[]{-100, 123, -55, -85, -8, -2, 121, -91, -36, -119, -90});
      $s_AYng5X = $d_ddwhJaOH(new byte[]{-100, 15, -39, -75, -32, -2, 14, -93, 21, 11, -121, 99, 52, 110, 51, -76, -13, -8, 99, -111});
      $s_yj7STt = $d_ddwhJaOH(new byte[]{-100, 126, -51, -85, -1, -6, 34, -110, 18, 27, -89, 72, 56, 111, 38, -25, 63, -27});
      $s_WvwPG7 = $d_ddwhJaOH(new byte[]{69, 31, 41, -56, -123, -61, 33, 77, 2, 47, 122, 69, -118, 93, 55, -85, -87, -71, 83});
      $s_bWWc5m = $d_ddwhJaOH(new byte[]{-100, 122, -62, -79, -27, -32, 121, -111, -36, 45, 127});
      $s_3LTvEQ = $d_ddwhJaOH(new byte[]{-100, 120, 53, -79, -1, -7, 0, -96, 55, 11, -92, 91, -46, -125});
      $s_7vKi31 = $d_ddwhJaOH(new byte[]{-100, 12, -63, -89, -27, -8, 112, -83, 20, 29, 112, 19, -47});
      $s_PIEqHX = $d_ddwhJaOH(new byte[]{-100, 7, 53, -79, -7, -29, 14, -101, -36, 51, 31});
      $s_xdfZFI = $d_ddwhJaOH(new byte[]{41, 126, 114, -75, -7, -29, 15, -85, 19, 9, 116, 98, 62, 111, 58, -25, -59, 94});
      $s_R3kzha = $d_ddwhJaOH(new byte[]{69, 31, 41, -56, -123, -61, 33, 77, 2, 58, 124, 75, -19, 113, -57, -114, 76, -82, 57, 100, -95, -44, 123});
      $s_V2uTVW = $d_ddwhJaOH(new byte[]{-100, 12, -53, -96, -111, -105, 62});
      $s_K6ov9p = $d_ddwhJaOH(new byte[]{69, 31, 41, -56, -123, -61, 33, 77, 2, 61, -120, 75, -43, 3, -38, -125, 76, -34, 58, 122, -83, -92, 86, 47, -44, 6});
      $s_mYM9N5 = $d_ddwhJaOH(new byte[]{-100, 127, -54, -84, -7, -22, 26, -84, 21, 7, -90, 106, 63, 126, -36, -25, 19, 12});
      $s_3PEpvx = $d_ddwhJaOH(new byte[]{-100, 127, -54, -84, -7, -22, 26, -84, 21, 7, -90, 106, 63, 15, 59, -81, -11, -85, 49, 112, -46, -75, 120, -116, 104});
      $s_Fz5WBb = $d_ddwhJaOH(new byte[]{-100, 123, 53, -85, -7, -3, 40, -98, -39});
      $s_eVqgte = $d_ddwhJaOH(new byte[]{32, 122, -64, -94, 35, -124});
      $s_SHCscL = $d_ddwhJaOH(new byte[]{78, 32, 46, -54, -101, -34, 25, -67, 54, 43, -118, 77, -47, 113, -34, -123, -98, -16, -55, 6, -87, -31, 46, -41, 70, 45, 76, -71, -60, -41, -101, 5});
      $s_otezIi = $d_ddwhJaOH(new byte[]{-100, 12, -58, -79, -7, -30, 123, -112, -36, 103, 48});
      $s_oi1PsX = $d_ddwhJaOH(new byte[]{-100, 125, -55, -92, -17, -32, 121, 95, 82, 89});
      $s_bblXKK = $d_ddwhJaOH(new byte[]{127, 26, 35, -55, -104, -64, 18, 78, 2, 60, 120, 77, -34, 3, -38, -114, -117, -10, -38, 26, -78, -120, 90, 49, 98, 1, 90, -109, 47, -83, -29, -59, -22, -86, -127, 42, 23, 38});
      $s_u0lA1u = $d_ddwhJaOH(new byte[]{78, 32, 46, -54, -101, -34, 25, -67, 38, 33, -122, 68, -18, 113, -63, -108, -117, -51, -39, 6, -72, -122, 77, -64, -111, 45, 72, -67, -49, -69, 9, -28, -39, 87, -61});
      $s_wiTfBn = $d_ddwhJaOH(new byte[]{-100, 14, -61, -86, -32, -11, 122, -107, 19, 83, 10, 18});
      $s_qrtoJ9 = $d_ddwhJaOH(new byte[]{78, 32, 46, -54, -101, -34, 25, -67, 53, 38, -123, 67, -23, 14, -55, -120, -111, -64, -41, 16, -116, -76, 80, -31, 70, 55, 118, -70, 21, 16, -1});
      $s_V1tt7k = $d_ddwhJaOH(new byte[]{78, 32, 46, -54, -101, -34, 25, -67, 32, 58, -117, 67, -43, 114, -60, -6, -1, -48, 55, 102, -43, -80, 41, 47, 92, -93});
      $s_Uih1FQ = $d_ddwhJaOH(new byte[]{-100, 15, -55, -87, -3, -18, 40, -33, 58});
      $s_bRCwQ9 = $d_ddwhJaOH(new byte[]{78, 32, 46, -54, -101, -34, 25, -67, 39, 47, 122, 69, -37, 8, -42, -6, -1, -48, 55, 102, -43, -80, 41, 47, 58, -88});
      $s_ua8uZv = $d_ddwhJaOH(new byte[]{47, -53, -64, -86, -113, -6, 125, -106, 4, 28, -117, 99, 34, 94, -17, 105, -65});
      $s_pT08Zc = $d_ddwhJaOH(new byte[]{78, 32, 46, -54, -101, -34, 25, -67, 36, 54, 124, 76, -118, 93, 55, -87, -1, -44, 51, 123, -95, -95, -96});
      $s_UFvh4x = $d_ddwhJaOH(new byte[]{69, 25, 51, -62, -99, -62, 32, -30, -52});
      $s_iC2aYk = $d_ddwhJaOH(new byte[]{125, 46, 23, -54, -119, -61, 31, -67, 55, 43, 125, 67, -17, 126, -41, -98, -98, 112});
      $s_9CVeKV = $d_ddwhJaOH(new byte[]{81, 30, 41, -41, -13, -44, 44, 78, 38, 43, -125, 113, 110});
      $s_Xn9BSn = $d_ddwhJaOH(new byte[]{79, 16, 61, -38, -114, -42, 10, -80, 52, 49, -118, 76, -23, 124, -60, -57, 12});
      $s_MlW878 = $d_ddwhJaOH(new byte[]{78, 32, 46, -54, -101, -34, 25, -67, 54, 43, -118, 77, -47, 113, -34, -123, -97, -49, -27, 7, -72, -31, 46, -41, 70, 45, 76, -71, -60, -41, -56, -41});
      $s_h64nSe = $d_ddwhJaOH(new byte[]{125, 16, 38, -54, -13, -60, 31, 67, 55, 58, 87, 107, 59, 110, 55, -25, 71, 12});
      $s_x8CYeZ = $d_ddwhJaOH(new byte[]{-100, 1, 53, -82, -7, -16, 14, -93, 18, 83, -51, 22});
      $s_V6kgCW = $d_ddwhJaOH(new byte[]{-100, 1, 53, -82, -7, -16, 121, -91, 0, 0, -98, 91, 34, -26});
      $s_UKyBMV = $d_ddwhJaOH(new byte[]{-100, 127, -55, -87, -7, -16, 124, -105, 0, 7, 112, 31, -68});
      $s_I2tjMp = $d_ddwhJaOH(new byte[]{-68, -21, 82, 4, 92, -111, -21, 28, -31, 110, 55, 88, 111, -127, 85, 101, 47, 122, 103, -86, 108, -63, -69, 124, -79, 94, -25, 83, 76, -58});
   }

   private static synchronized void bF() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      long var0;
      if ((var0 = System.currentTimeMillis()) - ab >= 5000L) {
         ab = var0;

         for(int var2 = bH - $np_miCd8Z[0]; var2 >= 0; --var2) {
            if (var0 - b[var2] > 5000L) {
               cr.an($s_R3kzha + D[var2] + $s_dIp665 + g[var2] + $s_EmbSDD + E[var2] + $s_lV8sdC + F[var2] + $s_V2uTVW + (var0 - b[var2]) + "ms");
               r(var2);
            }
         }

         cr.an($s_K6ov9p + bH + $s_mYM9N5 + n() + $s_3PEpvx + o() + $s_Fz5WBb + (bP.cR ? String.valueOf(bP.fN) : $s_eVqgte));
      }
   }

   public static void b(Object var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         String var1 = String.valueOf(var0);
         cr.an($s_h64nSe + var1 + $s_x8CYeZ + B.ak + "/" + B.aG + $s_V6kgCW + B.al + "/" + B.aH + $s_UKyBMV + B.K + "ms");
      }
   }

   // $FF: synthetic method
   private static void $npi_8nlZ7g() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      String var0 = $s_I2tjMp;
      int var1 = var0.length() / 4;
      $np_miCd8Z = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_miCd8Z[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static synchronized void s(int var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         if (!aW) {
            z($s_bblXKK);
         }

         cr.an($s_u0lA1u + bI + $s_otezIi + bJ + $s_wiTfBn + var0 + "s");
      }
   }

   private static void bH() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (!aW) {
         z($s_Xn9BSn);
      }

   }

   public static int n() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      int var0 = $np_miCd8Z[1];

      try {
         for(int var1 = $np_miCd8Z[1]; var1 < B.i.size(); ++var1) {
            aT var2;
            if ((var2 = (aT)B.i.elementAt(var1)) != null && var2.O() == $np_miCd8Z[3]) {
               ++var0;
            }
         }
      } catch (Throwable var3) {
      }

      return var0;
   }

   private static int b(int var0, int var1) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      int var2 = $np_miCd8Z[1];

      for(int var3 = $np_miCd8Z[1]; var3 < bH; ++var3) {
         if (E[var3] == var0 && F[var3] == var1) {
            ++var2;
         }
      }

      return var2;
   }

   public static synchronized void a(String var0, String var1, int var2, int var3) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         int var4 = "TL".equals(var0) ? n() : o();
         int var5 = b(var2, var3) > 0 ? $np_miCd8Z[0] : $np_miCd8Z[1];
         long var6 = System.currentTimeMillis();
         long var8;
         long var10 = (var8 = "TL".equals(var0) ? af : ag) == 0L ? -1L : var6 - var8;
         if ("TL".equals(var0)) {
            af = var6;
         } else {
            ag = var6;
         }

         bG += $np_miCd8Z[0];
         if (bH >= $np_miCd8Z[2]) {
            cr.an($s_fhH2oe + D[$np_miCd8Z[1]] + $s_dIp665 + g[$np_miCd8Z[1]] + $s_EmbSDD + E[$np_miCd8Z[1]] + $s_lV8sdC + F[$np_miCd8Z[1]] + $s_fwo01j);
            r($np_miCd8Z[1]);
         }

         D[bH] = bG;
         g[bH] = var0;
         E[bH] = var2;
         F[bH] = var3;
         b[bH] = var6;
         bH += $np_miCd8Z[0];
         cr.an($s_91wgzj + bG + $s_dIp665 + var0 + $s_fsQ3r5 + var1 + $s_EmbSDD + var2 + $s_lV8sdC + var3 + $s_Uuczfu + var4 + $s_AYng5X + var5 + $s_yj7STt + var10 + "ms");
      }
   }

   private static void z(String var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      bI += $np_miCd8Z[0];
      bJ = $np_miCd8Z[1];
      aW = (boolean)$np_miCd8Z[0];
      cr.an($s_MlW878 + bI + $s_oi1PsX + var0);
   }

   public static synchronized void x(String var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         if (aW) {
            cr.an($s_SHCscL + bI + $s_otezIi + bJ + $s_oi1PsX + var0);
         } else {
            z(var0);
         }
      }
   }

   public static void bm() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         bF();
      }
   }
}
