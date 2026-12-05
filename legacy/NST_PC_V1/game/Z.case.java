public final class Z {
   // $FF: synthetic field
   private static String $s_mYM9N5;
   // $FF: synthetic field
   private static String $s_7vKi31;
   // $FF: synthetic field
   private static String $s_V6kgCW;
   private static int bJ;
   // $FF: synthetic field
   private static String $s_Xn9BSn;
   // $FF: synthetic field
   private static String $s_WvwPG7;
   // $FF: synthetic field
   private static String $s_V2uTVW;
   // $FF: synthetic field
   private static int[] $np_miCd8Z;
   // $FF: synthetic field
   private static String $s_x8CYeZ;
   // $FF: synthetic field
   private static String $s_qrtoJ9;
   // $FF: synthetic field
   private static String $s_otezIi;
   private static long ab;
   // $FF: synthetic field
   private static String $s_lV8sdC;
   private static long af;
   // $FF: synthetic field
   private static String $s_SHCscL;
   // $FF: synthetic field
   private static String $s_Fz5WBb;
   // $FF: synthetic field
   private static String $s_PIEqHX;
   // $FF: synthetic field
   private static String $s_fhH2oe;
   // $FF: synthetic field
   private static String $s_dIp665;
   private static int bI;
   // $FF: synthetic field
   private static String $s_UKyBMV;
   // $FF: synthetic field
   private static String $s_iC2aYk;
   private static final int[] K;
   // $FF: synthetic field
   private static String $s_oi1PsX;
   private static final int[] I;
   private static long ag;
   private static final String[] h;
   // $FF: synthetic field
   private static String $s_3PEpvx;
   // $FF: synthetic field
   private static String $s_u0lA1u;
   // $FF: synthetic field
   private static String $s_V1tt7k;
   // $FF: synthetic field
   private static String $s_bblXKK;
   // $FF: synthetic field
   private static String $s_fsQ3r5;
   // $FF: synthetic field
   private static String $s_wiTfBn;
   // $FF: synthetic field
   private static String $s_xdfZFI;
   private static int bG;
   private static final int[] J;
   // $FF: synthetic field
   private static String $s_EmbSDD;
   // $FF: synthetic field
   private static String $s_R3kzha;
   // $FF: synthetic field
   private static String $s_UFvh4x;
   // $FF: synthetic field
   private static String $s_eVqgte;
   private static final long[] b;
   // $FF: synthetic field
   private static String $s_Uih1FQ;
   // $FF: synthetic field
   private static String $s_pT08Zc;
   private static int bH;
   // $FF: synthetic field
   private static String $s_I2tjMp;
   // $FF: synthetic field
   private static String $s_K6ov9p;
   // $FF: synthetic field
   private static String $s_Uuczfu;
   // $FF: synthetic field
   private static String $s_91wgzj;
   // $FF: synthetic field
   private static String $s_AYng5X;
   // $FF: synthetic field
   private static String $s_bRCwQ9;
   // $FF: synthetic field
   private static String $s_MlW878;
   // $FF: synthetic field
   private static int $op_qoxDHc;
   private static boolean aW;
   // $FF: synthetic field
   private static String $s_ua8uZv;
   // $FF: synthetic field
   private static String $s_bWWc5m;
   // $FF: synthetic field
   private static String $s_3LTvEQ;
   // $FF: synthetic field
   private static String $s_yj7STt;
   // $FF: synthetic field
   private static String $s_h64nSe;
   // $FF: synthetic field
   private static String $s_9CVeKV;
   // $FF: synthetic field
   private static String $s_fwo01j;

   static {
      $init_ukxA7q();
      $npi_8nlZ7g();
      I = new int[$np_miCd8Z[2]];
      h = new String[$np_miCd8Z[2]];
      J = new int[$np_miCd8Z[2]];
      K = new int[$np_miCd8Z[2]];
      b = new long[$np_miCd8Z[2]];
   }

   private static int b(int var0, int var1) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      int var2 = $np_miCd8Z[1];

      for(int var3 = $np_miCd8Z[1]; var3 < bH; ++var3) {
         if (J[var3] == var0 && K[var3] == var1) {
            ++var2;
         }
      }

      return var2;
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

   public static synchronized void a(int var0, int var1, cu var2) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         int var3 = var2 == null ? $np_miCd8Z[3] : var2.size();
         long var4 = System.currentTimeMillis();
         int var6 = b(var0, var1) > $np_miCd8Z[0] ? $np_miCd8Z[0] : $np_miCd8Z[1];
         int var7;
         int var8 = (var7 = c(var0, var1)) >= 0 ? I[var7] : $np_miCd8Z[3];
         long var9 = var7 >= 0 ? var4 - b[var7] : -1L;
         if (var7 >= 0) {
            r(var7);
         }

         cr.an($s_WvwPG7 + var8 + $s_EmbSDD + var0 + $s_lV8sdC + var1 + $s_bWWc5m + var3 + $s_3LTvEQ + (var7 >= 0 ? $np_miCd8Z[0] : $np_miCd8Z[1]) + $s_7vKi31 + var6 + $s_PIEqHX + var9 + $s_xdfZFI + bH);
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

   private static void r(int var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      for(int var1 = var0; var1 < bH - $np_miCd8Z[0]; ++var1) {
         int[] var10002 = I;
         var10002[var1] = var10002[var1 + $np_miCd8Z[0]];
         String[] var2 = h;
         var2[var1] = var2[var1 + $np_miCd8Z[0]];
         int[] var3 = J;
         var3[var1] = var3[var1 + $np_miCd8Z[0]];
         var3 = K;
         var3[var1] = var3[var1 + $np_miCd8Z[0]];
         long[] var5 = b;
         var5[var1] = var5[var1 + $np_miCd8Z[0]];
      }

      bH -= $np_miCd8Z[0];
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
            cr.an($s_fhH2oe + I[$np_miCd8Z[1]] + $s_dIp665 + h[$np_miCd8Z[1]] + $s_EmbSDD + J[$np_miCd8Z[1]] + $s_lV8sdC + K[$np_miCd8Z[1]] + $s_fwo01j);
            r($np_miCd8Z[1]);
         }

         I[bH] = bG;
         h[bH] = var0;
         J[bH] = var2;
         K[bH] = var3;
         b[bH] = var6;
         bH += $np_miCd8Z[0];
         cr.an($s_91wgzj + bG + $s_dIp665 + var0 + $s_fsQ3r5 + var1 + $s_EmbSDD + var2 + $s_lV8sdC + var3 + $s_Uuczfu + var4 + $s_AYng5X + var5 + $s_yj7STt + var10 + "ms");
      }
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

   private static synchronized void bF() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      long var0;
      if ((var0 = System.currentTimeMillis()) - ab >= 5000L) {
         ab = var0;

         for(int var2 = bH - $np_miCd8Z[0]; var2 >= 0; --var2) {
            if (var0 - b[var2] > 5000L) {
               cr.an($s_R3kzha + I[var2] + $s_dIp665 + h[var2] + $s_EmbSDD + J[var2] + $s_lV8sdC + K[var2] + $s_V2uTVW + (var0 - b[var2]) + "ms");
               r(var2);
            }
         }

         cr.an($s_K6ov9p + bH + $s_mYM9N5 + n() + $s_3PEpvx + o() + $s_Fz5WBb + (bP.cR ? String.valueOf(bP.fN) : $s_eVqgte));
      }
   }

   // $FF: synthetic method
   private static String $d_ddwhJaOH(byte[] var0) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-102, -9, -17, -49, -30, 110, 79, 84, -62, -95, -106, 127, 29, 72, 77, 114};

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

   // $FF: synthetic method
   private static void $init_ukxA7q() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      $s_fhH2oe = $d_ddwhJaOH(new byte[]{44, -48, -39, -7, 109, -78, -109, 26, 54, 127, -53, -37, -91, -116, 24, 9, 20, 127, -127, -47});
      $s_dIp665 = $d_ddwhJaOH(new byte[]{117, -59, -116, -37, 17, -48, -118, 65, -66});
      $s_EmbSDD = $d_ddwhJaOH(new byte[]{117, -16, -123, -38, 1, -51, -98, 40, 82, -113});
      $s_lV8sdC = $d_ddwhJaOH(new byte[]{117, -5, -80, -42, 1, -24, -94, 36, -24, 118, 55});
      $s_fwo01j = $d_ddwhJaOH(new byte[]{117, -8, -123, -10, 23, -91, -59, 127, 52, -107, -42, -12, 68, 67, 105, 9, 24, 29, 78, 1, 50, -67, -32, -27, -3});
      $s_91wgzj = $d_ddwhJaOH(new byte[]{44, -48, -39, -7, 109, -78, -109, 26, 54, 105, -8, -59, -11, 95, 106, 61, -56, 62, 94});
      $s_fsQ3r5 = $d_ddwhJaOH(new byte[]{117, -15, -77, -95, 18, -33, -78, 40, 55, 98});
      $s_Uuczfu = $d_ddwhJaOH(new byte[]{117, -4, -71, -40, 0, -39, -69, 2, -24, -119, -90});
      $s_AYng5X = $d_ddwhJaOH(new byte[]{117, -64, -119, -38, 8, -39, -76, 12, 33, -100, -59, -15, 67, 72, 110, 62, 30, 127, 99, -111});
      $s_yj7STt = $d_ddwhJaOH(new byte[]{117, -15, -75, -40, 3, -35, -112, 127, 38, -116, 37, -38, 71, 73, 27, 113, 63, -27});
      $s_WvwPG7 = $d_ddwhJaOH(new byte[]{44, -48, -39, -7, 109, -78, -109, 26, 54, 120, -6, -33, -11, 95, 106, 61, -56, -71, 83});
      $s_bWWc5m = $d_ddwhJaOH(new byte[]{117, -3, -78, -90, 13, -45, -69, 126, -24, 45, 127});
      $s_3LTvEQ = $d_ddwhJaOH(new byte[]{117, -1, -67, -90, 3, -40, -78, 1, 3, -100, 36, -87, -46, -125});
      $s_7vKi31 = $d_ddwhJaOH(new byte[]{117, -61, -79, -44, 13, -37, -62, 122, 32, -114, -16, 19, -47});
      $s_PIEqHX = $d_ddwhJaOH(new byte[]{117, -8, -67, -90, 1, -46, -76, 116, -24, 51, 31});
      $s_xdfZFI = $d_ddwhJaOH(new byte[]{-56, -15, -30, -38, 1, -46, -75, 4, 39, -110, -12, -16, 89, 73, 103, 113, -59, 94});
      $s_R3kzha = $d_ddwhJaOH(new byte[]{44, -48, -39, -7, 109, -78, -109, 26, 54, 111, -4, -39, -86, 115, 122, 24, -91, 33, 73, 117, 105, -44, 123});
      $s_V2uTVW = $d_ddwhJaOH(new byte[]{117, -61, -69, -47, 89, -105, 62});
      $s_K6ov9p = $d_ddwhJaOH(new byte[]{44, -48, -39, -7, 109, -78, -109, 26, 54, 110, -56, -39, -94, 109, 71, 21, -91, 17, 74, 11, 85, -113, -20, 88, -44, 6});
      $s_mYM9N5 = $d_ddwhJaOH(new byte[]{117, -16, -70, -35, 1, -19, -104, 125, 33, -112, 38, -8, 88, 120, 65, 113, 19, 12});
      $s_3PEpvx = $d_ddwhJaOH(new byte[]{117, -16, -70, -35, 1, -19, -104, 125, 33, -112, 38, -8, 88, 105, 102, 57, 28, 44, 65, 1, 38, -68, -38, -116, 104});
      $s_Fz5WBb = $d_ddwhJaOH(new byte[]{117, -4, -67, -40, 1, -44, -118, -98, -39});
      $s_eVqgte = $d_ddwhJaOH(new byte[]{49, -3, -80, -45, 35, -124});
      $s_SHCscL = $d_ddwhJaOH(new byte[]{35, -89, -42, -5, 111, -71, -101, 10, 2, 124, -54, -57, -82, 115, 67, 15, -13, 119, 89, 23, 81, -48, -108, 112, 114, -66, 12, 43, -77, -79, -101, 5});
      $s_otezIi = $d_ddwhJaOH(new byte[]{117, -61, -114, -90, 1, -43, -71, 113, -24, 103, 48});
      $s_oi1PsX = $d_ddwhJaOH(new byte[]{117, -14, -71, -43, 19, -45, -69, 40, 82, 89});
      $s_bblXKK = $d_ddwhJaOH(new byte[]{18, -35, -45, -2, 96, -77, -96, 27, 54, 105, -8, -57, -71, 109, 71, 24, -26, 9, 42, 43, 70, -21, -8, 94, 86, -86, 26, 1, 72, -81, 126, 79, -121, 109, 113, 27, 23, 38});
      $s_u0lA1u = $d_ddwhJaOH(new byte[]{35, -89, -42, -5, 111, -71, -101, 10, 18, 106, -58, -34, -87, 115, 124, 30, -26, 2, 41, 23, 64, -15, -9, 97, -91, -66, 8, 55, -88, -123, 84, 110, -72, 87, -61});
      $s_wiTfBn = $d_ddwhJaOH(new byte[]{117, -63, -77, -37, 8, -36, -72, 114, 39, 68, 10, 18});
      $s_qrtoJ9 = $d_ddwhJaOH(new byte[]{35, -89, -42, -5, 111, -71, -101, 10, 1, 115, -53, -47, -106, 104, 116, 26, -64, 7, 95, 33, 116, -65, -30, 14, 114, -96, -10, 40, 98, 16, -1});
      $s_V1tt7k = $d_ddwhJaOH(new byte[]{35, -89, -42, -5, 111, -71, -101, 10, 20, 111, -55, -47, -94, 124, 121, 76, 18, 23, 127, 119, 61, -125, -21, 88, 92, -93});
      $s_Uih1FQ = $d_ddwhJaOH(new byte[]{117, -64, -71, -34, 5, -23, -118, -33, 58});
      $s_bRCwQ9 = $d_ddwhJaOH(new byte[]{35, -89, -42, -5, 111, -71, -101, 10, 19, 120, -6, -33, -92, 106, 75, 76, 18, 23, 127, 119, 61, -125, -21, 88, 58, -88});
      $s_ua8uZv = $d_ddwhJaOH(new byte[]{-62, -116, -80, -37, 115, -35, -57, 115, 48, -119, -55, -15, 93, 88, 82, 105, -65});
      $s_pT08Zc = $d_ddwhJaOH(new byte[]{35, -89, -42, -5, 111, -71, -101, 10, 16, 99, -4, -58, -11, 95, 106, 59, 18, 43, 67, 8, 105, -95, -96});
      $s_UFvh4x = $d_ddwhJaOH(new byte[]{44, -34, -93, -13, 101, -75, -110, -30, -52});
      $s_iC2aYk = $d_ddwhJaOH(new byte[]{20, -95, -33, -5, 113, -78, -91, 10, 3, 124, -61, -47, -88, 120, 74, 104, -98, 112});
      $s_9CVeKV = $d_ddwhJaOH(new byte[]{32, -47, -39, -60, 7, -65, -106, 27, 18, 124, -63, 113, 110});
      $s_Xn9BSn = $d_ddwhJaOH(new byte[]{34, -41, -91, -53, 114, -95, -88, 17, 0, -102, -54, -58, -106, 126, 121, -57, 12});
      $s_MlW878 = $d_ddwhJaOH(new byte[]{35, -89, -42, -5, 111, -71, -101, 10, 2, 124, -54, -57, -82, 115, 67, 15, -14, 0, 45, 20, 64, -48, -108, 112, 114, -66, 12, 43, -77, -79, -56, -41});
      $s_h64nSe = $d_ddwhJaOH(new byte[]{20, -41, -82, -5, 7, -49, -91, 44, 3, 111, -107, -7, 68, 72, 106, 113, 71, 12});
      $s_x8CYeZ = $d_ddwhJaOH(new byte[]{117, -58, -67, -33, 1, -61, -76, 12, 38, 68, -51, 22});
      $s_V6kgCW = $d_ddwhJaOH(new byte[]{117, -58, -67, -33, 1, -61, -69, 2, 52, -107, -34, -87, 34, -26});
      $s_UKyBMV = $d_ddwhJaOH(new byte[]{117, -16, -71, -34, 1, -61, -58, 112, 52, -112, -16, 31, -68});
      $s_I2tjMp = $d_ddwhJaOH(new byte[]{85, 108, 2, 53, -92, 96, 73, -19, -43, 59, -75, -86, 40, -29, -56, -17, 66, -3, -81, -69, -108, 48, 25, -83, -123, 11, 101, 65, 76, -58});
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

   private static int c(int var0, int var1) {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      for(int var2 = $np_miCd8Z[1]; var2 < bH; ++var2) {
         if (J[var2] == var0 && K[var2] == var1) {
            return var2;
         }
      }

      return $np_miCd8Z[3];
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

   public static synchronized void bG() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (cr.ea) {
         bH();
         cr.an($s_qrtoJ9 + bI + $s_otezIi + bJ);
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

   private static void bH() {
      if ($op_qoxDHc != $op_qoxDHc) {
         int var10000 = $op_qoxDHc;
      }

      if (!aW) {
         z($s_Xn9BSn);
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
}
