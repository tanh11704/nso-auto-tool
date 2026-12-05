public final class o extends c {
   // $FF: synthetic field
   private static String $s_9JCvAc;
   public static boolean a;
   private static int g;
   // $FF: synthetic field
   private static String $s_ZJctCa;
   // $FF: synthetic field
   private static int[] $np_LtXUdh;
   // $FF: synthetic field
   private static String $s_b0MCKb;
   // $FF: synthetic field
   private static String $s_fJBfNU;
   // $FF: synthetic field
   private static String $s_hxovMk;
   // $FF: synthetic field
   private static int $op_JoIVQV;
   // $FF: synthetic field
   private static String $s_4PEWhw;
   // $FF: synthetic field
   private static String $s_4MfWFc;
   // $FF: synthetic field
   private static String $s_vef0jq;
   // $FF: synthetic field
   private static String $s_zBxk8I;
   // $FF: synthetic field
   private static String $s_GuGMlc;
   private static String[] d;
   private bn a;
   // $FF: synthetic field
   private static String $s_ugZiHT;

   static {
      $init_wiHyej();
      $npi_Rvv3ex();
      aa();
   }

   // $FF: synthetic method
   private static void $npi_Rvv3ex() {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      String var0 = $s_vef0jq;
      int var1 = var0.length() / 4;
      $np_LtXUdh = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_LtXUdh[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void t() {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      this.a = aM.a($np_LtXUdh[1]);
   }

   // $FF: synthetic method
   private static String $d_RMlOQJTE(byte[] var0) {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{118, 80, -22, -24, -109, 16, -35, -17, -31, -25, 46, 86, 74, -73, -45, 76};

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

   private static void aa() {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      String[] var0 = new String[$np_LtXUdh[0]];
      var0[$np_LtXUdh[1]] = $s_zBxk8I;
      var0[$np_LtXUdh[2]] = $s_GuGMlc;
      var0[$np_LtXUdh[3]] = $s_hxovMk;
      d = var0;
   }

   // $FF: synthetic method
   private static void $init_wiHyej() {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      $s_zBxk8I = $d_RMlOQJTE(new byte[]{86, 48, -44, -109, -53, -30, -57, -96, 63, -43, -8, 61, 25, 1, -62, -122, 33, -125, -20, -67, 123, -79, 84, -17, -84, 14, 88, -29, -23, -113, -83, 108, 31, -120, -101, 115, 43, -70, -25, -62, -40, -8, 103, -18, -71, -124, 122, -124, 125, 45, -48, 70, -66, -33, 95, 87, -36, 83, -102, 70, -119, -23, -126, 127, -65, -38, 0, -40, 110, -20, 117, 7, -79, 17, -44, 79, -16, -19, -35, 70, -46, -114, 112, -115, -4, 9, -30, 112, 44});
      $s_GuGMlc = $d_RMlOQJTE(new byte[]{-46, -61, -25, 76, 116, -84, -80, 122, -65, -104, -1, -50, 119, 36, -25, -27, -36, 75, 113, -76, 8, -78, 84, -27, 39, -1, -70, 56, 82, -114, 101, 27, 31, -120, 101, 46, -97, 68, -25, -62, -44, -8, -47, 16});
      $s_hxovMk = $d_RMlOQJTE(new byte[]{126, -25, 22, -111, 121, -21, 4, -107, 118, 53, -85, 54, 25, 101, 48, -119, -37, -125, -30, 95, 68, -14, 84, -124, -84, 13, 112, -106, -23, -113, -84, -42, 94, 74, -32, -118, -68, -22, -44, -72, -62, 117, 84, 47, 107, -123, -14, 47, -69, -19, -48, 42, -100, -89, 103, 0, -113, -92, -86, 62, -119, 35, 53, 21, 74, 82, -82, 9, 57, 108, 121, 86, -79, 88, -71, 7, 62, 90, -25, 117, -32});
      $s_b0MCKb = $d_RMlOQJTE(new byte[]{44, -101, -127, 100, 56, -30, 4, -11, 9, -104, 69, 44});
      $s_fJBfNU = $d_RMlOQJTE(new byte[]{77, -95, 80, -74, -83});
      $s_ZJctCa = $d_RMlOQJTE(new byte[]{86, 48, -64, -112, -125, -84, -88, -87, 124, -54, -16, -113, 125, 50, 18, -113, 37, 58, -115, -67});
      $s_4PEWhw = $d_RMlOQJTE(new byte[]{86, -100, -25, 78, 121, -84, -88, -97, -102, 24, -7, 71, 25, 127, -113, -27, 113, 121});
      $s_9JCvAc = $d_RMlOQJTE(new byte[]{-46, -61, 25, -50, -121, 79, -124, -108, 63, -86, -31, -113, -96, 63});
      $s_4MfWFc = $d_RMlOQJTE(new byte[]{86, -100, -25, 78, 121, -84, -88, -97, -102, 24, -7, 71, 24, -39, -128});
      $s_ugZiHT = $d_RMlOQJTE(new byte[]{95, -26, 20, -111, -53, -62, -68, -112, -4, 61, -48, 58, 25, 87, 18, -114, 35, -125, -24, -33, 5, 13, -30, -18, 111, -6, 32, 48, 105, -102, -101, -75, -60, -37});
      $s_vef0jq = $d_RMlOQJTE(new byte[]{-98, 115, -96, 45, -21, -116, 36, 39, -33, 120, 75, -82, 57, -51, 117, -57, 78, -93, 80, -21, -37, -36, 116, -69, -113, 72, -101, 70, -114, -36, 0, -46, 113, -116, 71, -128, -50, -13, -7, -58, -6, 89, 52, 76, 67, 39});
   }

   public final void ab() {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      g = $np_LtXUdh[1];
      this.a = aM.a($np_LtXUdh[1]);
      super.s();
      if (cF.p(cF.W)) {
         super.F = cF.W;
      } else {
         super.F = $np_LtXUdh[2];
      }
   }

   public final String toString() {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      return $s_ugZiHT + g + $s_fJBfNU;
   }

   public static void j(String var0) {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      if (var0.equals(d[$np_LtXUdh[1]])) {
         g = $np_LtXUdh[4];
         u.af();
      } else {
         int var1;
         if ((var1 = var0.indexOf(d[$np_LtXUdh[2]])) >= 0) {
            var0 = var0.substring(var1 + d[$np_LtXUdh[2]].length(), var0.indexOf(d[$np_LtXUdh[3]])).trim();

            try {
               g = Integer.parseInt(var0);
               return;
            } catch (NumberFormatException var2) {
            }
         }

      }
   }

   public final void F() {
      if ($op_JoIVQV != $op_JoIVQV) {
         int var10000 = $op_JoIVQV;
      }

      if (g <= $np_LtXUdh[5]) {
         if (a(aM.f())) {
            c.a((boolean)$np_LtXUdh[1]);
            return;
         }

         if (cF.p(cF.W)) {
            if (this.a == null) {
               B.m($s_b0MCKb + (g + $np_LtXUdh[2]) + $s_fJBfNU);
               bP.e($np_LtXUdh[6], $np_LtXUdh[2], $np_LtXUdh[1]);
               u.ae();
               this.a = aM.a($np_LtXUdh[1]);
               return;
            }

            if (this.a.bR >= this.a.a) {
               if (B.j() <= 0) {
                  B.m($s_ZJctCa);
                  return;
               }

               B.m($s_4PEWhw + g + $s_fJBfNU);
               bP.e($np_LtXUdh[6], $np_LtXUdh[2], $np_LtXUdh[3]);
               this.a = null;
               return;
            }

            B.m($s_9JCvAc + g + $s_fJBfNU);
            bP.e($np_LtXUdh[6], $np_LtXUdh[2], $np_LtXUdh[0]);
            cF.iH();
            this.f(super.G);
            return;
         }

         if (this.a != null && cF.W == this.a.bS) {
            if (this.a.bR >= this.a.a) {
               c.w();
               return;
            }

            this.d(this.a.cc, $np_LtXUdh[2]);
            return;
         }

         if (cF.W != super.F) {
            if (!cF.p(super.F)) {
               super.F = $np_LtXUdh[2];
            }

            this.a(super.F, $np_LtXUdh[7], $np_LtXUdh[8], $np_LtXUdh[8]);
            return;
         }
      } else {
         B.m($s_4MfWFc);
         B.az();
      }

   }
}
