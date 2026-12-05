public class s extends c {
   // $FF: synthetic field
   private static String $s_riA7I9;
   // $FF: synthetic field
   private static int $op_186bZc;
   // $FF: synthetic field
   private static String $s_abGUig;
   // $FF: synthetic field
   private static String $s_GP4dWG;
   // $FF: synthetic field
   private static int[] $np_wuoAcQ;
   // $FF: synthetic field
   private static String $s_bLvuGK;

   static {
      $init_cF85KX();
      $npi_Z6iL79();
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

   // $FF: synthetic method
   private static void $init_cF85KX() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      $s_abGUig = $d_TzSymINt(new byte[]{-48, 71, 54, -64, -117, -56, -96, 10, 98, 125, -19, 90, -95, -39, -53, -69, -77, 77, 21, 28, -80, -82});
      $s_GP4dWG = $d_TzSymINt(new byte[]{64, -88, -49, 4, -39, 52, 83, 91, 83, 126, -21, -95, 95, -86, -18, -79, -19, -97, 55, 1});
      $s_bLvuGK = $d_TzSymINt(new byte[]{-61, 87, 62, -54, -117, 92, 102, -127, -27, 55, -36, 86});
      $s_riA7I9 = $d_TzSymINt(new byte[]{-124, -40, -126, -92, 0, 1});
   }

   // $FF: synthetic method
   private static String $d_TzSymINt(byte[] var0) {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-117, -3, 101, 15, -113, 104, -91, 27, -109, -1, 40, 62, -72, -40, 79, 16};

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

   public String toString() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      String var1 = W.bw == 0 ? $s_abGUig : $s_GP4dWG;
      return $s_bLvuGK + var1 + ")";
   }

   public void J() {
      if ($op_186bZc != $op_186bZc) {
         int var10000 = $op_186bZc;
      }

      this.s();
      super.F = cF.W;
      super.G = cF.Y;
   }
}
