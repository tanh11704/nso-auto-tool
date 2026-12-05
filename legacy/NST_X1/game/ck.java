public final class ck {
   private int g;
   public int ca;
   private int bZ;
   // $FF: synthetic field
   private static int $op_W8UVTv;
   private int bY;
   public int cb;
   private int bX;
   private int bW;
   private int f;
   private int fw;
   public int bT;
   private int bV;
   public int E;
   public static ck d;
   private boolean dU;
   // $FF: synthetic field
   private static int[] $np_YhNHMI;
   private boolean dW;
   public int cc;
   private int cf;
   public int bR;
   private int e;
   private int cd;
   private boolean o;
   // $FF: synthetic field
   private static String $s_J6FjHH;
   private int[] aJ;
   private int bU;
   private int ce;
   public int a;

   public ck() {
      this.aJ = new int[$np_YhNHMI[0]];
      this.o = (boolean)$np_YhNHMI[1];
   }

   static {
      $init_kWfNHC();
      $npi_k92nND();
   }

   public final void if() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      if (this.e != 0 && !this.dU) {
         if (this.o) {
            this.bZ += this.e / $np_YhNHMI[10];
            if (this.bZ < 0) {
               this.bZ = $np_YhNHMI[2];
            } else if (this.bZ > this.bY) {
               this.bZ = this.bY;
            } else {
               this.bR = this.bZ;
            }
         } else {
            this.bU += this.e / $np_YhNHMI[10];
            if (this.bU < 0) {
               this.bU = $np_YhNHMI[2];
            } else if (this.bU > this.cf) {
               this.bU = this.cf;
            } else {
               this.E = this.bU;
            }
         }

         this.e = this.e * $np_YhNHMI[11] / $np_YhNHMI[8];
         if (this.e < $np_YhNHMI[10] && this.e > $np_YhNHMI[12]) {
            this.e = $np_YhNHMI[2];
         }
      }

      if (this.E != this.bU && !this.dU) {
         this.bV = this.bU - this.E << $np_YhNHMI[6];
         this.bX += this.bV;
         this.E += this.bX >> $np_YhNHMI[13];
         this.bX &= $np_YhNHMI[14];
      }

      if (this.bR != this.bZ && !this.dU) {
         this.bW = this.bZ - this.bR << $np_YhNHMI[6];
         this.ce += this.bW;
         this.bR += this.ce >> $np_YhNHMI[13];
         this.ce &= $np_YhNHMI[14];
      }

   }

   public final void a(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7, int var8) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      this.a = var3;
      this.ca = var4;
      this.bT = var2;
      this.cb = var5;
      this.cc = var6;
      this.o = var7;
      this.g = var8;
      if (var7) {
         this.bY = var1 * var2 - var6;
      } else {
         this.cf = var1 * var2 - var5;
      }

      if (this.bY < 0) {
         this.bY = $np_YhNHMI[2];
      }

      if (this.cf < 0) {
         this.cf = $np_YhNHMI[2];
      }

   }

   public final void c(aK var1, int var2, int var3, int var4, int var5) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      var1.g(var2, var3, var4, var5 - $np_YhNHMI[1]);
      var1.j(-var1.w(), -var1.x());
      var1.j(-this.E, -this.bR);
   }

   public final void aH(int var1) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      if (this.o) {
         var1 -= (this.cc - this.bT) / $np_YhNHMI[6];
         this.bZ = var1;
         if (this.bZ < 0) {
            this.bZ = $np_YhNHMI[2];
         }

         if (this.bZ > this.bY) {
            this.bZ = this.bY;
            return;
         }
      } else {
         var1 -= (this.cb - this.bT) / $np_YhNHMI[6];
         this.bU = var1;
         if (this.bU < 0) {
            this.bU = $np_YhNHMI[2];
         }

         if (this.bU > this.cf) {
            this.bU = this.cf;
         }
      }

   }

   // $FF: synthetic method
   private static String $d_sjtvyJw5(byte[] var0) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{82, 16, 99, 125, 117, 10, 96, -74, 2, 64, -32, -39, -15, 127, -84, 73};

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
   private static void $npi_k92nND() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      String var0 = $s_J6FjHH;
      int var1 = var0.length() / 4;
      $np_YhNHMI = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_YhNHMI[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final cl a() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      if (this.o) {
         ck var27 = this;
         int var9 = this.a;
         int var12 = this.ca;
         int var17 = this.cb;
         int var23 = this.cc;
         if (a.l) {
            if (!this.dU && a.c(var9, var12, var17, var23)) {
               for(int var20 = $np_YhNHMI[2]; var20 < var27.aJ.length; ++var20) {
                  var27.aJ[$np_YhNHMI[2]] = a.c;
               }

               var27.cd = a.c;
               var27.dU = (boolean)$np_YhNHMI[1];
               var27.f = $np_YhNHMI[3];
               var27.dW = (boolean)(var27.e != 0 ? $np_YhNHMI[1] : $np_YhNHMI[2]);
               var27.e = $np_YhNHMI[2];
            } else if (this.dU) {
               this.fw += $np_YhNHMI[1];
               if (this.fw > $np_YhNHMI[4] && this.cd == a.c && !this.dW) {
                  this.cd = $np_YhNHMI[5];
                  if (this.g > $np_YhNHMI[1]) {
                     var17 = (this.bZ + a.c - var12) / this.bT;
                     var23 = (this.bU + a.b - var9) / this.bT;
                     this.f = var17 * this.g + var23;
                  } else {
                     this.f = (this.bZ + a.c - var12) / this.bT;
                  }
               }

               if ((var17 = a.c - this.aJ[$np_YhNHMI[2]]) != 0 && this.f != $np_YhNHMI[3]) {
                  this.f = $np_YhNHMI[3];
               }

               for(int var25 = this.aJ.length - $np_YhNHMI[1]; var25 > 0; --var25) {
                  int[] var31 = var27.aJ;
                  var31[var25] = var31[var25 - $np_YhNHMI[1]];
               }

               var27.aJ[$np_YhNHMI[2]] = a.c;
               var27.bZ -= var17;
               if (var27.bZ < 0) {
                  var27.bZ = $np_YhNHMI[2];
               }

               if (var27.bZ > var27.bY) {
                  var27.bZ = var27.bY;
               }

               if (var27.bR < 0 || var27.bR > var27.bY) {
                  var17 /= $np_YhNHMI[6];
               }

               var27.bR -= var17;
            }
         }

         int var29 = $np_YhNHMI[2];
         if (a.n && var27.dU) {
            var23 = a.c - var27.aJ[$np_YhNHMI[2]];
            a.n = (boolean)$np_YhNHMI[2];
            if (cv.k(var23) < $np_YhNHMI[7] && cv.k(a.c - var27.cd) < $np_YhNHMI[7] && !var27.dW) {
               var27.e = $np_YhNHMI[2];
               var27.bZ = var27.bR;
               var27.cd = $np_YhNHMI[5];
               if (var27.g > $np_YhNHMI[1]) {
                  var12 = (var27.bZ + a.c - var12) / var27.bT;
                  var9 = (var27.bU + a.b - var9) / var27.bT;
                  var27.f = var12 * var27.g + var9;
               } else {
                  var27.f = (var27.bZ + a.c - var12) / var27.bT;
               }

               var27.fw = $np_YhNHMI[2];
               var29 = $np_YhNHMI[1];
            } else if (var27.f != $np_YhNHMI[3] && var27.fw > $np_YhNHMI[4]) {
               var27.fw = $np_YhNHMI[2];
               var29 = $np_YhNHMI[1];
            } else if (var27.f == $np_YhNHMI[3] && !var27.dW) {
               if (var27.bR < 0) {
                  var27.bZ = $np_YhNHMI[2];
               } else if (var27.bR > var27.bY) {
                  var27.bZ = var27.bY;
               } else {
                  int var28;
                  if ((var12 = a.c - var27.aJ[$np_YhNHMI[2]] + (var27.aJ[$np_YhNHMI[2]] - var27.aJ[$np_YhNHMI[1]]) + (var27.aJ[$np_YhNHMI[1]] - var27.aJ[$np_YhNHMI[6]])) > $np_YhNHMI[8]) {
                     var28 = $np_YhNHMI[8];
                  } else if (var12 < $np_YhNHMI[9]) {
                     var28 = $np_YhNHMI[9];
                  } else {
                     var28 = $np_YhNHMI[2];
                  }

                  var27.e = -var28 * $np_YhNHMI[10];
               }
            }

            var27.dU = (boolean)$np_YhNHMI[2];
            var27.fw = $np_YhNHMI[2];
            a.n = (boolean)$np_YhNHMI[2];
         }

         cl var30;
         (var30 = new cl()).bR = var27.f;
         var30.b = (boolean)var29;
         var30.a = var27.dU;
         return var30;
      } else {
         ck var5 = this;
         int var1 = this.a;
         int var2 = this.ca;
         int var3 = this.cb;
         int var4 = this.cc;
         if (a.l) {
            if (!this.dU && a.c(var1, var2, var3, var4)) {
               for(int var16 = $np_YhNHMI[2]; var16 < var5.aJ.length; ++var16) {
                  var5.aJ[$np_YhNHMI[2]] = a.b;
               }

               var5.cd = a.b;
               var5.dU = (boolean)$np_YhNHMI[1];
               var5.f = $np_YhNHMI[3];
               var5.dW = (boolean)(var5.e != 0 ? $np_YhNHMI[1] : $np_YhNHMI[2]);
               var5.e = $np_YhNHMI[2];
            } else if (this.dU) {
               this.fw += $np_YhNHMI[1];
               if (this.fw > $np_YhNHMI[4] && this.cd == a.b && !this.dW) {
                  this.cd = $np_YhNHMI[5];
                  this.f = (this.bU + a.b - var1) / this.bT;
               }

               if ((var3 = a.b - this.aJ[$np_YhNHMI[2]]) != 0 && this.f != $np_YhNHMI[3]) {
                  this.f = $np_YhNHMI[3];
               }

               for(int var21 = this.aJ.length - $np_YhNHMI[1]; var21 > 0; --var21) {
                  int[] var10002 = var5.aJ;
                  var10002[var21] = var10002[var21 - $np_YhNHMI[1]];
               }

               var5.aJ[$np_YhNHMI[2]] = a.b;
               var5.bU -= var3;
               if (var5.bU < 0) {
                  var5.bU = $np_YhNHMI[2];
               }

               if (var5.bU > var5.cf) {
                  var5.bU = var5.cf;
               }

               if (var5.E < 0 || var5.E > var5.cf) {
                  var3 /= $np_YhNHMI[6];
               }

               var5.E -= var3;
            }
         }

         int var7 = $np_YhNHMI[2];
         if (a.n && var5.dU) {
            var4 = a.b - var5.aJ[$np_YhNHMI[2]];
            a.n = (boolean)$np_YhNHMI[2];
            if (cv.k(var4) < $np_YhNHMI[7] && cv.k(a.b - var5.cd) < $np_YhNHMI[7] && !var5.dW) {
               var5.e = $np_YhNHMI[2];
               var5.bU = var5.E;
               var5.cd = $np_YhNHMI[5];
               var5.f = (var5.bU + a.b - var1) / var5.bT;
               var5.fw = $np_YhNHMI[2];
               var7 = $np_YhNHMI[1];
            } else if (var5.f != $np_YhNHMI[3] && var5.fw > $np_YhNHMI[4]) {
               var5.fw = $np_YhNHMI[2];
               var7 = $np_YhNHMI[1];
            } else if (var5.f == $np_YhNHMI[3] && !var5.dW) {
               if (var5.E < 0) {
                  var5.bU = $np_YhNHMI[2];
               } else if (var5.E > var5.cf) {
                  var5.bU = var5.cf;
               } else {
                  int var6;
                  if ((var2 = a.b - var5.aJ[$np_YhNHMI[2]] + (var5.aJ[$np_YhNHMI[2]] - var5.aJ[$np_YhNHMI[1]]) + (var5.aJ[$np_YhNHMI[1]] - var5.aJ[$np_YhNHMI[6]])) > $np_YhNHMI[8]) {
                     var6 = $np_YhNHMI[8];
                  } else if (var2 < $np_YhNHMI[9]) {
                     var6 = $np_YhNHMI[9];
                  } else {
                     var6 = $np_YhNHMI[2];
                  }

                  var5.e = -var6 * $np_YhNHMI[10];
               }
            }

            var5.dU = (boolean)$np_YhNHMI[2];
            var5.fw = $np_YhNHMI[2];
            a.n = (boolean)$np_YhNHMI[2];
         }

         cl var8;
         (var8 = new cl()).bR = var5.f;
         var8.b = (boolean)var7;
         var8.a = var5.dU;
         return var8;
      }
   }

   public final void as(aK var1) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      var1.g(this.a, this.ca, this.cb, this.cc - $np_YhNHMI[1]);
      var1.j(-var1.w(), -var1.x());
      var1.j(-this.E, -this.bR);
   }

   // $FF: synthetic method
   private static void $init_kWfNHC() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      $s_J6FjHH = $d_sjtvyJw5(new byte[]{47, -3, 105, -91, 8, 43, 81, -103, -77, 86, 34, 4, -98, 59, -45, 58, -72, -14, -36, -55, 56, 123, 1, -27, 36, -39, -79, -107, 110, -18, 72, 43, -113, 93, -49, -72, -24, -117, -27, 56, -45, 54, -120, -31, 58, -89, 55, -98, 28, 78, -125, -24, -104, -37, 5, 8, 3, -58, 91, 49, 10, -9, 71, -50, 44, 127, -75, 24, 72, -21, -107, 88, 115, -106, 109, 59, 67});
   }

   public final void ie() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      this.bU = $np_YhNHMI[2];
      this.bZ = $np_YhNHMI[2];
      this.E = $np_YhNHMI[2];
      this.bR = $np_YhNHMI[2];
      this.bV = $np_YhNHMI[2];
      this.bW = $np_YhNHMI[2];
      this.bX = $np_YhNHMI[2];
      this.ce = $np_YhNHMI[2];
      this.cf = $np_YhNHMI[2];
      this.bY = $np_YhNHMI[2];
      this.cb = $np_YhNHMI[2];
      this.cc = $np_YhNHMI[2];
   }
}
