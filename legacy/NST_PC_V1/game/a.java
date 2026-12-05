import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public final class a extends bY implements cb, Runnable {
   private static Image c;
   private static boolean[] b;
   private static int o;
   // $FF: synthetic field
   private static String $s_bb01Hw;
   public static cg a;
   public static boolean a;
   public static long d;
   private static int[] d;
   // $FF: synthetic field
   private static String $s_YfuVYB;
   public static int e;
   private static int[] j;
   private static int[] e;
   private static bh[] a;
   public static int v;
   public static boolean g;
   public static Image[] d;
   public static ci a;
   // $FF: synthetic field
   private static String $s_um2vS9;
   public static int h;
   // $FF: synthetic field
   private static String $s_rUy6Ih;
   private static int[] i;
   private static int[] k;
   // $FF: synthetic field
   private static String $s_UQzOOJ;
   public static boolean m;
   private static boolean r;
   private static long a;
   public static Image[] b;
   public static boolean d;
   // $FF: synthetic field
   private static String $s_ioa1ES;
   private static String d;
   public static int w;
   // $FF: synthetic field
   private static String $s_ufvPiV;
   public static boolean n;
   public static boolean t;
   public static int j;
   private static Image a;
   // $FF: synthetic field
   private static String $s_E4uFqV;
   // $FF: synthetic field
   private static String $s_klDWmc;
   public static a a;
   public static volatile int D;
   private static Image[][] a;
   private int[] h;
   private static String c;
   private static Image b;
   public static cq a;
   // $FF: synthetic field
   private static String $s_wo5cu3;
   // $FF: synthetic field
   private static String $s_sw3e5E;
   private static boolean q;
   public static int i;
   private static bQ a;
   private static int m;
   public static boolean f;
   private static int s;
   public static int n;
   public static boolean p;
   public static boolean h;
   public static ck a;
   // $FF: synthetic field
   private static String $s_cCO0QG;
   private static int B;
   public static int k;
   // $FF: synthetic field
   private static String $s_ARA0yn;
   // $FF: synthetic field
   private static String $s_5ZW2BN;
   public static ca a;
   public static boolean[] a;
   // $FF: synthetic field
   private static String $s_tmoe0e;
   // $FF: synthetic field
   private static String $s_meWtoa;
   private static int l;
   // $FF: synthetic field
   private static String $s_d6KA4S;
   public static Image d;
   private int[] f;
   public static boolean[] c;
   public static boolean e;
   public static int b;
   public static boolean c;
   public static long e;
   private static boolean k;
   // $FF: synthetic field
   private static String $s_nSj8Xk;
   private static long c;
   public static int f;
   public static String b;
   private static long b;
   public static boolean o;
   // $FF: synthetic field
   private static int[] $np_A4sa1G;
   // $FF: synthetic field
   private static String $s_HzzIVM;
   // $FF: synthetic field
   private static String $s_goaaqi;
   private static int p;
   private static int[] b;
   private static int x;
   // $FF: synthetic field
   private static String $s_lDjVUx;
   private static int t;
   public static int g;
   // $FF: synthetic field
   private static String $s_lsgyTx;
   public static bJ a;
   public static bU a;
   // $FF: synthetic field
   private static String $s_XvLh4a;
   public static int c;
   // $FF: synthetic field
   private static String $s_VaiMe8;
   private static int u;
   public static int A;
   public static aF a;
   // $FF: synthetic field
   private static int $op_uWqHxk;
   private static int q;
   // $FF: synthetic field
   private static String $s_9quNpg;
   public static ch a;
   // $FF: synthetic field
   private static String $s_h2uUg5;
   // $FF: synthetic field
   private static String $s_EctQQK;
   public static int C;
   public static boolean i;
   public static Image e;
   private boolean s;
   public static bW a;
   public static int d;
   // $FF: synthetic field
   private static String $s_XSk1Ol;
   public static boolean u;
   private static Image[] c;
   public static int z;
   private int[] g;
   public static boolean l;
   private static int y;
   // $FF: synthetic field
   private static String $s_KPKOhj;
   private static Image[] a;
   public static boolean j;
   private static int r;
   // $FF: synthetic field
   private static String $s_ZcTagB;
   private static int[] c;
   public static bR a;
   private aL a = new aL();
   public static boolean b;

   public a() {
      cj.a.setFullScreenMode((boolean)$np_A4sa1G[0]);
      cj.a.a(this);
      h = cj.a.T();
      i = cj.a.S();
      j = h / $np_A4sa1G[1];
      k = i / $np_A4sa1G[1];
      q = (boolean)(System.getProperty($s_EctQQK).indexOf($s_nSj8Xk) == 0 ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      if (cj.a.hasPointerEvents()) {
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

      a = new ck();
      if (i <= $np_A4sa1G[5]) {
         aF.cc = $np_A4sa1G[6];
         cq.cc = $np_A4sa1G[7];
      }

      a = new bJ();
      a = this;
      System.gc();
      a = new aF();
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
      bM.at($np_A4sa1G[2]);
      cF.iG();
      c = a($s_d6KA4S);
      if (f) {
         for(int var3 = $np_A4sa1G[2]; var3 < $np_A4sa1G[1]; ++var3) {
            b[var3] = a($s_bb01Hw + var3 + $s_goaaqi);
         }

         v = aL.a(b[$np_A4sa1G[2]]);
         w = aL.b(b[$np_A4sa1G[2]]);
         aL.a(b[$np_A4sa1G[0]]);
         aL.b(b[$np_A4sa1G[0]]);
      } else if (bG.f($s_ufvPiV) == $np_A4sa1G[0]) {
         a = (boolean)$np_A4sa1G[0];
      }

      aJ.bT();
      if (cj.a.hasPointerEvents()) {
         new cu();
      }

      cq.c();
      a = new bQ();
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
      a = new bh[$np_A4sa1G[19]];
      a = new ci();
      new cu();
      m = $np_A4sa1G[2];
      b = new Image[$np_A4sa1G[1]];
      z = $np_A4sa1G[9];
      c = 0L;
      new cu();
      t = (boolean)$np_A4sa1G[2];
      u = (boolean)$np_A4sa1G[2];
      B = h;
   }

   public static boolean a() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      return (boolean)(System.currentTimeMillis() - c >= 800L ? $np_A4sa1G[0] : $np_A4sa1G[2]);
   }

   public final void a(String var1, String var2, short var3, String var4, String var5) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      cu var6;
      (var6 = new cu()).addElement(var3);
      var6.addElement(var4);
      a.a(var5, new bZ(var1, this, $np_A4sa1G[52], var6), (bZ)null, new bZ(var2, this, $np_A4sa1G[12], (Object)null));
      a = a;
   }

   public final void c(aL var1) {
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

   public static void a(String var0, int var1, Object var2, int var3, Object var4) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      $s_lsgyTx.concat(String.valueOf(var3));
      a.a(var0, new bZ(bM.aC, a, var1, var2), new bZ("", a, var1, var2), new bZ(bM.aP, a, var3, var4));
      a = a;
   }

   public static boolean a(int var0, int var1, int var2, int var3, cl var4) {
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

   private static void b(aL var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (t) {
         bP.w(var0);
         if (aK.d.c(bM.hu) > h && (B -= $np_A4sa1G[0]) < $np_A4sa1G[47]) {
            B = h;
         }

         var0.u($np_A4sa1G[2]);
         var0.f($np_A4sa1G[2], $np_A4sa1G[2], h, $np_A4sa1G[23]);
         aK.d.a(var0, bM.hu, B + $np_A4sa1G[32], $np_A4sa1G[14], $np_A4sa1G[2]);
         var0.a(d, $np_A4sa1G[2], $np_A4sa1G[2], $np_A4sa1G[2]);
      }
   }

   public static void d(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bZ)null, new bZ(bM.bw, a, $np_A4sa1G[12], (Object)null), (bZ)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   public static void l() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      d(bM.W);
   }

   public static void a(int var0, int var1, aL var2, boolean var3) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var4 = f % $np_A4sa1G[14];
      var2.a(c, $np_A4sa1G[2], var4 << $np_A4sa1G[19], $np_A4sa1G[23], $np_A4sa1G[23], $np_A4sa1G[2], var0, var1, $np_A4sa1G[14]);
   }

   public final void p() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      e = (boolean)$np_A4sa1G[2];
      this.s = (boolean)$np_A4sa1G[0];
   }

   public static boolean a(int var0, int var1, int var2, int var3) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var4 = b + bP.bY;
      int var5 = bP.fw + c;
      if (!l && !n) {
         return (boolean)$np_A4sa1G[2];
      } else {
         return (boolean)(var4 >= var0 && var4 <= var0 + var2 && var5 >= var1 && var5 <= var1 + var3 ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      }
   }

   public final void a(int var1, Object var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      switch (var1) {
         case 1608:
            bK.a().a((String)a.a.w(), (String)a.h.w(), (byte)$np_A4sa1G[2]);
            k();
            return;
         case 1700:
            bK.a().a((short)$np_A4sa1G[13], a.a.w(), bP.Q);
            k();
            return;
         case 2024:
            bv.a.cJ();
            return;
         case 8880:
            k();
            a.bN();
            return;
         case 8881:
            cv.ar((String)var2);
            a = null;
            return;
         case 8882:
            a = null;
            return;
         case 8883:
            short var44 = (Short)((cu)var2).elementAt($np_A4sa1G[2]);
            cv.a((String)((cu)var2).elementAt($np_A4sa1G[2]), var44);
            a = null;
            return;
         case 8884:
            k();
            a.bN();
            return;
         case 8885:
            GameMidlet.a.notifyDestroyed();
            return;
         case 8886:
            a(bM.hi, new bZ(bM.hn, a, $np_A4sa1G[54], (Object)null), new bZ(bM.aP, a, $np_A4sa1G[12], (Object)null));
            return;
         case 8887:
            k();
            int var39 = (Integer)var2;
            bK.a().T(var39);
            return;
         case 8888:
            int var38 = (Integer)var2;
            bK.a().U(var38);
            k();
            return;
         case 8889:
            String var30 = (String)var2;
            k();
            bK.a().Q(var30);
            return;
         case 8890:
            k();
            bK.a().O((Integer)var2);
            return;
         case 8891:
            bK.a().O($np_A4sa1G[2]);
            a = null;
            return;
         case 8899:
            bA.cP();
            return;
         case 16081:
            bK.a().a((String)a.a.w(), (String)a.h.w(), (byte)$np_A4sa1G[0]);
            k();
            return;
         case 88810:
            int var37 = (Integer)var2;
            k();
            bK.a().L(var37);
            return;
         case 88811:
            k();
            bK.a().df();
            return;
         case 88812:
            aM var41 = (aM)var2;
            k();
            bK.a().P(var41.cq);
            return;
         case 88813:
            k();
            aT[] var45 = (aT[])var2;
            bK.a().a(var45);
            return;
         case 88814:
            aT[] var8 = (aT[])var2;
            k();
            bK.a().b(var8);
            return;
         case 88815:
            bP.a();
            bP.fc();
            return;
         case 88816:
            bK.a().g(a.a.w(), a.h.w());
            k();
            return;
         case 88817:
            if (aM.f().a != null) {
               bK.a().a((byte)$np_A4sa1G[2], aM.f().a.a.fc, a.bR, $np_A4sa1G[2]);
               return;
            }

            bK.a().a((byte)$np_A4sa1G[2], $np_A4sa1G[2], a.bR, $np_A4sa1G[2]);
            return;
         case 88818:
            short var43 = (Short)var2;
            bK.a().a(var43, a.a.w());
            k();
            return;
         case 88819:
            short var7 = (Short)var2;
            bK.a().a(var7);
            bP.a().fe();
            return;
         case 88820:
            String[] var10 = (String[])var2;
            if (aM.f().a == null) {
               return;
            }

            Integer var11 = new Integer(a.bR);
            if (var10.length <= $np_A4sa1G[0]) {
               ae.a("", $np_A4sa1G[0], aM.f().a);
               bK.a().a((byte)$np_A4sa1G[2], aM.f().a.a.fc, var11, $np_A4sa1G[2]);
               return;
            }

            cu var12 = new cu();

            for(int var46 = $np_A4sa1G[2]; var46 < var10.length - $np_A4sa1G[0]; ++var46) {
               var12.addElement(new bZ(var10[var46 + $np_A4sa1G[0]], a, $np_A4sa1G[55], var11));
            }

            a.b(var12);
            return;
         case 88821:
            int var9 = (Integer)var2;
            ae.a("", $np_A4sa1G[0], aM.f().a);
            bK.a().a((byte)$np_A4sa1G[2], aM.f().a.a.fc, var9, a.bR);
            return;
         case 88822:
            ae.a("", $np_A4sa1G[0], aM.f().a);
            bK.a().a((byte)$np_A4sa1G[2], aM.f().a.a.fc, a.bR, $np_A4sa1G[2]);
            return;
         case 88823:
            c(bM.ck);
            return;
         case 88824:
            c(bM.cl);
            return;
         case 88825:
            c(bM.gg);
            return;
         case 88826:
            c(bM.gi);
            return;
         case 88827:
            c(bM.gh);
            return;
         case 88828:
            c(bM.gj);
            return;
         case 88829:
            String var13;
            if ((var13 = a.a.w()).equals("")) {
               return;
            }

            bK.a().e(var13, (Integer)var2);
            d(bM.W);
            return;
         case 88830:
            int var36 = (Integer)var2;
            k();
            bK.a().ah(var36);
            return;
         case 88831:
            int var35 = (Integer)var2;
            k();
            bK.a().ai(var35);
            return;
         case 88832:
            String var29 = a.a.w();
            k();
            if (!var29.equals("")) {
               bK.a().V(var29);
               return;
            }
            break;
         case 88833:
            String var28 = a.a.w();
            k();
            if (!var28.equals("")) {
               try {
                  int var34 = Integer.parseInt(var28);
                  if (aM.f().dc >= var34 && var34 >= 0) {
                     bK.a().aj(var34);
                     return;
                  }

                  cf.a(bM.gk, $np_A4sa1G[32], aK.j);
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

                  bK.a().ak(var33);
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
            if (var1 > 0 && var1 < aM.f().b[var32].eR) {
               bK.a().w(var32, var1);
               return;
            }

            c(bM.gl);
            return;
         case 88836:
            a.a.aI($np_A4sa1G[22]);
            a.a(bM.fL, new bZ(bM.bv, a, $np_A4sa1G[56], (Object)null), $np_A4sa1G[0]);
            return;
         case 88837:
            String var26 = a.a.w();
            k();

            try {
               bK.a().an(Integer.parseInt(var26.trim()));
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
                     bK.a().x(var31, var1);
                     return;
                  }

                  c(bM.fH);
                  return;
               } catch (Exception var17) {
                  c(bM.fG);
                  return;
               }
            }

            c(bM.fF);
            return;
         case 88839:
            String var24 = a.a.w();
            k();

            try {
               Integer.parseInt(var24);
               a(bM.gn, $np_A4sa1G[58], var24, $np_A4sa1G[12], (Object)null);
               return;
            } catch (Exception var16) {
               cf.a(bM.fI, $np_A4sa1G[32], aK.j);
               return;
            }
         case 88840:
            aM var40 = (aM)var2;
            k();
            bK.a().M(var40.cq);
            return;
         case 88841:
            aM var5 = (aM)var2;
            k();
            bK.a().N(var5.cq);
            return;
         case 88842:
            bK.a().dA();
            return;
         case 88843:
            String var6 = a.a.w();
            k();
            if (var6.equals("")) {
               c(bM.gm);
               return;
            }

            bK.a().Z(var6);
            return;
         case 888181:
            short var4 = (Short)var2;
            bK.a().b((short)var4, a.a.w());
            k();
            return;
         case 888361:
            String var3 = a.a.w();
            k();
            if (var3.length() >= $np_A4sa1G[22] && !var3.equals("")) {
               try {
                  bK.a().al(Integer.parseInt(var3));
                  return;
               } catch (Exception var15) {
                  c(bM.fG);
                  return;
               }
            }

            c(bM.fF);
            return;
         case 888391:
            try {
               k();
               var1 = Integer.parseInt((String)var2);
               bK.a().am(var1);
               return;
            } catch (Exception var14) {
               return;
            }
         case 2042001:
            bv.a.cL();
            return;
         case 2042002:
            a = null;
            b();
            bT.a().bN();
            bT.a().hU();
            return;
      }

   }

   public static void g() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a = null;
      a = null;
      b = null;
   }

   public static void b() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      h = cj.a.T();
      i = cj.a.S();
      j = h / $np_A4sa1G[1];
      k = i / $np_A4sa1G[1];
      a = new bR();
      a = new bW();
      a = new bU();
      a = new ch();
      a = new cg();
   }

   public static void a(String var0, int var1, Object var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bZ)null, new bZ(bM.aS, a, var1, (Object)null, h / $np_A4sa1G[1] - $np_A4sa1G[39], i - $np_A4sa1G[41]), (bZ)null);
      a = a;
   }

   public static void i() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      for(int var0 = $np_A4sa1G[2]; var0 < $np_A4sa1G[28]; ++var0) {
         c[var0] = (boolean)$np_A4sa1G[2];
      }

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

   public static void f(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[2];
      a.a(var0, (bZ)null, new bZ(bM.bw, a, $np_A4sa1G[50], (Object)null), (bZ)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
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

   public static void a(String var0, bZ var1, bZ var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, var1, (bZ)null, var2);
      a = a;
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
                  cr.ap($s_ZcTagB);
                  Z.s($np_A4sa1G[2]);
                  bA.J();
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

            if ((cq.Z += $np_A4sa1G[0]) >= $np_A4sa1G[10]) {
               cq.Z = $np_A4sa1G[2];
            }

            if ((f += $np_A4sa1G[0]) > $np_A4sa1G[11]) {
               if (System.currentTimeMillis() - c > 20000L && a == a) {
                  GameMidlet.a.notifyDestroyed();
               }

               f = $np_A4sa1G[2];
            }

            if (bv.az()) {
               bv.cI();
               a = null;
               String var3;
               if ((var3 = bv.r()) != null) {
                  e(var3);
               } else {
                  a.a(bM.ht, (bZ)null, new bZ(bM.aS, a, $np_A4sa1G[12], (Object)null), (bZ)null);
                  a = a;
               }
            }

            if (a != null) {
               if (a != null) {
                  a.bN();
               } else if (a.a) {
                  a.id();
                  a.ic();
               }

               if (!e) {
                  a.dH();
               }

               a.dI();
            }

            long var14 = System.currentTimeMillis();
            if (b.b && var14 > b.f) {
               b.b = (boolean)$np_A4sa1G[2];

               try {
                  if (b.E > 0) {
                     bP.a().a(b.E, (Object)null);
                  }
               } catch (Exception var11) {
                  var11.printStackTrace();
               }
            }

            if (cd.bR > 0 && (cd.bR -= $np_A4sa1G[0]) == 0) {
               cd.ib();
            }

            if (this.s) {
               this.d();
            }

            cj.a.repaint();
            cj.a.serviceRepaints();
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

   public static void j() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      b = null;
      c = null;
      d = null;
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

   public static void e() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (d && (n -= $np_A4sa1G[0]) < 0) {
         d = (boolean)$np_A4sa1G[2];
      }

   }

   public static void m() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[49];
      a.a(bM.W, (bZ)null, (bZ)null, (bZ)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   // $FF: synthetic method
   private static void $init_W5gIAW() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      $s_EctQQK = $d_wGkdrch2(new byte[]{114, -56, -30, 116, -48, -108, 82, -115, 15, -35, -19, 14, 35, -64, -55, -27, -99, 29, 30, -92, -26, 49, 103});
      $s_nSj8Xk = $d_wGkdrch2(new byte[]{111, -24, -52, 60, -10});
      $s_5ZW2BN = $d_wGkdrch2(new byte[]{48, -52, 46, 70, -34, -85});
      $s_goaaqi = $d_wGkdrch2(new byte[]{51, -57, -17, 65, -101, 59});
      $s_d6KA4S = $d_wGkdrch2(new byte[]{48, -68, 46, 64, -105, -125, 100, -113, 15, 120});
      $s_bb01Hw = $d_wGkdrch2(new byte[]{48, -49, -27, -119, -61, -105, -125, 102});
      $s_ufvPiV = $d_wGkdrch2(new byte[]{117, -58, -106, -95, -45, -112, 102, -116, 52, -41, 0, -12});
      $s_E4uFqV = $d_wGkdrch2(new byte[]{76, -58, -30, 77, -34, -121, -88, -73, 74, -89, 71});
      $s_tmoe0e = $d_wGkdrch2(new byte[]{4, -56, -17, 118, -34, -127, 92, -123, 62, -47, -93, 23, -26, -54, -52, -76, 52});
      $s_9quNpg = $d_wGkdrch2(new byte[]{4, -45, -28, 112, -38, -106, 93, -13, 52, -42, -37, 93, -3, -58, 48, -31, -75, 35});
      $s_ZcTagB = $d_wGkdrch2(new byte[]{100, -29, -56, -91, -76, -84, -106, -113, 52, -43, -25, 12, -32, -55, -52, -38, -46, -41, -47, 20, -49, 49, -58, -30, 96, -18, 61, -41, 22, 18, -57, -121, -19, 112, 51, -106, 121, 120, 69, -128});
      $s_HzzIVM = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -61, -102, 83, -128});
      $s_klDWmc = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -61, -102, -90, -67, 73, -38, -46, 7, 40, 68});
      $s_rUy6Ih = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -61, -102, -93, -67, 73, -38, -46, 7, -78, 33});
      $s_VaiMe8 = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -36, -97, -90, -74, 11, -40, -43, 86, 71});
      $s_lDjVUx = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -20, -124, 100, -76, 73, -38, -46, 7, 3, -102});
      $s_um2vS9 = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -36, -97, -95, -74, 11, -40, -43, 109, -56});
      $s_wo5cu3 = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -20, -124, 100, -75, 73, -38, -46, 7, 27, 27});
      $s_YfuVYB = $d_wGkdrch2(new byte[]{48, -47, -26, -119, -36, -97, -96, -74, 11, -40, -43, -123, 73});
      $s_sw3e5E = $d_wGkdrch2(new byte[]{77, -63, -108, 71, 117, -114});
      $s_cCO0QG = $d_wGkdrch2(new byte[]{115, -62, -107, -120, -62, -99, 81, -120, 10, -45, 92, 111});
      $s_UQzOOJ = $d_wGkdrch2(new byte[]{-99, -89, 69, 101, -41, -102, -106, -10, 51, 85, 38, -51, -31, -112, -55, 101, 87, 64, 24, 74, -36, -64, 61, 52, -1, 58});
      $s_ARA0yn = $d_wGkdrch2(new byte[]{-99, -89, -32, 72, -40, -45, 50, -43, -33, 55, -46, 7, 17, -62, -51, 101, 87, 84, 97, -75, -65});
      $s_h2uUg5 = $d_wGkdrch2(new byte[]{120, -56, 66, 4, -22, 31, -8});
      $s_meWtoa = $d_wGkdrch2(new byte[]{120, -56, -32, 115, 104, -102});
      $s_lsgyTx = $d_wGkdrch2(new byte[]{70, -52, -110, 73, -127, -99, 103, 68, 63, -35, -48, 15, -24, -112, 98, -24});
      $s_XvLh4a = $d_wGkdrch2(new byte[]{48, -65, -46, -65, 42});
      $s_ioa1ES = $d_wGkdrch2(new byte[]{48, -65, -45, -65, 41});
      $s_KPKOhj = $d_wGkdrch2(new byte[]{48, -52, 46, 113, -34, -66});
      $s_XSk1Ol = $d_wGkdrch2(new byte[]{-63, 55, 1, -5, 97, -13, -10, 98, -101, -86, 124, 96, 113, -80, -91, -121, 97, -25, -15, 43, -111, -93, -90, 20, -115, 58, -84, -80, -127, 113, -107, 20, 97, -128, -95, 26, -127, 84, -109, -121, -66, 11, -103, 127, -20, -111, 69, -28, -79, -117, -111, 74, 8, 19, 6, -12, -51, -28, 94, 16, -31, 0, 81, -76, -127, 119, 66, -70, 33, 51, 56, -92, 91, 106, 53, 32, 12, 49, 34, 75, -116, 102, 49, -22, 17, -5, -26, 84, -117, 70, 108, 112, 65, -32, -43, 84, 33, -110, 97, -38, 65, -109, -100, 4, -69, -118, 108, -128, -111, -112, -115, 36, 113, -121, -38, 10, -79, 67, 74, 52, -21, -6, 35, -48, -95, 64, 71, -12, 65, -73, 85, 122, -31, 115, 47, -28, -20, 42, -4, -32, -15, 48, 17, -60, -111, 103, 124, -86, -47, 35, -32, 18, 75, 26, 44, 57, 1, -32, 21, -52, -31, 23, 33, -22, 1, -45, -42, -109, 123, 74, 92, 99, 81, -48, -59, 13, 49, -57, 17, -124, 113, -125, -122, -83, -85, -70, -116, -47, 97, -128, -75, -66, 1, -9, -63, 90, -95, -77, -41, -28, -98, 43, -7, 31, -116, -78, 45, 4, 81, -89, 34, 106, -111, 96, -93, -128, 11, -38, 14, 51, 60, 32, 85, -74, -1, -32, 97, 90, 35, -47, -61, -124, 59, 10, -30, 0, 17, 54, -61, 116, -15, 0, -85, 85, 126, -61, -75, -14, 25, 77, 76, 81, 31, 90, 51, -101, -63, 36, 67, 104, -72, -127, 13});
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

         this.a.j(-this.a.s(), -this.a.t());
         this.a.g($np_A4sa1G[2], $np_A4sa1G[2], h, i);
         cd.a(this.a);
         if (a != null) {
            a.a(this.a);
         } else if (a.a) {
            a.ar(this.a);
         }

         if (C > 0) {
            g(c != null ? c + C + d : (b != null ? b : $s_UQzOOJ + C + "s"));
         } else if (bA.cs && a != bP.b) {
            g(b != null ? b : $s_ARA0yn);
         }

         b(this.a);
      } catch (Exception var2) {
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
               if (c[var0] > bP.bU + (aL.a(a) >> $np_A4sa1G[0])) {
                  c[var0] = -(aL.a(a) >> $np_A4sa1G[0]);
               }
            }
         }
      }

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

   protected final void c(int var1, int var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      l = (boolean)$np_A4sa1G[2];
      n = (boolean)$np_A4sa1G[0];
      cq.bS = $np_A4sa1G[9];
      b = var1;
      c = var2;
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

   public static void e(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[49];
      a.a(var0, (bZ)null, (bZ)null, (bZ)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
   }

   public final void a(String var1, String var2, String var3, String var4) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var4, new bZ(var1, this, $np_A4sa1G[51], var3), (bZ)null, new bZ(var2, this, $np_A4sa1G[12], (Object)null));
      a = a;
   }

   public static Image a(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (B.aP != 0) {
         if (B.aP == $np_A4sa1G[1]) {
            var0 = "/x" + aL.bR + $s_XvLh4a + var0;
         } else {
            var0 = "/x" + aL.bR + $s_ioa1ES + var0;
         }
      } else {
         var0 = "/x" + aL.bR + var0;
      }

      Image var1 = null;

      try {
         var1 = Image.createImage(var0);
      } catch (Exception var2) {
      }

      return var1;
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
               if (a instanceof bP) {
                  aM.f();
               }

               c[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
               return;
            case -38:
            case -1:
               if (a instanceof bP) {
                  aM.f();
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
               if (ag.a().bb) {
                  ag.a().a($np_A4sa1G[46], (Object)null);
                  return;
               }

               if (a instanceof bP) {
                  aM.f();
               }

               if (!bP.aL() && aM.f().f != null) {
                  aM.g(aM.f().f.ck, aM.f().f.cl);
               }

               c[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[8]] = (boolean)$np_A4sa1G[0];
               return;
            case -4:
               if (a instanceof bP) {
                  aM.f();
               }

               c[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
               return;
            case -3:
               if (a instanceof bP) {
                  aM.f();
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
               if (a == bP.b && b && !ag.a().bb) {
                  c[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 50:
               if (a == bP.b && b && !ag.a().bb && !bP.cH) {
                  c[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 51:
               if (a == bP.b && b && !ag.a().bb) {
                  c[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 52:
               if (a == bP.b && b && !ag.a().bb && !bP.cH) {
                  c[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 53:
               if (a == bP.b && b && !ag.a().bb && !bP.cH) {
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
               if (a == bP.b && b && !ag.a().bb && !bP.cH) {
                  c[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
                  a[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
               }

               return;
            case 55:
               c[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[0];
               a[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[0];
               return;
            case 56:
               if (a == bP.b && b && !ag.a().bb && !bP.cH) {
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

   protected final void a(int var1, int var2) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (cw.k(var1 - d) >= $np_A4sa1G[15] || cw.k(var2 - e) >= $np_A4sa1G[15]) {
         m = (boolean)$np_A4sa1G[2];
      }

      b = var1;
      c = var2;
      if ((m += $np_A4sa1G[0]) > $np_A4sa1G[14]) {
         m = $np_A4sa1G[2];
      }

      a[m] = new bh(var1, var2);
   }

   public void d() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      this.s = (boolean)$np_A4sa1G[2];
      a.bN();

      try {
         aM.bY();
         bP.ec();
         bP.dM();
         k();
         cd.ib();
         bP.h((boolean)$np_A4sa1G[0]);
         bP.bY = $np_A4sa1G[13];
         b(cF.Z);
         bP.L.removeAllElements();
         bP.K.removeAllElements();
         bP.N.removeAllElements();
         bP.Q.removeAllElements();
         aM.a = null;
      } catch (Exception var1) {
         var1.printStackTrace();
      }
   }

   public static void a(String var0, bZ var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bZ)null, var1, (bZ)null);
      a = a;
   }

   public final void c() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      (new Thread(this)).start();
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

   public static void k() {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (a != null) {
         a.a.aI($np_A4sa1G[49]);
      }

      if (a != null) {
         a.a.aI($np_A4sa1G[49]);
         a.h.aI($np_A4sa1G[49]);
      }

      a = null;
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

      bD.a().G(var1);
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

      if (B.aA) {
         l = $np_A4sa1G[2];
         a = null;
         b = new int[$np_A4sa1G[19]];
         a = null;
         b = null;
         r = (boolean)$np_A4sa1G[2];
         o = bP.bZ;
         p = bP.bZ;
         q = bP.bZ;
         r = bP.bZ;
         s = bP.bZ;
         t = bP.bZ;
         u = bP.bZ;
         x = $np_A4sa1G[14] * bP.bU / $np_A4sa1G[19];
         y = o / $np_A4sa1G[14];
         int[] var20 = new int[$np_A4sa1G[1]];
         var20[$np_A4sa1G[2]] = bP.bU / $np_A4sa1G[14];
         var20[$np_A4sa1G[0]] = $np_A4sa1G[1] * bP.bU / $np_A4sa1G[14];
         c = var20;
         var20 = new int[$np_A4sa1G[1]];
         var20[$np_A4sa1G[2]] = o / $np_A4sa1G[1] - $np_A4sa1G[24];
         var20[$np_A4sa1G[0]] = o / $np_A4sa1G[1] + $np_A4sa1G[24];
         d = var20;
      } else {
         l = cE.aN[z];

         try {
            if (!a) {
               a = new Image[$np_A4sa1G[19]];
               b = new int[$np_A4sa1G[19]];

               for(int var4 = $np_A4sa1G[2]; var4 < $np_A4sa1G[19]; ++var4) {
                  try {
                     if (cE.g[z][var4] != $np_A4sa1G[9]) {
                        a[var4] = a($s_HzzIVM + var4 + cE.g[z][var4] + $s_goaaqi);
                     }
                  } catch (Exception var5) {
                     var5.printStackTrace();
                  }

                  if (a[var4] != null) {
                     b[var4] = aL.a(a[var4]);
                  }
               }

               if (z == $np_A4sa1G[15]) {
                  a[$np_A4sa1G[0]] = a($s_klDWmc);
                  a[$np_A4sa1G[1]] = a($s_klDWmc);
                  b[$np_A4sa1G[0]] = aL.a(a[$np_A4sa1G[0]]);
                  b[$np_A4sa1G[1]] = aL.a(a[$np_A4sa1G[1]]);
               }

               if (z == $np_A4sa1G[26]) {
                  a[$np_A4sa1G[14]] = a($s_rUy6Ih);
                  b[$np_A4sa1G[14]] = aL.a(a[$np_A4sa1G[14]]);
               }

               if (z == $np_A4sa1G[28]) {
                  if (f) {
                     u = (t = i - aL.b(a[$np_A4sa1G[2]])) - aL.b(a[$np_A4sa1G[0]]);
                  } else {
                     u = (t = i - aL.b(a[$np_A4sa1G[2]]) - $np_A4sa1G[27]) - aL.b(a[$np_A4sa1G[0]]);
                  }
               }

               if (z == $np_A4sa1G[6] && f) {
                  u = (t = i - aL.b(a[$np_A4sa1G[2]])) - aL.b(a[$np_A4sa1G[0]]) + $np_A4sa1G[13];
               }

               if (z == $np_A4sa1G[23]) {
                  if (f) {
                     u = (t = i - aL.b(a[$np_A4sa1G[2]])) - aL.b(a[$np_A4sa1G[0]]) + $np_A4sa1G[13];
                  } else {
                     u = (t = i - aL.b(a[$np_A4sa1G[2]]) - $np_A4sa1G[36]) - aL.b(a[$np_A4sa1G[0]]) + $np_A4sa1G[13];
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
               if (cF.W == $np_A4sa1G[32]) {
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
               o = bP.bZ - (aL.b(a[$np_A4sa1G[2]]) + aL.b(a[$np_A4sa1G[0]]) + aL.b(a[$np_A4sa1G[1]])) + $np_A4sa1G[25];
            }

            if (a[$np_A4sa1G[2]] != null) {
               p = bP.bZ - aL.b(a[$np_A4sa1G[2]]);
            }

            if (a[$np_A4sa1G[0]] != null) {
               q = p - aL.b(a[$np_A4sa1G[0]]);
            }

            if (a[$np_A4sa1G[1]] != null) {
               r = q - aL.b(a[$np_A4sa1G[1]]);
            }

            if (a[$np_A4sa1G[14]] != null) {
               s = q - aL.b(a[$np_A4sa1G[14]]) - $np_A4sa1G[15];
            }

            if (z >= $np_A4sa1G[1] && z <= $np_A4sa1G[33]) {
               int var7;
               t = var7 = bP.bZ - aL.b(a[$np_A4sa1G[2]]);
               if (a[$np_A4sa1G[0]] != null) {
                  var7 = var7 - aL.b(a[$np_A4sa1G[0]]) + var1;
               }

               u = var7;
               if (a[$np_A4sa1G[14]] != null) {
                  var7 = var7 - aL.b(a[$np_A4sa1G[14]]) + var3;
               }

               s = var7;
               o = var7;
               if (a[$np_A4sa1G[1]] != null) {
                  r = u - aL.b(a[$np_A4sa1G[1]]) + var2;
               }

               if (z == $np_A4sa1G[1]) {
                  o = i;
               }
            }
         }

         int var8;
         if (z >= $np_A4sa1G[1] && z <= $np_A4sa1G[26]) {
            var8 = $np_A4sa1G[1] * bP.bZ / $np_A4sa1G[14] - u;
         } else {
            var8 = $np_A4sa1G[1] * bP.bZ / $np_A4sa1G[14] - q;
         }

         if (var8 < 0) {
            var8 = $np_A4sa1G[2];
         }

         if (cF.W == $np_A4sa1G[37] && cF.W == $np_A4sa1G[38]) {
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
         x = $np_A4sa1G[14] * bP.bU / $np_A4sa1G[19];
         y = o / $np_A4sa1G[14];
         c = new int[$np_A4sa1G[1]];
         d = new int[$np_A4sa1G[1]];
         c[$np_A4sa1G[2]] = bP.bU / $np_A4sa1G[14];
         d[$np_A4sa1G[2]] = o / $np_A4sa1G[1] - $np_A4sa1G[24];
         c[$np_A4sa1G[0]] = $np_A4sa1G[1] * bP.bU / $np_A4sa1G[14];
         d[$np_A4sa1G[0]] = o / $np_A4sa1G[1] + $np_A4sa1G[24];
         if (z == $np_A4sa1G[1]) {
            y = o / $np_A4sa1G[8];
            c = new int[$np_A4sa1G[8]];
            d = new int[$np_A4sa1G[8]];
            c[$np_A4sa1G[2]] = bP.bU / $np_A4sa1G[14];
            d[$np_A4sa1G[2]] = o / $np_A4sa1G[14] - $np_A4sa1G[39];
            c[$np_A4sa1G[0]] = $np_A4sa1G[14] * bP.bU / $np_A4sa1G[19];
            d[$np_A4sa1G[0]] = o / $np_A4sa1G[14] + $np_A4sa1G[26];
            c[$np_A4sa1G[1]] = bP.bU / $np_A4sa1G[14] - $np_A4sa1G[6];
            d[$np_A4sa1G[1]] = o / $np_A4sa1G[14] + $np_A4sa1G[26];
            c[$np_A4sa1G[14]] = bP.bU / $np_A4sa1G[6];
            d[$np_A4sa1G[14]] = o / $np_A4sa1G[1] + $np_A4sa1G[26];
            c[$np_A4sa1G[19]] = $np_A4sa1G[1] * bP.bU / $np_A4sa1G[14] + $np_A4sa1G[40];
            d[$np_A4sa1G[19]] = o / $np_A4sa1G[14] + $np_A4sa1G[26];
         }

         if (!a) {
            if (z == $np_A4sa1G[24]) {
               t = u = bP.bX - $np_A4sa1G[41];
            }

            if (z == $np_A4sa1G[15] && a[$np_A4sa1G[14]] != null) {
               s = r - aL.b(a[$np_A4sa1G[14]]);
            }

            if (z == $np_A4sa1G[25] || z == $np_A4sa1G[26]) {
               s = $np_A4sa1G[2];
            }
         }

      }
   }

   public static void c(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.a(var0, (bZ)null, new bZ(bM.aS, a, $np_A4sa1G[12], (Object)null), (bZ)null);
      a = a;
   }

   public static boolean b(int var0, int var1) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (var0 < bP.bY) {
         return (boolean)$np_A4sa1G[2];
      } else if (var0 > bP.bY + bP.bU) {
         return (boolean)$np_A4sa1G[2];
      } else if (var1 < bP.fw) {
         return (boolean)$np_A4sa1G[2];
      } else {
         return (boolean)(var1 <= bP.fw + bP.bZ + $np_A4sa1G[53] ? $np_A4sa1G[0] : $np_A4sa1G[2]);
      }
   }

   // $FF: synthetic method
   private static String $d_wGkdrch2(byte[] var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{111, -53, -48, -82, 109, -127, 51, 82, 115, 15, -15, -128, -65, -117, -110, 56};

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

   public static void g(String var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      a.bR = $np_A4sa1G[49];
      a.a(var0, (bZ)null, (bZ)null, (bZ)null);
      a = a;
      a.a = (boolean)$np_A4sa1G[0];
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

   public static void a(aL var0) {
      if ($op_uWqHxk != $op_uWqHxk) {
         int var10000 = $op_uWqHxk;
      }

      if (B.aA) {
         var0.u($np_A4sa1G[2]);
         var0.f($np_A4sa1G[2], $np_A4sa1G[2], bP.bU, bP.bZ);
      } else if (B.aP != $np_A4sa1G[0] && B.aP != $np_A4sa1G[1]) {
         if (d) {
            if (f % $np_A4sa1G[15] > $np_A4sa1G[16]) {
               var0.u($np_A4sa1G[17]);
            } else {
               var0.u($np_A4sa1G[2]);
            }

            var0.f($np_A4sa1G[2], $np_A4sa1G[2], bP.bU, bP.bZ);
         } else if (r && !a && a != null) {
            var0.u(l);
            var0.f($np_A4sa1G[2], $np_A4sa1G[2], bP.bU, o);
            if (z >= 0 && z <= $np_A4sa1G[0]) {
               if (a[$np_A4sa1G[2]] != null) {
                  for(int var12 = -((bP.bY >> $np_A4sa1G[0]) % $np_A4sa1G[18]); var12 < bP.bU; var12 += 24) {
                     var0.a(a[$np_A4sa1G[2]], var12, p, $np_A4sa1G[2]);
                  }
               }

               if (a[$np_A4sa1G[0]] != null) {
                  for(int var13 = -((bP.bY >> $np_A4sa1G[1]) % $np_A4sa1G[18]); var13 < bP.bU; var13 += 24) {
                     var0.a(a[$np_A4sa1G[0]], var13, q, $np_A4sa1G[2]);
                  }
               }

               if (a[$np_A4sa1G[14]] != null) {
                  for(int var14 = -((bP.bY >> $np_A4sa1G[19]) % $np_A4sa1G[20]); var14 < bP.bU; var14 += 64) {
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
                  for(int var16 = -((bP.bY >> $np_A4sa1G[14]) % $np_A4sa1G[21]); var16 < bP.bU; var16 += 192) {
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
                     for(int var8 = -((bP.bY >> e[$np_A4sa1G[14]]) % b[$np_A4sa1G[14]]); var8 < bP.bU; var8 += b[$np_A4sa1G[14]]) {
                        var0.a(a[$np_A4sa1G[14]], var8, s, $np_A4sa1G[2]);
                     }
                  }

                  if (a[$np_A4sa1G[1]] != null) {
                     for(int var9 = -((bP.bY >> e[$np_A4sa1G[1]]) % b[$np_A4sa1G[1]]); var9 < bP.bU; var9 += b[$np_A4sa1G[1]]) {
                        var0.a(a[$np_A4sa1G[1]], var9, r, $np_A4sa1G[2]);
                     }
                  }

                  if (a[$np_A4sa1G[0]] != null) {
                     for(int var10 = -((bP.bY >> e[$np_A4sa1G[0]]) % b[$np_A4sa1G[0]]); var10 < bP.bU; var10 += b[$np_A4sa1G[0]]) {
                        var0.a(a[$np_A4sa1G[0]], var10, u, $np_A4sa1G[2]);
                     }
                  }

                  if (a[$np_A4sa1G[2]] != null) {
                     for(int var11 = -((bP.bY >> e[$np_A4sa1G[2]]) % b[$np_A4sa1G[2]]); var11 < bP.bU; var11 += b[$np_A4sa1G[2]]) {
                        var0.a(a[$np_A4sa1G[2]], var11, t, $np_A4sa1G[2]);
                     }

                     return;
                  }
               }
            } else if (z >= $np_A4sa1G[16] && z <= $np_A4sa1G[23]) {
               var0.u(l);
               var0.f($np_A4sa1G[2], $np_A4sa1G[2], bP.bU, bP.bZ);
               if (z != $np_A4sa1G[24] && a[$np_A4sa1G[14]] != null) {
                  for(int var1 = -((bP.bY >> e[$np_A4sa1G[14]]) % b[$np_A4sa1G[14]]); var1 < bP.bU; var1 += b[$np_A4sa1G[14]]) {
                     if (z != $np_A4sa1G[25] && z != $np_A4sa1G[26]) {
                        var0.a(a[$np_A4sa1G[14]], var1, s, $np_A4sa1G[2]);
                     } else {
                        var0.a(a[$np_A4sa1G[14]], var1, bP.bZ - aL.b(a[$np_A4sa1G[14]]), $np_A4sa1G[2]);
                     }
                  }
               }

               if (z != $np_A4sa1G[24] && z != $np_A4sa1G[25] && z != $np_A4sa1G[26] && a[$np_A4sa1G[1]] != null) {
                  if (cF.W == $np_A4sa1G[27]) {
                     var0.a(a[$np_A4sa1G[1]], bP.bU, r, $np_A4sa1G[2]);
                  } else {
                     for(int var2 = -((bP.bY >> e[$np_A4sa1G[1]]) % b[$np_A4sa1G[1]]); var2 < bP.bU; var2 += b[$np_A4sa1G[1]]) {
                        if (z == $np_A4sa1G[28]) {
                           var0.a(a[$np_A4sa1G[1]], var2, r + $np_A4sa1G[26], $np_A4sa1G[2]);
                        } else {
                           var0.a(a[$np_A4sa1G[1]], var2, r, $np_A4sa1G[2]);
                        }
                     }
                  }
               }

               if (z != $np_A4sa1G[25] && z != $np_A4sa1G[26] && a[$np_A4sa1G[0]] != null && cF.W != $np_A4sa1G[29]) {
                  for(int var3 = -((bP.bY >> e[$np_A4sa1G[0]]) % b[$np_A4sa1G[0]]); var3 < bP.bU; var3 += b[$np_A4sa1G[0]]) {
                     var0.a(a[$np_A4sa1G[0]], var3, u, $np_A4sa1G[2]);
                  }
               }

               if (cF.W == $np_A4sa1G[27] || cF.W == $np_A4sa1G[30]) {
                  var0.u($np_A4sa1G[31]);
                  var0.f($np_A4sa1G[2], t + $np_A4sa1G[32], bP.bU, bP.bZ);
               }

               if (a[$np_A4sa1G[2]] != null) {
                  for(int var4 = -((bP.bY >> e[$np_A4sa1G[2]]) % b[$np_A4sa1G[2]]); var4 < bP.bU; var4 += b[$np_A4sa1G[2]]) {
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
            var0.u(l);
            var0.f($np_A4sa1G[2], $np_A4sa1G[2], bP.bU, bP.bZ);
         }
      } else {
         var0.u($np_A4sa1G[2]);
         var0.f($np_A4sa1G[2], $np_A4sa1G[2], bP.bU, bP.bZ);
      }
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
            if (a == bP.b && b && !ag.a().bb) {
               c[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[0]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 50:
            if (a == bP.b && b && !ag.a().bb) {
               c[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[1]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 51:
            if (a == bP.b && b && !ag.a().bb) {
               c[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[14]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 52:
            if (a == bP.b && b && !ag.a().bb) {
               c[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[19]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 53:
            if (a == bP.b && b && !ag.a().bb) {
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
            if (a == bP.b && b && !ag.a().bb) {
               c[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[22]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 55:
            c[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[16]] = (boolean)$np_A4sa1G[0];
            return;
         case 56:
            if (a == bP.b && b && !ag.a().bb) {
               c[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[2];
               b[$np_A4sa1G[24]] = (boolean)$np_A4sa1G[0];
            }

            return;
         case 57:
            c[$np_A4sa1G[35]] = (boolean)$np_A4sa1G[2];
            b[$np_A4sa1G[35]] = (boolean)$np_A4sa1G[0];
      }
   }
}
