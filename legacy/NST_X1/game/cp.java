public class cp {
   public static int Z;
   // $FF: synthetic field
   private static String $s_iyefIU;
   public static int ca;
   // $FF: synthetic field
   private static String $s_EGNBpg;
   public static int bS;
   public bY ay;
   // $FF: synthetic field
   private static int[] $np_IzBJxX;
   // $FF: synthetic field
   private static String $s_il1Drx;
   // $FF: synthetic field
   private static int $op_a6ovgk;
   // $FF: synthetic field
   private static String $s_WVcAIe;
   public bY aw;
   public static int cc;
   public static int cb;
   public bY az;

   static {
      $init_NhJWlX();
      $npi_9b6npZ();
      Z = $np_IzBJxX[4];
      ca = aJ.o.v() + $np_IzBJxX[12];
      cb = $np_IzBJxX[13] * aK.bR;
      cc = $np_IzBJxX[14];
      bS = $np_IzBJxX[5];
   }

   // $FF: synthetic method
   private static void $npi_9b6npZ() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      String var0 = $s_iyefIU;
      int var1 = var0.length() / 4;
      $np_IzBJxX = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_IzBJxX[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void bM() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      a.h();
      a.i();
      if (a.a != null) {
         a.a.b();
      }

      a.a = this;
      ci.a.setFullScreenMode((boolean)$np_IzBJxX[0]);
   }

   // $FF: synthetic method
   private static String $d_vcaCtPBd(byte[] var0) {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{4, -51, 40, 3, 70, -127, -6, 112, 54, -62, 3, 68, 108, -43, 116, -107};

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

   public void dH() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      if (a.a[$np_IzBJxX[3]] || a(a.a.az)) {
         a.a[$np_IzBJxX[3]] = (boolean)$np_IzBJxX[4];
         bS = $np_IzBJxX[5];
         a.n = (boolean)$np_IzBJxX[4];
         if (this.az != null) {
            this.az.hX();
         }
      }

      if (a.a[$np_IzBJxX[6]] || a(a.a.ay)) {
         a.a[$np_IzBJxX[6]] = (boolean)$np_IzBJxX[4];
         bS = $np_IzBJxX[5];
         a.n = (boolean)$np_IzBJxX[4];
         if (af.a().bd) {
            if (af.a().b != null) {
               af.a().b.hX();
            }
         } else if (this.ay != null) {
            this.ay.hX();
         }
      }

      if (a.a[$np_IzBJxX[7]] || a(a.a.aw)) {
         a.a[$np_IzBJxX[7]] = (boolean)$np_IzBJxX[4];
         bS = $np_IzBJxX[5];
         a.n = (boolean)$np_IzBJxX[4];
         if (af.a().bd) {
            if (af.a().a != null) {
               af.a().a.hX();
               return;
            }
         } else if (this.aw != null) {
            this.aw.hX();
         }
      }

   }

   public void dG() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

   }

   public static boolean a(bY var0) {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      if (var0 == null) {
         return (boolean)$np_IzBJxX[4];
      } else if (var0.cc != 0 && var0.bS != 0) {
         return var0.aR();
      } else {
         if (a.a != null) {
            if (a.a.b != null && a.b(a.h - cb >> $np_IzBJxX[0], a.i - cc - $np_IzBJxX[3], cb, cc + $np_IzBJxX[8])) {
               bS = $np_IzBJxX[0];
               if (var0 == a.a.b && a.m && a.n) {
                  return (boolean)$np_IzBJxX[0];
               }
            }

            if (a.a.aw != null && a.b($np_IzBJxX[4], a.i - cc - $np_IzBJxX[3], cb, cc + $np_IzBJxX[8])) {
               bS = $np_IzBJxX[4];
               if (var0 == a.a.aw && a.m && a.n) {
                  return (boolean)$np_IzBJxX[0];
               }
            }

            if (a.a.a != null && a.b(a.h - cb, a.i - cc - $np_IzBJxX[3], cb, cc + $np_IzBJxX[8])) {
               bS = $np_IzBJxX[9];
               if ((var0 == a.a.a || var0 == af.a().a) && a.m && a.n) {
                  return (boolean)$np_IzBJxX[0];
               }
            }
         } else {
            if (var0 == a.a.ay && a.b($np_IzBJxX[4], a.i - cc - $np_IzBJxX[3], cb, cc + $np_IzBJxX[8])) {
               bS = $np_IzBJxX[4];
               if (a.m && a.n) {
                  return (boolean)$np_IzBJxX[0];
               }
            }

            if (var0 == a.a.aw && a.b(a.h - cb, a.i - cc - $np_IzBJxX[3], cb, cc + $np_IzBJxX[8])) {
               bS = $np_IzBJxX[9];
               if (a.m && a.n) {
                  return (boolean)$np_IzBJxX[0];
               }
            }

            if ((var0 == a.a.az || ad.a != null) && a.b(a.h - cb >> $np_IzBJxX[0], a.i - cc - $np_IzBJxX[3], cb, cc + $np_IzBJxX[8])) {
               bS = $np_IzBJxX[0];
               if (a.m && a.n) {
                  return (boolean)$np_IzBJxX[0];
               }
            }
         }

         return (boolean)$np_IzBJxX[4];
      }
   }

   public void a(aK var1) {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      var1.j(-var1.w(), -var1.x());
      var1.g($np_IzBJxX[4], $np_IzBJxX[4], a.h, a.i + $np_IzBJxX[0]);
      aE.g(var1);
      if (ad.a != null) {
         aE.a(var1, (bY)null, ad.a.a, (bY)null);
      } else if (af.a().bd) {
         aE.a(var1, af.a().b, af.a().c, af.a().a);
      } else if (a.a == null && !a.a.a) {
         aE.a(var1, this.ay, this.az, this.aw);
      }

      if (a.a instanceof bO) {
         aJ.j.a(var1, $s_EGNBpg + cE.W, cE.ir + $np_IzBJxX[3], cE.is + $np_IzBJxX[3], $np_IzBJxX[4], aJ.k);
         aJ.j.a(var1, $s_WVcAIe + cE.Y, cE.ir + $np_IzBJxX[3], cE.is + $np_IzBJxX[10], $np_IzBJxX[4], aJ.k);
         aJ.j.a(var1, $s_il1Drx + aL.f().ck + "/" + aL.f().cl, cE.ir + $np_IzBJxX[3], cE.is + $np_IzBJxX[11], $np_IzBJxX[4], aJ.k);
      }

   }

   public void b() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

   }

   // $FF: synthetic method
   private static void $init_NhJWlX() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      $s_EGNBpg = $d_vcaCtPBd(new byte[]{82, 32, 79, 44, -57, -43, 98});
      $s_WVcAIe = $d_vcaCtPBd(new byte[]{76, 59, 74, 44, -57, -25, -66});
      $s_il1Drx = $d_vcaCtPBd(new byte[]{95, 40, -75, 50, 85, -25});
      $s_iyefIU = $d_vcaCtPBd(new byte[]{7, -61, -1, 21, -25, 58, 97, -105, 26, -97, 67, -41, -128, 8, 67, 53, -41, 19, 15, -62, -104, -85, 118, 66, -123, -20, 86, 88, 112, -40, 115, 94, -89, 99, 95, -31, 7, -102, -63, -57, 122, -1, -29, 109, 32, -24, -93, -85, 119, -77, 111, -67, 119, -54, -111, -11, -86, 15, 51, 113, 16, -72, -45, -12, -111, -39});
   }

   public static void c() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      if (a.f) {
         cc = $np_IzBJxX[1];
      } else {
         cc = $np_IzBJxX[2];
      }
   }

   public void a(int var1) {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

   }
}
