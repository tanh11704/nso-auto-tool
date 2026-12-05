public class s extends c {
   // $FF: synthetic field
   private static String $s_GP4dWG;
   // $FF: synthetic field
   private static int[] $np_wuoAcQ;
   // $FF: synthetic field
   private static int $op_186bZc;
   // $FF: synthetic field
   private static String $s_abGUig;
   // $FF: synthetic field
   private static String $s_bLvuGK;
   // $FF: synthetic field
   private static String $s_riA7I9;

   static {
      $init_cF85KX();
      $npi_Z6iL79();
   }

   public String toString() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      String var1 = W.bw == 0 ? $s_abGUig : $s_GP4dWG;
      return $s_bLvuGK + var1 + ")";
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

   // $FF: synthetic method
   private static String $d_TzSymINt(byte[] var0) {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-26, 49, 29, 23, -55, 94, -97, 19, -58, -54, -9, -21, 16, 22, 99, 116};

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

   public void J() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      this.s();
      super.F = cF.W;
      super.G = cF.Y;
   }

   // $FF: synthetic method
   private static void $init_cF85KX() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      $s_abGUig = $d_TzSymINt(new byte[]{45, 108, -94, -99, -87, -4, 104, 68, -28, 80, 23, 98, -15, -73, -63, -9, 0, -58, 97, -79, -80, -82});
      $s_GP4dWG = $d_TzSymINt(new byte[]{-67, 59, -53, 89, 119, 24, -25, 21, -69, 81, 45, 59, -65, 64, -84, -3, 74, -76, 55, 1});
      $s_bLvuGK = $d_TzSymINt(new byte[]{48, 92, -70, 103, -87, 112, -78, -33, 101, -102, -36, 86});
      $s_riA7I9 = $d_TzSymINt(new byte[]{-15, -53, 54, -7, 0, 1});
   }

   protected void F() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      if (a(aM.f())) {
         if (aM.bW) {
            a((boolean)$np_wuoAcQ[0]);
            return;
         }
      } else {
         if (cF.W == super.F && cF.Y == super.G) {
            this.E();
            return;
         }

         this.a(super.F, super.G, super.H, super.I);
      }

   }
}
