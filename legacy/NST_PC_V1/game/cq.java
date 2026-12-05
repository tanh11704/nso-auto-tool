public class cq {
   // $FF: synthetic field
   private static String $s_E40R2y;
   // $FF: synthetic field
   private static String $s_5LKDJK;
   // $FF: synthetic field
   private static int[] $np_ngRnVV;
   // $FF: synthetic field
   private static int $op_X6boVm;
   public static int cb;
   public static int bS;
   // $FF: synthetic field
   private static String $s_VNtgtL;
   // $FF: synthetic field
   private static String $s_wEQ0Go;
   public bZ az;
   public bZ ay;
   public static int cc;
   public static int Z;
   public bZ aw;
   public static int ca;

   static {
      $init_DPeEpH();
      $npi_NJurOz();
      Z = $np_ngRnVV[4];
      ca = aK.o.r() + $np_ngRnVV[12];
      cb = $np_ngRnVV[13] * aL.bR;
      cc = $np_ngRnVV[14];
      bS = $np_ngRnVV[5];
   }

   public void a(aL var1) {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      var1.j(-var1.s(), -var1.t());
      var1.g($np_ngRnVV[4], $np_ngRnVV[4], a.h, a.i + $np_ngRnVV[0]);
      aF.g(var1);
      if (ae.a != null) {
         aF.a(var1, (bZ)null, ae.a.a, (bZ)null);
      } else if (ag.a().bb) {
         aF.a(var1, ag.a().b, ag.a().c, ag.a().a);
      } else if (a.a == null && !a.a.a) {
         aF.a(var1, this.ay, this.az, this.aw);
      }

      if (a.a instanceof bP) {
         aK.j.a(var1, $s_VNtgtL + cF.W, cF.ir + $np_ngRnVV[3], cF.is + $np_ngRnVV[3], $np_ngRnVV[4], aK.k);
         aK.j.a(var1, $s_wEQ0Go + cF.Y, cF.ir + $np_ngRnVV[3], cF.is + $np_ngRnVV[10], $np_ngRnVV[4], aK.k);
         aK.j.a(var1, $s_5LKDJK + aM.f().ck + "/" + aM.f().cl, cF.ir + $np_ngRnVV[3], cF.is + $np_ngRnVV[11], $np_ngRnVV[4], aK.k);
      }

   }

   // $FF: synthetic method
   private static void $npi_NJurOz() {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      String var0 = $s_E40R2y;
      int var1 = var0.length() / 4;
      $np_ngRnVV = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_ngRnVV[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static boolean a(bZ var0) {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      if (var0 == null) {
         return (boolean)$np_ngRnVV[4];
      } else if (var0.cc != 0 && var0.bS != 0) {
         return var0.aQ();
      } else {
         if (a.a != null) {
            if (a.a.b != null && a.b(a.h - cb >> $np_ngRnVV[0], a.i - cc - $np_ngRnVV[3], cb, cc + $np_ngRnVV[8])) {
               bS = $np_ngRnVV[0];
               if (var0 == a.a.b && a.m && a.n) {
                  return (boolean)$np_ngRnVV[0];
               }
            }

            if (a.a.aw != null && a.b($np_ngRnVV[4], a.i - cc - $np_ngRnVV[3], cb, cc + $np_ngRnVV[8])) {
               bS = $np_ngRnVV[4];
               if (var0 == a.a.aw && a.m && a.n) {
                  return (boolean)$np_ngRnVV[0];
               }
            }

            if (a.a.a != null && a.b(a.h - cb, a.i - cc - $np_ngRnVV[3], cb, cc + $np_ngRnVV[8])) {
               bS = $np_ngRnVV[9];
               if ((var0 == a.a.a || var0 == ag.a().a) && a.m && a.n) {
                  return (boolean)$np_ngRnVV[0];
               }
            }
         } else {
            if (var0 == a.a.ay && a.b($np_ngRnVV[4], a.i - cc - $np_ngRnVV[3], cb, cc + $np_ngRnVV[8])) {
               bS = $np_ngRnVV[4];
               if (a.m && a.n) {
                  return (boolean)$np_ngRnVV[0];
               }
            }

            if (var0 == a.a.aw && a.b(a.h - cb, a.i - cc - $np_ngRnVV[3], cb, cc + $np_ngRnVV[8])) {
               bS = $np_ngRnVV[9];
               if (a.m && a.n) {
                  return (boolean)$np_ngRnVV[0];
               }
            }

            if ((var0 == a.a.az || ae.a != null) && a.b(a.h - cb >> $np_ngRnVV[0], a.i - cc - $np_ngRnVV[3], cb, cc + $np_ngRnVV[8])) {
               bS = $np_ngRnVV[0];
               if (a.m && a.n) {
                  return (boolean)$np_ngRnVV[0];
               }
            }
         }

         return (boolean)$np_ngRnVV[4];
      }
   }

   public void bN() {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      a.h();
      a.i();
      if (a.a != null) {
         a.a.b();
      }

      a.a = this;
      cj.a.setFullScreenMode((boolean)$np_ngRnVV[0]);
   }

   public void dH() {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

   }

   // $FF: synthetic method
   private static String $d_l5CE4U73(byte[] var0) {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-6, -121, -113, 50, -26, -18, -67, 29, -58, 47, 24, 26, -87, -44, -52, -52};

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

   public void dI() {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      if (a.a[$np_ngRnVV[3]] || a(a.a.az)) {
         a.a[$np_ngRnVV[3]] = (boolean)$np_ngRnVV[4];
         bS = $np_ngRnVV[5];
         a.n = (boolean)$np_ngRnVV[4];
         if (this.az != null) {
            this.az.hY();
         }
      }

      if (a.a[$np_ngRnVV[6]] || a(a.a.ay)) {
         a.a[$np_ngRnVV[6]] = (boolean)$np_ngRnVV[4];
         bS = $np_ngRnVV[5];
         a.n = (boolean)$np_ngRnVV[4];
         if (ag.a().bb) {
            if (ag.a().b != null) {
               ag.a().b.hY();
            }
         } else if (this.ay != null) {
            this.ay.hY();
         }
      }

      if (a.a[$np_ngRnVV[7]] || a(a.a.aw)) {
         a.a[$np_ngRnVV[7]] = (boolean)$np_ngRnVV[4];
         bS = $np_ngRnVV[5];
         a.n = (boolean)$np_ngRnVV[4];
         if (ag.a().bb) {
            if (ag.a().a != null) {
               ag.a().a.hY();
               return;
            }
         } else if (this.aw != null) {
            this.aw.hY();
         }
      }

   }

   public void a(int var1) {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

   }

   public static void c() {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      if (a.f) {
         cc = $np_ngRnVV[1];
      } else {
         cc = $np_ngRnVV[2];
      }
   }

   // $FF: synthetic method
   private static void $init_DPeEpH() {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

      $s_VNtgtL = $d_l5CE4U73(new byte[]{117, -3, 98, -115, -2, -43, 98});
      $s_wEQ0Go = $d_l5CE4U73(new byte[]{119, -6, -103, -115, -2, -25, -66});
      $s_5LKDJK = $d_l5CE4U73(new byte[]{96, -11, 84, -77, 85, -25});
      $s_E40R2y = $d_l5CE4U73(new byte[]{-56, -110, 18, -46, 30, 18, 39, -118, -76, -43, -75, 71, 40, -79, -108, -69, 24, 66, -30, 3, 97, 1, 74, 17, -85, 36, -90, 124, -40, 97, -92, -30, 104, 50, -78, 62, -2, -78, -121, 58, -44, -75, 21, -55, -120, 81, 116, 17, -72, -30, -126, 26, -114, -30, -41, 8, 4, 69, -59, 101, -72, 1, 4, 120, -111, -39});
   }

   public void b() {
      if ($op_X6boVm != $op_X6boVm) {
         int var10000 = $op_X6boVm;
      }

   }
}
