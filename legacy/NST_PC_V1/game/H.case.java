public final class H {
   // $FF: synthetic field
   private static String $s_rFd73v;
   // $FF: synthetic field
   private static String $s_yBGvfK;
   // $FF: synthetic field
   private static String $s_HrfsYd;
   // $FF: synthetic field
   private static String $s_AgnAl5;
   // $FF: synthetic field
   private static String $s_APrcix;
   // $FF: synthetic field
   private static String $s_iM7PSZ;
   // $FF: synthetic field
   private static String $s_tJuuZM;
   // $FF: synthetic field
   private static String $s_MhbkEX;
   // $FF: synthetic field
   private static int[] $np_6clDBY;
   // $FF: synthetic field
   private static String $s_fJ445j;
   // $FF: synthetic field
   private static String $s_ruGuFL;
   // $FF: synthetic field
   private static String $s_J8IuSg;
   // $FF: synthetic field
   private static int $op_J7LzB6;
   // $FF: synthetic field
   private static String $s_5kPNfa;
   // $FF: synthetic field
   private static String $s_q7DiTs;
   // $FF: synthetic field
   private static String $s_qgh9DR;
   // $FF: synthetic field
   private static String $s_a0YTK6;
   // $FF: synthetic field
   private static String $s_Yq4qQP;
   // $FF: synthetic field
   private static String $s_VILadw;
   // $FF: synthetic field
   private static String $s_ednPqa;
   // $FF: synthetic field
   private static String $s_nNQpV4;
   // $FF: synthetic field
   private static String $s_V0l00H;
   // $FF: synthetic field
   private static String $s_Nssmd5;
   // $FF: synthetic field
   private static String $s_SmlY11;
   // $FF: synthetic field
   private static String $s_rAM4Cj;
   // $FF: synthetic field
   private static String $s_l4mMqO;
   // $FF: synthetic field
   private static String $s_TXW732;
   // $FF: synthetic field
   private static String $s_MvE7KD;
   // $FF: synthetic field
   private static String $s_l9umVJ;
   // $FF: synthetic field
   private static String $s_mHymMj;
   // $FF: synthetic field
   private static String $s_eLxynD;
   // $FF: synthetic field
   private static String $s_lNPe1A;
   // $FF: synthetic field
   private static String $s_FUwet2;
   // $FF: synthetic field
   private static String $s_d3fZtX;
   // $FF: synthetic field
   private static String $s_OIheh6;
   // $FF: synthetic field
   private static String $s_LYfVBl;
   // $FF: synthetic field
   private static String $s_PNnibh;

   static {
      $init_Ha3kiN();
      $npi_CXcRFn();
   }

   // $FF: synthetic method
   private static String $d_M5B8YBX9(byte[] var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{29, 105, 47, -118, -106, -102, 17, 80, -77, 12, 28, 75, -121, 55, 19, 13};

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
   private static void $npi_CXcRFn() {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      String var0 = $s_yBGvfK;
      int var1 = var0.length() / 4;
      $np_6clDBY = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_6clDBY[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static int a(aT var0, int var1) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      if (var0.F == null) {
         return $np_6clDBY[13];
      } else {
         int var2 = $np_6clDBY[13];

         for(int var3 = $np_6clDBY[13]; var3 < var0.F.size(); ++var3) {
            aU var4;
            if ((var4 = (aU)var0.F.elementAt(var3)) != null && var4.a != null && var4.a.a == var1) {
               ++var2;
            }
         }

         return var2;
      }
   }

   public static boolean i(int var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      return (boolean)(var0 != $np_6clDBY[12] && var0 != $np_6clDBY[14] && var0 != $np_6clDBY[15] && var0 != $np_6clDBY[16] ? $np_6clDBY[13] : $np_6clDBY[12]);
   }

   public static boolean h(int var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      return (boolean)(var0 != $np_6clDBY[0] && var0 != $np_6clDBY[1] && var0 != $np_6clDBY[2] && var0 != $np_6clDBY[3] && var0 != $np_6clDBY[4] && var0 != $np_6clDBY[5] && var0 != $np_6clDBY[6] && var0 != $np_6clDBY[7] && var0 != $np_6clDBY[8] && var0 != $np_6clDBY[9] && var0 != $np_6clDBY[10] && var0 != $np_6clDBY[11] ? $np_6clDBY[13] : $np_6clDBY[12]);
   }

   public static int b(aT var0, long var1) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      if (var0 != null && var0.a != null) {
         if (var0.cg) {
            return $np_6clDBY[17];
         } else if (var0.ch) {
            return $np_6clDBY[18];
         } else if (var1 - var0.aE < 5000L) {
            return $np_6clDBY[20];
         } else if (!b(var0)) {
            return $np_6clDBY[28];
         } else if (!var0.ci) {
            return $np_6clDBY[26];
         } else {
            return var0.eY == $np_6clDBY[1] ? $np_6clDBY[4] : $np_6clDBY[29];
         }
      } else {
         return $np_6clDBY[13];
      }
   }

   // $FF: synthetic method
   private static void $init_Ha3kiN() {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      $s_VILadw = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -72, 31, 81, -36, 48, 71});
      $s_qgh9DR = $d_M5B8YBX9(new byte[]{-30, -65, 7, 78, -52, -65, 24, 90, 38, 23, -18, 2, 7, -51, 66});
      $s_AgnAl5 = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 80, -41, 0, -1, 30, 31, 44, 115, 18, 42, 124, -101, 48});
      $s_l4mMqO = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -75, 47, 88, 32, 49, -20, 6, 25, -62, 115, 58, -36});
      $s_eLxynD = $d_M5B8YBX9(new byte[]{-2, -69, 11, 74, -52, -117, 45, 105, -33, 1, -28, 56, 6, 60, 78, 29, 59, 121, 5, -100, 40, -118});
      $s_TXW732 = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 81, 33, 57, -11, 12, 23, 60, 77, 22, 23, 115});
      $s_ednPqa = $d_M5B8YBX9(new byte[]{-30, -65, 7, 78, -52, -80, 35, 83, -41, 2, -40, 28});
      $s_a0YTK6 = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 81, 33, 57, -11, 2, 20, 54, 112, 25, -121, 62});
      $s_rFd73v = $d_M5B8YBX9(new byte[]{-30, -65, 7, 78, -52, -74, 25, 106, 49, 11, -29, 50, 28, 61, -1, 11});
      $s_iM7PSZ = $d_M5B8YBX9(new byte[]{-31, -65, 7, 90, -52, -77, 38, 91, 33, -126, -73});
      $s_FUwet2 = $d_M5B8YBX9(new byte[]{-30, -65, 7, 78, -52, -71, 24, 105, -33, 1, -28, 56, 115, -42, -38, -51});
      $s_d3fZtX = $d_M5B8YBX9(new byte[]{-30, -65, 7, 78, -52, -114, 35, 107, -33, 0, -17, 56, 27, 51, 112, 20, 56, 108, 109, -111});
      $s_lNPe1A = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 89, -33, 56, -21, 11, 0, 44, 65, 22, 53, 121, 13, -98, -31, -29, 125, 40, -128, 91});
      $s_V0l00H = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 72, 47, -40, -21});
      $s_PNnibh = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 83, 33, 49, -47, 30, 23, -58, 118, 24, 53, 3, 13, -8, -23, -24});
      $s_LYfVBl = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 105, 47, 6, -17, -18, 42, 62, 112, 36, 42, 115, -2, -107, -4, -54, 89, 60, -56, 90});
      $s_fJ445j = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 105, 47, 6, -17, -18, 42, 62, 112, 36, 42, 115, -2, -107, -4, -46, 89, 52, -26, 106});
      $s_Yq4qQP = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 105, 47, 6, -17, -18, 42, 62, 112, 36, 42, 115, -2, -107, -4, -53, 104, 14, -89});
      $s_MvE7KD = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 80, -33, 5, -31, 6, 25, -60, 94, 7, 38, 97, -87, -82});
      $s_tJuuZM = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 91, -37, 57, -17, 15, 42, 49, 70, 24, 38, 109, -13, -102, -46, -31, 73, 31, 127, 1, 18, -120, -29});
      $s_OIheh6 = $d_M5B8YBX9(new byte[]{-23, -93, 8, 74, -30, -68, 9, 105, 47, 6, -17, 17, 42, 62, 112, 36, 42, 115, -2, -107, -4, -53, 110, -108, 70});
      $s_5kPNfa = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -72, 25, 105, 49, 23, -2, 56, 17, 58, 115, 29, 4, 113, -9, 8, 76});
      $s_mHymMj = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -77, 28, 88, 35, 49, -26, 8, 6, 56, 116, 21, 38, 108, 2, -99, -17, -82, -104});
      $s_J8IuSg = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -117, 31, 105, 33, 49, -28, 51, 116, -35, 27, -73});
      $s_l9umVJ = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -70, 37, 44, -69});
      $s_ruGuFL = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -72, 25, 105, 49, 58, -45, 11, 22, -62, 75, -110, 113});
      $s_HrfsYd = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -74, 25, 94, -35, 11, -18, -23, -54});
      $s_MhbkEX = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -72, 25, 105, 49, 3, -27, 29, 0, -48, 94, 20, 4, 118, -16, -105, -45, -37, 76, 40, 42, -120});
      $s_SmlY11 = $d_M5B8YBX9(new byte[]{-6, -91, 11, 78, -52, -65, 24, 90, 38, 23, -18, 2, 7, -84, -120});
      $s_nNQpV4 = $d_M5B8YBX9(new byte[]{-6, -65, 8, 66, -52, -73, 43, 83, 47, -77, 44});
      $s_q7DiTs = $d_M5B8YBX9(new byte[]{-30, -65, 7, 78, -52, -72, 25, 105, 49, 27, -5, -91, -54});
      $s_APrcix = $d_M5B8YBX9(new byte[]{-20, -90, -3, 68, -37, -77, 33, 85, 36, -56, -54});
      $s_rAM4Cj = $d_M5B8YBX9(new byte[]{-6, -92, 13, 74, -52, -73, 35, 110, 35, 23, -2, 28, 3, 46, -17});
      $s_Nssmd5 = $d_M5B8YBX9(new byte[]{-8, -90, 9, 76, -36, -95, 38, 98, -51, 117});
      $s_yBGvfK = $d_M5B8YBX9(new byte[]{-105, 120, 92, 24, -81, -54, 104, -104, -112, 86, -110, -64, 75, -115, 63, 93, 71, -88, -84, -45, -97, -102, 56, -29, -64, 102, 66, 24, -69, 93, 15, 9, 55, -40, -4, -17, 79, 106, -56, 15, -16, 54, 50, 108, -21, 109, -33, -59, -25, 8, -52, -81, 63, 58, -104, 13, 32, -58, -30, -73, -37, 61, -81, -84, -41, 56, 28, 68, -17, 10, -88, 103, 80, -106, -46, -100, 11, -51, 127, -11, -121, 104, 108, 10, -33, -38, 120, -112, -128, -90, -126, -23, 123, -99, 79, 107, 119, -104, -95, 34, -113, -86, 8, -11, -80, 118, 114, 38, -85, -83, 31, 70, 39, -56, -116, -63, 127, 122, -40, -13, -32, 6, 34, 69, 73, -46});
   }

   public static int a(aT var0, long var1) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      if (var0 != null && var0.a != null) {
         byte var3 = var0.a.y;
         short var4 = var0.a.L;
         if (var3 == $np_6clDBY[17]) {
            return var4 >= 0 && var4 <= $np_6clDBY[18] ? $np_6clDBY[1] : $np_6clDBY[16];
         } else if (var0.eT > 0 && var0.a.A < $np_6clDBY[19]) {
            return $np_6clDBY[12];
         } else if (a(var4)) {
            return $np_6clDBY[0];
         } else if (var0.ch) {
            return $np_6clDBY[18];
         } else if (var1 - var0.aE < 5000L) {
            return $np_6clDBY[20];
         } else if (var3 < $np_6clDBY[14] || var3 >= $np_6clDBY[21] && var3 <= $np_6clDBY[22]) {
            if (var3 < $np_6clDBY[14] && !aM.bT) {
               return var0.a.A < $np_6clDBY[23] && var4 <= $np_6clDBY[24] ? $np_6clDBY[2] : $np_6clDBY[25];
            } else if (!var0.ci) {
               return $np_6clDBY[26];
            } else if (a(var0, $np_6clDBY[27])) {
               return $np_6clDBY[14];
            } else if (var3 >= $np_6clDBY[21] && var3 <= $np_6clDBY[22]) {
               return var0.eY != 0 ? $np_6clDBY[15] : $np_6clDBY[3];
            } else if (var0.eY == $np_6clDBY[1] && var4 <= $np_6clDBY[24]) {
               return $np_6clDBY[4];
            } else if (a(var0, $np_6clDBY[0]) == 0) {
               return $np_6clDBY[5];
            } else if (var3 == $np_6clDBY[12]) {
               if (a(var0, $np_6clDBY[13]) && a(var0, $np_6clDBY[12])) {
                  if (!a(var0, $np_6clDBY[25]) && !a(var0, $np_6clDBY[26])) {
                     return $np_6clDBY[7];
                  } else {
                     return !a(var0, $np_6clDBY[14]) ? $np_6clDBY[8] : $np_6clDBY[16];
                  }
               } else {
                  return $np_6clDBY[6];
               }
            } else if (a(var0, $np_6clDBY[16]) && a(var0, $np_6clDBY[2])) {
               if (a(var0, $np_6clDBY[13]) < $np_6clDBY[0]) {
                  return $np_6clDBY[10];
               } else {
                  return var3 == $np_6clDBY[25] && !a(var0, $np_6clDBY[7]) ? $np_6clDBY[11] : $np_6clDBY[16];
               }
            } else {
               return $np_6clDBY[9];
            }
         } else {
            return $np_6clDBY[16];
         }
      } else {
         return $np_6clDBY[13];
      }
   }

   public static int a(aT var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      if (var0 != null && var0.a != null) {
         if (!b(var0)) {
            return $np_6clDBY[28];
         } else {
            return var0.eT > 0 ? $np_6clDBY[30] : $np_6clDBY[21];
         }
      } else {
         return $np_6clDBY[13];
      }
   }

   public static String b(int var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      switch (var0) {
         case 0:
            return $s_VILadw;
         case 1:
            return $s_qgh9DR;
         case 2:
            return $s_AgnAl5;
         case 3:
            return $s_l4mMqO;
         case 4:
            return $s_eLxynD;
         case 5:
            return $s_TXW732;
         case 6:
            return $s_ednPqa;
         case 7:
            return $s_a0YTK6;
         case 8:
            return $s_rFd73v;
         case 9:
            return $s_iM7PSZ;
         case 10:
            return $s_FUwet2;
         case 11:
            return $s_d3fZtX;
         case 12:
            return $s_lNPe1A;
         case 13:
            return $s_V0l00H;
         case 14:
            return $s_PNnibh;
         case 15:
            return $s_LYfVBl;
         case 16:
            return $s_fJ445j;
         case 17:
            return $s_Yq4qQP;
         case 18:
            return $s_MvE7KD;
         case 19:
            return $s_tJuuZM;
         case 20:
            return $s_OIheh6;
         case 21:
            return $s_5kPNfa;
         case 22:
            return $s_mHymMj;
         case 23:
            return $s_J8IuSg;
         case 24:
            return $s_l9umVJ;
         case 25:
            return $s_ruGuFL;
         case 26:
            return $s_HrfsYd;
         case 27:
            return $s_MhbkEX;
         case 28:
            return $s_SmlY11;
         case 29:
            return $s_nNQpV4;
         case 30:
            return $s_q7DiTs;
         case 31:
            return $s_APrcix;
         case 32:
            return $s_rAM4Cj;
         default:
            return $s_Nssmd5.concat(String.valueOf(var0));
      }
   }

   public static boolean b(aT var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      return (boolean)(var0 != null && var0.a != null && var0.a.y >= 0 && var0.a.y <= $np_6clDBY[26] && var0.a.L < $np_6clDBY[24] ? $np_6clDBY[12] : $np_6clDBY[13]);
   }

   private static boolean a(aT var0, int var1) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      if (var0.F == null) {
         return (boolean)$np_6clDBY[13];
      } else {
         for(int var2 = $np_6clDBY[13]; var2 < var0.F.size(); ++var2) {
            aU var3;
            if ((var3 = (aU)var0.F.elementAt(var2)) != null && var3.a != null && var3.a.E == var1) {
               return (boolean)$np_6clDBY[12];
            }
         }

         return (boolean)$np_6clDBY[13];
      }
   }

   public static boolean a(short var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      short[] var1 = B.b;

      for(int var2 = $np_6clDBY[13]; var2 < var1.length; ++var2) {
         if (var1[var2] > 0 && var0 == var1[var2]) {
            return (boolean)$np_6clDBY[12];
         }
      }

      return (boolean)$np_6clDBY[13];
   }
}
