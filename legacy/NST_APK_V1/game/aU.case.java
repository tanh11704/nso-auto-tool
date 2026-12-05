public final class aU {
   public bq a;
   // $FF: synthetic field
   private static int $op_4KHxos;
   public int E;
   // $FF: synthetic field
   private static int[] $np_y31nSA;
   // $FF: synthetic field
   private static String $s_fTDCK4;
   public byte n;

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

      $s_fTDCK4 = $d_D1W51qXM(new byte[]{-73, -61, 42, 15, -22, 89, 127, 22, -128, -85, -94, -19, 56, 12, 58, 9, 103, 19, -38, -21, -38, 9, 47, -80, -48, -101, 114, 8, -56, -36, 10, 64, 23, 99, -118, -33, 10, -7, -33, 108, -32, -53, 2, 73, -104, -20, -38, -81, -57, -77, -70, -72, 122, -87, -113, 87, 48, 59, -46, -107, -88, -68, -86, -5, -9, -125, 106, 84, -86, -103, -65, 49, 64, 107, -30, -84, 120, 76, 122, -60, -89, -45, 26, 19, -102, 73, 111, -56, -112, 91, -78, -64, 8, 28, 74, 9, 87, 35, -54, 38, -54, 57, 31, -90, -96, -117, 66, 55, -40, 44, 26, 26, -11, 117});
   }

   // $FF: synthetic method
   private static String $d_D1W51qXM(byte[] var0) {
      if ($op_4KHxos != $op_4KHxos) {
         int var10000 = $op_4KHxos;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-68, 119, 71, 11, 126, -126, -102, -49, 60, -103, -71, -44, 107, -85, 14, -96};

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
}
