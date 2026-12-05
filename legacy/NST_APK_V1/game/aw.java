import java.util.Vector;

public final class aw extends ao {
   private static int[] K;
   private static byte[] n;
   private static int[] o;
   private int cc;
   // $FF: synthetic field
   private static String $s_JGLcJw;
   private int b;
   private boolean n;
   private static Vector b;
   private int cf;
   private int ce;
   private cy a;
   // $FF: synthetic field
   private static int $op_bxkvRA;
   private int bP;
   private int bV;
   private int bS;
   private int bZ;
   private int cb;
   private static int f;
   // $FF: synthetic field
   private static int[] $np_KnMWSC;
   private aM d;
   private int bX;
   private int bU;
   private short c;
   private int g;
   private int c;
   private static int d;

   private aw(int var1, int var2, boolean var3, short var4, int var5, int var6, int var7, aM var8) {
      this.c = (short)$np_KnMWSC[1];
      this.c = $np_KnMWSC[2];
      this.g = $np_KnMWSC[3];
      this.cf = $np_KnMWSC[3];
      this.bU = var1;
      this.bZ = var2;
      this.n = var3;
      this.b = var5;
      this.bX = var6;
      this.ce = var7;
      this.d = var8;
      if (var3) {
         this.a(this.c * $np_KnMWSC[4]);
         this.c += $np_KnMWSC[2];
         if (this.c > $np_KnMWSC[5]) {
            this.c = $np_KnMWSC[2];
            return;
         }
      } else {
         if (var1 > var8.ck) {
            this.a($np_KnMWSC[6]);
            return;
         }

         this.a($np_KnMWSC[7]);
      }

   }

   private aw(int var1, int var2, cy var3) {
      this.c = (short)$np_KnMWSC[1];
      this.c = $np_KnMWSC[2];
      this.g = $np_KnMWSC[3];
      this.cf = $np_KnMWSC[2];
      this.bU = var1;
      this.bZ = var2;
      this.a = var3;
      if (var1 > var3.e) {
         this.a($np_KnMWSC[6]);
      } else {
         this.a($np_KnMWSC[7]);
      }

      this.c = (short)$np_KnMWSC[1];
      this.cb = $np_KnMWSC[8];
      this.cc = this.c * cw.y(this.cb) >> $np_KnMWSC[0];
      this.bS = this.c * cw.x(this.cb) >> $np_KnMWSC[0];
   }

