final class Y {
   private static int bB;
   // $FF: synthetic field
   private static String $s_J4H2FQ;
   // $FF: synthetic field
   private static int $op_WXj3tc;
   private static long ae;
   // $FF: synthetic field
   private static String $s_28qXKR;
   public static int bE;
   // $FF: synthetic field
   private static String $s_9f3teZ;
   // $FF: synthetic field
   private static int[] $np_KGRxoC;
   public static String m;
   // $FF: synthetic field
   private static String $s_lt8mpC;
   private static int bA;
   // $FF: synthetic field
   private static String $s_fADIvr;
   // $FF: synthetic field
   private static String $s_G3xTTL;
   private static int bD;
   private static int bC;
   // $FF: synthetic field
   private static String $s_pb0izD;
   private static long ad;
   // $FF: synthetic field
   private static String $s_at9MQC;
   // $FF: synthetic field
   private static String $s_OcsQUy;
   public static int bF;
   // $FF: synthetic field
   private static String $s_i2goa2;
   private static c d;

   static {
      $init_zJohJ6();
      $npi_Vhd6ye();
      m = "-";
   }

   private static int a(cC var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      cu var1 = bP.U;
      int var2 = $np_KGRxoC[0];

      for(int var3 = $np_KGRxoC[0]; var3 < var1.size() && var2 < $np_KGRxoC[14]; ++var3) {
         cC var4;
         if (b(var4 = a(var1, var3)) && !I.a(var4) && e(var4.bU, var4.bZ, var0.bU, var0.bZ)) {
            ++var2;
         }
      }

      return var2 > 0 ? var2 : $np_KGRxoC[3];
   }

   private static boolean b(cC var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (boolean)(var0 != null && var0.dU > 0 && var0.id != 0 && var0.id != $np_KGRxoC[3] ? $np_KGRxoC[3] : $np_KGRxoC[0]);
   }

