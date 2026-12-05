import java.util.Vector;

public final class aw extends ao {
   private static Vector b;
   private int ce;
   private int bU;
   private int bS;
   private int b;
   private static int[] P;
   private static int f;
   private static int[] t;
   // $FF: synthetic field
   private static int $op_bxkvRA;
   private int bX;
   private aM d;
   private static byte[] n;
   private int cf;
   private int c;
   private int bZ;
   private int cb;
   // $FF: synthetic field
   private static String $s_JGLcJw;
   private int bP;
   private short c;
   private boolean n;
   private int cc;
   // $FF: synthetic field
   private static int[] $np_KnMWSC;
   private cy a;
   private static int d;
   private int bV;
   private int g;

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
      P = var0;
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
      t = var0;
   }

   public static void a(int var0, int var1, cy var2) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      ao.k.addElement(new aw(var0, var1, var2));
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
               if (var3 >= t.length - $np_KnMWSC[2]) {
                  var5 = $np_KnMWSC[3];
                  break;
               }

               if (var2 >= t[var3] && var2 <= t[var3 + $np_KnMWSC[2]]) {
                  var5 = var3 >= $np_KnMWSC[15] ? $np_KnMWSC[3] : var3;
                  break;
               }

               ++var3;
            }

            this.bP = var5;
            this.g = n[this.bP];
            f = P[this.bP];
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

   public static void a(int var0, int var1, boolean var2, short var3, int var4, int var5, int var6, aM var7) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      d = var3;
      ao.k.addElement(new aw(var0, var1, var2, var3, var4, var5, var6, var7));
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
   private static String $d_MiTe1imt(byte[] var0) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{3, 19, -99, -75, -29, 105, -111, -63, -88, 23, -97, -26, -91, -99, 34, -94};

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
   private static void $init_dliREf() {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      $s_JGLcJw = $d_MiTe1imt(new byte[]{-74, -127, -108, 48, 117, -71, 65, 121, 38, -1, 10, 107, -8, 22, -3, -60, 102, 81, 100, 80, 69, -23, 18, 12, 118, -49, -38, -11, -8, -58, -51, -107, 58, 33, 52, -38, -45, 109, -30, -39, 70, -13, -86, -54, 88, -12, 29, 100, -58, -89, 4, -118, -27, 78, -78, -23, -106, 77, 122, 26, 104, -102, 109, 52, -10, -15, -44, 122, 53, -75, -126, -71, -10, 63, 74, 42, -72, 103, 122, -57, 99, 80, 89, -21, -55, -87, 82, 105, 54, 15, 26, 118, -56, 6, -115, -44, 68, 97, 116, 26, 92, -39, 34, 25, -76, -33, -22, -121, 5, 54, -35, -95, 27, 49, 68, -54, 16, 9, -14, 41, 66, -81, -70, -41, -123, -26, 45, 116, 62, 1, 20, -75, 81, 57, -62, -7, -70, 127, -118, -25, -42, -106, 125, 68, -110, -47, -28, 106, -46, 105, -110, -114, 65, 79, 90, 55, 48, 70, 77, 17, -23, -95, -76, 85, -85, -103, 98, 89, 4, -86, 42, 74, -41, -76, 106, -28, 70, 122, 70, -43, 101, -55, 50, 43, -122, -17, -6, -102, 42, -5, -19, -76, 118, 120, 84, -6, -75, 24, 2, 57, 102, -104, -54, -86, 56, -24, 61, -124, 38, 30, 36, -86, -123, 52, -46, -55, -74, -68, -102, -6, 72, -76, 13, 84, -42, -44, -12, -102, -43, 78, -94, -103, -122, 101, 106, 10, -104, -98, 93, 36, -122, -102, -60, 74, 37, 125, 114, -87, -42, 90, 58, 90, -88, -3, -83, -12, -74, 0, -108, 58, 117, -5, -52, 121, 38, -1, -12, 7, -8, 22, -3, 3, -29, 81, 100, -22, 0, -126, 18, 9, 118, 2, 2, -70, 8, -58, 10, 87, 22, 33, 55, -67, -107, 25, -31, -20, 70, -97, -107, 4, 88, -10, 28, 61, -58, -15, 7, 24, 110, -60});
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
}
