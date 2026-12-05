public final class cl {
   public int cb;
   private int bX;
   public int cc;
   private int f;
   private int bZ;
   // $FF: synthetic field
   private static String $s_N1FLyT;
   private int[] aE;
   private int e;
   // $FF: synthetic field
   private static int[] $np_U3pgs3;
   private int bU;
   private boolean dS;
   public static cl d;
   public int bR;
   public int ca;
   private boolean o;
   public int E;
   private int cf;
   private int bY;
   public int bT;
   private int cd;
   private int g;
   private boolean dU;
   // $FF: synthetic field
   private static int $op_edBMgM;
   public int a;
   private int ce;
   private int bV;
   private int fw;
   private int bW;

   public cl() {
      this.aE = new int[$np_U3pgs3[0]];
      this.o = (boolean)$np_U3pgs3[1];
   }

   static {
      $init_pZy4pq();
      $npi_K1JsLp();
   }

   public final void if() {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      this.bU = $np_U3pgs3[2];
      this.bZ = $np_U3pgs3[2];
      this.E = $np_U3pgs3[2];
      this.bR = $np_U3pgs3[2];
      this.bV = $np_U3pgs3[2];
      this.bW = $np_U3pgs3[2];
      this.bX = $np_U3pgs3[2];
      this.ce = $np_U3pgs3[2];
      this.cf = $np_U3pgs3[2];
      this.bY = $np_U3pgs3[2];
      this.cb = $np_U3pgs3[2];
      this.cc = $np_U3pgs3[2];
   }

   public final void as(aL var1) {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      var1.g(this.a, this.ca, this.cb, this.cc - $np_U3pgs3[1]);
      var1.j(-var1.s(), -var1.t());
      var1.j(-this.E, -this.bR);
   }

   public final void aG(int var1) {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      if (this.o) {
         var1 -= (this.cc - this.bT) / $np_U3pgs3[6];
         this.bZ = var1;
         if (this.bZ < 0) {
            this.bZ = $np_U3pgs3[2];
         }

         if (this.bZ > this.bY) {
            this.bZ = this.bY;
            return;
         }
      } else {
         var1 -= (this.cb - this.bT) / $np_U3pgs3[6];
         this.bU = var1;
         if (this.bU < 0) {
            this.bU = $np_U3pgs3[2];
         }

         if (this.bU > this.cf) {
            this.bU = this.cf;
         }
      }

   }

   // $FF: synthetic method
   private static String $d_hmUKayyd(byte[] var0) {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{37, 50, -127, 42, 28, -100, -100, -3, 111, 13, 48, 28, 85, -79, 113, -29};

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

   public final void a(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7, int var8) {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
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
         this.bY = $np_U3pgs3[2];
      }

      if (this.cf < 0) {
         this.cf = $np_U3pgs3[2];
      }

   }

   // $FF: synthetic method
   private static void $npi_K1JsLp() {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      String var0 = $s_N1FLyT;
      int var1 = var0.length() / 4;
      $np_U3pgs3 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_U3pgs3[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_pZy4pq() {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      $s_N1FLyT = $d_hmUKayyd(new byte[]{15, 15, -87, 101, -53, 65, 99, -71, 27, -7, -65, -74, 121, -88, 30, 52, 18, 28, -100, 113, -5, 17, 51, 53, 22, 8, -84, -95, -119, 101, -109, 37, -81, -81, 11, -126, 43, -31, -17, 26, 123, -103, 21, -43, -43, 76, -6, -112, -66, -72, -113, -46, 91, -79, 15, 42, -85, 105, -58, 5, -27, 28, -118, -64, -114, -119, 117, 34, -117, -127, -97, 122, -37, 57, -16, 59, 67});
   }

   public final cm a() {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      if (this.o) {
         cl var27 = this;
         int var9 = this.a;
         int var12 = this.ca;
         int var17 = this.cb;
         int var23 = this.cc;
         if (a.l) {
            if (!this.dS && a.c(var9, var12, var17, var23)) {
               for(int var20 = $np_U3pgs3[2]; var20 < var27.aE.length; ++var20) {
                  var27.aE[$np_U3pgs3[2]] = a.c;
               }

               var27.cd = a.c;
               var27.dS = (boolean)$np_U3pgs3[1];
               var27.f = $np_U3pgs3[3];
               var27.dU = (boolean)(var27.e != 0 ? $np_U3pgs3[1] : $np_U3pgs3[2]);
               var27.e = $np_U3pgs3[2];
            } else if (this.dS) {
               this.fw += $np_U3pgs3[1];
               if (this.fw > $np_U3pgs3[4] && this.cd == a.c && !this.dU) {
                  this.cd = $np_U3pgs3[5];
                  if (this.g > $np_U3pgs3[1]) {
                     var17 = (this.bZ + a.c - var12) / this.bT;
                     var23 = (this.bU + a.b - var9) / this.bT;
                     this.f = var17 * this.g + var23;
                  } else {
                     this.f = (this.bZ + a.c - var12) / this.bT;
                  }
               }

               if ((var17 = a.c - this.aE[$np_U3pgs3[2]]) != 0 && this.f != $np_U3pgs3[3]) {
                  this.f = $np_U3pgs3[3];
               }

               for(int var25 = this.aE.length - $np_U3pgs3[1]; var25 > 0; --var25) {
                  int[] var31 = var27.aE;
                  var31[var25] = var31[var25 - $np_U3pgs3[1]];
               }

               var27.aE[$np_U3pgs3[2]] = a.c;
               var27.bZ -= var17;
               if (var27.bZ < 0) {
                  var27.bZ = $np_U3pgs3[2];
               }

               if (var27.bZ > var27.bY) {
                  var27.bZ = var27.bY;
               }

               if (var27.bR < 0 || var27.bR > var27.bY) {
                  var17 /= $np_U3pgs3[6];
               }

               var27.bR -= var17;
            }
         }

         int var29 = $np_U3pgs3[2];
         if (a.n && var27.dS) {
            var23 = a.c - var27.aE[$np_U3pgs3[2]];
            a.n = (boolean)$np_U3pgs3[2];
            if (cw.k(var23) < $np_U3pgs3[7] && cw.k(a.c - var27.cd) < $np_U3pgs3[7] && !var27.dU) {
               var27.e = $np_U3pgs3[2];
               var27.bZ = var27.bR;
               var27.cd = $np_U3pgs3[5];
               if (var27.g > $np_U3pgs3[1]) {
                  var12 = (var27.bZ + a.c - var12) / var27.bT;
                  var9 = (var27.bU + a.b - var9) / var27.bT;
                  var27.f = var12 * var27.g + var9;
               } else {
                  var27.f = (var27.bZ + a.c - var12) / var27.bT;
               }

               var27.fw = $np_U3pgs3[2];
               var29 = $np_U3pgs3[1];
            } else if (var27.f != $np_U3pgs3[3] && var27.fw > $np_U3pgs3[4]) {
               var27.fw = $np_U3pgs3[2];
               var29 = $np_U3pgs3[1];
            } else if (var27.f == $np_U3pgs3[3] && !var27.dU) {
               if (var27.bR < 0) {
                  var27.bZ = $np_U3pgs3[2];
               } else if (var27.bR > var27.bY) {
                  var27.bZ = var27.bY;
               } else {
                  int var28;
                  if ((var12 = a.c - var27.aE[$np_U3pgs3[2]] + (var27.aE[$np_U3pgs3[2]] - var27.aE[$np_U3pgs3[1]]) + (var27.aE[$np_U3pgs3[1]] - var27.aE[$np_U3pgs3[6]])) > $np_U3pgs3[8]) {
                     var28 = $np_U3pgs3[8];
                  } else if (var12 < $np_U3pgs3[9]) {
                     var28 = $np_U3pgs3[9];
                  } else {
                     var28 = $np_U3pgs3[2];
                  }

                  var27.e = -var28 * $np_U3pgs3[10];
               }
            }

            var27.dS = (boolean)$np_U3pgs3[2];
            var27.fw = $np_U3pgs3[2];
            a.n = (boolean)$np_U3pgs3[2];
         }

         cm var30;
         (var30 = new cm()).bR = var27.f;
         var30.b = (boolean)var29;
         var30.a = var27.dS;
         return var30;
      } else {
         cl var5 = this;
         int var1 = this.a;
         int var2 = this.ca;
         int var3 = this.cb;
         int var4 = this.cc;
         if (a.l) {
            if (!this.dS && a.c(var1, var2, var3, var4)) {
               for(int var16 = $np_U3pgs3[2]; var16 < var5.aE.length; ++var16) {
                  var5.aE[$np_U3pgs3[2]] = a.b;
               }

               var5.cd = a.b;
               var5.dS = (boolean)$np_U3pgs3[1];
               var5.f = $np_U3pgs3[3];
               var5.dU = (boolean)(var5.e != 0 ? $np_U3pgs3[1] : $np_U3pgs3[2]);
               var5.e = $np_U3pgs3[2];
            } else if (this.dS) {
               this.fw += $np_U3pgs3[1];
               if (this.fw > $np_U3pgs3[4] && this.cd == a.b && !this.dU) {
                  this.cd = $np_U3pgs3[5];
                  this.f = (this.bU + a.b - var1) / this.bT;
               }

               if ((var3 = a.b - this.aE[$np_U3pgs3[2]]) != 0 && this.f != $np_U3pgs3[3]) {
                  this.f = $np_U3pgs3[3];
               }

               for(int var21 = this.aE.length - $np_U3pgs3[1]; var21 > 0; --var21) {
                  int[] var10002 = var5.aE;
                  var10002[var21] = var10002[var21 - $np_U3pgs3[1]];
               }

               var5.aE[$np_U3pgs3[2]] = a.b;
               var5.bU -= var3;
               if (var5.bU < 0) {
                  var5.bU = $np_U3pgs3[2];
               }

               if (var5.bU > var5.cf) {
                  var5.bU = var5.cf;
               }

               if (var5.E < 0 || var5.E > var5.cf) {
                  var3 /= $np_U3pgs3[6];
               }

               var5.E -= var3;
            }
         }

         int var7 = $np_U3pgs3[2];
         if (a.n && var5.dS) {
            var4 = a.b - var5.aE[$np_U3pgs3[2]];
            a.n = (boolean)$np_U3pgs3[2];
            if (cw.k(var4) < $np_U3pgs3[7] && cw.k(a.b - var5.cd) < $np_U3pgs3[7] && !var5.dU) {
               var5.e = $np_U3pgs3[2];
               var5.bU = var5.E;
               var5.cd = $np_U3pgs3[5];
               var5.f = (var5.bU + a.b - var1) / var5.bT;
               var5.fw = $np_U3pgs3[2];
               var7 = $np_U3pgs3[1];
            } else if (var5.f != $np_U3pgs3[3] && var5.fw > $np_U3pgs3[4]) {
               var5.fw = $np_U3pgs3[2];
               var7 = $np_U3pgs3[1];
            } else if (var5.f == $np_U3pgs3[3] && !var5.dU) {
               if (var5.E < 0) {
                  var5.bU = $np_U3pgs3[2];
               } else if (var5.E > var5.cf) {
                  var5.bU = var5.cf;
               } else {
                  int var6;
                  if ((var2 = a.b - var5.aE[$np_U3pgs3[2]] + (var5.aE[$np_U3pgs3[2]] - var5.aE[$np_U3pgs3[1]]) + (var5.aE[$np_U3pgs3[1]] - var5.aE[$np_U3pgs3[6]])) > $np_U3pgs3[8]) {
                     var6 = $np_U3pgs3[8];
                  } else if (var2 < $np_U3pgs3[9]) {
                     var6 = $np_U3pgs3[9];
                  } else {
                     var6 = $np_U3pgs3[2];
                  }

                  var5.e = -var6 * $np_U3pgs3[10];
               }
            }

            var5.dS = (boolean)$np_U3pgs3[2];
            var5.fw = $np_U3pgs3[2];
            a.n = (boolean)$np_U3pgs3[2];
         }

         cm var8;
         (var8 = new cm()).bR = var5.f;
         var8.b = (boolean)var7;
         var8.a = var5.dS;
         return var8;
      }
   }

   public final void c(aL var1, int var2, int var3, int var4, int var5) {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      var1.g(var2, var3, var4, var5 - $np_U3pgs3[1]);
      var1.j(-var1.s(), -var1.t());
      var1.j(-this.E, -this.bR);
   }

   public final void ig() {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      if (this.e != 0 && !this.dS) {
         if (this.o) {
            this.bZ += this.e / $np_U3pgs3[10];
            if (this.bZ < 0) {
               this.bZ = $np_U3pgs3[2];
            } else if (this.bZ > this.bY) {
               this.bZ = this.bY;
            } else {
               this.bR = this.bZ;
            }
         } else {
            this.bU += this.e / $np_U3pgs3[10];
            if (this.bU < 0) {
               this.bU = $np_U3pgs3[2];
            } else if (this.bU > this.cf) {
               this.bU = this.cf;
            } else {
               this.E = this.bU;
            }
         }

         this.e = this.e * $np_U3pgs3[11] / $np_U3pgs3[8];
         if (this.e < $np_U3pgs3[10] && this.e > $np_U3pgs3[12]) {
            this.e = $np_U3pgs3[2];
         }
      }

      if (this.E != this.bU && !this.dS) {
         this.bV = this.bU - this.E << $np_U3pgs3[6];
         this.bX += this.bV;
         this.E += this.bX >> $np_U3pgs3[13];
         this.bX &= $np_U3pgs3[14];
      }

      if (this.bR != this.bZ && !this.dS) {
         this.bW = this.bZ - this.bR << $np_U3pgs3[6];
         this.ce += this.bW;
         this.bR += this.ce >> $np_U3pgs3[13];
         this.ce &= $np_U3pgs3[14];
      }

   }
}
