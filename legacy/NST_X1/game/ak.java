public final class ak {
   // $FF: synthetic field
   private static int[] $np_qnW1bB;
   private int ca;
   // $FF: synthetic field
   private static int $op_fvMLNx;
   private int a;
   // $FF: synthetic field
   private static String $s_usoesM;
   private int bR;
   public int E;
   private int cb;

   public ak(int var1, int var2, int var3) {
      this.E = $np_qnW1bB[0];
      this.cb = $np_qnW1bB[0];
      this.bR = var1;
      this.a = var2;
      this.ca = var3;
   }

   static {
      $init_76JPxm();
      $npi_QFpAvA();
   }

   // $FF: synthetic method
   private static void $npi_QFpAvA() {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      String var0 = $s_usoesM;
      int var1 = var0.length() / 4;
      $np_qnW1bB = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qnW1bB[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void f(aK var1) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (this.ca == 0) {
         var1.a(bO.H, $np_qnW1bB[0], this.E * $np_qnW1bB[3], $np_qnW1bB[3], $np_qnW1bB[3], $np_qnW1bB[0], this.bR, this.a, $np_qnW1bB[0]);
      } else if (this.ca == $np_qnW1bB[1]) {
         var1.a(bO.I, $np_qnW1bB[0], this.E * $np_qnW1bB[6], $np_qnW1bB[6], $np_qnW1bB[6], $np_qnW1bB[0], this.bR, this.a, $np_qnW1bB[7]);
      } else if (this.ca == $np_qnW1bB[2]) {
         var1.a(bO.O, $np_qnW1bB[0], this.E * $np_qnW1bB[8], $np_qnW1bB[9], $np_qnW1bB[8], $np_qnW1bB[0], this.bR + $np_qnW1bB[6], this.a + $np_qnW1bB[4], $np_qnW1bB[6]);
      } else if (this.ca == $np_qnW1bB[3]) {
         var1.a(bO.L, $np_qnW1bB[0], this.E << $np_qnW1bB[3], $np_qnW1bB[10], $np_qnW1bB[10], $np_qnW1bB[0], this.bR + $np_qnW1bB[6], this.a + $np_qnW1bB[4], $np_qnW1bB[6]);
      } else if (this.ca == $np_qnW1bB[4]) {
         var1.a(bO.M, $np_qnW1bB[0], this.E << $np_qnW1bB[3], $np_qnW1bB[10], $np_qnW1bB[10], $np_qnW1bB[0], this.bR + $np_qnW1bB[6], this.a + $np_qnW1bB[4], $np_qnW1bB[6]);
      } else {
         if (this.ca == $np_qnW1bB[5]) {
            var1.a(bO.N, $np_qnW1bB[0], this.E * $np_qnW1bB[9], $np_qnW1bB[9], $np_qnW1bB[9], $np_qnW1bB[0], this.bR + $np_qnW1bB[6], this.a + $np_qnW1bB[4], $np_qnW1bB[6]);
         }

      }
   }

   public final void bQ() {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (this.ca == $np_qnW1bB[1]) {
         this.cb += $np_qnW1bB[1];
         if (this.cb % $np_qnW1bB[2] == 0) {
            this.E += $np_qnW1bB[1];
            return;
         }
      } else {
         if (this.ca == 0) {
            this.E += $np_qnW1bB[1];
            return;
         }

         if (this.ca == $np_qnW1bB[2] || this.ca == $np_qnW1bB[3] || this.ca == $np_qnW1bB[4] || this.ca == $np_qnW1bB[5]) {
            this.cb += $np_qnW1bB[1];
            if (this.cb % $np_qnW1bB[2] == 0) {
               this.E += $np_qnW1bB[1];
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_Fh2gKLGg(byte[] var0) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{55, 113, -124, 79, 33, -19, 0, 30, 87, -56, -92, -2, -62, 39, -119, 66};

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
   private static void $init_76JPxm() {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      $s_usoesM = $d_Fh2gKLGg(new byte[]{120, -40, -17, 63, 87, -84, 105, 101, -63, 57, -18, -72, 64, 7, -46, 68, -88, 8, 31, -13, 103, -4, 57, 41, -111, 9, 62, 122, -80, -41, -30, 50, -40, 120, 79, -50, -73, 12, -55, -10, -95, 89, 78, 30, -15, 105});
   }
}
