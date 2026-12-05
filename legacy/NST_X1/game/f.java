public class f extends c {
   // $FF: synthetic field
   private static String $s_vuuAMc;
   // $FF: synthetic field
   private static int[] $np_9V48qK;
   // $FF: synthetic field
   private static int $op_ZbqfY0;
   // $FF: synthetic field
   private static String $s_QQmeon;

   static {
      $init_lbe4V2();
      $npi_1hYRlj();
   }

   protected void G() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      if (a(aL.f())) {
         a((boolean)$np_9V48qK[0]);
      } else if (cE.W == super.F && cE.Y == super.G) {
         if (aL.f().ck == ab.g && aL.f().cl == ab.bP) {
            B.bi();
         } else {
            if (ab.g != $np_9V48qK[1] && ab.bP != $np_9V48qK[1]) {
               aL.g(ab.g, ab.bP);
            } else {
               ab.g = aL.f().ck;
               ab.bP = aL.f().cl;
            }

            y.b(500L);
         }
      } else {
         this.a(super.F, super.G, $np_9V48qK[1], $np_9V48qK[1]);
      }
   }

   // $FF: synthetic method
   private static void $npi_1hYRlj() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      String var0 = $s_QQmeon;
      int var1 = var0.length() / 4;
      $np_9V48qK = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_9V48qK[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_lbe4V2() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      $s_vuuAMc = $d_fPvdYjHK(new byte[]{-61, 19, 10, -56, -84, 71, -40, -28, 51, -32, -107, -99, 92, 3, 46});
      $s_QQmeon = $d_fPvdYjHK(new byte[]{-126, 102, -74, 118, -15, -85, 3, 6, 59, -126, 48, 2, -26, 113});
   }

   public String toString() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      return $s_vuuAMc;
   }

   public void H() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      super.s();
      super.F = ab.bO;
      super.G = ab.bM;
      super.H = ab.g;
      super.I = ab.bP;
   }

   // $FF: synthetic method
   private static String $d_fPvdYjHK(byte[] var0) {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{42, -120, 36, -88, 61, -9, 92, -95, -8, 20, -29, -24, 22, 82, -86, -59};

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
