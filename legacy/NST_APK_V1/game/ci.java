import javax.microedition.lcdui.Image;

public final class ci implements cb {
   // $FF: synthetic field
   private static int $op_4b4zt1;
   // $FF: synthetic field
   private static String $s_xMCk2d;
   private int d;
   private cu x;
   private int h;
   private bZ g;
   private int f;
   private int k;
   private int bT;
   private int bV;
   private static int ce;
   // $FF: synthetic field
   private static int[] $np_RfbKSP;
   // $FF: synthetic field
   private static String $s_mOCx4l;
   public boolean b;
   private static Image T;
   private int bS;
   private bZ f;
   private static int cf;
   private static int bW;
   private boolean p;
   private int bU;
   public byte m;
   public boolean a;
   private bZ at;
   // $FF: synthetic field
   private static String $s_YsgtbW;
   public int bR;
   private int i;
   private boolean o;
   private int e;
   private int bZ;
   private static Image S;
   public boolean c;
   private int j;
   private static int bX;
   private int[] y;

   public ci() {
      this.f = new bZ(bM.bH, $np_RfbKSP[0]);
      this.g = a.f ? null : new bZ(bM.ac, $np_RfbKSP[0], a.h - $np_RfbKSP[1], a.i - cq.cc + $np_RfbKSP[2]);
      this.at = null;
      this.y = new int[$np_RfbKSP[3]];
   }

   static {
      $init_5RKWKS();
      $npi_BSOu7N();
      S = a.a($s_xMCk2d);
      T = a.a($s_YsgtbW);
   }