   static {
      $init_dliREf();
      $npi_z2TEdW();
      b = new Vector();
      f = $np_KnMWSC[3];
      byte[] var10000 = new byte[$np_KnMWSC[47]];
      var10000[$np_KnMWSC[3]] = (byte)$np_KnMWSC[3];
      var10000[$np_KnMWSC[2]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[10]] = (byte)$np_KnMWSC[10];
      var10000[$np_KnMWSC[5]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[14]] = (byte)$np_KnMWSC[3];
      var10000[$np_KnMWSC[12]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[48]] = (byte)$np_KnMWSC[10];
      var10000[$np_KnMWSC[23]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[30]] = (byte)$np_KnMWSC[3];
      var10000[$np_KnMWSC[49]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[0]] = (byte)$np_KnMWSC[10];
      var10000[$np_KnMWSC[50]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[32]] = (byte)$np_KnMWSC[3];
      var10000[$np_KnMWSC[51]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[22]] = (byte)$np_KnMWSC[10];
      var10000[$np_KnMWSC[18]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[15]] = (byte)$np_KnMWSC[3];
      var10000[$np_KnMWSC[35]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[52]] = (byte)$np_KnMWSC[10];
      var10000[$np_KnMWSC[53]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[28]] = (byte)$np_KnMWSC[3];
      var10000[$np_KnMWSC[54]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[55]] = (byte)$np_KnMWSC[10];
      var10000[$np_KnMWSC[45]] = (byte)$np_KnMWSC[2];
      var10000[$np_KnMWSC[56]] = (byte)$np_KnMWSC[3];
      n = var10000;
      int[] var0 = new int[$np_KnMWSC[15]];
      var0[$np_KnMWSC[3]] = $np_KnMWSC[3];
      var0[$np_KnMWSC[2]] = $np_KnMWSC[3];
      var0[$np_KnMWSC[10]] = $np_KnMWSC[3];
      var0[$np_KnMWSC[5]] = $np_KnMWSC[23];
      var0[$np_KnMWSC[14]] = $np_KnMWSC[48];
      var0[$np_KnMWSC[12]] = $np_KnMWSC[48];
      var0[$np_KnMWSC[48]] = $np_KnMWSC[48];
      var0[$np_KnMWSC[23]] = $np_KnMWSC[10];
      var0[$np_KnMWSC[30]] = $np_KnMWSC[10];
      var0[$np_KnMWSC[49]] = $np_KnMWSC[5];
      var0[$np_KnMWSC[0]] = $np_KnMWSC[5];
      var0[$np_KnMWSC[50]] = $np_KnMWSC[14];
      var0[$np_KnMWSC[32]] = $np_KnMWSC[12];
      var0[$np_KnMWSC[51]] = $np_KnMWSC[12];
      var0[$np_KnMWSC[22]] = $np_KnMWSC[12];
      var0[$np_KnMWSC[18]] = $np_KnMWSC[2];
      K = var0;
      var0 = new int[$np_KnMWSC[52]];
      var0[$np_KnMWSC[3]] = $np_KnMWSC[3];
      var0[$np_KnMWSC[2]] = $np_KnMWSC[18];
      var0[$np_KnMWSC[10]] = $np_KnMWSC[57];
      var0[$np_KnMWSC[5]] = $np_KnMWSC[58];
      var0[$np_KnMWSC[14]] = $np_KnMWSC[59];
      var0[$np_KnMWSC[12]] = $np_KnMWSC[60];
      var0[$np_KnMWSC[48]] = $np_KnMWSC[61];
      var0[$np_KnMWSC[23]] = $np_KnMWSC[62];
      var0[$np_KnMWSC[30]] = $np_KnMWSC[63];
      var0[$np_KnMWSC[49]] = $np_KnMWSC[64];
      var0[$np_KnMWSC[0]] = $np_KnMWSC[65];
      var0[$np_KnMWSC[50]] = $np_KnMWSC[66];
      var0[$np_KnMWSC[32]] = $np_KnMWSC[67];
      var0[$np_KnMWSC[51]] = $np_KnMWSC[68];
      var0[$np_KnMWSC[22]] = $np_KnMWSC[69];
      var0[$np_KnMWSC[18]] = $np_KnMWSC[70];
      var0[$np_KnMWSC[15]] = $np_KnMWSC[71];
      var0[$np_KnMWSC[35]] = $np_KnMWSC[72];
      o = var0;
   }