   private static void bE() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      c var0 = B.c;
      if (bC != cF.iv || bD != B.ba || d != var0) {
         bC = cF.iv;
         bD = B.ba;
         d = var0;
         ad = 0L;
         bA = $np_KGRxoC[0];
         bB = $np_KGRxoC[0];
         ae = 0L;
      }

   }

   // $FF: synthetic method
   private static void $init_zJohJ6() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      $s_i2goa2 = $d_8jLlCkR3(new byte[]{46, 107, 99, 4, -120, -127, -52, -102, -106, -30});
      $s_28qXKR = $d_8jLlCkR3(new byte[]{48, 107, -102, 5, 90, 25});
      $s_at9MQC = $d_8jLlCkR3(new byte[]{34, 25, 106, 13, 51, 109});
      $s_OcsQUy = $d_8jLlCkR3(new byte[]{52, 111, -99, 12, -99, -10, -50, -125, 113, 91});
      $s_pb0izD = $d_8jLlCkR3(new byte[]{48, 107, 96, 2, 90, -38});
      $s_J4H2FQ = $d_8jLlCkR3(new byte[]{61, 19, 101, 25, -110, -123, 120, 72});
      $s_fADIvr = $d_8jLlCkR3(new byte[]{53, 18, -104, 29, 46, 63});
      $s_G3xTTL = $d_8jLlCkR3(new byte[]{62, 23, 102, 18, -82, -14, -72, -97, 115, 84, 76});
      $s_lt8mpC = $d_8jLlCkR3(new byte[]{60, 107, 107, 67, -121});
      $s_9f3teZ = $d_8jLlCkR3(new byte[]{96, -86, -41, -48, 9, 15, 76, 46, -1, -29, 64, 11, -59, 97, 56, -23, -80, 122, 39, 3, -3, 83, 24, 98, -85, -41, -84, -104, 53, -79, 6, -70, -51, -9, 55, 48, -82, 7, 89, -15, 88, -64, 1, -24, 101, -2, -105, -30, 16, -38, 58, 34, 70, -80, -7, -54, 78, 72, 77, 56, 85, 67, -88, 26, 32, 33, -105, -112, 14, 120, -55, -111, -8, 38, -45, 8, -123, 33, -56, 42, 112, -70, -21, -64, 62, 80, 92, 0, 40, 80, 45, 31, 15, -96, -104});
   }

   // $FF: synthetic method
   private static String $d_8jLlCkR3(byte[] var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-91, -6, 55, -59, -22, -8, -7, -32, 50, -30, 93, 98, -71, -66, 118, -112};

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

   private static boolean a(cC var0, long var1) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (boolean)(var0.T == 0 && ae > 0L && var1 - ae <= 10000L && cw.k(var0.bU - bA) <= $np_KGRxoC[15] && cw.k(var0.bZ - bB) <= $np_KGRxoC[16] && var0.hX > 0 && (long)var0.dU * 100L <= (long)var0.hX * 40L ? $np_KGRxoC[3] : $np_KGRxoC[0]);
   }

   private static cC a(cu var0, int var1) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      try {
         return (cC)var0.elementAt(var1);
      } catch (RuntimeException var2) {
         return null;
      }
   }

   private static int b(cC var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      if (var0.hX <= 0) {
         return $np_KGRxoC[0];
      } else {
         int var1;
         if ((var1 = (int)((long)var0.dU * 100L / (long)var0.hX)) < 0) {
            var1 = $np_KGRxoC[0];
         } else if (var1 > $np_KGRxoC[8]) {
            var1 = $np_KGRxoC[8];
         }

         return $np_KGRxoC[8] - var1;
      }
   }

   public static boolean e(int var0, int var1, int var2, int var3) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (boolean)(cw.k(var0 - var2) <= $np_KGRxoC[12] && cw.k(var1 - var3) <= $np_KGRxoC[13] ? $np_KGRxoC[3] : $np_KGRxoC[0]);
   }

   private static cC a(c var0, cC var1, int var2, int var3, aM var4, aM var5) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      cu var6 = bP.U;
      long var7 = 0L;
      long var9 = 0L;
      int var11 = $np_KGRxoC[0];

      for(int var12 = $np_KGRxoC[0]; var12 < var6.size(); ++var12) {
         cC var13;
         if ((var13 = a(var6, var12)) != null && var13.T == 0 && e(var13.bU, var13.bZ, var1.bU, var1.bZ) && a(var0, var13, var2, var3, var4, var5)) {
            var7 += (long)var13.bU;
            var9 += (long)var13.bZ;
            ++var11;
         }
      }

      if (var11 < $np_KGRxoC[5]) {
         return var1;
      } else {
         int var20 = (int)(var7 / (long)var11);
         int var14 = (int)(var9 / (long)var11);
         cC var15 = var1;
         int var16 = $np_KGRxoC[4];

         for(int var19 = $np_KGRxoC[0]; var19 < var6.size(); ++var19) {
            cC var17;
            int var18;
            if ((var17 = a(var6, var19)) != null && var17.T == 0 && e(var17.bU, var17.bZ, var1.bU, var1.bZ) && a(var0, var17, var2, var3, var4, var5) && (var18 = cw.k(var17.bU - var20) + (cw.k(var17.bZ - var14) << $np_KGRxoC[3])) < var16) {
               var16 = var18;
               var15 = var17;
            }
         }

         return var15;
      }
   }

   public static int a(int var0, int var1, boolean var2, int var3, long var4) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      if (var0 > 0) {
         return $np_KGRxoC[6] + var0 * $np_KGRxoC[7] + var1 * $np_KGRxoC[8];
      } else if (var1 >= $np_KGRxoC[2]) {
         return $np_KGRxoC[7] + var1 * $np_KGRxoC[9];
      } else if (var2) {
         return var3 + $np_KGRxoC[10];
      } else if (var1 == $np_KGRxoC[5] && var4 >= 450L) {
         return var3 + $np_KGRxoC[11];
      } else {
         return var1 == $np_KGRxoC[3] && var4 >= 1000L ? var3 + $np_KGRxoC[9] : $np_KGRxoC[1];
      }
   }

   // $FF: synthetic method
   private static void $npi_Vhd6ye() {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      String var0 = $s_9f3teZ;
      int var1 = var0.length() / 4;
      $np_KGRxoC = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_KGRxoC[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static boolean c(cC var0) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (boolean)(B.aF >= 0 && cw.a(B.aD, B.aE, var0.bU, var0.bZ) > B.aF ? $np_KGRxoC[0] : $np_KGRxoC[3]);
   }

   private static boolean f(int var0, int var1) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (boolean)(var1 >= 0 && (var0 != 0 || (var1 & $np_KGRxoC[3]) == 0) && (var0 != $np_KGRxoC[3] || (var1 & $np_KGRxoC[5]) == 0) && (var0 != $np_KGRxoC[5] || (var1 & $np_KGRxoC[17]) == 0) && (var0 != $np_KGRxoC[2] || (var1 & $np_KGRxoC[14]) == 0) ? $np_KGRxoC[0] : $np_KGRxoC[3]);
   }

   private static boolean b(cC var0, int var1) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      if (var0.b != $np_KGRxoC[18] && (var0.b != $np_KGRxoC[19] || var0.id != $np_KGRxoC[14])) {
         return (boolean)(var1 >= 0 && var0.b != var1 ? $np_KGRxoC[0] : $np_KGRxoC[3]);
      } else {
         return (boolean)$np_KGRxoC[0];
      }
   }

   public static cC a(c var0, cC var1, aM var2, int var3, int var4, aM var5) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      bE();
      bE = $np_KGRxoC[1];
      bF = $np_KGRxoC[0];
      if (var0 != null && var2 != null && !var0.w && !B.ag) {
         cu var6;
         if ((var6 = bP.U) != null && var6.size() != 0) {
            long var7 = System.currentTimeMillis();
            int var9 = $np_KGRxoC[0];

            for(int var10 = $np_KGRxoC[0]; var10 < var6.size(); ++var10) {
               cC var11 = a(var6, var10);
               if (a(var0, var11, var3, var4, var2, var5)) {
                  int var12 = a(var11);
                  if (var11.T > 0 || var12 >= $np_KGRxoC[2]) {
                     var9 = $np_KGRxoC[3];
                     break;
                  }
               }
            }

            if (var9 != 0) {
               ad = 0L;
            } else if (ad == 0L) {
               ad = var7;
            }

            long var24 = ad == 0L ? 0L : var7 - ad;
            cC var13 = null;
            int var14 = $np_KGRxoC[1];
            int var15 = $np_KGRxoC[4];
            int var16 = $np_KGRxoC[0];
            int var17 = $np_KGRxoC[0];

            for(int var23 = $np_KGRxoC[0]; var23 < var6.size(); ++var23) {
               cC var18 = a(var6, var23);
               if (a(var0, var18, var3, var4, var2, var5)) {
                  int var19 = a(var18);
                  byte var20 = a(var18, var7);
                  int var21;
                  if ((var21 = a(var18.T, var19, (boolean)var20, b(var18), var24)) >= 0) {
                     int var22 = cw.a(var2.ck, var2.cl, var18.bU, var18.bZ);
                     if (var13 == null || var21 > var14 || var21 == var14 && var22 < var15) {
                        var13 = var18;
                        var14 = var21;
                        var15 = var22;
                        var16 = var19;
                        var17 = var20;
                     }
                  }
               }
            }

            bE = var14;
            bF = var16;
            if (var13 == null) {
               m = $s_i2goa2;
               return var1;
            } else if (var13.T == 0 && var16 >= $np_KGRxoC[2]) {
               m = $s_28qXKR;
               bA = var13.bU;
               bB = var13.bZ;
               ae = var7;
               return a(var0, var13, var3, var4, var2, var5);
            } else {
               m = var13.T > 0 ? $s_at9MQC : (var17 != 0 ? $s_OcsQUy : (var16 == $np_KGRxoC[5] ? $s_pb0izD : (var16 == $np_KGRxoC[3] ? $s_J4H2FQ : $s_fADIvr)));
               return var13;
            }
         } else {
            m = $s_G3xTTL;
            return null;
         }
      } else {
         m = $s_lt8mpC;
         return var1;
      }
   }

   private static boolean a(cC var0, aM var1, aM var2) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (boolean)(var2 != null && var2.cq != var1.cq && cw.a(var0.bU, var0.bZ, var2.ck, var2.cl) > $np_KGRxoC[9] ? $np_KGRxoC[0] : $np_KGRxoC[3]);
   }

   private static boolean a(c var0, cC var1, int var2, int var3, aM var4, aM var5) {
      if ($op_WXj3tc != $op_WXj3tc) {
         int var10000 = $op_WXj3tc;
      }

      return (boolean)(b(var1) && f(var1.T, var3) && b(var1, var2) && !I.a(var1) && a(var1, var4, var5) && c(var1) && var0.a(var3, var1) ? $np_KGRxoC[3] : $np_KGRxoC[0]);
   }
}
