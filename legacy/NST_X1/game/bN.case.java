public class bN {
   // $FF: synthetic field
   private static String $s_ETRJNn;
   private boolean cA;
   private int fr;
   private int fu;
   // $FF: synthetic field
   private static int[] $np_KM9xgA;
   private int fs;
   private int fq;
   private int fv;
   private int ft;
   // $FF: synthetic field
   private static int $op_zZEYF9;

   public bN() {
      this.dI();
   }

   static {
      $init_j8Dvf5();
      $npi_A9GU20();
   }

   public final void p(aK var1) {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      if (bO.u != null) {
         var1.a(bO.u, this.fq, this.fr, $np_KM9xgA[11]);
      }

      if (bO.v != null) {
         var1.a(bO.v, this.fs, this.ft, $np_KM9xgA[11]);
      }

   }

   public static boolean aG() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      return (boolean)(!a.c[$np_KM9xgA[2]] && !a.c[$np_KM9xgA[13]] && !a.c[$np_KM9xgA[11]] && !a.c[$np_KM9xgA[4]] && !a.c[$np_KM9xgA[9]] ? $np_KM9xgA[1] : $np_KM9xgA[2]);
   }

   public final void dJ() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      if (!a.l) {
         this.dI();
         this.cA = (boolean)$np_KM9xgA[1];
         dK();
      } else {
         int var1 = a.b;
         int var2 = a.c;
         if (var1 <= (a.h >> $np_KM9xgA[2]) - $np_KM9xgA[3] && var2 >= a.i >> $np_KM9xgA[2]) {
            if (!this.cA) {
               this.fq = this.fs = var1;
               this.fr = this.ft = var2;
               this.fu = this.fs;
               this.fv = this.ft;
            }

            this.cA = (boolean)$np_KM9xgA[2];
            int var3 = var1 - this.fq;
            int var4 = var2 - this.fr;
            int var5 = cv.a(var1, var2, this.fq, this.fr);
            if (Math.abs(var3) > $np_KM9xgA[4] || Math.abs(var4) > $np_KM9xgA[4]) {
               int var6 = cv.g(var3, var4);
               if (!a.b(this.fq - $np_KM9xgA[5], this.fr - $np_KM9xgA[5], $np_KM9xgA[6], $np_KM9xgA[6])) {
                  if (var5 != 0) {
                     this.fs = var3 * $np_KM9xgA[5] / var5 + this.fq;
                     this.ft = var4 * $np_KM9xgA[5] / var5 + this.fr;
                     this.fu = this.fs;
                     this.fv = this.ft;
                  } else {
                     this.fs = this.fu;
                     this.ft = this.fv;
                  }
               } else {
                  this.fs = var1;
                  this.ft = var2;
               }

               dK();
               if (var6 <= $np_KM9xgA[7] && var6 > $np_KM9xgA[8]) {
                  if (var6 > $np_KM9xgA[10]) {
                     a.c[$np_KM9xgA[11]] = (boolean)$np_KM9xgA[2];
                  } else if (var6 > $np_KM9xgA[12]) {
                     a.c[$np_KM9xgA[13]] = (boolean)$np_KM9xgA[2];
                  } else if (var6 > $np_KM9xgA[14]) {
                     a.c[$np_KM9xgA[2]] = (boolean)$np_KM9xgA[2];
                  } else {
                     a.c[$np_KM9xgA[4]] = (boolean)$np_KM9xgA[2];
                  }
               } else {
                  a.c[$np_KM9xgA[9]] = (boolean)$np_KM9xgA[2];
               }
            }
         } else {
            this.cA = (boolean)$np_KM9xgA[1];
            dK();
         }
      }
   }

   // $FF: synthetic method
   private static void $npi_A9GU20() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      String var0 = $s_ETRJNn;
      int var1 = var0.length() / 4;
      $np_KM9xgA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_KM9xgA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_T7QoTBed(byte[] var0) {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{60, 16, -81, -85, -112, 9, 29, 47, -86, -19, -64, -113, 22, 90, 85, -121};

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

   private static void dK() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      a.c[$np_KM9xgA[2]] = (boolean)$np_KM9xgA[1];
      a.c[$np_KM9xgA[13]] = (boolean)$np_KM9xgA[1];
      a.c[$np_KM9xgA[11]] = (boolean)$np_KM9xgA[1];
      a.c[$np_KM9xgA[4]] = (boolean)$np_KM9xgA[1];
      a.c[$np_KM9xgA[9]] = (boolean)$np_KM9xgA[1];
   }

   // $FF: synthetic method
   private static void $init_j8Dvf5() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      $s_ETRJNn = $d_T7QoTBed(new byte[]{-105, -35, -91, 80, 35, 85, 9, -28, 77, 55, -81, 35, -91, -90, -22, 62, 71, 13, 85, -14, 19, 5, 89, -16, 29, 7, 127, -92, 85, 118, -39, 94, 55, 125, 5, 104, -61, -11, -87, 94, 45, 87, 14, -94, 5, 70, 10, -1, -25, -83, 53, 83, 105, -91, -7, 116, -5, -89, -33, 76, -6, -82, 105, 114});
   }

   private void dI() {
      if ($op_zZEYF9 != $op_zZEYF9) {
         int var10000 = $op_zZEYF9;
      }

      this.fs = this.fq = $np_KM9xgA[0];
      this.ft = this.fr = a.i - $np_KM9xgA[0];
      this.fu = this.fs;
      this.fv = this.ft;
   }
}
