public class q extends c {
   // $FF: synthetic field
   private static String $s_F01cQC;
   // $FF: synthetic field
   private static int $op_gRUcG0;
   // $FF: synthetic field
   private static String $s_Vj4ZZW;
   // $FF: synthetic field
   private static String $s_IYf29Q;
   // $FF: synthetic field
   private static String $s_BOMFHN;
   // $FF: synthetic field
   private static int[] $np_CP3SAz;

   public q() {
      super.s();
   }

   static {
      $init_KFCApN();
      $npi_crbxx5();
   }

   // $FF: synthetic method
   private static String $d_aPYAbg9B(byte[] var0) {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-84, -49, -104, -44, 2, 116, 98, 85, -36, -50, 72, 42, -108, 66, 6, 43};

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

   protected void F() {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      aM var1 = aM.f();
      if (this.d(var1)) {
         B.m($s_BOMFHN);
         B.c = null;
      } else {
         byte var2 = bP.b();
         byte var3 = bP.c();
         if (a(var1)) {
            a((boolean)$np_CP3SAz[2]);
         } else if (var1.a == null) {
            if (cF.W != var2) {
               this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
            } else {
               bP.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bK.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ag();
               super.G = $np_CP3SAz[3];
            }
         } else if (var1.a.E >= var1.a.l.length - $np_CP3SAz[1]) {
            if (cF.W != var2) {
               this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
            } else {
               bP.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bK.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ag();
               super.G = $np_CP3SAz[3];
            }
         } else {
            this.a(var1, var2, var3);
         }
      }
   }

   public boolean d(aM var1) {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      return (boolean)(var1.cs >= $np_CP3SAz[0] ? $np_CP3SAz[1] : $np_CP3SAz[2]);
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
   private static void $init_KFCApN() {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      $s_F01cQC = $d_aPYAbg9B(new byte[]{46, -41, -98, -58, 61, -12, -58, -109, 23, 66, 79, -110, -53, -44, -1});
      $s_BOMFHN = $d_aPYAbg9B(new byte[]{-48, 123, -45, -64, 60, 51, 17});
      $s_Vj4ZZW = $d_aPYAbg9B(new byte[]{57, 1, -39, -72, 61, -31, -76, 44, 79, 19, 77, -26});
      $s_IYf29Q = $d_aPYAbg9B(new byte[]{120, -118, 77, 38, 29, 87, 110, 15, -98, 35, 4, 9, -98, -82, 11, -67, 107, 27, 126, -72, 45, 7, 62, 126, -50, 19, -44, -34, -83, 61, -12, 40, -40, 42, -19, -116, 123, -9, -50, -84, -48, 67, -92, -87, -62, 13, 36, -36, 101, -6, -35, -97, 74, -42, -98, -100, 46, -20, -26, 121, -51, 93, 72, -116, 56, -54, -50, -36, 93, -105, -82, 18, 94, -29, 68, 39, -34, -18, 75, 125, -85, -37, -66, 121, 109, 71, 126, -11, -114, -45, 20, 28, 109, -3, -76, 118, -104, 106, -83, 0, 61, 55, 14, 100, -66, 3, -28, -9, -67, -51, -28, 1, -56, 58, -99, -21, -51, -25, -34, 107, -18, 115, -76, -85, -115, 29, 20, -35, -23, 104});
   }

   public String toString() {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      return $s_Vj4ZZW;
   }

   public void a(aM var1, int var2, byte var3) {
      if ($op_gRUcG0 != $op_gRUcG0) {
         int var10000 = $op_gRUcG0;
      }

      switch (var1.cs) {
         case 0:
            bf var5 = cD.a[var3];

            for(int var10 = $np_CP3SAz[2]; var10 < var5.a.length; ++var10) {
               if (var5.a[var10][$np_CP3SAz[2]].equals($s_F01cQC)) {
                  bP.e(var3, var10, $np_CP3SAz[2]);
                  u.ag();
                  return;
               }
            }

            return;
         case 1:
            if (var1.a.E == 0) {
               bP.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               bK.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[5]) {
               bK.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[6]) {
               bK.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ag();
               return;
            }
            break;
         case 2:
            if (var1.a.E == 0) {
               for(int var9 = $np_CP3SAz[2]; var9 < var1.b.length; ++var9) {
                  aT var11;
                  if ((var11 = var1.b[var9]) != null && var11.a.L == $np_CP3SAz[7]) {
                     bK.a().F(var11.eQ);
                     break;
                  }
               }

               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               if (cF.W == $np_CP3SAz[8]) {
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
               bP.e($np_CP3SAz[6], $np_CP3SAz[2], $np_CP3SAz[2]);
               bK.a().b($np_CP3SAz[0], $np_CP3SAz[2], $np_CP3SAz[5]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               for(int var8 = $np_CP3SAz[2]; var8 < var1.b.length; ++var8) {
                  aT var4;
                  if ((var4 = var1.b[var8]) != null && var4.a.L == $np_CP3SAz[9]) {
                     bK.a().F(var4.eQ);
                     break;
                  }
               }

               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               if (cF.W == $np_CP3SAz[9]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[1], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[9], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[5]) {
               if (cF.W == $np_CP3SAz[9]) {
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
               if (cF.W == $np_CP3SAz[10]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[3], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[10], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               if (cF.W == $np_CP3SAz[10]) {
                  this.h($np_CP3SAz[11]);
                  this.d($np_CP3SAz[5], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[10], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               if (cF.W == $np_CP3SAz[9]) {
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
               if (cF.W == $np_CP3SAz[13]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[5], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[13], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               if (cF.W == $np_CP3SAz[13]) {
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
               if (cF.W == $np_CP3SAz[16]) {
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
               if (cF.W == $np_CP3SAz[18]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[3], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[18], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            if (var1.a.E == $np_CP3SAz[1]) {
               this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
               bP.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[4]) {
               bK.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[5]) {
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[6]) {
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[19]) {
               bK.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[20]) {
               bP.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bK.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[21]) {
               bK.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[22]) {
               bK.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[0]) {
               bK.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[23]) {
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[24]) {
               bP.e(var3, $np_CP3SAz[2], $np_CP3SAz[2]);
               bK.a().c(var3, $np_CP3SAz[2], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[25]) {
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[26]) {
               bK.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[27]) {
               bK.a().c(var3, $np_CP3SAz[4], $np_CP3SAz[3]);
               u.ag();
               return;
            }

            if (var1.a.E == $np_CP3SAz[28]) {
               bK.a().c(var3, $np_CP3SAz[1], $np_CP3SAz[3]);
               u.ag();
               return;
            }
            break;
         case 8:
            if (var1.a.E == 0) {
               if (cF.W == $np_CP3SAz[16]) {
                  this.h($np_CP3SAz[3]);
                  this.d($np_CP3SAz[3], $np_CP3SAz[1]);
                  return;
               }

               this.a($np_CP3SAz[16], $np_CP3SAz[3], $np_CP3SAz[3], $np_CP3SAz[3]);
               return;
            }

            this.a(var2, $np_CP3SAz[17], $np_CP3SAz[3], $np_CP3SAz[3]);
            bP.aD(var3);
            bf var6 = cD.a[var3];

            for(int var7 = $np_CP3SAz[2]; var7 < var6.a.length; ++var7) {
               if (var6.a[var7][$np_CP3SAz[2]].equals($s_F01cQC)) {
                  bP.e(var3, var7, $np_CP3SAz[2]);
                  u.ag();
                  y.b(1000L);
                  return;
               }
            }
      }

   }
}