   // $FF: synthetic method
   private static void $init_5RKWKS() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      $s_xMCk2d = $d_YHsZhEQY(new byte[]{52, -121, 14, 93, 108, 11, -23, 11, 7, 55, 66, 58, -100, 43, -47, 88, -94, 63});
      $s_YsgtbW = $d_YHsZhEQY(new byte[]{52, -121, 14, 93, 108, 11, -23, 11, 7, 55, 66, 57, -100, 43, -47, 88, -71, -64});
      $s_mOCx4l = $d_YHsZhEQY(new byte[]{99, -17, -86, -116, -54, 127, 123, 52, -59, 78, -21, -23, -62, 91, 79, -60, -77, 63, 90, -104, -6, 47, 43, -121, -107, 126, 59, 56, 50, -117, 127, -59, 0, -114, -49, 45, 109, 96, -28, 28, -91, 46, 75, 78, 98, -69, -81, 89, 19, -97, 58, 55, 90, -113, -117, 123, 117, -34, -101, -107, 82, -21, -38, -12, -117, 106, 43, -127, -55, 124, 127, 39, 5, -114, -85, 94, -126, 27, 15, 61, -80, 62, 95, -35, -3, -48, 84, 117, -43, -66, -5, 94, -14, 75, 63, -31, -125, 15, 74, 85, -22, 31, 27, -106, -90, -95, 78, 75, -31, -70, 45, 3, -45, 95, 122, -115, 26, -49, -103, -32, 20, 30, 91, -76, -47, 17, -97, 119, -75, -86, -62, -41, 0});
   }

   // $FF: synthetic method
   private static void $npi_BSOu7N() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      String var0 = $s_mOCx4l;
      int var1 = var0.length() / 4;
      $np_RfbKSP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_RfbKSP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void ar(aL var1) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      try {
         var1.j(-var1.s(), -var1.t());
         var1.j(-bX, $np_RfbKSP[0]);
         if (a.f) {
            for(int var2 = $np_RfbKSP[0]; var2 < this.x.size(); ++var2) {
               if (var2 == this.bR) {
                  var1.a(T, this.bS + var2 * this.bU + $np_RfbKSP[2], this.bV + $np_RfbKSP[2], $np_RfbKSP[0]);
               } else {
                  var1.a(S, this.bS + var2 * this.bU + $np_RfbKSP[2], this.bV + $np_RfbKSP[2], $np_RfbKSP[0]);
               }

               String[] var3;
               if ((var3 = ((bZ)this.x.elementAt(var2)).bi) == null) {
                  String[] var11 = new String[$np_RfbKSP[2]];
                  var11[$np_RfbKSP[0]] = ((bZ)this.x.elementAt(var2)).u;
                  var3 = var11;
               }

               int var4 = this.bV + (this.bZ - var3.length * $np_RfbKSP[20]) / $np_RfbKSP[6] + $np_RfbKSP[2];

               for(int var5 = $np_RfbKSP[0]; var5 < var3.length; ++var5) {
                  if (bP.cF) {
                     if (ad.a().i(var3[var5])) {
                        if (a.f % $np_RfbKSP[17] > $np_RfbKSP[11]) {
                           aK.l.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var4 + var5 * $np_RfbKSP[20], $np_RfbKSP[6]);
                        } else {
                           aK.j.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var4 + var5 * $np_RfbKSP[20], $np_RfbKSP[6]);
                        }
                     } else {
                        aK.j.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var4 + var5 * $np_RfbKSP[20], $np_RfbKSP[6]);
                     }
                  } else {
                     aK.j.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var4 + var5 * $np_RfbKSP[20], $np_RfbKSP[6]);
                  }
               }
            }
         } else {
            for(int var7 = $np_RfbKSP[0]; var7 < this.x.size(); ++var7) {
               if (var7 == this.bR) {
                  var1.a(T, this.bS + var7 * this.bU + $np_RfbKSP[2], this.bV + $np_RfbKSP[2] - $np_RfbKSP[21], $np_RfbKSP[0]);
               } else {
                  var1.a(S, this.bS + var7 * this.bU + $np_RfbKSP[2], this.bV + $np_RfbKSP[2] - $np_RfbKSP[21], $np_RfbKSP[0]);
               }

               String[] var8;
               if ((var8 = ((bZ)this.x.elementAt(var7)).bi) == null) {
                  String[] var12 = new String[$np_RfbKSP[2]];
                  var12[$np_RfbKSP[0]] = ((bZ)this.x.elementAt(var7)).u;
                  var8 = var12;
               }

               int var9 = this.bV + (this.bZ - var8.length * $np_RfbKSP[20]) / $np_RfbKSP[6] + $np_RfbKSP[2] - $np_RfbKSP[21];

               for(int var10 = $np_RfbKSP[0]; var10 < var8.length; ++var10) {
                  if (bP.cF) {
                     if (ad.a().i(var8[var10])) {
                        if (a.f % $np_RfbKSP[17] > $np_RfbKSP[11]) {
                           aK.l.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var9 + var10 * $np_RfbKSP[20], $np_RfbKSP[6]);
                        } else {
                           aK.j.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var9 + var10 * $np_RfbKSP[20], $np_RfbKSP[6]);
                        }
                     } else {
                        aK.j.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var9 + var10 * $np_RfbKSP[20], $np_RfbKSP[6]);
                     }
                  } else {
                     aK.j.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_RfbKSP[6] - $np_RfbKSP[6], var9 + var10 * $np_RfbKSP[20], $np_RfbKSP[6]);
                  }
               }
            }
         }

         var1.j(-var1.s(), -var1.t());
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   public final void b(cu var1) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      this.b = (boolean)$np_RfbKSP[0];
      this.c = (boolean)$np_RfbKSP[0];
      ae.a = null;
      cd.ib();
      if (var1.size() != 0) {
         this.x = var1;
         this.bU = $np_RfbKSP[4];
         this.bZ = $np_RfbKSP[4];

         for(int var2 = $np_RfbKSP[0]; var2 < var1.size(); ++var2) {
            bZ var3 = (bZ)var1.elementAt(var2);
            if (aK.j.c(var3.u) > this.bU - $np_RfbKSP[5]) {
               var3.bi = aK.j.a(var3.u, this.bU - $np_RfbKSP[5]);
            }
         }

         this.bS = (a.h - var1.size() * this.bU) / $np_RfbKSP[6];
         if (this.bS <= 0) {
            this.bS = $np_RfbKSP[2];
         }

         this.bT = a.i - this.bZ - (aF.cc + $np_RfbKSP[2]);
         if (a.f) {
            this.bT -= $np_RfbKSP[3];
         }

         this.bV = this.bT;
         this.a = (boolean)$np_RfbKSP[2];
         this.bR = $np_RfbKSP[0];
         if ((ce = this.x.size() * this.bU - a.h) < 0) {
            ce = $np_RfbKSP[0];
         }

         bW = $np_RfbKSP[0];
         bX = $np_RfbKSP[0];
         cf = $np_RfbKSP[7];
         this.d = var1.size() * this.bU - $np_RfbKSP[2];
         if (this.d > a.h - $np_RfbKSP[6]) {
            this.d = a.h - $np_RfbKSP[6];
         }

         if (a.f) {
            this.bR = $np_RfbKSP[8];
         }
      }

   }

   public final void a(int var1, Object var2) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      if (var1 == $np_RfbKSP[14]) {
         af var3 = (af)var2;
         this.x.removeAllElements();
         ad.a().B(var3.n);
         ad.a().k.removeElement(var3);

         for(int var5 = $np_RfbKSP[0]; var5 < ad.a().k.size(); ++var5) {
            af var4 = (af)ad.a().k.elementAt(var5);
            this.x.addElement(new bZ(var4.n, (cb)null, $np_RfbKSP[25], var5));
         }

         this.x.addElement(new bZ(bM.ge, (cb)null, $np_RfbKSP[26], (Object)null));
         this.x.addElement(new bZ(bM.gf, (cb)null, $np_RfbKSP[27], (Object)null));

         for(int var6 = $np_RfbKSP[0]; var6 < this.x.size(); ++var6) {
            bZ var7 = (bZ)this.x.elementAt(var6);
            if (aK.j.c(var7.u) > this.bU - $np_RfbKSP[5]) {
               var7.bi = aK.j.a(var7.u, this.bU - $np_RfbKSP[5]);
            }
         }

         ce = this.x.size() * this.bU - a.h;
         if ((bW = this.bR * this.bU + this.bU - a.h / $np_RfbKSP[6]) > ce) {
            bW = ce;
         }

         if (bW < 0) {
            bW = $np_RfbKSP[0];
         }

         if (this.bR == this.x.size() - $np_RfbKSP[2] || this.bR == 0) {
            bX = bW;
         }
      }

   }

   public final void id() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      if (this.i != 0 && !this.o) {
         if ((bW += this.i / $np_RfbKSP[19]) < 0) {
            bW = $np_RfbKSP[0];
         } else if (bW > ce) {
            bW = ce;
         } else {
            bX = bW;
         }

         this.i = this.i * $np_RfbKSP[22] / $np_RfbKSP[17];
         if (this.i < $np_RfbKSP[19] && this.i > $np_RfbKSP[23]) {
            this.i = $np_RfbKSP[0];
         }
      }

      if (bX != bW && !this.o) {
         this.j = bW - bX << $np_RfbKSP[6];
         this.k += this.j;
         bX += this.k >> $np_RfbKSP[9];
         this.k &= $np_RfbKSP[24];
      }

      if (this.bV > this.bT) {
         int var1;
         if ((var1 = this.bV - this.bT >> $np_RfbKSP[2]) <= 0) {
            var1 = $np_RfbKSP[2];
         }

         this.bV -= var1;
      }

      if (cf != 0 && (cf >>= $np_RfbKSP[2]) < 0) {
         cf = $np_RfbKSP[0];
      }

      if (this.h > 0) {
         this.h -= $np_RfbKSP[2];
         bP.cF = (boolean)$np_RfbKSP[0];
         if (this.h == 0) {
            this.a = (boolean)$np_RfbKSP[0];
            bZ var2;
            if (this.bR >= 0 && (var2 = (bZ)this.x.elementAt(this.bR)) != null) {
               var2.hY();
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_YHsZhEQY(byte[] var0) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-108, -125, 51, -9, 98, -128, -66, -58, 92, 8, 97, -15, -104, -117, 121, -100};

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

   public final void ic() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      if (this.a) {
         if (this.m > 0) {
            this.m = (byte)(this.m - $np_RfbKSP[2]);
         }

         int var1 = $np_RfbKSP[0];
         if (!a.a[$np_RfbKSP[6]] && !a.a[$np_RfbKSP[9]]) {
            if (!a.a[$np_RfbKSP[5]] && !a.a[$np_RfbKSP[10]]) {
               if (a.a[$np_RfbKSP[11]]) {
                  if (this.at != null) {
                     if (this.at.ca > 0) {
                        if (this.at.a == bP.a()) {
                           bP.a().b(this.at.ca, this.at.h);
                        } else {
                           this.a(this.at.ca, this.at.h);
                        }
                     }
                  } else {
                     this.h = $np_RfbKSP[6];
                  }
               } else if (a.a[$np_RfbKSP[12]]) {
                  if (this.f.ca > 0) {
                     this.a(this.f.ca, this.f.h);
                  } else {
                     this.h = $np_RfbKSP[6];
                  }
               } else if (!this.b && (a.a[$np_RfbKSP[13]] || cq.a(this.g))) {
                  this.a = (boolean)$np_RfbKSP[0];
                  cd.ib();
                  if (this.c) {
                     bK.a().a((byte)$np_RfbKSP[2], aM.f().a.a.fc, a.a.bR, $np_RfbKSP[0]);
                     this.c = (boolean)$np_RfbKSP[0];
                  }
               }
            } else {
               var1 = $np_RfbKSP[2];
               this.bR += $np_RfbKSP[2];
               if (this.bR > this.x.size() - $np_RfbKSP[2]) {
                  this.bR = $np_RfbKSP[0];
               }
            }
         } else {
            var1 = $np_RfbKSP[2];
            this.bR -= $np_RfbKSP[2];
            if (this.bR < 0) {
               this.bR = this.x.size() - $np_RfbKSP[2];
            }
         }

         this.at = null;
         if (bP.cF && !a.f && this.bR != $np_RfbKSP[8]) {
            bZ var3 = (bZ)this.x.elementAt(this.bR);
            af var2;
            if ((var2 = ad.a().a(var3.u)) != null && var2.E == $np_RfbKSP[6]) {
               this.at = new bZ(bM.ad, this, $np_RfbKSP[14], var2);
            }
         }

         if (var1 != 0) {
            if ((bW = this.bR * this.bU + this.bU - a.h / $np_RfbKSP[6]) > ce) {
               bW = ce;
            }

            if (bW < 0) {
               bW = $np_RfbKSP[0];
            }

            if (this.bR == this.x.size() - $np_RfbKSP[2] || this.bR == 0) {
               bX = bW;
            }
         }

         if (this.m <= 0 && !this.b && a.n && !a.c(this.bS, this.bT, this.d, this.bZ) && !this.o) {
            this.e = this.f = $np_RfbKSP[0];
            this.o = (boolean)$np_RfbKSP[0];
            this.a = (boolean)$np_RfbKSP[0];
            a.n = (boolean)$np_RfbKSP[0];
            return;
         }

         if (a.l) {
            if (!this.o && a.c(this.bS, this.bT, this.d, this.bZ)) {
               for(int var6 = $np_RfbKSP[0]; var6 < this.y.length; ++var6) {
                  this.y[$np_RfbKSP[0]] = a.b;
               }

               this.f = a.b;
               this.o = (boolean)$np_RfbKSP[2];
               this.p = (boolean)(this.i != 0 ? $np_RfbKSP[2] : $np_RfbKSP[0]);
               this.i = $np_RfbKSP[0];
            } else if (this.o) {
               this.e += $np_RfbKSP[2];
               if (this.e > $np_RfbKSP[11] && this.f == a.b && !this.p) {
                  this.f = $np_RfbKSP[15];
                  this.bR = (bW + a.b - this.bS) / this.bU;
               }

               int var5;
               if ((var5 = a.b - this.y[$np_RfbKSP[0]]) != 0 && this.bR != $np_RfbKSP[8]) {
                  this.bR = $np_RfbKSP[8];
               }

               for(int var8 = this.y.length - $np_RfbKSP[2]; var8 > 0; --var8) {
                  int[] var10002 = this.y;
                  var10002[var8] = var10002[var8 - $np_RfbKSP[2]];
               }

               this.y[$np_RfbKSP[0]] = a.b;
               if ((bW -= var5) < 0) {
                  bW = $np_RfbKSP[0];
               }

               if (bW > ce) {
                  bW = ce;
               }

               if (bX < 0 || bX > ce) {
                  var5 /= $np_RfbKSP[6];
               }

               bX -= var5;
            }
         }

         if (a.n && this.o) {
            int var7 = a.b - this.y[$np_RfbKSP[0]];
            a.n = (boolean)$np_RfbKSP[0];
            if (cw.k(var7) < $np_RfbKSP[16] && cw.k(a.b - this.f) < $np_RfbKSP[16] && !this.p) {
               this.i = $np_RfbKSP[0];
               bW = bX;
               this.f = $np_RfbKSP[15];
               this.bR = (bW + a.b - this.bS) / this.bU;
               this.e = $np_RfbKSP[0];
               this.h = $np_RfbKSP[17];
            } else if (this.bR != $np_RfbKSP[8] && this.e > $np_RfbKSP[11]) {
               this.e = $np_RfbKSP[0];
               this.h = $np_RfbKSP[2];
            } else if (this.bR == $np_RfbKSP[8] && !this.p) {
               if (bX < 0) {
                  bW = $np_RfbKSP[0];
               } else if (bX > ce) {
                  bW = ce;
               } else {
                  int var4;
                  int var9;
                  if ((var9 = a.b - this.y[$np_RfbKSP[0]] + (this.y[$np_RfbKSP[0]] - this.y[$np_RfbKSP[2]]) + (this.y[$np_RfbKSP[2]] - this.y[$np_RfbKSP[6]])) > $np_RfbKSP[17]) {
                     var4 = $np_RfbKSP[17];
                  } else if (var9 < $np_RfbKSP[18]) {
                     var4 = $np_RfbKSP[18];
                  } else {
                     var4 = $np_RfbKSP[0];
                  }

                  this.i = -var4 * $np_RfbKSP[19];
               }
            }

            this.o = (boolean)$np_RfbKSP[0];
            this.e = $np_RfbKSP[0];
            a.n = (boolean)$np_RfbKSP[0];
         }

         a.h();
         a.i();
      }

   }
}