   public static void a(int var0, int var1, cy var2) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      ao.k.addElement(new aw(var0, var1, var2));
   }

   // $FF: synthetic method
   private static void $npi_z2TEdW() {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      String var0 = $s_JGLcJw;
      int var1 = var0.length() / 4;
      $np_KnMWSC = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_KnMWSC[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(aL var1) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      if (this.n) {
         int var4 = a.f % $np_KnMWSC[23];
         if (this.b == $np_KnMWSC[24]) {
            if (var4 < $np_KnMWSC[14]) {
               aJ.a(var1, $np_KnMWSC[25], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
            } else {
               aJ.a(var1, $np_KnMWSC[26], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
            }
         } else {
            if (this.b == $np_KnMWSC[27]) {
               if ((var4 = a.f % $np_KnMWSC[28]) < $np_KnMWSC[14]) {
                  aJ.a(var1, $np_KnMWSC[29], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[30]) {
                  aJ.a(var1, $np_KnMWSC[31], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[32]) {
                  aJ.a(var1, $np_KnMWSC[29], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[15]) {
                  aJ.a(var1, $np_KnMWSC[33], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }
            } else if (this.b == $np_KnMWSC[34]) {
               if ((var4 = a.f % $np_KnMWSC[35]) < $np_KnMWSC[14]) {
                  aJ.a(var1, $np_KnMWSC[36], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[30]) {
                  aJ.a(var1, $np_KnMWSC[37], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[32]) {
                  aJ.a(var1, $np_KnMWSC[38], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[15]) {
                  aJ.a(var1, $np_KnMWSC[39], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }
            } else if (this.b == $np_KnMWSC[40]) {
               if ((var4 = a.f % $np_KnMWSC[28]) < $np_KnMWSC[14]) {
                  aJ.a(var1, $np_KnMWSC[41], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[30]) {
                  aJ.a(var1, $np_KnMWSC[31], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[32]) {
                  aJ.a(var1, $np_KnMWSC[42], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[15]) {
                  aJ.a(var1, $np_KnMWSC[33], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }
            } else if (this.b == $np_KnMWSC[43] || this.b == $np_KnMWSC[44]) {
               if ((var4 = a.f % $np_KnMWSC[28]) < $np_KnMWSC[14]) {
                  aJ.a(var1, $np_KnMWSC[41], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[30]) {
                  aJ.a(var1, $np_KnMWSC[31], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[32]) {
                  aJ.a(var1, $np_KnMWSC[42], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }

               if (var4 < $np_KnMWSC[15]) {
                  aJ.a(var1, $np_KnMWSC[33], this.bU, this.bZ, $np_KnMWSC[3], $np_KnMWSC[5]);
                  return;
               }
            }

         }
      } else {
         if (d > $np_KnMWSC[9]) {
            var1.a(bP.K, $np_KnMWSC[3], this.g * $np_KnMWSC[45], $np_KnMWSC[46], $np_KnMWSC[45], f, this.bU, this.bZ, $np_KnMWSC[3]);
         } else if (d > $np_KnMWSC[11] && d <= $np_KnMWSC[9]) {
            var1.a(bP.K, $np_KnMWSC[3], $np_KnMWSC[3], $np_KnMWSC[22], $np_KnMWSC[22], f, this.bU, this.bZ, $np_KnMWSC[3]);
         } else if (d > $np_KnMWSC[13] && d <= $np_KnMWSC[11]) {
            var1.a(bP.K, $np_KnMWSC[3], $np_KnMWSC[3], $np_KnMWSC[30], $np_KnMWSC[30], f, this.bU, this.bZ, $np_KnMWSC[3]);
         } else if (d > 0 && d <= $np_KnMWSC[13]) {
            var1.a(bP.K, $np_KnMWSC[3], $np_KnMWSC[3], $np_KnMWSC[30], $np_KnMWSC[30], f, this.bU, this.bZ, $np_KnMWSC[3]);
         }

         for(int var2 = $np_KnMWSC[3]; var2 < b.size(); ++var2) {
            al var3;
            if ((var3 = (al)b.elementAt(var2)) != null) {
               var3.f(var1);
            }
         }

      }
   }

   public final void bN() {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      if (d > $np_KnMWSC[9]) {
         al var1 = new al(this.bU, this.bZ, $np_KnMWSC[10]);
         b.addElement(var1);
      } else if (d > $np_KnMWSC[11] && d <= $np_KnMWSC[9]) {
         al var8 = new al(this.bU, this.bZ, $np_KnMWSC[12]);
         b.addElement(var8);
      } else if (d > $np_KnMWSC[13] && d <= $np_KnMWSC[11]) {
         al var7 = new al(this.bU, this.bZ, $np_KnMWSC[14]);
         b.addElement(var7);
      } else if (d > 0 && d <= $np_KnMWSC[13]) {
         al var6 = new al(this.bU, this.bZ, $np_KnMWSC[5]);
         b.addElement(var6);
      }

      if (this.d != null) {
         int var2 = this.d.ck - this.bU;
         int var3 = this.d.cl - (this.d.l >> $np_KnMWSC[2]) - this.bZ;
         this.bV += $np_KnMWSC[2];
         if ((cw.k(var2) >= $np_KnMWSC[15] || cw.k(var3) >= $np_KnMWSC[15]) && this.bV <= $np_KnMWSC[16]) {
            int var4;
            if (Math.abs((var4 = cw.g(var2, var3)) - this.cb) < $np_KnMWSC[4] || var2 * var2 + var3 * var3 > $np_KnMWSC[17]) {
               if (Math.abs(var4 - this.cb) < $np_KnMWSC[18]) {
                  this.cb = var4;
               } else if ((var4 - this.cb < 0 || var4 - this.cb >= $np_KnMWSC[8]) && var4 - this.cb >= $np_KnMWSC[19]) {
                  this.cb = cw.z(this.cb - $np_KnMWSC[18]);
               } else {
                  this.cb = cw.z(this.cb + $np_KnMWSC[18]);
               }
            }

            if (this.c < $np_KnMWSC[20]) {
               this.c = (short)(this.c + $np_KnMWSC[21]);
            }

            this.cc = this.c * cw.y(this.cb) >> $np_KnMWSC[0];
            this.bS = this.c * cw.x(this.cb) >> $np_KnMWSC[0];
            var2 = var2 + this.cc >> $np_KnMWSC[0];
            this.bU += var2;
            var3 = var3 + this.bS >> $np_KnMWSC[0];
            this.bZ += var3;
            var2 = cw.g(var2, -var3);
            var3 = $np_KnMWSC[3];

            int var5;
            while(true) {
               if (var3 >= o.length - $np_KnMWSC[2]) {
                  var5 = $np_KnMWSC[3];
                  break;
               }

               if (var2 >= o[var3] && var2 <= o[var3 + $np_KnMWSC[2]]) {
                  var5 = var3 >= $np_KnMWSC[15] ? $np_KnMWSC[3] : var3;
                  break;
               }

               ++var3;
            }

            this.bP = var5;
            this.g = n[this.bP];
            f = K[this.bP];
         }
      }

      int var16 = $np_KnMWSC[3];
      int var12 = $np_KnMWSC[3];
      if (this.cf != 0) {
         if (this.cf == $np_KnMWSC[2]) {
            var16 = this.a.e - this.bU;
            var12 = this.a.f - $np_KnMWSC[0] - this.bZ;
            this.bV += $np_KnMWSC[2];
            if (cw.k(var16) < $np_KnMWSC[15] && cw.k(var12) < $np_KnMWSC[15] || this.bV > $np_KnMWSC[16]) {
               this.a.c = (boolean)$np_KnMWSC[2];
               ao.k.removeElement(this);
               return;
            }
         }
      } else {
         var16 = this.d.ck - this.bU;
         var12 = this.d.cl - $np_KnMWSC[0] - this.bZ;
         this.bV += $np_KnMWSC[2];
         if (this.d.co == $np_KnMWSC[12] || this.d.co == $np_KnMWSC[22]) {
            this.bU += (this.d.ck - this.bU) / $np_KnMWSC[10];
            this.bZ += (this.d.cl - this.bZ) / $np_KnMWSC[10];
         }

         if (cw.k(var16) < $np_KnMWSC[15] && cw.k(var12) < $np_KnMWSC[15] || this.bV > $np_KnMWSC[16]) {
            this.d.a(this.bX, this.ce, this.n, this.b);
            ao.k.removeElement(this);
            return;
         }
      }

      int var15;
      if (Math.abs((var15 = cw.g(var16, var12)) - this.cb) < $np_KnMWSC[4] || var16 * var16 + var12 * var12 > $np_KnMWSC[17]) {
         if (Math.abs(var15 - this.cb) < $np_KnMWSC[18]) {
            this.cb = var15;
         } else if ((var15 - this.cb < 0 || var15 - this.cb >= $np_KnMWSC[8]) && var15 - this.cb >= $np_KnMWSC[19]) {
            this.cb = cw.z(this.cb - $np_KnMWSC[18]);
         } else {
            this.cb = cw.z(this.cb + $np_KnMWSC[18]);
         }
      }

      var16 = var16 + this.cc >> $np_KnMWSC[0];
      this.bU += var16;
      var16 = var12 + this.bS >> $np_KnMWSC[0];
      this.bZ += var16;

      for(int var19 = $np_KnMWSC[3]; var19 < b.size(); ++var19) {
         al var9;
         (var9 = (al)b.elementAt(var19)).bR();
         if (var9.E > $np_KnMWSC[5]) {
            b.removeElementAt(var19);
         }
      }

   }

   // $FF: synthetic method
   private static String $d_MiTe1imt(byte[] var0) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-26, -42, 68, -88, 121, 52, 123, -31, -33, -19, 58, -25, -33, 39, -9, -35};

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

   private void a(int var1) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      this.cb = var1;
      this.cc = this.c * cw.y(var1) >> $np_KnMWSC[0];
      this.bS = this.c * cw.x(var1) >> $np_KnMWSC[0];
   }

   // $FF: synthetic method
   private static void $init_dliREf() {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      $s_JGLcJw = $d_MiTe1imt(new byte[]{78, -31, -120, 74, -112, 14, 21, -61, 80, -36, 85, -127, -94, 121, 117, -63, -98, 49, 120, 42, -96, 94, 66, -74, 0, -20, -123, 19, 2, -87, 69, -110, 26, 65, 40, -80, 50, 114, -78, 99, 48, 0, -11, 46, 2, -105, -107, 97, 62, 79, 24, -32, 0, -13, -30, 83, -32, -86, 37, -2, 50, -59, -27, 49, 14, -111, -56, 16, -48, -118, -46, 3, -96, 28, 21, -50, -30, 40, 120, 64, 17, -78, -5, -113, 92, 30, 2, 19, 64, 44, 69, -110, -110, 105, 5, -47, -68, 1, 104, 112, 73, 110, 114, -93, -2, -4, -75, 101, 111, 89, 85, -98, 25, 81, 88, -96, -43, -66, -94, -109, 12, -116, -27, 53, -17, -119, -91, 113, -58, 97, 8, -43, -76, -114, -110, 67, -28, 92, -43, 5, -72, -7, -11, 65, -94, -79, -8, 0, -45, -34, -62, 52, 9, 108, 5, -43, 90, 41, -59, 46, -41, -63, -88, 53, 122, 46, 50, -29, -50, -87, 117, -82, -71, -41, 72, -31, -66, 28, -38, -107, -128, 126, 98, -111, -48, -52, -91, 126, -52, -92, 101, -79, -114, 26, 72, -112, 80, 41, 82, -125, 16, 119, -107, 78, 98, -77, -75, -127, -34, 120, 56, -64, 96, -107, -126, 115, -64, -69, -59, 30, 18, -9, -123, 81, 46, -66, -24, -16, 48, -109, -14, 35, -16, -110, 53, -18, -62, -63, -43, 33, 126, -4, -40, 32, -64, 98, 34, 19, -96, -39, 101, -66, -14, -66, 37, -15, 78, 98, -120, 80, -112, -52, 96, -61, 80, -36, -109, -27, -94, 121, 117, -68, 17, 49, 120, -128, -27, -89, 66, -77, 0, -79, 93, 94, 82, -87, 8, -48, -18, 65, 41, -35, 112, -82, -75, -106, 48, -68, -12, -32, 2, -103, -102, -118, 62, -111, 25, 82, 110, -60});
   }

   public static void a(int var0, int var1, boolean var2, short var3, int var4, int var5, int var6, aM var7) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      d = var3;
      ao.k.addElement(new aw(var0, var1, var2, var3, var4, var5, var6, var7));
   }
}
