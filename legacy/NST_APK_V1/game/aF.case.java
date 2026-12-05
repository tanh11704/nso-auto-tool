import javax.microedition.lcdui.Image;

public final class aF {
   public static int a;
   public static int cc;
   public static int ca;
   public static int bR;
   // $FF: synthetic field
   private static String $s_mBgvyY;
   public static int cb;
   public static int E;
   // $FF: synthetic field
   private static int[] $np_pjpXXA;
   // $FF: synthetic field
   private static int $op_FmG1id;

   static {
      $init_km0EBJ();
      $npi_5lHSCi();
      E = $np_pjpXXA[22];
      bR = $np_pjpXXA[23];
      a = $np_pjpXXA[24];
      ca = $np_pjpXXA[25];
      cb = $np_pjpXXA[26];
      cc = $np_pjpXXA[27];
   }

   public static void a(int var0, int var1, int var2, int var3, aL var4) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      var4.u(E);
      var4.f(var0, var1, var2, var3);
      var4.u($np_pjpXXA[4]);
      var4.e(var0 - $np_pjpXXA[5], var1 - $np_pjpXXA[5], var2 + $np_pjpXXA[0], var3 + $np_pjpXXA[0]);
      var4.u($np_pjpXXA[20]);
      var4.e(var0 - $np_pjpXXA[1], var1 - $np_pjpXXA[1], var2 + $np_pjpXXA[1], var3 + $np_pjpXXA[1]);
      var4.u($np_pjpXXA[21]);
      var4.e(var0, var1, var2 - $np_pjpXXA[1], var3 - $np_pjpXXA[1]);
      if (a.f) {
         var4.a(a.b[$np_pjpXXA[4]], var0 - $np_pjpXXA[3], var1 - $np_pjpXXA[0], $np_pjpXXA[18]);
         var4.a(a.b[$np_pjpXXA[4]], $np_pjpXXA[4], $np_pjpXXA[4], a.v, a.w, $np_pjpXXA[5], var0 + var2 + $np_pjpXXA[3], var1 - $np_pjpXXA[0], cE.a);
         var4.a(a.b[$np_pjpXXA[4]], $np_pjpXXA[4], $np_pjpXXA[4], a.v, a.w, $np_pjpXXA[1], var0 - $np_pjpXXA[3], var1 + var3 + $np_pjpXXA[0], cE.cb);
         var4.a(a.b[$np_pjpXXA[4]], $np_pjpXXA[4], $np_pjpXXA[4], a.v, a.w, $np_pjpXXA[0], var0 + var2 + $np_pjpXXA[3], var1 + var3 + $np_pjpXXA[0], cE.cc);
         var4.a(a.b[$np_pjpXXA[1]], var0 + var2 / $np_pjpXXA[5], var1 - $np_pjpXXA[3], cE.E);
      }

   }

   public final void a(aL var1, int var2, int var3, int var4, int var5, String[] var6, Image var7) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      if (var7 == null) {
         a(var2, var3, var4, var5, var1);
         int var8 = var3 + $np_pjpXXA[18] - aK.o.r();

         for(int var9 = $np_pjpXXA[4]; var9 < var6.length; var8 += aK.o.r()) {
            aK.o.a(var1, var6[var9], var2 + var4 / $np_pjpXXA[5], var8, $np_pjpXXA[5]);
            ++var9;
         }
      } else {
         a(var2, var3 - var7.getHeight(), var4, var5 + var7.getHeight(), var1);
         var1.a(var7, var2 + var4 / $np_pjpXXA[5], var3 + var5 / $np_pjpXXA[5] - $np_pjpXXA[3], $np_pjpXXA[19]);
         int var11 = var3 + $np_pjpXXA[18] - aK.o.r();

         for(int var10 = $np_pjpXXA[4]; var10 < var6.length; var11 += aK.o.r()) {
            aK.o.a(var1, var6[var10], var2 + var4 / $np_pjpXXA[5], var11 - var7.getHeight(), $np_pjpXXA[5]);
            ++var10;
         }
      }

   }

   public static void a(aL var0, boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, String var8) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      var0.u($np_pjpXXA[4]);
      if (var1) {
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[11], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2, var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[14], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[15], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[16], var3, $np_pjpXXA[4]);

         for(int var9 = $np_pjpXXA[4]; var9 < (var4 - $np_pjpXXA[16]) / $np_pjpXXA[12]; ++var9) {
            var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[15], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + $np_pjpXXA[12] + var9 * $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         }
      } else {
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[4], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2, var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[17], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[13], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[16], var3, $np_pjpXXA[4]);

         for(int var10 = $np_pjpXXA[4]; var10 < (var4 - $np_pjpXXA[16]) / $np_pjpXXA[12]; ++var10) {
            var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[13], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + $np_pjpXXA[12] + var10 * $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         }
      }

      var0.g(var2 + $np_pjpXXA[0], var3 + $np_pjpXXA[1], var4 - $np_pjpXXA[3], var5 - $np_pjpXXA[3]);
      aK.o.a(var0, var8, var6, var7, $np_pjpXXA[4]);
   }

   // $FF: synthetic method
   private static void $npi_5lHSCi() {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      String var0 = $s_mBgvyY;
      int var1 = var0.length() / 4;
      $np_pjpXXA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_pjpXXA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_dvlHeQ32(byte[] var0) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{90, -23, 24, -82, -40, -24, -104, -19, -10, -78, 34, -120, -51, -67, -72, -96};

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
   private static void $init_km0EBJ() {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      $s_mBgvyY = $d_dvlHeQ32(new byte[]{-12, -58, -21, 96, 76, 49, 107, 109, 22, -33, 18, 88, -68, -84, -26, -86, 36, 22, 27, -81, 124, 97, 59, 28, 70, -17, -62, -106, 76, 124, -42, -12, 84, 102, 75, -32, -84, -111, -53, 23, 118, 121, 58, 63, -124, -114, -2, 14, -124, -74, 10, -49, -36, -63, -74, -2, -90, 79, 125, 45, 44, 28, -76, -39, -76, -122, -85, -117, 12, -15, -85, 100, -42, 31, 82, 43, -4, -20, -90, 122, -28, -42, -37, 14, 60, 98, -49, 3, 122, -24, -106, 77, 101, 7, 47, -66, -16, -60, 11, 95, 46, -61, 89, 14, 54, -93, -26, -67, 92, -79, 30, -127, 68, 118, -8, 76, -33, -50, 24, 127, 102, -113, -94, -59, -121, 121});
   }

   public static void b(int var0, int var1, int var2, int var3, aL var4) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      var4.u($np_pjpXXA[4]);
      var4.e(var0 - $np_pjpXXA[5], var1 - $np_pjpXXA[5], var2 + $np_pjpXXA[0], var3 + $np_pjpXXA[0]);
      var4.u($np_pjpXXA[20]);
      var4.e(var0 - $np_pjpXXA[1], var1 - $np_pjpXXA[1], var2 + $np_pjpXXA[1], var3 + $np_pjpXXA[1]);
      var4.u($np_pjpXXA[21]);
      var4.e(var0, var1, var2 - $np_pjpXXA[1], var3 - $np_pjpXXA[1]);
      if (a.f) {
         var4.a(a.b[$np_pjpXXA[4]], var0 - $np_pjpXXA[3], var1 - $np_pjpXXA[0], $np_pjpXXA[18]);
         var4.a(a.b[$np_pjpXXA[4]], $np_pjpXXA[4], $np_pjpXXA[4], a.v, a.w, $np_pjpXXA[5], var0 + var2 + $np_pjpXXA[3], var1 - $np_pjpXXA[0], cE.a);
         var4.a(a.b[$np_pjpXXA[4]], $np_pjpXXA[4], $np_pjpXXA[4], a.v, a.w, $np_pjpXXA[1], var0 - $np_pjpXXA[3], var1 + var3 + $np_pjpXXA[0], cE.cb);
         var4.a(a.b[$np_pjpXXA[4]], $np_pjpXXA[4], $np_pjpXXA[4], a.v, a.w, $np_pjpXXA[0], var0 + var2 + $np_pjpXXA[3], var1 + var3 + $np_pjpXXA[0], cE.cc);
         var4.a(a.b[$np_pjpXXA[1]], var0 + var2 / $np_pjpXXA[5], var1 - $np_pjpXXA[3], cE.E);
      }

   }

   public static void g(aL var0) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      if (!a.f) {
         var0.u($np_pjpXXA[4]);
         var0.f($np_pjpXXA[4], a.i - cc, a.h, cc + $np_pjpXXA[1]);
         var0.u($np_pjpXXA[10]);
         var0.f($np_pjpXXA[4], a.i - (cc - $np_pjpXXA[1]), a.h, $np_pjpXXA[1]);
      }

   }

   public static void a(aL var0, boolean var1, int var2, int var3, int var4, int var5, int var6, String var7) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      var0.u($np_pjpXXA[4]);
      if (var1) {
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[11], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2, var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[14], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[15], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[16], var3, $np_pjpXXA[4]);

         for(int var8 = $np_pjpXXA[4]; var8 < (var4 - $np_pjpXXA[16]) / $np_pjpXXA[12]; ++var8) {
            var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[15], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + $np_pjpXXA[12] + var8 * $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         }
      } else {
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[4], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2, var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[17], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[13], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + var4 - $np_pjpXXA[16], var3, $np_pjpXXA[4]);

         for(int var9 = $np_pjpXXA[4]; var9 < (var4 - $np_pjpXXA[16]) / $np_pjpXXA[12]; ++var9) {
            var0.a(bP.C, $np_pjpXXA[4], $np_pjpXXA[13], $np_pjpXXA[12], $np_pjpXXA[13], $np_pjpXXA[4], var2 + $np_pjpXXA[12] + var9 * $np_pjpXXA[12], var3, $np_pjpXXA[4]);
         }
      }

      aK.o.a(var0, var7, var5, var6, $np_pjpXXA[4]);
   }

   public static void d(int var0, int var1, int var2, int var3, aL var4) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      var4.u(bR);
      var4.f(var0, var1, var2, var3);
   }

   public static void a(aL var0, bZ var1, bZ var2, bZ var3) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      aK var4 = a.f ? aK.d : aK.o;
      int var5 = a.f ? $np_pjpXXA[0] : $np_pjpXXA[1];
      if (!a.f) {
         if (var1 != null) {
            var4.a(var0, var1.u, $np_pjpXXA[2], a.i - cq.cc + $np_pjpXXA[3] + var5, $np_pjpXXA[4]);
         }

         if (var2 != null) {
            var4.a(var0, var2.u, a.j, a.i - cq.cc + $np_pjpXXA[3] + var5, $np_pjpXXA[5]);
         }

         if (var3 != null) {
            if (var3.R != null) {
               var0.a(var3.R, a.h - $np_pjpXXA[2], a.i - $np_pjpXXA[6], $np_pjpXXA[7]);
               return;
            }

            var4.a(var0, var3.u, a.h - $np_pjpXXA[2], a.i - cq.cc + $np_pjpXXA[3] + var5, $np_pjpXXA[1]);
            return;
         }
      } else {
         if (var1 != null && var4.c(var1.u) > 0) {
            if (var1.cc > 0 && var1.bS > 0) {
               var1.aq(var0);
            } else {
               if (cq.bS == 0) {
                  var0.a(bP.F, $np_pjpXXA[1], a.i - cq.cc + $np_pjpXXA[1], $np_pjpXXA[4]);
               } else {
                  var0.a(bP.E, $np_pjpXXA[1], a.i - cq.cc + $np_pjpXXA[1], $np_pjpXXA[4]);
               }

               var4.a(var0, var1.u, $np_pjpXXA[8], a.i - cq.cc + $np_pjpXXA[3] + var5, $np_pjpXXA[5]);
            }
         }

         if (var2 != null && var4.c(var2.u) > 0) {
            if (var2.cc > 0 && var2.bS > 0) {
               var2.aq(var0);
            } else {
               if (cq.bS == $np_pjpXXA[1]) {
                  var0.a(bP.F, a.j - $np_pjpXXA[8], a.i - cq.cc + $np_pjpXXA[1], $np_pjpXXA[4]);
               } else {
                  var0.a(bP.E, a.j - $np_pjpXXA[8], a.i - cq.cc + $np_pjpXXA[1], $np_pjpXXA[4]);
               }

               var4.a(var0, var2.u, a.j, a.i - cq.cc + $np_pjpXXA[3] + var5, $np_pjpXXA[5]);
            }
         }

         if (var3 != null && var4.c(var3.u) > 0) {
            if (var3.cc > 0 && var3.bS > 0) {
               var3.aq(var0);
               return;
            }

            if (cq.bS == $np_pjpXXA[5]) {
               var0.a(bP.F, a.h - $np_pjpXXA[9], a.i - cq.cc + $np_pjpXXA[1], $np_pjpXXA[4]);
            } else {
               var0.a(bP.E, a.h - $np_pjpXXA[9], a.i - cq.cc + $np_pjpXXA[1], $np_pjpXXA[4]);
            }

            var4.a(var0, var3.u, a.h - $np_pjpXXA[8], a.i - cq.cc + $np_pjpXXA[3] + var5, $np_pjpXXA[5]);
         }
      }

   }

   public static void c(int var0, int var1, int var2, int var3, aL var4) {
      if ($op_FmG1id != $op_FmG1id) {
         int var10000 = $op_FmG1id;
      }

      var4.u(E);
      var4.f(var0, var1, var2, var3);
   }
}
