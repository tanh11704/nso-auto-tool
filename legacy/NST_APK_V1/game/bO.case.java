public class bO {
   // $FF: synthetic field
   private static int $op_siE32c;
   private int fs;
   // $FF: synthetic field
   private static int[] $np_MQTPAJ;
   private boolean cy;
   private int ft;
   private int fv;
   private int fu;
   private int fr;
   private int fq;
   // $FF: synthetic field
   private static String $s_i1bOpz;

   public bO() {
      this.dJ();
   }

   static {
      $init_mEBoXD();
      $npi_FTHy3Y();
   }

   public static boolean aF() {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      return (boolean)(!a.c[$np_MQTPAJ[2]] && !a.c[$np_MQTPAJ[13]] && !a.c[$np_MQTPAJ[11]] && !a.c[$np_MQTPAJ[4]] && !a.c[$np_MQTPAJ[9]] ? $np_MQTPAJ[1] : $np_MQTPAJ[2]);
   }

   private void dJ() {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      this.fs = this.fq = $np_MQTPAJ[0];
      this.ft = this.fr = a.i - $np_MQTPAJ[0];
      this.fu = this.fs;
      this.fv = this.ft;
   }

   // $FF: synthetic method
   private static String $d_tlxAIbhs(byte[] var0) {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-90, -73, 47, 89, 10, -19, -89, -23, -50, 127, -5, -108, 76, 89, -120, -65};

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
   private static void $npi_FTHy3Y() {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      String var0 = $s_i1bOpz;
      int var1 = var0.length() / 4;
      $np_MQTPAJ = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_MQTPAJ[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static void dL() {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      a.c[$np_MQTPAJ[2]] = (boolean)$np_MQTPAJ[1];
      a.c[$np_MQTPAJ[13]] = (boolean)$np_MQTPAJ[1];
      a.c[$np_MQTPAJ[11]] = (boolean)$np_MQTPAJ[1];
      a.c[$np_MQTPAJ[4]] = (boolean)$np_MQTPAJ[1];
      a.c[$np_MQTPAJ[9]] = (boolean)$np_MQTPAJ[1];
   }

   public final void p(aL var1) {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      if (bP.u != null) {
         var1.a(bP.u, this.fq, this.fr, $np_MQTPAJ[11]);
      }

      if (bP.v != null) {
         var1.a(bP.v, this.fs, this.ft, $np_MQTPAJ[11]);
      }

   }

   public final void dK() {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      if (!a.l) {
         this.dJ();
         this.cy = (boolean)$np_MQTPAJ[1];
         dL();
      } else {
         int var1 = a.b;
         int var2 = a.c;
         if (var1 <= (a.h >> $np_MQTPAJ[2]) - $np_MQTPAJ[3] && var2 >= a.i >> $np_MQTPAJ[2]) {
            if (!this.cy) {
               this.fq = this.fs = var1;
               this.fr = this.ft = var2;
               this.fu = this.fs;
               this.fv = this.ft;
            }

            this.cy = (boolean)$np_MQTPAJ[2];
            int var3 = var1 - this.fq;
            int var4 = var2 - this.fr;
            int var5 = cw.a(var1, var2, this.fq, this.fr);
            if (Math.abs(var3) > $np_MQTPAJ[4] || Math.abs(var4) > $np_MQTPAJ[4]) {
               int var6 = cw.g(var3, var4);
               if (!a.b(this.fq - $np_MQTPAJ[5], this.fr - $np_MQTPAJ[5], $np_MQTPAJ[6], $np_MQTPAJ[6])) {
                  if (var5 != 0) {
                     this.fs = var3 * $np_MQTPAJ[5] / var5 + this.fq;
                     this.ft = var4 * $np_MQTPAJ[5] / var5 + this.fr;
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

               dL();
               if (var6 <= $np_MQTPAJ[7] && var6 > $np_MQTPAJ[8]) {
                  if (var6 > $np_MQTPAJ[10]) {
                     a.c[$np_MQTPAJ[11]] = (boolean)$np_MQTPAJ[2];
                  } else if (var6 > $np_MQTPAJ[12]) {
                     a.c[$np_MQTPAJ[13]] = (boolean)$np_MQTPAJ[2];
                  } else if (var6 > $np_MQTPAJ[14]) {
                     a.c[$np_MQTPAJ[2]] = (boolean)$np_MQTPAJ[2];
                  } else {
                     a.c[$np_MQTPAJ[4]] = (boolean)$np_MQTPAJ[2];
                  }
               } else {
                  a.c[$np_MQTPAJ[9]] = (boolean)$np_MQTPAJ[2];
               }
            }
         } else {
            this.cy = (boolean)$np_MQTPAJ[1];
            dL();
         }
      }
   }

   // $FF: synthetic method
   private static void $init_mEBoXD() {
      if ($op_siE32c != $op_siE32c) {
         int var10000 = $op_siE32c;
      }

      $s_i1bOpz = $d_tlxAIbhs(new byte[]{-1, 65, -126, 98, -127, 11, -80, -72, 50, 37, 6, -68, 57, 120, -45, -84, 47, -111, 114, 100, -79, 91, -32, 36, 98, 21, -42, 53, -55, -88, -30, -52, 95, -31, 34, -70, 97, -85, 16, 30, 82, 69, -95, 63, -103, -104, 51, -19, -113, 49, 18, 69, -33, -5, 64, 40, -100, -75, 118, -51, -22, 112, 105, 114});
   }
}
