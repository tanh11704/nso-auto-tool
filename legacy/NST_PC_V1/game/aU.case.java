public final class aU {
   public byte n;
   public int E;
   public bq a;
   // $FF: synthetic field
   private static int $op_4KHxos;
   // $FF: synthetic field
   private static String $s_fTDCK4;
   // $FF: synthetic field
   private static int[] $np_y31nSA;

   public aU() {
   }

   public aU(int var1, int var2) {
      this.E = var2;
      this.a = bP.a[var1];
   }

   static {
      $init_BrFyis();
      $npi_q53yCa();
   }

   public final String l() {
      if ($op_4KHxos != $op_4KHxos) {
         int var10000 = $op_4KHxos;
      }

      if (this.a.a == $np_y31nSA[0]) {
         String var1 = c(this.E);
         return cv.a(this.a.n, "#", var1);
      } else {
         return cv.a(this.a.n, "#", String.valueOf(this.E));
      }
   }

   // $FF: synthetic method
   private static String $d_D1W51qXM(byte[] var0) {
      if ($op_4KHxos != $op_4KHxos) {
         int var10000 = $op_4KHxos;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-15, 30, -82, 33, 70, 52, 32, 21, 109, 37, 44, -77, -98, -64, 65, 98};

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

   private static String c(int var0) {
      if ($op_4KHxos != $op_4KHxos) {
         int var10000 = $op_4KHxos;
      }

      if (var0 % $np_y31nSA[1] == 0) {
         return String.valueOf(var0 / $np_y31nSA[1]);
      } else {
         return var0 % $np_y31nSA[2] == 0 ? var0 / $np_y31nSA[1] + "." + var0 % $np_y31nSA[1] / $np_y31nSA[2] : var0 / $np_y31nSA[1] + "." + var0 % $np_y31nSA[1] / $np_y31nSA[2] + var0 % $np_y31nSA[2];
      }
   }

   // $FF: synthetic method
   private static void $init_BrFyis() {
      if ($op_4KHxos != $op_4KHxos) {
         int var10000 = $op_4KHxos;
      }

      $s_fTDCK4 = $d_D1W51qXM(new byte[]{-48, 63, -86, 96, 16, 85, -82, 100, -74, -2, -117, -61, 23, 40, -61, 62, 0, -17, 90, -84, 32, 5, -2, 70, -26, -50, 91, 100, -25, -8, -13, 119, 112, -97, 10, -112, -16, -11, 14, -110, -42, -98, 43, 103, -73, -56, 35, -108, -96, 79, 58, -45, -128, -91, 94, -91, 6, 110, -5, -69, -121, -104, 83, -56, -112, 127, -22, 47, 80, -107, 110, -57, 118, 62, -53, -128, 87, 104, -125, -13, -64, 47, -102, 116, 96, 69, -66, 14, -90, 14, -101, -84, 39, 56, -77, 62, 48, -33, 74, 89, 48, 53, -50, 84, -106, -34, 107, 93, -9, 8, -29, -87, -11, 117});
   }

   public final String m() {
      if ($op_4KHxos != $op_4KHxos) {
         int var10000 = $op_4KHxos;
      }

      String var1;
      if (this.a.E != 0 && this.a.E != $np_y31nSA[3] && this.a.E != $np_y31nSA[4] && this.a.E != $np_y31nSA[5] && this.a.E != $np_y31nSA[6] && this.a.E != $np_y31nSA[7] && this.a.E != $np_y31nSA[8] && this.a.E != $np_y31nSA[9]) {
         if (this.a.E != $np_y31nSA[10] && this.a.E != $np_y31nSA[11] && this.a.E != $np_y31nSA[12] && this.a.E != $np_y31nSA[0] && this.a.E != $np_y31nSA[13]) {
            if (this.a.E != $np_y31nSA[14] && this.a.E != $np_y31nSA[15] && this.a.E != $np_y31nSA[16] && this.a.E != $np_y31nSA[17] && this.a.E != $np_y31nSA[2] && this.a.E != $np_y31nSA[18] && this.a.E != $np_y31nSA[19] && this.a.E != $np_y31nSA[20] && this.a.E != $np_y31nSA[21] && this.a.E != $np_y31nSA[22] && this.a.E != $np_y31nSA[23] && this.a.E != $np_y31nSA[24] && this.a.E != $np_y31nSA[25]) {
               if (this.a.E == $np_y31nSA[26]) {
                  int var6 = this.E - $np_y31nSA[15] + $np_y31nSA[3];
                  var1 = cv.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var6 + "-" + this.E + ")";
               } else if (this.a.a == $np_y31nSA[0]) {
                  var1 = c(this.E);
                  var1 = cv.a(this.a.n, "#", var1);
               } else {
                  var1 = cv.a(this.a.n, "#", String.valueOf(this.E));
               }
            } else {
               int var5 = this.E - $np_y31nSA[17] + $np_y31nSA[3];
               var1 = cv.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var5 + "-" + this.E + ")";
            }
         } else {
            int var4 = this.E - $np_y31nSA[2] + $np_y31nSA[3];
            var1 = cv.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var4 + "-" + this.E + ")";
         }
      } else {
         int var2 = this.E - $np_y31nSA[27] + $np_y31nSA[3];
         var1 = cv.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var2 + "-" + this.E + ")";
      }

      return var1;
   }

   // $FF: synthetic method
   private static void $npi_q53yCa() {
      if ($op_4KHxos != $op_4KHxos) {
         int var10000 = $op_4KHxos;
      }

      String var0 = $s_fTDCK4;
      int var1 = var0.length() / 4;
      $np_y31nSA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_y31nSA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
