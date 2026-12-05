import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public final class a extends bX implements ca, Runnable {
   // $FF: synthetic field
   private static String $s_meWtoa;
   public static int w;
   public static boolean t;
   // $FF: synthetic field
   private static String $s_ZcTagB;
   public static boolean f;
   // $FF: synthetic field
   private static int[] $np_A4sa1G;
   // $FF: synthetic field
   private static String $s_wo5cu3;
   public static cp a;
   private aK a = new aK();
   // $FF: synthetic field
   private static String $s_nSj8Xk;
   // $FF: synthetic field
   private static String $s_lDjVUx;
   private boolean s;
   private static int y;
   public static boolean a;
   // $FF: synthetic field
   private static String $s_um2vS9;
   public static Image e;
   public static boolean n;
   private static boolean r;
   public static int c;
   public static boolean l;
   private static long a;
   // $FF: synthetic field
   private static String $s_5ZW2BN;
   public static int z;
   public static int C;
   private static int t;
   // $FF: synthetic field
   private static String $s_ioa1ES;
   public static int v;
   private static boolean q;
   public static boolean c;
   public static long e;
   // $FF: synthetic field
   private static String $s_VaiMe8;
   // $FF: synthetic field
   private static String $s_XvLh4a;
   public static bZ a;
   public static boolean[] c;
   public static Image[] d;
   private static Image b;
   public static long d;
   public static int f;
   public static int b;
   private static int x;
   // $FF: synthetic field
   private static int $op_uWqHxk;
   private static String c;
   public static volatile int D;
   public static int e;
   private static Image c;
   private static int s;
   public static boolean i;
   private int[] f;
   private static int B;
   public static bQ a;
   private static Image[] c;
   private static int p;
   public static bT a;
   public static int d;
   public static boolean e;
   private static int[] d;
   public static boolean u;
   // $FF: synthetic field
   private static String $s_KPKOhj;
   private static int m;
   public static cf a;
   // $FF: synthetic field
   private static String $s_lsgyTx;
   private static int o;
   public static int i;
   // $FF: synthetic field
   private static String $s_UQzOOJ;
   public static boolean o;
   // $FF: synthetic field
   private static String $s_klDWmc;
   private int[] h;
   public static int n;
   private static Image a;
   public static a a;
   // $FF: synthetic field
   private static String $s_EctQQK;
   // $FF: synthetic field
   private static String $s_cCO0QG;
   private static int r;
   // $FF: synthetic field
   private static String $s_sw3e5E;
   public static boolean g;
   // $FF: synthetic field
   private static String $s_9quNpg;
   private static int[] b;
   private static Image[] a;
   // $FF: synthetic field
   private static String $s_rUy6Ih;
   public static boolean[] a;
   public static boolean b;
   public static int h;
   // $FF: synthetic field
   private static String $s_XSk1Ol;
   private static String d;
   public static boolean p;
   // $FF: synthetic field
   private static String $s_ufvPiV;
   private static bg[] a;
   private static int u;
   private static boolean k;
   private static long b;
   public static int A;
   private static int[] k;
   public static Image[] b;
   private static bP a;
   private static Image[][] a;
   public static cg a;
   public static int j;
   public static cj a;
   // $FF: synthetic field
   private static String $s_E4uFqV;
   public static int k;
   private static long c;
   // $FF: synthetic field
   private static String $s_h2uUg5;
   public static bI a;
   public static int g;
   private static int[] j;
   // $FF: synthetic field
   private static String $s_YfuVYB;
   public static boolean j;
   // $FF: synthetic field
   private static String $s_d6KA4S;
   public static Image d;
   // $FF: synthetic field
   private static String $s_goaaqi;
   // $FF: synthetic field
   private static String $s_bb01Hw;
   private static int[] e;
   // $FF: synthetic field
   private static String $s_tmoe0e;
   private static boolean[] b;
   // $FF: synthetic field
   private static String $s_ARA0yn;
   private int[] g;
   public static boolean m;
   public static bV a;
   public static String b;
   public static boolean d;
   private static int[] c;
   public static aE a;
   public static boolean h;
   private static int q;
   // $FF: synthetic field
   private static String $s_HzzIVM;
   private static int l;
   public static ch a;
   private static int[] i;

   public a() {
      ci.a.setFullScreenMode((boolean)$np_A4sa1G[0]);
      ci.a.a(this);
      h = ci.a.X();
      i = ci.a.W();
      j = h / $np_A4sa1G[1];
      k = i / $np_A4sa1G[1];
      q = (boolean)(System.getProperty($s_EctQQK).indexOf($s_nSj8Xk) == 0 ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      if (ci.a.hasPointerEvents()) {
         f = (boolean)$np_A4sa1G[0];
         if (h >= $np_A4sa1G[3]) {
            h = (boolean)$np_A4sa1G[0];
         }

         if (h < $np_A4sa1G[4]) {
            i = (boolean)$np_A4sa1G[0];
         }

         if (h >= $np_A4sa1G[4]) {
            j = (boolean)$np_A4sa1G[0];
         }

         g = b();
      }

      a = new cj();
      if (i <= $np_A4sa1G[5]) {
         aE.cc = $np_A4sa1G[6];
         cp.cc = $np_A4sa1G[7];
      }

      a = new bI();
      a = this;
      System.gc();
      a = new aE();
      if (!a) {
         if (a == null) {
            a = new Image[$np_A4sa1G[1]][$np_A4sa1G[8]];

            for(int var1 = $np_A4sa1G[2]; var1 < $np_A4sa1G[1]; ++var1) {
               for(int var2 = $np_A4sa1G[2]; var2 < $np_A4sa1G[8]; ++var2) {
                  a[var1][var2] = a($s_5ZW2BN + var1 + var2 + $s_goaaqi);
               }
            }
         }

         this.f = new int[$np_A4sa1G[1]];
         this.g = new int[$np_A4sa1G[1]];
         this.h = new int[$np_A4sa1G[1]];
         this.h[$np_A4sa1G[2]] = this.h[$np_A4sa1G[0]] = $np_A4sa1G[9];
      }

      n();
      bL.au($np_A4sa1G[2]);
      cE.iF();
      c = a($s_d6KA4S);
      if (f) {
         for(int var3 = $np_A4sa1G[2]; var3 < $np_A4sa1G[1]; ++var3) {
            b[var3] = a($s_bb01Hw + var3 + $s_goaaqi);
         }

         v = aK.a(b[$np_A4sa1G[2]]);
         w = aK.b(b[$np_A4sa1G[2]]);
         aK.a(b[$np_A4sa1G[0]]);
         aK.b(b[$np_A4sa1G[0]]);
      } else if (bF.e($s_ufvPiV) == $np_A4sa1G[0]) {
         a = (boolean)$np_A4sa1G[0];
      }

      aI.bS();
      if (ci.a.hasPointerEvents()) {
         new ct();
      }

      cp.c();
      a = new bP();
   }

   static {
      $init_W5gIAW();
      $npi_j1sbDk();
      a = (boolean)$np_A4sa1G[2];
      b = (boolean)$np_A4sa1G[0];
      c = (boolean)$np_A4sa1G[0];
      d = (boolean)$np_A4sa1G[2];
      f = (boolean)$np_A4sa1G[2];
      a = new boolean[$np_A4sa1G[28]];
      b = new boolean[$np_A4sa1G[28]];
      c = new boolean[$np_A4sa1G[28]];
      a = new bg[$np_A4sa1G[19]];
      a = new ch();
      new ct();
      m = $np_A4sa1G[2];
      b = new Image[$np_A4sa1G[1]];
      z = $np_A4sa1G[9];
      c = 0L;
      new ct();
      t = (boolean)$np_A4sa1G[2];
      u = (boolean)$np_A4sa1G[2];
      B = h;
   }

   public static void a(String var0, int var1, Object var2, int var3, Object var4) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      $s_lsgyTx.concat(String.valueOf(var3));
      a.a(var0, new bY(bL.aC, a, var1, var2), new bY("", a, var1, var2), new bY(bL.aP, a, var3, var4));
      a = a;
   }

   public final void c() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      (new Thread(this)).start();
   }

   public final void d(int var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      A = $np_A4sa1G[2];
      switch (var1) {
         case -39:
         case -2:
            c[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[2];
            return;
         case -38:
         case -1:
            c[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[2];
            return;
         case -22:
         case -7:
            c[$np_A4sa1G[33]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[33]] = (boolean)$np_A4sa1G[0];
            return;
         case -21:
         case -6:
            c[$np_A4sa1G[26]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[26]] = (boolean)$np_A4sa1G[0];
            return;
         case -5:
         case 10:
            c[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
            return;
         case -4:
            c[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[2];
            return;
         case -3:
            c[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[2];
            return;
         case 35:
            c[$np_A4sa1G[25]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[25]] = (boolean)$np_A4sa1G[0];
            return;
         case 42:
            c[$np_A4sa1G[15]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[15]] = (boolean)$np_A4sa1G[0];
            return;
         case 48:
            c[$np_A4sa1G[2]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[2]] = (boolean)$np_A4sa1G[0];
            return;
         case 49:
            if (a == bO.b && b && !af.a().bd) {
               c[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 50:
            if (a == bO.b && b && !af.a().bd) {
               c[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 51:
            if (a == bO.b && b && !af.a().bd) {
               c[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 52:
            if (a == bO.b && b && !af.a().bd) {
               c[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 53:
            if (a == bO.b && b && !af.a().bd) {
               c[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
            }
         case -37:
         case -36:
         case -35:
         case -34:
         case -33:
         case -32:
         case -31:
         case -30:
         case -29:
         case -28:
         case -27:
         case -26:
         case -25:
         case -24:
         case -23:
         case -20:
         case -19:
         case -18:
         case -17:
         case -16:
         case -15:
         case -14:
         case -13:
         case -12:
         case -11:
         case -10:
         case -9:
         case -8:
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         default:
            return;
         case 54:
            if (a == bO.b && b && !af.a().bd) {
               c[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 55:
            c[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[0];
            return;
         case 56:
            if (a == bO.b && b && !af.a().bd) {
               c[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 57:
            c[$np_A4sa1G[35]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[35]] = (boolean)$np_A4sa1G[0];
      }
   }

   public static void a(String var0, int var1, Object var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bY)null, new bY(bL.aS, a, var1, (Object)null, h / $np_A4sa1G[1] - $np_A4sa1G[39], i - $np_A4sa1G[41]), (bY)null);
      a = a;
   }

   public static void j() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      b = null;
      c = null;
      d = null;
   }

   public final void a(String var1, String var2, short var3, String var4, String var5) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      ct var6;
      (var6 = new ct()).addElement(var3);
      var6.addElement(var4);
      a.a(var5, new bY(var1, this, $np_A4sa1G[52], var6), (bY)null, new bY(var2, this, $np_A4sa1G[12], (Object)null));
      a = a;
   }

   public static boolean a(int var0, int var1, int var2, int var3, ck var4) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var5 = b + var4.E;
      int var6 = var4.bR + c;
      if (!l && !n) {
         return (boolean)$np_A4sa1G[2];
      } else {
         return (boolean)(var5 >= var0 && var5 <= var0 + var2 && var6 >= var1 && var6 <= var1 + var3 ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      }
   }

   public static void a(aK var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (B.aC) {
         var0.v($np_A4sa1G[2]);
         var0.f($np_A4sa1G[2], $np_A4sa1G[2], bO.bU, bO.bZ);
      } else if (B.aP != $np_A4sa1G[0] && B.aP != $np_A4sa1G[1]) {
         if (d) {
            if (f % $np_A4sa1G[15] > $np_A4sa1G[16]) {
               var0.v($np_A4sa1G[17]);
            } else {
               var0.v($np_A4sa1G[2]);
            }

            var0.f($np_A4sa1G[2], $np_A4sa1G[2], bO.bU, bO.bZ);
         } else if (r && !a && a != null) {
            var0.v(l);
            var0.f($np_A4sa1G[2], $np_A4sa1G[2], bO.bU, o);
            if (z >= 0 && z <= $np_A4sa1G[0]) {
               if (a[$np_A4sa1G[2]] != null) {
                  for(int var12 = -((bO.bY >> $np_A4sa1G[0]) % $np_A4sa1G[18]); var12 < bO.bU; var12 += 24) {
                     var0.a(a[$np_A4sa1G[2]], var12, p, $np_A4sa1G[2]);
                  }
               }

               if (a[$np_A4sa1G[0]] != null) {
                  for(int var13 = -((bO.bY >> $np_A4sa1G[1]) % $np_A4sa1G[18]); var13 < bO.bU; var13 += 24) {
                     var0.a(a[$np_A4sa1G[0]], var13, q, $np_A4sa1G[2]);
                  }
               }

               if (a[$np_A4sa1G[14]] != null) {
                  for(int var14 = -((bO.bY >> $np_A4sa1G[19]) % $np_A4sa1G[20]); var14 < bO.bU; var14 += 64) {
                     var0.a(a[$np_A4sa1G[14]], var14, s, $np_A4sa1G[2]);
                  }
               }

               if (b != null) {
                  var0.a(b, x, y, $np_A4sa1G[14]);
               }

               if (a != null) {
                  for(int var15 = $np_A4sa1G[2]; var15 < $np_A4sa1G[1]; ++var15) {
                     var0.a(a, c[var15], d[var15], $np_A4sa1G[14]);
                  }
               }

               if (a[$np_A4sa1G[1]] != null) {
                  for(int var16 = -((bO.bY >> $np_A4sa1G[14]) % $np_A4sa1G[21]); var16 < bO.bU; var16 += 192) {
                     var0.a(a[$np_A4sa1G[1]], var16, r, $np_A4sa1G[2]);
                  }

                  return;
               }
            } else if (z >= $np_A4sa1G[1] && z <= $np_A4sa1G[22]) {
               if (b != null) {
                  var0.a(b, x, y, $np_A4sa1G[14]);
               }

               if (a != null) {
                  for(int var7 = $np_A4sa1G[2]; var7 < c.length; ++var7) {
                     var0.a(a, c[var7], d[var7], $np_A4sa1G[14]);
                  }
               }

               if (z != $np_A4sa1G[1]) {
                  if (a[$np_A4sa1G[14]] != null) {
                     for(int var8 = -((bO.bY >> e[$np_A4sa1G[14]]) % b[$np_A4sa1G[14]]); var8 < bO.bU; var8 += b[$np_A4sa1G[14]]) {
                        var0.a(a[$np_A4sa1G[14]], var8, s, $np_A4sa1G[2]);
                     }
                  }

                  if (a[$np_A4sa1G[1]] != null) {
                     for(int var9 = -((bO.bY >> e[$np_A4sa1G[1]]) % b[$np_A4sa1G[1]]); var9 < bO.bU; var9 += b[$np_A4sa1G[1]]) {
                        var0.a(a[$np_A4sa1G[1]], var9, r, $np_A4sa1G[2]);
                     }
                  }

                  if (a[$np_A4sa1G[0]] != null) {
                     for(int var10 = -((bO.bY >> e[$np_A4sa1G[0]]) % b[$np_A4sa1G[0]]); var10 < bO.bU; var10 += b[$np_A4sa1G[0]]) {
                        var0.a(a[$np_A4sa1G[0]], var10, u, $np_A4sa1G[2]);
                     }
                  }

                  if (a[$np_A4sa1G[2]] != null) {
                     for(int var11 = -((bO.bY >> e[$np_A4sa1G[2]]) % b[$np_A4sa1G[2]]); var11 < bO.bU; var11 += b[$np_A4sa1G[2]]) {
                        var0.a(a[$np_A4sa1G[2]], var11, t, $np_A4sa1G[2]);
                     }

                     return;
                  }
               }
            } else if (z >= $np_A4sa1G[16] && z <= $np_A4sa1G[23]) {
               var0.v(l);
               var0.f($np_A4sa1G[2], $np_A4sa1G[2], bO.bU, bO.bZ);
               if (z != $np_A4sa1G[24] && a[$np_A4sa1G[14]] != null) {
                  for(int var1 = -((bO.bY >> e[$np_A4sa1G[14]]) % b[$np_A4sa1G[14]]); var1 < bO.bU; var1 += b[$np_A4sa1G[14]]) {
                     if (z != $np_A4sa1G[25] && z != $np_A4sa1G[26]) {
                        var0.a(a[$np_A4sa1G[14]], var1, s, $np_A4sa1G[2]);
                     } else {
                        var0.a(a[$np_A4sa1G[14]], var1, bO.bZ - aK.b(a[$np_A4sa1G[14]]), $np_A4sa1G[2]);
                     }
                  }
               }

               if (z != $np_A4sa1G[24] && z != $np_A4sa1G[25] && z != $np_A4sa1G[26] && a[$np_A4sa1G[1]] != null) {
                  if (cE.W == $np_A4sa1G[27]) {
                     var0.a(a[$np_A4sa1G[1]], bO.bU, r, $np_A4sa1G[2]);
                  } else {
                     for(int var2 = -((bO.bY >> e[$np_A4sa1G[1]]) % b[$np_A4sa1G[1]]); var2 < bO.bU; var2 += b[$np_A4sa1G[1]]) {
                        if (z == $np_A4sa1G[28]) {
                           var0.a(a[$np_A4sa1G[1]], var2, r + $np_A4sa1G[26], $np_A4sa1G[2]);
                        } else {
                           var0.a(a[$np_A4sa1G[1]], var2, r, $np_A4sa1G[2]);
                        }
                     }
                  }
               }

               if (z != $np_A4sa1G[25] && z != $np_A4sa1G[26] && a[$np_A4sa1G[0]] != null && cE.W != $np_A4sa1G[29]) {
                  for(int var3 = -((bO.bY >> e[$np_A4sa1G[0]]) % b[$np_A4sa1G[0]]); var3 < bO.bU; var3 += b[$np_A4sa1G[0]]) {
                     var0.a(a[$np_A4sa1G[0]], var3, u, $np_A4sa1G[2]);
                  }
               }

               if (cE.W == $np_A4sa1G[27] || cE.W == $np_A4sa1G[30]) {
                  var0.v($np_A4sa1G[31]);
                  var0.f($np_A4sa1G[2], t + $np_A4sa1G[32], bO.bU, bO.bZ);
               }

               if (a[$np_A4sa1G[2]] != null) {
                  for(int var4 = -((bO.bY >> e[$np_A4sa1G[2]]) % b[$np_A4sa1G[2]]); var4 < bO.bU; var4 += b[$np_A4sa1G[2]]) {
                     var0.a(a[$np_A4sa1G[2]], var4, t, $np_A4sa1G[2]);
                  }
               }

               if (a != null) {
                  if (z != $np_A4sa1G[33] && z != $np_A4sa1G[6]) {
                     for(int var6 = $np_A4sa1G[2]; var6 < $np_A4sa1G[1]; ++var6) {
                        var0.a(a, c[var6], d[var6], $np_A4sa1G[14]);
                     }

                     return;
                  }

                  for(int var5 = $np_A4sa1G[2]; var5 < $np_A4sa1G[1]; ++var5) {
                     var0.a(a, c[var5], d[var5] - $np_A4sa1G[34], $np_A4sa1G[14]);
                  }

                  return;
               }
            }

         } else {
            var0.v(l);
            var0.f($np_A4sa1G[2], $np_A4sa1G[2], bO.bU, bO.bZ);
         }
      } else {
         var0.v($np_A4sa1G[2]);
         var0.f($np_A4sa1G[2], $np_A4sa1G[2], bO.bU, bO.bZ);
      }
   }

   private static boolean b() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      try {
         return $s_sw3e5E.equals(System.getProperty($s_cCO0QG));
      } catch (Throwable var0) {
         return (boolean)$np_A4sa1G[2];
      }
   }

   public static void f() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (!a && a != null) {
         for(int var0 = $np_A4sa1G[2]; var0 < c.length; ++var0) {
            if (f % (var0 + $np_A4sa1G[1] << $np_A4sa1G[14]) == 0) {
               int[] var1 = c;
               var1[var0] += $np_A4sa1G[0];
               if (c[var0] > bO.bU + (aK.a(a) >> $np_A4sa1G[0])) {
                  c[var0] = -(aK.a(a) >> $np_A4sa1G[0]);
               }
            }
         }
      }

   }

   // $FF: synthetic method
   private static void $init_W5gIAW() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      $s_EctQQK = $d_wGkdrch2(new byte[]{60, -40, 108, -114, -53, -48, 111, 109, -82, 35, -39, 59, 9, 31, -1, -98, -25, 11, -112, 94, -3, 49, 103});
      $s_nSj8Xk = $d_wGkdrch2(new byte[]{17, -8, 70, 60, -10});
      $s_5ZW2BN = $d_wGkdrch2(new byte[]{114, -36, -96, -100, -34, -85});
      $s_goaaqi = $d_wGkdrch2(new byte[]{125, -95, 103, -125, -101, 59});
      $s_d6KA4S = $d_wGkdrch2(new byte[]{114, -84, -96, -126, 12, -25, 113, 111, 15, 120});
      $s_bb01Hw = $d_wGkdrch2(new byte[]{114, -39, 109, 75, -8, -45, -125, 102});
      $s_ufvPiV = $d_wGkdrch2(new byte[]{63, -94, 120, -93, -56, -44, 115, 108, 89, 45, 0, -12});
      $s_E4uFqV = $d_wGkdrch2(new byte[]{54, -94, 108, -121, -11, -29, 69, -89, 99, -89, 71});
      $s_tmoe0e = $d_wGkdrch2(new byte[]{14, -40, 103, -116, -11, -27, 105, -107, 95, 47, -89, 64, 76, 21, -14, -76, 52});
      $s_9quNpg = $d_wGkdrch2(new byte[]{14, -35, 110, -14, -15, -46, 104, 99, 89, 46, -49, 10, 83, 25, 6, -30, -75, 35});
      $s_ZcTagB = $d_wGkdrch2(new byte[]{46, -51, 74, -65, -17, -56, 35, 111, 89, 43, -29, 61, 86, 20, -14, -21, -36, 49, 97, -50, -28, -43, 115, -14, 13, 22, 9, -32, -68, -51, -115, -68, -105, 112, -61, 108, -46, -68, 69, -128});
      $s_HzzIVM = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -8, -34, 83, -128});
      $s_klDWmc = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -8, -34, 51, -67, 100, 58, -40, 48, 40, 68});
      $s_rUy6Ih = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -8, -34, 62, -67, 100, 58, -40, 48, -78, 33});
      $s_VaiMe8 = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -9, -37, 51, -90, -94, 56, -47, 86, 71});
      $s_lDjVUx = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -57, -32, 113, -92, 100, 58, -40, 48, 3, -102});
      $s_um2vS9 = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -9, -37, 60, -90, -94, 56, -47, 109, -56});
      $s_wo5cu3 = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -57, -32, 113, -91, 100, 58, -40, 48, 27, 27});
      $s_YfuVYB = $d_wGkdrch2(new byte[]{114, -33, 104, 75, -9, -37, 61, -90, -94, 56, -47, -123, 73});
      $s_sw3e5E = $d_wGkdrch2(new byte[]{55, -81, 126, -99, 117, -114});
      $s_cCO0QG = $d_wGkdrch2(new byte[]{61, -82, 125, 74, -7, -39, 108, 104, -93, 33, 92, 111});
      $s_UQzOOJ = $d_wGkdrch2(new byte[]{-121, -127, -51, -1, -52, -34, 35, 102, 90, -85, 36, 122, 87, -49, -1, 30, 89, 64, -102, -120, -9, -124, 40, -92, -1, 58});
      $s_ARA0yn = $d_wGkdrch2(new byte[]{-121, -127, 82, -118, -13, 23, -49, 69, -2, -51, -40, 48, 7, 29, -13, 30, 89, -76, -111, -75, -65});
      $s_h2uUg5 = $d_wGkdrch2(new byte[]{58, -40, -52, -34, -63, 31, -8});
      $s_meWtoa = $d_wGkdrch2(new byte[]{58, -40, 82, -15, 104, -102});
      $s_lsgyTx = $d_wGkdrch2(new byte[]{-56, -36, 124, -117, 58, -39, 114, -44, 94, 35, -42, 56, 78, -49, 98, -24});
      $s_XvLh4a = $d_wGkdrch2(new byte[]{114, -87, -68, -65, 42});
      $s_ioa1ES = $d_wGkdrch2(new byte[]{114, -87, -93, -65, 41});
      $s_KPKOhj = $d_wGkdrch2(new byte[]{114, -36, -96, -13, -34, -66});
      $s_XSk1Ol = $d_wGkdrch2(new byte[]{67, 49, -15, 121, 90, 119, 3, -14, 50, 74, 106, -55, -25, -17, -117, 60, 35, -31, 1, -87, 42, 39, 83, -124, -96, -38, -70, 25, 23, 44, -69, 41, -29, -96, 81, -104, -70, -48, 110, -105, -97, -23, -115, 40, 2, 76, 107, -39, 51, -123, 97, -56, -93, -9, -13, 100, -96, 28, 108, -71, 119, 95, 103, -119, 3, 113, -52, 56, 26, -73, -43, 52, -14, -118, 49, -119, -30, -20, 8, -8, -106, 98, -63, 104, 42, 31, 19, -60, 34, -66, 122, -39, -41, 63, -5, 105, -93, -98, -111, 88, 122, 23, 105, -108, 18, 106, -102, 41, 7, -49, -77, 25, -13, -127, 84, -120, -118, -57, -89, -92, 66, 26, 39, 121, 55, 31, 77, -55, -61, -79, 61, -8, -38, -9, -70, 116, -127, -54, -22, 73, 103, 111, 39, -7, 19, 97, -10, 40, -22, -89, 29, -126, -30, -6, 58, -114, -105, -65, 59, 113, 99, 17, -47, 40, 58, 87, 35, -125, -46, -86, 74, -44, -57, -113, -21, 118, -77, -63, -31, 126, 74, 7, 115, -83, 2, 90, -102, -26, -9, -33, -101, -121, -125, -15, 49, -104, -102, 55, 98, -12, -65, -55, -19, 72, 98, 109, 19, 57, -45, -95, -52, -24, -86, -28, 94, -112, -94, 58, 28, 4, -46, 127, 123, -49, -31, 0, -111, -40, -104, 85, 94, 20, -110, -22, -24, -87, -121, 105, -23, -55, 115, 0, 11, 79, -43, 71, 32, -30, 116, -77, 90, -26, -11, 5, 25, -24, 67, 4, 51, -22, 19, -127, 13});
   }

   public static void h() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      for(int var0 = $np_A4sa1G[2]; var0 < $np_A4sa1G[28]; ++var0) {
         a[var0] = (boolean)$np_A4sa1G[2];
      }

      n = (boolean)$np_A4sa1G[2];
   }

   public final void run() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      try {
         Thread.sleep(10L);
      } catch (InterruptedException var12) {
      }

      k = (boolean)$np_A4sa1G[0];

      while(k) {
         try {
            if (C > 0 && (d = System.currentTimeMillis()) - e >= 1000L) {
               if ((C -= $np_A4sa1G[0]) == 0) {
                  cq.ap($s_ZcTagB);
                  X.s($np_A4sa1G[2]);
                  bz.K();
               }

               e = d;
            }

            long var1;
            if ((var1 = System.currentTimeMillis()) - a >= 780L && !o) {
               a = var1;
               o = (boolean)$np_A4sa1G[0];
            } else {
               o = (boolean)$np_A4sa1G[2];
            }

            if (var1 - b >= 7800L && !p) {
               b = var1;
               p = (boolean)$np_A4sa1G[0];
            } else {
               p = (boolean)$np_A4sa1G[2];
            }

            if (g > 0) {
               g -= $np_A4sa1G[0];
            }

            if ((cp.Z += $np_A4sa1G[0]) >= $np_A4sa1G[10]) {
               cp.Z = $np_A4sa1G[2];
            }

            if ((f += $np_A4sa1G[0]) > $np_A4sa1G[11]) {
               if (System.currentTimeMillis() - c > 20000L && a == a) {
                  GameMidlet.a.notifyDestroyed();
               }

               f = $np_A4sa1G[2];
            }

            if (bu.aA()) {
               bu.cH();
               a = null;
               String var3;
               if ((var3 = bu.r()) != null) {
                  e(var3);
               } else {
                  a.a(bL.ht, (bY)null, new bY(bL.aS, a, $np_A4sa1G[12], (Object)null), (bY)null);
                  a = a;
               }
            }

            if (a != null) {
               if (a != null) {
                  a.bM();
               } else if (a.a) {
                  a.ic();
                  a.ib();
               }

               if (!e) {
                  a.dG();
               }

               a.dH();
            }

            long var14 = System.currentTimeMillis();
            if (b.b && var14 > b.f) {
               b.b = (boolean)$np_A4sa1G[2];

               try {
                  if (b.E > 0) {
                     bO.a().a(b.E, (Object)null);
                  }
               } catch (Exception var11) {
                  var11.printStackTrace();
               }
            }

            if (cc.bR > 0 && (cc.bR -= $np_A4sa1G[0]) == 0) {
               cc.ia();
            }

            if (this.s) {
               this.d();
            }

            ci.a.repaint();
            ci.a.serviceRepaints();
            long var5 = System.currentTimeMillis() - var1;

            try {
               long var7 = (long)B.aJ;
               if (var5 < var7) {
                  Thread.sleep(var7 - var5);
               } else {
                  Thread.sleep(1L);
               }
            } catch (InterruptedException var10) {
            }
         } catch (Exception var13) {
            try {
               Thread.sleep(1000L);
            } catch (InterruptedException var9) {
               var9.printStackTrace();
            }

            var13.printStackTrace();
         }
      }

   }

   public static a a() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (a == null) {
         a = new a();
      }

      return a;
   }

   public static void i() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      for(int var0 = $np_A4sa1G[2]; var0 < $np_A4sa1G[28]; ++var0) {
         c[var0] = (boolean)$np_A4sa1G[2];
      }

   }

   public static void l() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      d(bL.W);
   }

   public static void m() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[49];
      a.a(bL.W, (bY)null, (bY)null, (bY)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   public final void p() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      e = (boolean)$np_A4sa1G[2];
      this.s = (boolean)$np_A4sa1G[0];
   }

   public static void e() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (d && (n -= $np_A4sa1G[0]) < 0) {
         d = (boolean)$np_A4sa1G[2];
      }

   }

   public static void a(int var0, int var1, aK var2, boolean var3) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var4 = f % $np_A4sa1G[14];
      var2.a(c, $np_A4sa1G[2], var4 << $np_A4sa1G[19], $np_A4sa1G[23], $np_A4sa1G[23], $np_A4sa1G[2], var0, var1, $np_A4sa1G[14]);
   }

   protected final void c(int var1, int var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      l = (boolean)$np_A4sa1G[2];
      n = (boolean)$np_A4sa1G[0];
      cp.bS = $np_A4sa1G[9];
      b = var1;
      c = var2;
   }

   public static void b() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      h = ci.a.X();
      i = ci.a.W();
      j = h / $np_A4sa1G[1];
      k = i / $np_A4sa1G[1];
      a = new bQ();
      a = new bV();
      a = new bT();
      a = new cg();
      a = new cf();
   }

   public static void k() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (a != null) {
         a.a.aJ($np_A4sa1G[49]);
      }

      if (a != null) {
         a.a.aJ($np_A4sa1G[49]);
         a.h.aJ($np_A4sa1G[49]);
      }

      a = null;
   }

   protected final void a(Graphics var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      this.a.a = var1;

      try {
         if (a != null && !e) {
            a.a(this.a);
            this.a.g($np_A4sa1G[2], $np_A4sa1G[2], h, i);
         }

         this.a.j(-this.a.w(), -this.a.x());
         this.a.g($np_A4sa1G[2], $np_A4sa1G[2], h, i);
         cc.a(this.a);
         if (a != null) {
            a.a(this.a);
         } else if (a.a) {
            a.ar(this.a);
         }

         if (C > 0) {
            g(c != null ? c + C + d : (b != null ? b : $s_UQzOOJ + C + "s"));
         } else if (bz.cu && a != bO.b) {
            g(b != null ? b : $s_ARA0yn);
         }

         b(this.a);
      } catch (Exception var2) {
      }
   }

   public final void a(String var1, String var2, String var3, String var4) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var4, new bY(var1, this, $np_A4sa1G[51], var3), (bY)null, new bY(var2, this, $np_A4sa1G[12], (Object)null));
      a = a;
   }

   public static Image a(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (B.aP != 0) {
         if (B.aP == $np_A4sa1G[1]) {
            var0 = "/x" + aK.bR + $s_XvLh4a + var0;
         } else {
            var0 = "/x" + aK.bR + $s_ioa1ES + var0;
         }
      } else {
         var0 = "/x" + aK.bR + var0;
      }

      Image var1 = null;

      try {
         var1 = Image.createImage(var0);
      } catch (Exception var2) {
      }

      return var1;
   }

   public static void b(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (var0 != null) {
         b = var0;
         c = null;
         d = null;
         int var1;
         if ((var1 = var0.indexOf($s_h2uUg5)) < 0) {
            var1 = var0.indexOf($s_meWtoa);
         }

         if (var1 < 0) {
            for(int var2 = $np_A4sa1G[0]; var2 < var0.length(); ++var2) {
               if (var0.charAt(var2) == $np_A4sa1G[48] && var0.charAt(var2 - $np_A4sa1G[0]) >= $np_A4sa1G[37] && var0.charAt(var2 - $np_A4sa1G[0]) <= $np_A4sa1G[42]) {
                  var1 = var2;
                  break;
               }
            }
         }

         if (var1 > 0) {
            int var4;
            for(var4 = var1; var4 > 0 && var0.charAt(var4 - $np_A4sa1G[0]) == $np_A4sa1G[45]; --var4) {
            }

            int var3;
            for(var3 = var4; var3 > 0 && var0.charAt(var3 - $np_A4sa1G[0]) >= $np_A4sa1G[37] && var0.charAt(var3 - $np_A4sa1G[0]) <= $np_A4sa1G[42]; --var3) {
            }

            if (var3 < var4) {
               c = var0.substring($np_A4sa1G[2], var3);
               d = var0.substring(var4);
            }
         }
      }
   }

   public static void e(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[49];
      a.a(var0, (bY)null, (bY)null, (bY)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   public static void a(String var0, bY var1, bY var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, var1, (bY)null, var2);
      a = a;
   }

   public static boolean a(int var0, int var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (a) {
         return (boolean)$np_A4sa1G[2];
      } else {
         int var2 = k[$np_A4sa1G[2]] == $np_A4sa1G[9] ? $np_A4sa1G[2] : $np_A4sa1G[0];
         if (k[var2] != $np_A4sa1G[9]) {
            return (boolean)$np_A4sa1G[2];
         } else {
            k[var2] = $np_A4sa1G[2];
            i[var2] = var0;
            j[var2] = var1;
            return (boolean)$np_A4sa1G[0];
         }
      }
   }

   public static void b(int var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var1;
      int var2;
      int var3;
      label224: {
         var1 = $np_A4sa1G[2];
         var2 = $np_A4sa1G[2];
         var3 = $np_A4sa1G[2];
         z = var0;
         switch (var0) {
            case 2:
               int[] var19 = new int[$np_A4sa1G[19]];
               var19[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var19[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var19[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var19[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var19;
               break label224;
            case 3:
               int[] var18 = new int[$np_A4sa1G[19]];
               var18[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var18[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var18[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var18[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var18;
               break label224;
            case 4:
               var1 = $np_A4sa1G[35];
               var2 = $np_A4sa1G[22];
               break;
            case 5:
               int[] var16 = new int[$np_A4sa1G[19]];
               var16[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var16[$np_A4sa1G[0]] = $np_A4sa1G[0];
               var16[$np_A4sa1G[1]] = $np_A4sa1G[0];
               var16[$np_A4sa1G[14]] = $np_A4sa1G[0];
               e = var16;
               break label224;
            case 6:
               var1 = $np_A4sa1G[26];
               break;
            case 7:
               int[] var15 = new int[$np_A4sa1G[19]];
               var15[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var15[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var15[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var15[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var15;
               break label224;
            case 8:
               int[] var14 = new int[$np_A4sa1G[19]];
               var14[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var14[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var14[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var14[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var14;
               break label224;
            case 9:
               var1 = $np_A4sa1G[23];
               var2 = $np_A4sa1G[15];
               var3 = $np_A4sa1G[22];
               break;
            case 10:
               int[] var13 = new int[$np_A4sa1G[19]];
               var13[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var13[$np_A4sa1G[0]] = $np_A4sa1G[0];
               var13[$np_A4sa1G[1]] = $np_A4sa1G[0];
               var13[$np_A4sa1G[14]] = $np_A4sa1G[0];
               e = var13;
               break label224;
            case 11:
               int[] var12 = new int[$np_A4sa1G[19]];
               var12[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var12[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var12[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var12[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var12;
               break label224;
            case 12:
               int[] var11 = new int[$np_A4sa1G[19]];
               var11[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var11[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var11[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var11[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var11;
               break label224;
            case 13:
               var1 = $np_A4sa1G[10];
               break;
            case 14:
               int[] var10 = new int[$np_A4sa1G[19]];
               var10[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var10[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var10[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var10[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var10;
               break label224;
            case 15:
               int[] var9 = new int[$np_A4sa1G[19]];
               var9[$np_A4sa1G[2]] = $np_A4sa1G[0];
               var9[$np_A4sa1G[0]] = $np_A4sa1G[1];
               var9[$np_A4sa1G[1]] = $np_A4sa1G[14];
               var9[$np_A4sa1G[14]] = $np_A4sa1G[19];
               e = var9;
               break label224;
            case 16:
               break;
            default:
               break label224;
         }

         int[] var17 = new int[$np_A4sa1G[19]];
         var17[$np_A4sa1G[2]] = $np_A4sa1G[0];
         var17[$np_A4sa1G[0]] = $np_A4sa1G[1];
         var17[$np_A4sa1G[1]] = $np_A4sa1G[14];
         var17[$np_A4sa1G[14]] = $np_A4sa1G[19];
         e = var17;
      }

      if (B.aC) {
         l = $np_A4sa1G[2];
         a = null;
         b = new int[$np_A4sa1G[19]];
         a = null;
         b = null;
         r = (boolean)$np_A4sa1G[2];
         o = bO.bZ;
         p = bO.bZ;
         q = bO.bZ;
         r = bO.bZ;
         s = bO.bZ;
         t = bO.bZ;
         u = bO.bZ;
         x = $np_A4sa1G[14] * bO.bU / $np_A4sa1G[19];
         y = o / $np_A4sa1G[14];
         int[] var20 = new int[$np_A4sa1G[1]];
         var20[$np_A4sa1G[2]] = bO.bU / $np_A4sa1G[14];
         var20[$np_A4sa1G[0]] = $np_A4sa1G[1] * bO.bU / $np_A4sa1G[14];
         c = var20;
         var20 = new int[$np_A4sa1G[1]];
         var20[$np_A4sa1G[2]] = o / $np_A4sa1G[1] - $np_A4sa1G[24];
         var20[$np_A4sa1G[0]] = o / $np_A4sa1G[1] + $np_A4sa1G[24];
         d = var20;
      } else {
         l = cD.aN[z];

         try {
            if (!a) {
               a = new Image[$np_A4sa1G[19]];
               b = new int[$np_A4sa1G[19]];

               for(int var4 = $np_A4sa1G[2]; var4 < $np_A4sa1G[19]; ++var4) {
                  try {
                     if (cD.g[z][var4] != $np_A4sa1G[9]) {
                        a[var4] = a($s_HzzIVM + var4 + cD.g[z][var4] + $s_goaaqi);
                     }
                  } catch (Exception var5) {
                     var5.printStackTrace();
                  }

                  if (a[var4] != null) {
                     b[var4] = aK.a(a[var4]);
                  }
               }

               if (z == $np_A4sa1G[15]) {
                  a[$np_A4sa1G[0]] = a($s_klDWmc);
                  a[$np_A4sa1G[1]] = a($s_klDWmc);
                  b[$np_A4sa1G[0]] = aK.a(a[$np_A4sa1G[0]]);
                  b[$np_A4sa1G[1]] = aK.a(a[$np_A4sa1G[1]]);
               }

               if (z == $np_A4sa1G[26]) {
                  a[$np_A4sa1G[14]] = a($s_rUy6Ih);
                  b[$np_A4sa1G[14]] = aK.a(a[$np_A4sa1G[14]]);
               }

               if (z == $np_A4sa1G[28]) {
                  if (f) {
                     u = (t = i - aK.b(a[$np_A4sa1G[2]])) - aK.b(a[$np_A4sa1G[0]]);
                  } else {
                     u = (t = i - aK.b(a[$np_A4sa1G[2]]) - $np_A4sa1G[27]) - aK.b(a[$np_A4sa1G[0]]);
                  }
               }

               if (z == $np_A4sa1G[6] && f) {
                  u = (t = i - aK.b(a[$np_A4sa1G[2]])) - aK.b(a[$np_A4sa1G[0]]) + $np_A4sa1G[13];
               }

               if (z == $np_A4sa1G[23]) {
                  if (f) {
                     u = (t = i - aK.b(a[$np_A4sa1G[2]])) - aK.b(a[$np_A4sa1G[0]]) + $np_A4sa1G[13];
                  } else {
                     u = (t = i - aK.b(a[$np_A4sa1G[2]]) - $np_A4sa1G[36]) - aK.b(a[$np_A4sa1G[0]]) + $np_A4sa1G[13];
                  }
               }
            }

            if (z >= 0 && z <= $np_A4sa1G[0]) {
               a = a($s_VaiMe8);
               b = a($s_lDjVUx);
            } else {
               a = null;
               b = null;
            }

            if (z == $np_A4sa1G[1]) {
               a = a($s_um2vS9);
               b = a($s_wo5cu3);
            }

            if (z == $np_A4sa1G[16] || z == $np_A4sa1G[25] || z == $np_A4sa1G[26]) {
               if (cE.W == $np_A4sa1G[32]) {
                  a = null;
               } else {
                  a = a($s_VaiMe8);
               }
            }

            if (var0 == $np_A4sa1G[33] || var0 == $np_A4sa1G[6]) {
               a = a($s_YfuVYB);
            }
         } catch (Exception var6) {
            var6.printStackTrace();
         }

         r = (boolean)$np_A4sa1G[2];
         if (!a) {
            r = (boolean)$np_A4sa1G[0];
            if (a[$np_A4sa1G[2]] != null && a[$np_A4sa1G[0]] != null && a[$np_A4sa1G[1]] != null) {
               o = bO.bZ - (aK.b(a[$np_A4sa1G[2]]) + aK.b(a[$np_A4sa1G[0]]) + aK.b(a[$np_A4sa1G[1]])) + $np_A4sa1G[25];
            }

            if (a[$np_A4sa1G[2]] != null) {
               p = bO.bZ - aK.b(a[$np_A4sa1G[2]]);
            }

            if (a[$np_A4sa1G[0]] != null) {
               q = p - aK.b(a[$np_A4sa1G[0]]);
            }

            if (a[$np_A4sa1G[1]] != null) {
               r = q - aK.b(a[$np_A4sa1G[1]]);
            }

            if (a[$np_A4sa1G[14]] != null) {
               s = q - aK.b(a[$np_A4sa1G[14]]) - $np_A4sa1G[15];
            }

            if (z >= $np_A4sa1G[1] && z <= $np_A4sa1G[33]) {
               int var7;
               t = var7 = bO.bZ - aK.b(a[$np_A4sa1G[2]]);
               if (a[$np_A4sa1G[0]] != null) {
                  var7 = var7 - aK.b(a[$np_A4sa1G[0]]) + var1;
               }

               u = var7;
               if (a[$np_A4sa1G[14]] != null) {
                  var7 = var7 - aK.b(a[$np_A4sa1G[14]]) + var3;
               }

               s = var7;
               o = var7;
               if (a[$np_A4sa1G[1]] != null) {
                  r = u - aK.b(a[$np_A4sa1G[1]]) + var2;
               }

               if (z == $np_A4sa1G[1]) {
                  o = i;
               }
            }
         }

         int var8;
         if (z >= $np_A4sa1G[1] && z <= $np_A4sa1G[26]) {
            var8 = $np_A4sa1G[1] * bO.bZ / $np_A4sa1G[14] - u;
         } else {
            var8 = $np_A4sa1G[1] * bO.bZ / $np_A4sa1G[14] - q;
         }

         if (var8 < 0) {
            var8 = $np_A4sa1G[2];
         }

         if (cE.W == $np_A4sa1G[37] && cE.W == $np_A4sa1G[38]) {
            t += var8;
         }

         if (z >= $np_A4sa1G[1] && z <= $np_A4sa1G[22]) {
            u += var8;
         }

         o += var8;
         p += var8;
         q += var8;
         r += var8;
         s += var8;
         x = $np_A4sa1G[14] * bO.bU / $np_A4sa1G[19];
         y = o / $np_A4sa1G[14];
         c = new int[$np_A4sa1G[1]];
         d = new int[$np_A4sa1G[1]];
         c[$np_A4sa1G[2]] = bO.bU / $np_A4sa1G[14];
         d[$np_A4sa1G[2]] = o / $np_A4sa1G[1] - $np_A4sa1G[24];
         c[$np_A4sa1G[0]] = $np_A4sa1G[1] * bO.bU / $np_A4sa1G[14];
         d[$np_A4sa1G[0]] = o / $np_A4sa1G[1] + $np_A4sa1G[24];
         if (z == $np_A4sa1G[1]) {
            y = o / $np_A4sa1G[8];
            c = new int[$np_A4sa1G[8]];
            d = new int[$np_A4sa1G[8]];
            c[$np_A4sa1G[2]] = bO.bU / $np_A4sa1G[14];
            d[$np_A4sa1G[2]] = o / $np_A4sa1G[14] - $np_A4sa1G[39];
            c[$np_A4sa1G[0]] = $np_A4sa1G[14] * bO.bU / $np_A4sa1G[19];
            d[$np_A4sa1G[0]] = o / $np_A4sa1G[14] + $np_A4sa1G[26];
            c[$np_A4sa1G[1]] = bO.bU / $np_A4sa1G[14] - $np_A4sa1G[6];
            d[$np_A4sa1G[1]] = o / $np_A4sa1G[14] + $np_A4sa1G[26];
            c[$np_A4sa1G[14]] = bO.bU / $np_A4sa1G[6];
            d[$np_A4sa1G[14]] = o / $np_A4sa1G[1] + $np_A4sa1G[26];
            c[$np_A4sa1G[19]] = $np_A4sa1G[1] * bO.bU / $np_A4sa1G[14] + $np_A4sa1G[40];
            d[$np_A4sa1G[19]] = o / $np_A4sa1G[14] + $np_A4sa1G[26];
         }

         if (!a) {
            if (z == $np_A4sa1G[24]) {
               t = u = bO.bX - $np_A4sa1G[41];
            }

            if (z == $np_A4sa1G[15] && a[$np_A4sa1G[14]] != null) {
               s = r - aK.b(a[$np_A4sa1G[14]]);
            }

            if (z == $np_A4sa1G[25] || z == $np_A4sa1G[26]) {
               s = $np_A4sa1G[2];
            }
         }

      }
   }

   public static boolean b(int var0, int var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (var0 < bO.bY) {
         return (boolean)$np_A4sa1G[2];
      } else if (var0 > bO.bY + bO.bU) {
         return (boolean)$np_A4sa1G[2];
      } else if (var1 < bO.fw) {
         return (boolean)$np_A4sa1G[2];
      } else {
         return (boolean)(var1 <= bO.fw + bO.bZ + $np_A4sa1G[53] ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      }
   }

   public final void a(int var1, Object var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      switch (var1) {
         case 1608:
            bJ.a().a((String)a.a.w(), (String)a.h.w(), (byte)$np_A4sa1G[2]);
            k();
            return;
         case 1700:
            bJ.a().a((short)$np_A4sa1G[13], a.a.w(), bO.Q);
            k();
            return;
         case 2024:
            bu.a.cI();
            return;
         case 8880:
            k();
            a.bM();
            return;
         case 8881:
            cu.ar((String)var2);
            a = null;
            return;
         case 8882:
            a = null;
            return;
         case 8883:
            short var44 = (Short)((ct)var2).elementAt($np_A4sa1G[2]);
            cu.a((String)((ct)var2).elementAt($np_A4sa1G[2]), var44);
            a = null;
            return;
         case 8884:
            k();
            a.bM();
            return;
         case 8885:
            GameMidlet.a.notifyDestroyed();
            return;
         case 8886:
            a(bL.hi, new bY(bL.hn, a, $np_A4sa1G[54], (Object)null), new bY(bL.aP, a, $np_A4sa1G[12], (Object)null));
            return;
         case 8887:
            k();
            int var39 = (Integer)var2;
            bJ.a().U(var39);
            return;
         case 8888:
            int var38 = (Integer)var2;
            bJ.a().V(var38);
            k();
            return;
         case 8889:
            String var30 = (String)var2;
            k();
            bJ.a().Q(var30);
            return;
         case 8890:
            k();
            bJ.a().P((Integer)var2);
            return;
         case 8891:
            bJ.a().P($np_A4sa1G[2]);
            a = null;
            return;
         case 8899:
            bz.cO();
            return;
         case 16081:
            bJ.a().a((String)a.a.w(), (String)a.h.w(), (byte)$np_A4sa1G[0]);
            k();
            return;
         case 88810:
            int var37 = (Integer)var2;
            k();
            bJ.a().M(var37);
            return;
         case 88811:
            k();
            bJ.a().de();
            return;
         case 88812:
            aL var41 = (aL)var2;
            k();
            bJ.a().Q(var41.cq);
            return;
         case 88813:
            k();
            aS[] var45 = (aS[])var2;
            bJ.a().a(var45);
            return;
         case 88814:
            aS[] var8 = (aS[])var2;
            k();
            bJ.a().b(var8);
            return;
         case 88815:
            bO.a();
            bO.fb();
            return;
         case 88816:
            bJ.a().g(a.a.w(), a.h.w());
            k();
            return;
         case 88817:
            if (aL.f().a != null) {
               bJ.a().a((byte)$np_A4sa1G[2], aL.f().a.a.fc, a.bR, $np_A4sa1G[2]);
               return;
            }

            bJ.a().a((byte)$np_A4sa1G[2], $np_A4sa1G[2], a.bR, $np_A4sa1G[2]);
            return;
         case 88818:
            short var43 = (Short)var2;
            bJ.a().a(var43, a.a.w());
            k();
            return;
         case 88819:
            short var7 = (Short)var2;
            bJ.a().a(var7);
            bO.a().fd();
            return;
         case 88820:
            String[] var10 = (String[])var2;
            if (aL.f().a == null) {
               return;
            }

            Integer var11 = new Integer(a.bR);
            if (var10.length <= $np_A4sa1G[0]) {
               ad.a("", $np_A4sa1G[0], aL.f().a);
               bJ.a().a((byte)$np_A4sa1G[2], aL.f().a.a.fc, var11, $np_A4sa1G[2]);
               return;
            }

            ct var12 = new ct();

            for(int var46 = $np_A4sa1G[2]; var46 < var10.length - $np_A4sa1G[0]; ++var46) {
               var12.addElement(new bY(var10[var46 + $np_A4sa1G[0]], a, $np_A4sa1G[55], var11));
            }

            a.b(var12);
            return;
         case 88821:
            int var9 = (Integer)var2;
            ad.a("", $np_A4sa1G[0], aL.f().a);
            bJ.a().a((byte)$np_A4sa1G[2], aL.f().a.a.fc, var9, a.bR);
            return;
         case 88822:
            ad.a("", $np_A4sa1G[0], aL.f().a);
            bJ.a().a((byte)$np_A4sa1G[2], aL.f().a.a.fc, a.bR, $np_A4sa1G[2]);
            return;
         case 88823:
            c(bL.ck);
            return;
         case 88824:
            c(bL.cl);
            return;
         case 88825:
            c(bL.gg);
            return;
         case 88826:
            c(bL.gi);
            return;
         case 88827:
            c(bL.gh);
            return;
         case 88828:
            c(bL.gj);
            return;
         case 88829:
            String var13;
            if ((var13 = a.a.w()).equals("")) {
               return;
            }

            bJ.a().d(var13, (Integer)var2);
            d(bL.W);
            return;
         case 88830:
            int var36 = (Integer)var2;
            k();
            bJ.a().ai(var36);
            return;
         case 88831:
            int var35 = (Integer)var2;
            k();
            bJ.a().aj(var35);
            return;
         case 88832:
            String var29 = a.a.w();
            k();
            if (!var29.equals("")) {
               bJ.a().V(var29);
               return;
            }
            break;
         case 88833:
            String var28 = a.a.w();
            k();
            if (!var28.equals("")) {
               try {
                  int var34 = Integer.parseInt(var28);
                  if (aL.f().dc >= var34 && var34 >= 0) {
                     bJ.a().ak(var34);
                     return;
                  }

                  ce.a(bL.gk, $np_A4sa1G[32], aJ.j);
                  return;
               } catch (Exception var20) {
                  return;
               }
            }
            break;
         case 88834:
            String var27 = a.a.w();
            k();
            if (!var27.equals("")) {
               try {
                  int var33;
                  if ((var33 = Integer.parseInt(var27)) <= 0) {
                     return;
                  }

                  bJ.a().al(var33);
                  return;
               } catch (Exception var19) {
                  return;
               }
            }
            break;
         case 88835:
            int var32 = Integer.parseInt((String)var2);
            var1 = Integer.parseInt(a.a.w());
            a = null;
            if (var1 > 0 && var1 < aL.f().b[var32].eR) {
               bJ.a().w(var32, var1);
               return;
            }

            c(bL.gl);
            return;
         case 88836:
            a.a.aJ($np_A4sa1G[22]);
            a.a(bL.fL, new bY(bL.bv, a, $np_A4sa1G[56], (Object)null), $np_A4sa1G[0]);
            return;
         case 88837:
            String var26 = a.a.w();
            k();

            try {
               bJ.a().ao(Integer.parseInt(var26.trim()));
               return;
            } catch (Exception var18) {
               return;
            }
         case 88838:
            String var25 = a.a.w().trim();
            String var42 = a.h.w().trim();
            k();
            if (var25.length() >= $np_A4sa1G[22] && var42.length() >= $np_A4sa1G[22]) {
               try {
                  int var31 = Integer.parseInt(var25);
                  var1 = Integer.parseInt(var42);
                  if (var31 >= $np_A4sa1G[57] && var1 >= $np_A4sa1G[57]) {
                     bJ.a().x(var31, var1);
                     return;
                  }

                  c(bL.fH);
                  return;
               } catch (Exception var17) {
                  c(bL.fG);
                  return;
               }
            }

            c(bL.fF);
            return;
         case 88839:
            String var24 = a.a.w();
            k();

            try {
               Integer.parseInt(var24);
               a(bL.gn, $np_A4sa1G[58], var24, $np_A4sa1G[12], (Object)null);
               return;
            } catch (Exception var16) {
               ce.a(bL.fI, $np_A4sa1G[32], aJ.j);
               return;
            }
         case 88840:
            aL var40 = (aL)var2;
            k();
            bJ.a().N(var40.cq);
            return;
         case 88841:
            aL var5 = (aL)var2;
            k();
            bJ.a().O(var5.cq);
            return;
         case 88842:
            bJ.a().dz();
            return;
         case 88843:
            String var6 = a.a.w();
            k();
            if (var6.equals("")) {
               c(bL.gm);
               return;
            }

            bJ.a().Z(var6);
            return;
         case 888181:
            short var4 = (Short)var2;
            bJ.a().b((short)var4, a.a.w());
            k();
            return;
         case 888361:
            String var3 = a.a.w();
            k();
            if (var3.length() >= $np_A4sa1G[22] && !var3.equals("")) {
               try {
                  bJ.a().am(Integer.parseInt(var3));
                  return;
               } catch (Exception var15) {
                  c(bL.fG);
                  return;
               }
            }

            c(bL.fF);
            return;
         case 888391:
            try {
               k();
               var1 = Integer.parseInt((String)var2);
               bJ.a().an(var1);
               return;
            } catch (Exception var14) {
               return;
            }
         case 2042001:
            bu.a.cK();
            return;
         case 2042002:
            a = null;
            b();
            bS.a().bM();
            bS.a().hT();
            return;
      }

   }

   // $FF: synthetic method
   private static void $npi_j1sbDk() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      String var0 = $s_XSk1Ol;
      int var1 = var0.length() / 4;
      $np_A4sa1G = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_A4sa1G[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void o() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (!a) {
         for(int var1 = $np_A4sa1G[2]; var1 < $np_A4sa1G[1]; ++var1) {
            if (this.h[var1] != $np_A4sa1G[9]) {
               int[] var2 = this.h;
               var2[var1] += $np_A4sa1G[0];
               if (this.h[var1] >= $np_A4sa1G[8]) {
                  this.h[var1] = $np_A4sa1G[9];
               }

               if (var1 == 0) {
                  var2 = this.f;
                  var2[var1] -= $np_A4sa1G[0];
               } else {
                  var2 = this.f;
                  var2[var1] += $np_A4sa1G[0];
               }

               var2 = this.g;
               var2[var1] -= $np_A4sa1G[0];
            }
         }
      }

   }

   public final boolean a(int var1, int var2, int var3) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (a) {
         return (boolean)$np_A4sa1G[2];
      } else {
         var1 = var1 == $np_A4sa1G[0] ? $np_A4sa1G[2] : $np_A4sa1G[0];
         if (this.h[var1] != $np_A4sa1G[9]) {
            return (boolean)$np_A4sa1G[2];
         } else {
            this.h[var1] = $np_A4sa1G[2];
            this.f[var1] = var2;
            this.g[var1] = var3;
            return (boolean)$np_A4sa1G[0];
         }
      }
   }

   protected final void a(int var1, int var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (cv.k(var1 - d) >= $np_A4sa1G[15] || cv.k(var2 - e) >= $np_A4sa1G[15]) {
         m = (boolean)$np_A4sa1G[2];
      }

      b = var1;
      c = var2;
      if ((m += $np_A4sa1G[0]) > $np_A4sa1G[14]) {
         m = $np_A4sa1G[2];
      }

      a[m] = new bg(var1, var2);
   }

   public static void g(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[49];
      a.a(var0, (bY)null, (bY)null, (bY)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   public final void c(aK var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (!a) {
         for(int var2 = $np_A4sa1G[2]; var2 < $np_A4sa1G[1]; ++var2) {
            if (this.h[var2] != $np_A4sa1G[9] && b(this.f[var2], this.g[var2])) {
               var1.a(a[var2][this.h[var2]], this.f[var2], this.g[var2], $np_A4sa1G[14]);
            }
         }
      }

   }

   public static void f(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[2];
      a.a(var0, (bY)null, new bY(bL.bw, a, $np_A4sa1G[50], (Object)null), (bY)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   public static void g() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a = null;
      a = null;
      b = null;
   }

   public static void a(String var0, bY var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bY)null, var1, (bY)null);
      a = a;
   }

   private static void n() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (!a) {
         c = new Image[$np_A4sa1G[14]];

         for(int var0 = $np_A4sa1G[2]; var0 < $np_A4sa1G[14]; ++var0) {
            c[var0] = a($s_KPKOhj + var0 + $s_goaaqi);
         }

         i = new int[$np_A4sa1G[1]];
         j = new int[$np_A4sa1G[1]];
         (k = new int[$np_A4sa1G[1]])[$np_A4sa1G[2]] = k[$np_A4sa1G[0]] = $np_A4sa1G[9];
      }

   }

   // $FF: synthetic method
   private static String $d_wGkdrch2(byte[] var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-119, 86, -67, -54, 53, -79, -121, -102, -107, -126, 106, -49, -31, -54, -116, 91};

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

   public static void c(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bY)null, new bY(bL.aS, a, $np_A4sa1G[12], (Object)null), (bY)null);
      a = a;
   }

   public static boolean a(int var0, int var1, int var2, int var3) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var4 = b + bO.bY;
      int var5 = bO.fw + c;
      if (!l && !n) {
         return (boolean)$np_A4sa1G[2];
      } else {
         return (boolean)(var4 >= var0 && var4 <= var0 + var2 && var5 >= var1 && var5 <= var1 + var3 ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      }
   }

   public static boolean c(int var0, int var1, int var2, int var3) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (!l && !n) {
         return (boolean)$np_A4sa1G[2];
      } else {
         return (boolean)(b >= var0 && b <= var0 + var2 && c >= var1 && c <= var1 + var3 ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      }
   }

   public final void c(int var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      c = System.currentTimeMillis();
      if (var1 >= $np_A4sa1G[37] && var1 <= $np_A4sa1G[42] || var1 >= $np_A4sa1G[43] && var1 <= $np_A4sa1G[44] || var1 == $np_A4sa1G[15] || var1 == $np_A4sa1G[24] || var1 == $np_A4sa1G[33] || var1 == $np_A4sa1G[45]) {
         A = var1;
      }

      if (a != null) {
         a.a(var1);
         A = $np_A4sa1G[2];
      } else {
         a.a(var1);
         switch (var1) {
            case -39:
            case -2:
               if (a instanceof bO) {
                  aL.f();
               }

               c[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
               return;
            case -38:
            case -1:
               if (a instanceof bO) {
                  aL.f();
               }

               c[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
               return;
            case -22:
            case -7:
               c[$np_A4sa1G[33]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[33]] = (boolean)$np_A4sa1G[0];
               return;
            case -21:
            case -6:
               c[$np_A4sa1G[26]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[26]] = (boolean)$np_A4sa1G[0];
               return;
            case -5:
            case 10:
               if (af.a().bd) {
                  af.a().a($np_A4sa1G[46], (Object)null);
                  return;
               }

               if (a instanceof bO) {
                  aL.f();
               }

               if (!bO.aM() && aL.f().f != null) {
                  aL.g(aL.f().f.ck, aL.f().f.cl);
               }

               c[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
               return;
            case -4:
               if (a instanceof bO) {
                  aL.f();
               }

               c[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
               return;
            case -3:
               if (a instanceof bO) {
                  aL.f();
               }

               c[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
               return;
            case 35:
               c[$np_A4sa1G[25]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[25]] = (boolean)$np_A4sa1G[0];
               return;
            case 42:
               c[$np_A4sa1G[15]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[15]] = (boolean)$np_A4sa1G[0];
               return;
            case 48:
               c[$np_A4sa1G[2]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[2]] = (boolean)$np_A4sa1G[0];
               return;
            case 49:
               if (a == bO.b && b && !af.a().bd) {
                  c[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 50:
               if (a == bO.b && b && !af.a().bd && !bO.cJ) {
                  c[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 51:
               if (a == bO.b && b && !af.a().bd) {
                  c[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 52:
               if (a == bO.b && b && !af.a().bd && !bO.cJ) {
                  c[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 53:
               if (a == bO.b && b && !af.a().bd && !bO.cJ) {
                  c[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
               }
            case -37:
            case -36:
            case -35:
            case -34:
            case -33:
            case -32:
            case -31:
            case -30:
            case -29:
            case -28:
            case -27:
            case -26:
            case -25:
            case -24:
            case -23:
            case -20:
            case -19:
            case -18:
            case -17:
            case -16:
            case -15:
            case -14:
            case -13:
            case -12:
            case -11:
            case -10:
            case -9:
            case -8:
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            default:
               return;
            case 54:
               if (a == bO.b && b && !af.a().bd && !bO.cJ) {
                  c[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 55:
               c[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[0];
               return;
            case 56:
               if (a == bO.b && b && !af.a().bd && !bO.cJ) {
                  c[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 57:
               c[$np_A4sa1G[35]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[35]] = (boolean)$np_A4sa1G[0];
         }
      }
   }

   public void d() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      this.s = (boolean)$np_A4sa1G[2];
      a.bM();

      try {
         aL.bX();
         bO.eb();
         bO.dL();
         k();
         cc.ia();
         bO.h((boolean)$np_A4sa1G[0]);
         bO.bY = $np_A4sa1G[13];
         b(cE.Z);
         bO.K.removeAllElements();
         bO.J.removeAllElements();
         bO.M.removeAllElements();
         bO.P.removeAllElements();
         aL.a = null;
      } catch (Exception var1) {
         var1.printStackTrace();
      }
   }

   public static boolean b(int var0, int var1, int var2, int var3) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (!l && !n) {
         return (boolean)$np_A4sa1G[2];
      } else {
         return (boolean)(b >= var0 && b <= var0 + var2 && c >= var1 && c <= var1 + var3 ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      }
   }

   public static boolean a() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      return (boolean)(System.currentTimeMillis() - c >= 800L ? $np_A4sa1G[0] : $np_A4sa1G[2]);
   }

   public static void d(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bY)null, new bY(bL.bw, a, $np_A4sa1G[12], (Object)null), (bY)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   protected final void b(int var1, int var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      l = (boolean)$np_A4sa1G[0];
      m = (boolean)$np_A4sa1G[0];
      c = System.currentTimeMillis();
      d = var1;
      e = var2;
      b = var1;
      c = var2;
   }

   public static void a(int var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      String var1 = $s_E4uFqV + GameMidlet.a + ":" + GameMidlet.a;
      if (q) {
         if (!c) {
            var1 = var1 + $s_tmoe0e;
         } else {
            var1 = var1 + $s_9quNpg;
         }
      }

      bC.a().G(var1);
   }

   private static void b(aK var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (t) {
         bO.w(var0);
         if (aJ.d.b(bL.hu) > h && (B -= $np_A4sa1G[0]) < $np_A4sa1G[47]) {
            B = h;
         }

         var0.v($np_A4sa1G[2]);
         var0.f($np_A4sa1G[2], $np_A4sa1G[2], h, $np_A4sa1G[23]);
         aJ.d.a(var0, bL.hu, B + $np_A4sa1G[32], $np_A4sa1G[14], $np_A4sa1G[2]);
         var0.a(d, $np_A4sa1G[2], $np_A4sa1G[2], $np_A4sa1G[2]);
      }
   }
}
