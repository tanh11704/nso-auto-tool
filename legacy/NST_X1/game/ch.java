import javax.microedition.lcdui.Image;

public final class ch implements ca {
   private bY at;
   private static Image T;
   private int j;
   private static int bW;
   private int i;
   private int bS;
   private boolean o;
   public byte m;
   private static Image S;
   private bY g;
   private int k;
   private bY f;
   private static int ce;
   private int f;
   private int h;
   // $FF: synthetic field
   private static int $op_ZwKVpO;
   // $FF: synthetic field
   private static String $s_WxVqPs;
   // $FF: synthetic field
   private static String $s_VZ4Tvu;
   private int bU;
   private int bT;
   private ct w;
   public boolean c;
   public boolean a;
   private static int cf;
   private int bZ;
   private boolean p;
   public int bR;
   private int e;
   private int bV;
   // $FF: synthetic field
   private static int[] $np_mZuYUl;
   private static int bX;
   // $FF: synthetic field
   private static String $s_vXt8vU;
   private int[] D;
   public boolean b;
   private int d;

   public ch() {
      this.f = new bY(bL.bH, $np_mZuYUl[0]);
      this.g = a.f ? null : new bY(bL.ac, $np_mZuYUl[0], a.h - $np_mZuYUl[1], a.i - cp.cc + $np_mZuYUl[2]);
      this.at = null;
      this.D = new int[$np_mZuYUl[3]];
   }

   static {
      $init_msFXUl();
      $npi_OUMP7V();
      S = a.a($s_vXt8vU);
      T = a.a($s_VZ4Tvu);
   }

   // $FF: synthetic method
   private static void $init_msFXUl() {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      $s_vXt8vU = $d_nQLTry5S(new byte[]{70, 30, -28, 13, -80, -44, -62, 2, -97, -30, -4, 44, -111, 32, 94, 12, -94, 63});
      $s_VZ4Tvu = $d_nQLTry5S(new byte[]{70, 30, -28, 13, -80, -44, -62, 2, -97, -30, -4, 51, -111, 32, 94, 12, -71, -64});
      $s_WxVqPs = $d_nQLTry5S(new byte[]{-79, -74, 72, -36, -46, 88, 84, 95, -47, 27, 5, 67, -29, -48, -52, 104, 97, 102, -72, -56, -30, 8, 4, -18, -127, 43, -43, -110, 19, 0, -4, 9, 82, 85, 43, 125, -15, -71, -73, 119, -79, 123, -91, -32, 67, 48, 44, -51, -63, -58, -40, 83, 66, -88, -92, 50, 97, -117, 117, 63, 115, 96, 81, 88, -119, -71, -49, -31, 93, -59, -48, 110, 17, -37, 69, 16, -93, -112, -116, -95, -30, -27, -69, -115, 97, 9, 7, -8, -63, -21, 21, -16, -45, -64, -68, 117, 81, 86, -88, -43, -14, 56, 52, -3, 62, 120, -72, 93, -60, -77, 34, -109, 1, 6, -104, 29, 2, -24, 50, -117, 64, 75, -75, -98, -12, -102, 28, 39, -57, 121, 32, -41, 0});
   }

