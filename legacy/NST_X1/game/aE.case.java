import javax.microedition.lcdui.Image;

public final class aE {
   // $FF: synthetic field
   private static int $op_OkGjpe;
   // $FF: synthetic field
   private static int[] $np_O4WBLn;
   // $FF: synthetic field
   private static String $s_1ZJ7kB;
   public static int E;
   public static int cb;
   public static int a;
   public static int ca;
   public static int cc;
   public static int bR;

   static {
      $init_a4WqU9();
      $npi_7RZuex();
      E = $np_O4WBLn[22];
      bR = $np_O4WBLn[23];
      a = $np_O4WBLn[24];
      ca = $np_O4WBLn[25];
      cb = $np_O4WBLn[26];
      cc = $np_O4WBLn[27];
   }

   public static void d(int var0, int var1, int var2, int var3, aK var4) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      var4.v(bR);
      var4.f(var0, var1, var2, var3);
   }

   public static void a(aK var0, boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, String var8) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      var0.v($np_O4WBLn[4]);
      if (var1) {
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[11], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2, var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[14], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[15], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[16], var3, $np_O4WBLn[4]);

         for(int var9 = $np_O4WBLn[4]; var9 < (var4 - $np_O4WBLn[16]) / $np_O4WBLn[12]; ++var9) {
            var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[15], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + $np_O4WBLn[12] + var9 * $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         }
      } else {
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[4], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2, var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[17], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[13], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[16], var3, $np_O4WBLn[4]);

         for(int var10 = $np_O4WBLn[4]; var10 < (var4 - $np_O4WBLn[16]) / $np_O4WBLn[12]; ++var10) {
            var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[13], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + $np_O4WBLn[12] + var10 * $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         }
      }

      var0.g(var2 + $np_O4WBLn[0], var3 + $np_O4WBLn[1], var4 - $np_O4WBLn[3], var5 - $np_O4WBLn[3]);
      aJ.o.a(var0, var8, var6, var7, $np_O4WBLn[4]);
   }

   public static void b(int var0, int var1, int var2, int var3, aK var4) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      var4.v($np_O4WBLn[4]);
      var4.e(var0 - $np_O4WBLn[5], var1 - $np_O4WBLn[5], var2 + $np_O4WBLn[0], var3 + $np_O4WBLn[0]);
      var4.v($np_O4WBLn[20]);
      var4.e(var0 - $np_O4WBLn[1], var1 - $np_O4WBLn[1], var2 + $np_O4WBLn[1], var3 + $np_O4WBLn[1]);
      var4.v($np_O4WBLn[21]);
      var4.e(var0, var1, var2 - $np_O4WBLn[1], var3 - $np_O4WBLn[1]);
      if (a.f) {
         var4.a(a.b[$np_O4WBLn[4]], var0 - $np_O4WBLn[3], var1 - $np_O4WBLn[0], $np_O4WBLn[18]);
         var4.a(a.b[$np_O4WBLn[4]], $np_O4WBLn[4], $np_O4WBLn[4], a.v, a.w, $np_O4WBLn[5], var0 + var2 + $np_O4WBLn[3], var1 - $np_O4WBLn[0], cD.a);
         var4.a(a.b[$np_O4WBLn[4]], $np_O4WBLn[4], $np_O4WBLn[4], a.v, a.w, $np_O4WBLn[1], var0 - $np_O4WBLn[3], var1 + var3 + $np_O4WBLn[0], cD.cb);
         var4.a(a.b[$np_O4WBLn[4]], $np_O4WBLn[4], $np_O4WBLn[4], a.v, a.w, $np_O4WBLn[0], var0 + var2 + $np_O4WBLn[3], var1 + var3 + $np_O4WBLn[0], cD.cc);
         var4.a(a.b[$np_O4WBLn[1]], var0 + var2 / $np_O4WBLn[5], var1 - $np_O4WBLn[3], cD.E);
      }

   }

   // $FF: synthetic method
   private static void $init_a4WqU9() {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      $s_1ZJ7kB = $d_ihzjUjGJ(new byte[]{-92, 52, -128, 40, 67, 93, 35, 110, -18, 68, 16, -88, -32, -34, -80, -30, 116, -28, 112, -1, 115, 13, 115, 31, -66, 116, -64, 126, 16, 14, -128, -76, 4, -108, 32, -24, -93, -3, -125, -108, -114, 106, 56, 71, -56, 124, -56, 94, -44, 68, -63, -97, -45, -83, -12, -3, 94, -44, -123, -43, 112, 110, -2, -111, -28, 116, -64, -109, 3, -99, -29, -25, 46, -124, 80, -37, -96, -98, -16, 18, -76, 36, -80, 30, 51, -120, -113, -128, 106, -7, -100, -75, 105, 119, -105, -18, -8, -10, 96, 15, -91, -81, 17, 13, -50, -96, -20, 69, 0, -67, 40, 73, 20, -124, 31, -100, 86, 44, 94, -4, -98, 20, -96, 13, -121, 121});
   }

   public static void g(aK var0) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      if (!a.f) {
         var0.v($np_O4WBLn[4]);
         var0.f($np_O4WBLn[4], a.i - cc, a.h, cc + $np_O4WBLn[1]);
         var0.v($np_O4WBLn[10]);
         var0.f($np_O4WBLn[4], a.i - (cc - $np_O4WBLn[1]), a.h, $np_O4WBLn[1]);
      }

   }

   public static void c(int var0, int var1, int var2, int var3, aK var4) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      var4.v(E);
      var4.f(var0, var1, var2, var3);
   }

   public static void a(aK var0, bY var1, bY var2, bY var3) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      aJ var4 = a.f ? aJ.d : aJ.o;
      int var5 = a.f ? $np_O4WBLn[0] : $np_O4WBLn[1];
      if (!a.f) {
         if (var1 != null) {
            var4.a(var0, var1.u, $np_O4WBLn[2], a.i - cp.cc + $np_O4WBLn[3] + var5, $np_O4WBLn[4]);
         }

         if (var2 != null) {
            var4.a(var0, var2.u, a.j, a.i - cp.cc + $np_O4WBLn[3] + var5, $np_O4WBLn[5]);
         }

         if (var3 != null) {
            if (var3.R != null) {
               var0.a(var3.R, a.h - $np_O4WBLn[2], a.i - $np_O4WBLn[6], $np_O4WBLn[7]);
               return;
            }

            var4.a(var0, var3.u, a.h - $np_O4WBLn[2], a.i - cp.cc + $np_O4WBLn[3] + var5, $np_O4WBLn[1]);
            return;
         }
      } else {
         if (var1 != null && var4.b(var1.u) > 0) {
            if (var1.cc > 0 && var1.bS > 0) {
               var1.aq(var0);
            } else {
               if (cp.bS == 0) {
                  var0.a(bO.F, $np_O4WBLn[1], a.i - cp.cc + $np_O4WBLn[1], $np_O4WBLn[4]);
               } else {
                  var0.a(bO.E, $np_O4WBLn[1], a.i - cp.cc + $np_O4WBLn[1], $np_O4WBLn[4]);
               }

               var4.a(var0, var1.u, $np_O4WBLn[8], a.i - cp.cc + $np_O4WBLn[3] + var5, $np_O4WBLn[5]);
            }
         }

         if (var2 != null && var4.b(var2.u) > 0) {
            if (var2.cc > 0 && var2.bS > 0) {
               var2.aq(var0);
            } else {
               if (cp.bS == $np_O4WBLn[1]) {
                  var0.a(bO.F, a.j - $np_O4WBLn[8], a.i - cp.cc + $np_O4WBLn[1], $np_O4WBLn[4]);
               } else {
                  var0.a(bO.E, a.j - $np_O4WBLn[8], a.i - cp.cc + $np_O4WBLn[1], $np_O4WBLn[4]);
               }

               var4.a(var0, var2.u, a.j, a.i - cp.cc + $np_O4WBLn[3] + var5, $np_O4WBLn[5]);
            }
         }

         if (var3 != null && var4.b(var3.u) > 0) {
            if (var3.cc > 0 && var3.bS > 0) {
               var3.aq(var0);
               return;
            }

            if (cp.bS == $np_O4WBLn[5]) {
               var0.a(bO.F, a.h - $np_O4WBLn[9], a.i - cp.cc + $np_O4WBLn[1], $np_O4WBLn[4]);
            } else {
               var0.a(bO.E, a.h - $np_O4WBLn[9], a.i - cp.cc + $np_O4WBLn[1], $np_O4WBLn[4]);
            }

            var4.a(var0, var3.u, a.h - $np_O4WBLn[8], a.i - cp.cc + $np_O4WBLn[3] + var5, $np_O4WBLn[5]);
         }
      }

   }

   // $FF: synthetic method
   private static void $npi_7RZuex() {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      String var0 = $s_1ZJ7kB;
      int var1 = var0.length() / 4;
      $np_O4WBLn = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_O4WBLn[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void a(aK var0, boolean var1, int var2, int var3, int var4, int var5, int var6, String var7) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      var0.v($np_O4WBLn[4]);
      if (var1) {
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[11], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2, var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[14], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[15], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[16], var3, $np_O4WBLn[4]);

         for(int var8 = $np_O4WBLn[4]; var8 < (var4 - $np_O4WBLn[16]) / $np_O4WBLn[12]; ++var8) {
            var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[15], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + $np_O4WBLn[12] + var8 * $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         }
      } else {
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[4], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2, var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[17], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[13], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + var4 - $np_O4WBLn[16], var3, $np_O4WBLn[4]);

         for(int var9 = $np_O4WBLn[4]; var9 < (var4 - $np_O4WBLn[16]) / $np_O4WBLn[12]; ++var9) {
            var0.a(bO.C, $np_O4WBLn[4], $np_O4WBLn[13], $np_O4WBLn[12], $np_O4WBLn[13], $np_O4WBLn[4], var2 + $np_O4WBLn[12] + var9 * $np_O4WBLn[12], var3, $np_O4WBLn[4]);
         }
      }

      aJ.o.a(var0, var7, var5, var6, $np_O4WBLn[4]);
   }

   public final void a(aK var1, int var2, int var3, int var4, int var5, String[] var6, Image var7) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      if (var7 == null) {
         a(var2, var3, var4, var5, var1);
         int var8 = var3 + $np_O4WBLn[18] - aJ.o.v();

         for(int var9 = $np_O4WBLn[4]; var9 < var6.length; var8 += aJ.o.v()) {
            aJ.o.a(var1, var6[var9], var2 + var4 / $np_O4WBLn[5], var8, $np_O4WBLn[5]);
            ++var9;
         }
      } else {
         a(var2, var3 - var7.getHeight(), var4, var5 + var7.getHeight(), var1);
         var1.a(var7, var2 + var4 / $np_O4WBLn[5], var3 + var5 / $np_O4WBLn[5] - $np_O4WBLn[3], $np_O4WBLn[19]);
         int var11 = var3 + $np_O4WBLn[18] - aJ.o.v();

         for(int var10 = $np_O4WBLn[4]; var10 < var6.length; var11 += aJ.o.v()) {
            aJ.o.a(var1, var6[var10], var2 + var4 / $np_O4WBLn[5], var11 - var7.getHeight(), $np_O4WBLn[5]);
            ++var10;
         }
      }

   }

   public static void a(int var0, int var1, int var2, int var3, aK var4) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      var4.v(E);
      var4.f(var0, var1, var2, var3);
      var4.v($np_O4WBLn[4]);
      var4.e(var0 - $np_O4WBLn[5], var1 - $np_O4WBLn[5], var2 + $np_O4WBLn[0], var3 + $np_O4WBLn[0]);
      var4.v($np_O4WBLn[20]);
      var4.e(var0 - $np_O4WBLn[1], var1 - $np_O4WBLn[1], var2 + $np_O4WBLn[1], var3 + $np_O4WBLn[1]);
      var4.v($np_O4WBLn[21]);
      var4.e(var0, var1, var2 - $np_O4WBLn[1], var3 - $np_O4WBLn[1]);
      if (a.f) {
         var4.a(a.b[$np_O4WBLn[4]], var0 - $np_O4WBLn[3], var1 - $np_O4WBLn[0], $np_O4WBLn[18]);
         var4.a(a.b[$np_O4WBLn[4]], $np_O4WBLn[4], $np_O4WBLn[4], a.v, a.w, $np_O4WBLn[5], var0 + var2 + $np_O4WBLn[3], var1 - $np_O4WBLn[0], cD.a);
         var4.a(a.b[$np_O4WBLn[4]], $np_O4WBLn[4], $np_O4WBLn[4], a.v, a.w, $np_O4WBLn[1], var0 - $np_O4WBLn[3], var1 + var3 + $np_O4WBLn[0], cD.cb);
         var4.a(a.b[$np_O4WBLn[4]], $np_O4WBLn[4], $np_O4WBLn[4], a.v, a.w, $np_O4WBLn[0], var0 + var2 + $np_O4WBLn[3], var1 + var3 + $np_O4WBLn[0], cD.cc);
         var4.a(a.b[$np_O4WBLn[1]], var0 + var2 / $np_O4WBLn[5], var1 - $np_O4WBLn[3], cD.E);
      }

   }

   // $FF: synthetic method
   private static String $d_ihzjUjGJ(byte[] var0) {
      if ($op_OkGjpe != $op_OkGjpe) {
         int var10000 = $op_OkGjpe;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-18, 92, -58, 74, 59, 9, 21, 13, 66, -9, 101, -60, 113, 120, 15, 76};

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
