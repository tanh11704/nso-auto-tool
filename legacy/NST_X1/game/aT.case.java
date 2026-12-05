public final class aT {
   // $FF: synthetic field
   private static String $s_sZeZiY;
   // $FF: synthetic field
   private static int $op_IQT0ta;
   public bp a;
   public int E;
   // $FF: synthetic field
   private static int[] $np_0iC2Q1;
   public byte n;

   public aT() {
   }

   public aT(int var1, int var2) {
      this.E = var2;
      this.a = bO.a[var1];
   }

   static {
      $init_OJraoT();
      $npi_AqBgxc();
   }

   // $FF: synthetic method
   private static void $init_OJraoT() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      $s_sZeZiY = $d_jHikaNbL(new byte[]{121, 89, 88, -125, -116, -75, 7, 87, 81, -123, 100, 104, 118, -103, 59, 122, -87, -119, -88, 103, -68, -27, 87, -43, 1, -75, -76, -75, -122, 73, 11, 1, -39, -7, -8, 83, 108, 21, -89, 57, 49, -27, -60, -44, -42, 121, -37, -32, 9, 41, -56, 50, 28, 69, -9, 54, -31, 21, 20, 0, -26, 41, -85, -116, 57, 25, 24, -58, -52, 117, -57, 116, -111, 69, 36, 41, 54, -39, 123, -123, 105, 73, 104, -97, -4, -91, 23, -99, 65, 117, 116, 125, 70, -119, 75, 90, -103, -71, -72, -88, -84, -43, 103, -57, 113, -91, -124, -126, -106, -71, 27, 75, -11, 117});
   }

   private static String c(int var0) {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (var0 % $np_0iC2Q1[1] == 0) {
         return String.valueOf(var0 / $np_0iC2Q1[1]);
      } else {
         return var0 % $np_0iC2Q1[2] == 0 ? var0 / $np_0iC2Q1[1] + "." + var0 % $np_0iC2Q1[1] / $np_0iC2Q1[2] : var0 / $np_0iC2Q1[1] + "." + var0 % $np_0iC2Q1[1] / $np_0iC2Q1[2] + var0 % $np_0iC2Q1[2];
      }
   }

   // $FF: synthetic method
   private static String $d_jHikaNbL(byte[] var0) {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-75, -42, -108, -52, 33, -67, 73, -55, 113, 100, -126, 72, 35, 0, 48, -103};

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

   public final String m() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      String var1;
      if (this.a.E != 0 && this.a.E != $np_0iC2Q1[3] && this.a.E != $np_0iC2Q1[4] && this.a.E != $np_0iC2Q1[5] && this.a.E != $np_0iC2Q1[6] && this.a.E != $np_0iC2Q1[7] && this.a.E != $np_0iC2Q1[8] && this.a.E != $np_0iC2Q1[9]) {
         if (this.a.E != $np_0iC2Q1[10] && this.a.E != $np_0iC2Q1[11] && this.a.E != $np_0iC2Q1[12] && this.a.E != $np_0iC2Q1[0] && this.a.E != $np_0iC2Q1[13]) {
            if (this.a.E != $np_0iC2Q1[14] && this.a.E != $np_0iC2Q1[15] && this.a.E != $np_0iC2Q1[16] && this.a.E != $np_0iC2Q1[17] && this.a.E != $np_0iC2Q1[2] && this.a.E != $np_0iC2Q1[18] && this.a.E != $np_0iC2Q1[19] && this.a.E != $np_0iC2Q1[20] && this.a.E != $np_0iC2Q1[21] && this.a.E != $np_0iC2Q1[22] && this.a.E != $np_0iC2Q1[23] && this.a.E != $np_0iC2Q1[24] && this.a.E != $np_0iC2Q1[25]) {
               if (this.a.E == $np_0iC2Q1[26]) {
                  int var6 = this.E - $np_0iC2Q1[15] + $np_0iC2Q1[3];
                  var1 = cu.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var6 + "-" + this.E + ")";
               } else if (this.a.a == $np_0iC2Q1[0]) {
                  var1 = c(this.E);
                  var1 = cu.a(this.a.n, "#", var1);
               } else {
                  var1 = cu.a(this.a.n, "#", String.valueOf(this.E));
               }
            } else {
               int var5 = this.E - $np_0iC2Q1[17] + $np_0iC2Q1[3];
               var1 = cu.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var5 + "-" + this.E + ")";
            }
         } else {
            int var4 = this.E - $np_0iC2Q1[2] + $np_0iC2Q1[3];
            var1 = cu.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var4 + "-" + this.E + ")";
         }
      } else {
         int var2 = this.E - $np_0iC2Q1[27] + $np_0iC2Q1[3];
         var1 = cu.a(this.a.n, "#", String.valueOf(this.E)) + " (" + var2 + "-" + this.E + ")";
      }

      return var1;
   }

   // $FF: synthetic method
   private static void $npi_AqBgxc() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      String var0 = $s_sZeZiY;
      int var1 = var0.length() / 4;
      $np_0iC2Q1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_0iC2Q1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final String l() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (this.a.a == $np_0iC2Q1[0]) {
         String var1 = c(this.E);
         return cu.a(this.a.n, "#", var1);
      } else {
         return cu.a(this.a.n, "#", String.valueOf(this.E));
      }
   }
}
