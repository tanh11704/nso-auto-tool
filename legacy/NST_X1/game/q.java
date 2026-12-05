public class q extends c {
   // $FF: synthetic field
   private static int[] $np_CP3SAz;
   // $FF: synthetic field
   private static String $s_F01cQC;
   // $FF: synthetic field
   private static String $s_Vj4ZZW;
   // $FF: synthetic field
   private static String $s_IYf29Q;
   // $FF: synthetic field
   private static String $s_BOMFHN;
   // $FF: synthetic field
   private static int $op_gRUcG0;

   public q() {
      super.s();
   }

   static {
      $init_KFCApN();
      $npi_crbxx5();
   }

   public String toString() {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      return $s_Vj4ZZW;
   }

   public boolean d(aL var1) {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      return (boolean)(var1.cs >= $np_CP3SAz[0] ? $np_CP3SAz[1] : $np_CP3SAz[2]);
   }

   protected void G() {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      aL var1 = aL.f();
      if (this.d(var1)) {
         B.o($s_BOMFHN);
         B.c = null;
      } else {
         byte var2 = bO.b();
         byte var3 = bO.c();
         if (a(var1)) {
            a((boolean)$np_CP3SAz[2]);
         } else if (var1.a == null) {
            if (cE.W != var2) {
               this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
            } else {
               bO.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bJ.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ah();
               super.G = $np_CP3SAz[3];
            }
         } else if (var1.a.E >= var1.a.m.length - $np_CP3SAz[1]) {
            if (cE.W != var2) {
               this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
            } else {
               bO.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bJ.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ah();
               super.G = $np_CP3SAz[3];
            }
         } else {
            this.a(var1, var2, var3);
         }
      }
   }

   // $FF: synthetic method
   private static void $npi_crbxx5() {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      String var0 = $s_IYf29Q;
      int var1 = var0.length() / 4;
      $np_CP3SAz = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_CP3SAz[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_aPYAbg9B(byte[] var0) {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-67, 123, 119, 106, 108, 22, -10, -85, -118, -71, -46, 110, 123, -116, -38, -71};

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
   private static void $init_KFCApN() {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      $s_F01cQC = $d_aPYAbg9B(new byte[]{97, -31, 75, 126, 1, -50, -100, 23, 5, -104, -74, -57, -34, -44, -1});
      $s_BOMFHN = $d_aPYAbg9B(new byte[]{127, 53, -124, 124, 0, 51, 17});
      $s_Vj4ZZW = $d_aPYAbg9B(new byte[]{-108, 47, -118, 116, 1, -45, -114, -4, -67, -21, 77, -26});
      $s_IYf29Q = $d_aPYAbg9B(new byte[]{-41, -92, 22, -34, -31, -95, 52, -101, -116, -69, -23, 92, 9, 56, 61, -64, 58, 53, -85, 84, -47, -15, 100, -22, -36, -117, 57, -109, -68, 47, 74, 85, 119, 4, -74, 96, -125, 1, -108, 60, -58, -37, 73, -4, 5, 31, -102, -95, -56, -44, -122, 119, 50, -32, -60, 12, 60, -18, 47, 44, -36, 79, -34, -15, -105, -28, 27, 16, -95, 97, -12, 22, 76, 123, -87, -6, 73, 120, 125, 0, -6, -11, 107, -107, -111, -79, 36, -11, -100, 75, -7, 81, 124, -17, 10, 23, 55, 68, -10, -4, -63, -63, 84, -28, -84, -101, 9, -86, -84, -33, 90, 28, 103, 20, -58, 43, 49, 17, -124, -33, -4, -21, 89, -2, -100, 15, -86, -64, -23, 104});
   }

   public void a(aL var1, int var2, byte var3) {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      switch (var1.cs) {
         case 0:
            be var5 = cC.a[var3];

            for(int var10 = $np_CP3SAz[2]; var10 < var5.a.length; ++var10) {
               if (var5.a[var10][$np_CP3SAz[2]].equals($s_F01cQC)) {
                  bO.e(var3, var10, $np_CP3SAz[2]);
                  u.ah();
                  return;
               }
            }

            return;
         case 1:
            if (var1.a.E == 0) {
               bO.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               bJ.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[5]) {
               bJ.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[6]) {
               bJ.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ah();
               return;
            }
            break;
         case 2:
            if (var1.a.E == 0) {
               for(int var9 = $np_CP3SAz[2]; var9 < var1.b.length; ++var9) {
                  aS var11;
                  if ((var11 = var1.b[var9]) != null && var11.a.L == $np_CP3SAz[7]) {
                     bJ.a().G(var11.eQ);
                     break;
                  }
               }

               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               if (cE.W == $np_CP3SAz[8]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[2], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[8], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }
            break;
         case 3:
            if (var1.a.E == 0) {
               y.b(2000L);
               bO.e($np_CP3SAz[6], $np_CP3SAz[2], $np_CP3SAz[2]);
               bJ.a().b($np_CP3SAz[0], $np_CP3SAz[2], $np_CP3SAz[5]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               for(int var8 = $np_CP3SAz[2]; var8 < var1.b.length; ++var8) {
                  aS var4;
                  if ((var4 = var1.b[var8]) != null && var4.a.L == $np_CP3SAz[9]) {
                     bJ.a().G(var4.eQ);
                     break;
                  }
               }

               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               if (cE.W == $np_CP3SAz[9]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[1], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[9], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[5]) {
               if (cE.W == $np_CP3SAz[9]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[4], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[9], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }
            break;
         case 4:
            if (var1.a.E == 0) {
               if (cE.W == $np_CP3SAz[10]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[3], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[10], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               if (cE.W == $np_CP3SAz[10]) {
                  this.h($np_CP3SAz[11]);
                  this.d($np_CP3SAz[5], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[10], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               if (cE.W == $np_CP3SAz[9]) {
                  this.h($np_CP3SAz[12]);
                  this.d($np_CP3SAz[6], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[9], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }
            break;
         case 5:
            if (var1.a.E == 0) {
               if (cE.W == $np_CP3SAz[13]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[5], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[13], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               if (cE.W == $np_CP3SAz[13]) {
                  this.h($np_CP3SAz[14]);
                  this.d($np_CP3SAz[15], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[13], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }
            break;
         case 6:
            if (var1.a.E == 0) {
               if (cE.W == $np_CP3SAz[16]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[3], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[16], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               this.a($np_CP3SAz[4], $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
               y.b(500L);
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               this.a($np_CP3SAz[18], $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
               y.b(500L);
               return;
            }

            if (var1.a.E == $np_CP3SAz[5]) {
               this.a($np_CP3SAz[16], $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
               y.b(500L);
               return;
            }
            break;
         case 7:
            if (var1.a.E == 0) {
               if (cE.W == $np_CP3SAz[18]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[3], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[18], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
               bO.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               bJ.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[5]) {
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[6]) {
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[19]) {
               bJ.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[20]) {
               bO.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bJ.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[21]) {
               bJ.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[22]) {
               bJ.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[0]) {
               bJ.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[23]) {
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[24]) {
               bO.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bJ.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[25]) {
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[26]) {
               bJ.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[27]) {
               bJ.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ah();
               return;
            }

            if (var1.a.E == $np_CP3SAz[28]) {
               bJ.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ah();
               return;
            }
            break;
         case 8:
            if (var1.a.E == 0) {
               if (cE.W == $np_CP3SAz[16]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[3], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[16], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
            bO.aE(var3);
            be var6 = cC.a[var3];

            for(int var7 = $np_CP3SAz[2]; var7 < var6.a.length; ++var7) {
               if (var6.a[var7][$np_CP3SAz[2]].equals($s_F01cQC)) {
                  bO.e(var3, var7, $np_CP3SAz[2]);
                  u.ah();
                  y.b(1000L);
                  return;
               }
            }
      }

   }
}