   // $FF: synthetic method
   private static void $npi_OUMP7V() {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      String var0 = $s_WxVqPs;
      int var1 = var0.length() / 4;
      $np_mZuYUl = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_mZuYUl[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(int var1, Object var2) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      if (var1 == $np_mZuYUl[14]) {
         ae var3 = (ae)var2;
         this.w.removeAllElements();
         ac.a().B(var3.n);
         ac.a().j.removeElement(var3);

         for(int var5 = $np_mZuYUl[0]; var5 < ac.a().j.size(); ++var5) {
            ae var4 = (ae)ac.a().j.elementAt(var5);
            this.w.addElement(new bY(var4.n, (ca)null, $np_mZuYUl[25], var5));
         }

         this.w.addElement(new bY(bL.ge, (ca)null, $np_mZuYUl[26], (Object)null));
         this.w.addElement(new bY(bL.gf, (ca)null, $np_mZuYUl[27], (Object)null));

         for(int var6 = $np_mZuYUl[0]; var6 < this.w.size(); ++var6) {
            bY var7 = (bY)this.w.elementAt(var6);
            if (aJ.j.b(var7.u) > this.bU - $np_mZuYUl[5]) {
               var7.bj = aJ.j.a(var7.u, this.bU - $np_mZuYUl[5]);
            }
         }

         ce = this.w.size() * this.bU - a.h;
         if ((bW = this.bR * this.bU + this.bU - a.h / $np_mZuYUl[6]) > ce) {
            bW = ce;
         }

         if (bW < 0) {
            bW = $np_mZuYUl[0];
         }

         if (this.bR == this.w.size() - $np_mZuYUl[2] || this.bR == 0) {
            bX = bW;
         }
      }

   }

   public final void ic() {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      if (this.i != 0 && !this.o) {
         if ((bW += this.i / $np_mZuYUl[19]) < 0) {
            bW = $np_mZuYUl[0];
         } else if (bW > ce) {
            bW = ce;
         } else {
            bX = bW;
         }

         this.i = this.i * $np_mZuYUl[22] / $np_mZuYUl[17];
         if (this.i < $np_mZuYUl[19] && this.i > $np_mZuYUl[23]) {
            this.i = $np_mZuYUl[0];
         }
      }

      if (bX != bW && !this.o) {
         this.j = bW - bX << $np_mZuYUl[6];
         this.k += this.j;
         bX += this.k >> $np_mZuYUl[9];
         this.k &= $np_mZuYUl[24];
      }

      if (this.bV > this.bT) {
         int var1;
         if ((var1 = this.bV - this.bT >> $np_mZuYUl[2]) <= 0) {
            var1 = $np_mZuYUl[2];
         }

         this.bV -= var1;
      }

      if (cf != 0 && (cf >>= $np_mZuYUl[2]) < 0) {
         cf = $np_mZuYUl[0];
      }

      if (this.h > 0) {
         this.h -= $np_mZuYUl[2];
         bO.cH = (boolean)$np_mZuYUl[0];
         if (this.h == 0) {
            this.a = (boolean)$np_mZuYUl[0];
            bY var2;
            if (this.bR >= 0 && (var2 = (bY)this.w.elementAt(this.bR)) != null) {
               var2.hX();
            }
         }
      }

   }

   public final void ib() {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      if (this.a) {
         if (this.m > 0) {
            this.m = (byte)(this.m - $np_mZuYUl[2]);
         }

         int var1 = $np_mZuYUl[0];
         if (!a.a[$np_mZuYUl[6]] && !a.a[$np_mZuYUl[9]]) {
            if (!a.a[$np_mZuYUl[5]] && !a.a[$np_mZuYUl[10]]) {
               if (a.a[$np_mZuYUl[11]]) {
                  if (this.at != null) {
                     if (this.at.ca > 0) {
                        if (this.at.a == bO.a()) {
                           bO.a().b(this.at.ca, this.at.h);
                        } else {
                           this.a(this.at.ca, this.at.h);
                        }
                     }
                  } else {
                     this.h = $np_mZuYUl[6];
                  }
               } else if (a.a[$np_mZuYUl[12]]) {
                  if (this.f.ca > 0) {
                     this.a(this.f.ca, this.f.h);
                  } else {
                     this.h = $np_mZuYUl[6];
                  }
               } else if (!this.b && (a.a[$np_mZuYUl[13]] || cp.a(this.g))) {
                  this.a = (boolean)$np_mZuYUl[0];
                  cc.ia();
                  if (this.c) {
                     bJ.a().a((byte)$np_mZuYUl[2], aL.f().a.a.fc, a.a.bR, $np_mZuYUl[0]);
                     this.c = (boolean)$np_mZuYUl[0];
                  }
               }
            } else {
               var1 = $np_mZuYUl[2];
               this.bR += $np_mZuYUl[2];
               if (this.bR > this.w.size() - $np_mZuYUl[2]) {
                  this.bR = $np_mZuYUl[0];
               }
            }
         } else {
            var1 = $np_mZuYUl[2];
            this.bR -= $np_mZuYUl[2];
            if (this.bR < 0) {
               this.bR = this.w.size() - $np_mZuYUl[2];
            }
         }

         this.at = null;
         if (bO.cH && !a.f && this.bR != $np_mZuYUl[8]) {
            bY var3 = (bY)this.w.elementAt(this.bR);
            ae var2;
            if ((var2 = ac.a().a(var3.u)) != null && var2.E == $np_mZuYUl[6]) {
               this.at = new bY(bL.ad, this, $np_mZuYUl[14], var2);
            }
         }

         if (var1 != 0) {
            if ((bW = this.bR * this.bU + this.bU - a.h / $np_mZuYUl[6]) > ce) {
               bW = ce;
            }

            if (bW < 0) {
               bW = $np_mZuYUl[0];
            }

            if (this.bR == this.w.size() - $np_mZuYUl[2] || this.bR == 0) {
               bX = bW;
            }
         }

         if (this.m <= 0 && !this.b && a.n && !a.c(this.bS, this.bT, this.d, this.bZ) && !this.o) {
            this.e = this.f = $np_mZuYUl[0];
            this.o = (boolean)$np_mZuYUl[0];
            this.a = (boolean)$np_mZuYUl[0];
            a.n = (boolean)$np_mZuYUl[0];
            return;
         }

         if (a.l) {
            if (!this.o && a.c(this.bS, this.bT, this.d, this.bZ)) {
               for(int var6 = $np_mZuYUl[0]; var6 < this.D.length; ++var6) {
                  this.D[$np_mZuYUl[0]] = a.b;
               }

               this.f = a.b;
               this.o = (boolean)$np_mZuYUl[2];
               this.p = (boolean)(this.i != 0 ? $np_mZuYUl[2] : $np_mZuYUl[0]);
               this.i = $np_mZuYUl[0];
            } else if (this.o) {
               this.e += $np_mZuYUl[2];
               if (this.e > $np_mZuYUl[11] && this.f == a.b && !this.p) {
                  this.f = $np_mZuYUl[15];
                  this.bR = (bW + a.b - this.bS) / this.bU;
               }

               int var5;
               if ((var5 = a.b - this.D[$np_mZuYUl[0]]) != 0 && this.bR != $np_mZuYUl[8]) {
                  this.bR = $np_mZuYUl[8];
               }

               for(int var8 = this.D.length - $np_mZuYUl[2]; var8 > 0; --var8) {
                  int[] var10002 = this.D;
                  var10002[var8] = var10002[var8 - $np_mZuYUl[2]];
               }

               this.D[$np_mZuYUl[0]] = a.b;
               if ((bW -= var5) < 0) {
                  bW = $np_mZuYUl[0];
               }

               if (bW > ce) {
                  bW = ce;
               }

               if (bX < 0 || bX > ce) {
                  var5 /= $np_mZuYUl[6];
               }

               bX -= var5;
            }
         }

         if (a.n && this.o) {
            int var7 = a.b - this.D[$np_mZuYUl[0]];
            a.n = (boolean)$np_mZuYUl[0];
            if (cv.k(var7) < $np_mZuYUl[16] && cv.k(a.b - this.f) < $np_mZuYUl[16] && !this.p) {
               this.i = $np_mZuYUl[0];
               bW = bX;
               this.f = $np_mZuYUl[15];
               this.bR = (bW + a.b - this.bS) / this.bU;
               this.e = $np_mZuYUl[0];
               this.h = $np_mZuYUl[17];
            } else if (this.bR != $np_mZuYUl[8] && this.e > $np_mZuYUl[11]) {
               this.e = $np_mZuYUl[0];
               this.h = $np_mZuYUl[2];
            } else if (this.bR == $np_mZuYUl[8] && !this.p) {
               if (bX < 0) {
                  bW = $np_mZuYUl[0];
               } else if (bX > ce) {
                  bW = ce;
               } else {
                  int var4;
                  int var9;
                  if ((var9 = a.b - this.D[$np_mZuYUl[0]] + (this.D[$np_mZuYUl[0]] - this.D[$np_mZuYUl[2]]) + (this.D[$np_mZuYUl[2]] - this.D[$np_mZuYUl[6]])) > $np_mZuYUl[17]) {
                     var4 = $np_mZuYUl[17];
                  } else if (var9 < $np_mZuYUl[18]) {
                     var4 = $np_mZuYUl[18];
                  } else {
                     var4 = $np_mZuYUl[0];
                  }

                  this.i = -var4 * $np_mZuYUl[19];
               }
            }

            this.o = (boolean)$np_mZuYUl[0];
            this.e = $np_mZuYUl[0];
            a.n = (boolean)$np_mZuYUl[0];
         }

         a.h();
         a.i();
      }

   }

   public final void ar(aK var1) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      try {
         var1.j(-var1.w(), -var1.x());
         var1.j(-bX, $np_mZuYUl[0]);
         if (a.f) {
            for(int var2 = $np_mZuYUl[0]; var2 < this.w.size(); ++var2) {
               if (var2 == this.bR) {
                  var1.a(T, this.bS + var2 * this.bU + $np_mZuYUl[2], this.bV + $np_mZuYUl[2], $np_mZuYUl[0]);
               } else {
                  var1.a(S, this.bS + var2 * this.bU + $np_mZuYUl[2], this.bV + $np_mZuYUl[2], $np_mZuYUl[0]);
               }

               String[] var3;
               if ((var3 = ((bY)this.w.elementAt(var2)).bj) == null) {
                  String[] var11 = new String[$np_mZuYUl[2]];
                  var11[$np_mZuYUl[0]] = ((bY)this.w.elementAt(var2)).u;
                  var3 = var11;
               }

               int var4 = this.bV + (this.bZ - var3.length * $np_mZuYUl[20]) / $np_mZuYUl[6] + $np_mZuYUl[2];

               for(int var5 = $np_mZuYUl[0]; var5 < var3.length; ++var5) {
                  if (bO.cH) {
                     if (ac.a().i(var3[var5])) {
                        if (a.f % $np_mZuYUl[17] > $np_mZuYUl[11]) {
                           aJ.l.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var4 + var5 * $np_mZuYUl[20], $np_mZuYUl[6]);
                        } else {
                           aJ.j.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var4 + var5 * $np_mZuYUl[20], $np_mZuYUl[6]);
                        }
                     } else {
                        aJ.j.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var4 + var5 * $np_mZuYUl[20], $np_mZuYUl[6]);
                     }
                  } else {
                     aJ.j.a(var1, var3[var5], this.bS + var2 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var4 + var5 * $np_mZuYUl[20], $np_mZuYUl[6]);
                  }
               }
            }
         } else {
            for(int var7 = $np_mZuYUl[0]; var7 < this.w.size(); ++var7) {
               if (var7 == this.bR) {
                  var1.a(T, this.bS + var7 * this.bU + $np_mZuYUl[2], this.bV + $np_mZuYUl[2] - $np_mZuYUl[21], $np_mZuYUl[0]);
               } else {
                  var1.a(S, this.bS + var7 * this.bU + $np_mZuYUl[2], this.bV + $np_mZuYUl[2] - $np_mZuYUl[21], $np_mZuYUl[0]);
               }

               String[] var8;
               if ((var8 = ((bY)this.w.elementAt(var7)).bj) == null) {
                  String[] var12 = new String[$np_mZuYUl[2]];
                  var12[$np_mZuYUl[0]] = ((bY)this.w.elementAt(var7)).u;
                  var8 = var12;
               }

               int var9 = this.bV + (this.bZ - var8.length * $np_mZuYUl[20]) / $np_mZuYUl[6] + $np_mZuYUl[2] - $np_mZuYUl[21];

               for(int var10 = $np_mZuYUl[0]; var10 < var8.length; ++var10) {
                  if (bO.cH) {
                     if (ac.a().i(var8[var10])) {
                        if (a.f % $np_mZuYUl[17] > $np_mZuYUl[11]) {
                           aJ.l.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var9 + var10 * $np_mZuYUl[20], $np_mZuYUl[6]);
                        } else {
                           aJ.j.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var9 + var10 * $np_mZuYUl[20], $np_mZuYUl[6]);
                        }
                     } else {
                        aJ.j.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var9 + var10 * $np_mZuYUl[20], $np_mZuYUl[6]);
                     }
                  } else {
                     aJ.j.a(var1, var8[var10], this.bS + var7 * this.bU + this.bU / $np_mZuYUl[6] - $np_mZuYUl[6], var9 + var10 * $np_mZuYUl[20], $np_mZuYUl[6]);
                  }
               }
            }
         }

         var1.j(-var1.w(), -var1.x());
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   public final void b(ct var1) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      this.b = (boolean)$np_mZuYUl[0];
      this.c = (boolean)$np_mZuYUl[0];
      ad.a = null;
      cc.ia();
      if (var1.size() != 0) {
         this.w = var1;
         this.bU = $np_mZuYUl[4];
         this.bZ = $np_mZuYUl[4];

         for(int var2 = $np_mZuYUl[0]; var2 < var1.size(); ++var2) {
            bY var3 = (bY)var1.elementAt(var2);
            if (aJ.j.b(var3.u) > this.bU - $np_mZuYUl[5]) {
               var3.bj = aJ.j.a(var3.u, this.bU - $np_mZuYUl[5]);
            }
         }

         this.bS = (a.h - var1.size() * this.bU) / $np_mZuYUl[6];
         if (this.bS <= 0) {
            this.bS = $np_mZuYUl[2];
         }

         this.bT = a.i - this.bZ - (aE.cc + $np_mZuYUl[2]);
         if (a.f) {
            this.bT -= $np_mZuYUl[3];
         }

         this.bV = this.bT;
         this.a = (boolean)$np_mZuYUl[2];
         this.bR = $np_mZuYUl[0];
         if ((ce = this.w.size() * this.bU - a.h) < 0) {
            ce = $np_mZuYUl[0];
         }

         bW = $np_mZuYUl[0];
         bX = $np_mZuYUl[0];
         cf = $np_mZuYUl[7];
         this.d = var1.size() * this.bU - $np_mZuYUl[2];
         if (this.d > a.h - $np_mZuYUl[6]) {
            this.d = a.h - $np_mZuYUl[6];
         }

         if (a.f) {
            this.bR = $np_mZuYUl[8];
         }
      }

   }

   // $FF: synthetic method
   private static String $d_nQLTry5S(byte[] var0) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-20, -10, -92, 93, -104, 77, 84, 85, -90, -54, 77, 31, 42, 78, 55, 126};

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
}
