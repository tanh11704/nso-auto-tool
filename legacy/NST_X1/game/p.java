public class p extends c {
   // $FF: synthetic field
   private static int $op_a3kksm;
   // $FF: synthetic field
   private static String $s_zrc7YI;
   // $FF: synthetic field
   private static int[] $np_Rgrl9m;
   // $FF: synthetic field
   private static String $s_fKsBMi;

   p() {
      super.s();
      super.F = cE.W;
      super.G = cE.Y;
   }

   static {
      $init_B8Dz0I();
      $npi_bure39();
   }

   // $FF: synthetic method
   private static void $init_B8Dz0I() {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      $s_fKsBMi = $d_lhefNike(new byte[]{-107, 68, 123, 86, 55, -96, 20, -118, -11, 69, -88, -102, -18, 84, 90, -93, 55, 15, -47});
      $s_zrc7YI = $d_lhefNike(new byte[]{82, -55, -17, 39, 23, 18, -68, -89, 79, -112, 86, -5, -46, -59, 123, 88, -57, -34, 90, 54, -28, 3, 47, -124, -61, -1});
   }

   // $FF: synthetic method
   private static String $d_lhefNike(byte[] var0) {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{83, -116, 121, 1, 0, 99, 48, -16, 1, -100, 72, 38, -66, -62, -82, 35};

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
   private static void $npi_bure39() {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      String var0 = $s_zrc7YI;
      int var1 = var0.length() / 4;
      $np_Rgrl9m = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Rgrl9m[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public String toString() {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      return $s_fKsBMi;
   }

   protected void G() {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      if (a(aL.f())) {
         a((boolean)$np_Rgrl9m[0]);
      } else {
         if (super.F == cE.W && super.G == cE.Y) {
            if (bO.dw) {
               bO.a().fR = $np_Rgrl9m[0];
               bO.I = new aS[$np_Rgrl9m[1]];
               bJ.a().a($np_Rgrl9m[0], bO.I);
               bO.a().fP = $np_Rgrl9m[2];

               while(bO.a().fQ != $np_Rgrl9m[2]) {
                  y.b(100L);
                  if (!bO.dw) {
                     return;
                  }
               }

               long var1 = System.currentTimeMillis();

               while(System.currentTimeMillis() - var1 < 5000L) {
                  y.b(100L);
                  if (!bO.dw) {
                     return;
                  }
               }

               bJ.a().dg();
               bO.a().fP = $np_Rgrl9m[3];

               while(bO.dw) {
                  y.b(100L);
               }

               return;
            }
         } else {
            this.a(super.F, super.G, $np_Rgrl9m[4], $np_Rgrl9m[4]);
         }

      }
   }
}
