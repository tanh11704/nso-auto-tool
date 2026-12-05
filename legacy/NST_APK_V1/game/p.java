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
      super.F = cF.W;
      super.G = cF.Y;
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

      $s_fKsBMi = $d_lhefNike(new byte[]{-127, -50, -110, 98, -127, -37, -91, 122, 45, -30, 52, -126, -50, 85, 67, -3, 35, 15, -47});
      $s_zrc7YI = $d_lhefNike(new byte[]{70, 123, 14, -13, -31, 117, -51, 85, -105, 55, -94, -29, 50, -54, 98, -76, -45, -24, -79, -30, 20, -6, 94, -24, -61, -1});
   }

   public String toString() {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      return $s_fKsBMi;
   }

   // $FF: synthetic method
   private static String $d_lhefNike(byte[] var0) {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{83, 98, 118, 21, 51, -80, -124, 49, -63, 52, 20, 62, -97, 7, 100, -26};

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

   protected void F() {
      if ($op_a3kksm != $op_a3kksm) {
         int var10000 = $op_a3kksm;
      }

      if (a(aM.f())) {
         a((boolean)$np_Rgrl9m[0]);
      } else {
         if (super.F == cF.W && super.G == cF.Y) {
            if (bP.du) {
               bP.a().fR = $np_Rgrl9m[0];
               bP.I = new aT[$np_Rgrl9m[1]];
               bK.a().a($np_Rgrl9m[0], bP.I);
               bP.a().fP = $np_Rgrl9m[2];

               while(bP.a().fQ != $np_Rgrl9m[2]) {
                  y.b(100L);
                  if (!bP.du) {
                     return;
                  }
               }

               long var1 = System.currentTimeMillis();

               while(System.currentTimeMillis() - var1 < 5000L) {
                  y.b(100L);
                  if (!bP.du) {
                     return;
                  }
               }

               bK.a().dh();
               bP.a().fP = $np_Rgrl9m[3];

               while(bP.du) {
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
