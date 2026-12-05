public class s extends c {
   // $FF: synthetic field
   private static String $s_riA7I9;
   // $FF: synthetic field
   private static String $s_bLvuGK;
   // $FF: synthetic field
   private static String $s_abGUig;
   // $FF: synthetic field
   private static int[] $np_wuoAcQ;
   // $FF: synthetic field
   private static int $op_186bZc;
   // $FF: synthetic field
   private static String $s_GP4dWG;

   static {
      $init_cF85KX();
      $npi_Z6iL79();
   }

   // $FF: synthetic method
   private static String $d_TzSymINt(byte[] var0) {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-80, 124, -100, 112, -33, 116, -31, 74, -91, 33, 40, -117, 107, -120, -42, 124};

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

   public String toString() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      String var1 = U.bu == 0 ? $s_abGUig : $s_GP4dWG;
      return $s_bLvuGK + var1 + ")";
   }

   // $FF: synthetic method
   private static void $init_cF85KX() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      $s_abGUig = $d_TzSymINt(new byte[]{116, -60, 110, 87, -73, -104, -76, -119, -91, 102, 51, -108, 15, -112, 94, -124, 49, -62, -81, -117, -80, -82});
      $s_GP4dWG = $d_TzSymINt(new byte[]{4, 41, 57, -109, 5, 124, -57, 58, -12, 121, 53, -51, 93, -125, 117, -98, -9, 28, 55, 1});
      $s_bLvuGK = $d_TzSymINt(new byte[]{-127, -44, 118, 93, -73, 100, -22, 0, 38, -96, -36, 86});
      $s_riA7I9 = $d_TzSymINt(new byte[]{-64, 89, -6, -13, 0, 1});
   }

   protected void G() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      if (a(aL.f())) {
         if (aL.bY) {
            a((boolean)$np_wuoAcQ[0]);
            return;
         }
      } else {
         if (cE.W == super.F && cE.Y == super.G) {
            this.F();
            return;
         }

         this.a(super.F, super.G, super.H, super.I);
      }

   }

   public void K() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      this.s();
      super.F = cE.W;
      super.G = cE.Y;
   }

   // $FF: synthetic method
   private static void $npi_Z6iL79() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      String var0 = $s_riA7I9;
      int var1 = var0.length() / 4;
      $np_wuoAcQ = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_wuoAcQ[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
