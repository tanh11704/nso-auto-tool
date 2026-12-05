public final class al {
   private int a;
   // $FF: synthetic field
   private static int[] $np_yHPk8p;
   private int cb;
   // $FF: synthetic field
   private static int $op_tgaLUZ;
   private int ca;
   // $FF: synthetic field
   private static String $s_qoBVNQ;
   public int E;
   private int bR;

   public al(int var1, int var2, int var3) {
      this.E = $np_yHPk8p[0];
      this.cb = $np_yHPk8p[0];
      this.bR = var1;
      this.a = var2;
      this.ca = var3;
   }

   static {
      $init_xYHxW6();
      $npi_X6m5ii();
   }

   // $FF: synthetic method
   private static void $init_xYHxW6() {
      if ($op_tgaLUZ != $op_tgaLUZ) {
         int var10000 = $op_tgaLUZ;
      }

      $s_qoBVNQ = $d_k34JceTq(new byte[]{112, 63, -86, -32, 107, 34, -124, -72, -66, -40, -83, -20, -111, 35, -107, 110, -96, -17, 90, 52, 91, 114, -44, -52, -18, -24, 125, 42, 97, -13, -91, 92, -48, -97, 10, 49, -117, -126, 36, 21, -34, -72, 13, 70, -15, 105});
   }

   public final void f(aL var1) {
      if ($op_tgaLUZ != $op_tgaLUZ) {
         int var10000 = $op_tgaLUZ;
      }

      if (this.ca == 0) {
         var1.a(bP.H, $np_yHPk8p[0], this.E * $np_yHPk8p[3], $np_yHPk8p[3], $np_yHPk8p[3], $np_yHPk8p[0], this.bR, this.a, $np_yHPk8p[0]);
      } else if (this.ca == $np_yHPk8p[1]) {
         var1.a(bP.I, $np_yHPk8p[0], this.E * $np_yHPk8p[6], $np_yHPk8p[6], $np_yHPk8p[6], $np_yHPk8p[0], this.bR, this.a, $np_yHPk8p[7]);
      } else if (this.ca == $np_yHPk8p[2]) {
         var1.a(bP.O, $np_yHPk8p[0], this.E * $np_yHPk8p[8], $np_yHPk8p[9], $np_yHPk8p[8], $np_yHPk8p[0], this.bR + $np_yHPk8p[6], this.a + $np_yHPk8p[4], $np_yHPk8p[6]);
      } else if (this.ca == $np_yHPk8p[3]) {
         var1.a(bP.L, $np_yHPk8p[0], this.E << $np_yHPk8p[3], $np_yHPk8p[10], $np_yHPk8p[10], $np_yHPk8p[0], this.bR + $np_yHPk8p[6], this.a + $np_yHPk8p[4], $np_yHPk8p[6]);
      } else if (this.ca == $np_yHPk8p[4]) {
         var1.a(bP.M, $np_yHPk8p[0], this.E << $np_yHPk8p[3], $np_yHPk8p[10], $np_yHPk8p[10], $np_yHPk8p[0], this.bR + $np_yHPk8p[6], this.a + $np_yHPk8p[4], $np_yHPk8p[6]);
      } else {
         if (this.ca == $np_yHPk8p[5]) {
            var1.a(bP.N, $np_yHPk8p[0], this.E * $np_yHPk8p[9], $np_yHPk8p[9], $np_yHPk8p[9], $np_yHPk8p[0], this.bR + $np_yHPk8p[6], this.a + $np_yHPk8p[4], $np_yHPk8p[6]);
         }

      }
   }

   public final void bR() {
      if ($op_tgaLUZ != $op_tgaLUZ) {
         int var10000 = $op_tgaLUZ;
      }

      if (this.ca == $np_yHPk8p[1]) {
         this.cb += $np_yHPk8p[1];
         if (this.cb % $np_yHPk8p[2] == 0) {
            this.E += $np_yHPk8p[1];
            return;
         }
      } else {
         if (this.ca == 0) {
            this.E += $np_yHPk8p[1];
            return;
         }

         if (this.ca == $np_yHPk8p[2] || this.ca == $np_yHPk8p[3] || this.ca == $np_yHPk8p[4] || this.ca == $np_yHPk8p[5]) {
            this.cb += $np_yHPk8p[1];
            if (this.cb % $np_yHPk8p[2] == 0) {
               this.E += $np_yHPk8p[1];
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_k34JceTq(byte[] var0) {
      if ($op_tgaLUZ != $op_tgaLUZ) {
         int var10000 = $op_tgaLUZ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{97, -114, 62, 17, 115, 35, 64, -113, -42, -109, -68, 0, -126, -118, 0, 44};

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
   private static void $npi_X6m5ii() {
      if ($op_tgaLUZ != $op_tgaLUZ) {
         int var10000 = $op_tgaLUZ;
      }

      String var0 = $s_qoBVNQ;
      int var1 = var0.length() / 4;
      $np_yHPk8p = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_yHPk8p[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
