public class f extends c {
   // $FF: synthetic field
   private static int[] $np_9V48qK;
   // $FF: synthetic field
   private static String $s_vuuAMc;
   // $FF: synthetic field
   private static int $op_ZbqfY0;
   // $FF: synthetic field
   private static String $s_QQmeon;

   static {
      $init_lbe4V2();
      $npi_1hYRlj();
   }

   protected void F() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      if (a(aM.f())) {
         a((boolean)$np_9V48qK[0]);
      } else if (cF.W == super.F && cF.Y == super.G) {
         if (aM.f().ck == ac.g && aM.f().cl == ac.bP) {
            B.bg();
         } else {
            if (ac.g != $np_9V48qK[1] && ac.bP != $np_9V48qK[1]) {
               aM.g(ac.g, ac.bP);
            } else {
               ac.g = aM.f().ck;
               ac.bP = aM.f().cl;
            }

            y.b(500L);
         }
      } else {
         this.a(super.F, super.G, $np_9V48qK[1], $np_9V48qK[1]);
      }
   }

   // $FF: synthetic method
   private static void $init_lbe4V2() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      $s_vuuAMc = $d_fPvdYjHK(new byte[]{114, -94, -37, 40, -25, -107, 62, 100, -106, 56, 63, -95, 20, 3, 46});
      $s_QQmeon = $d_fPvdYjHK(new byte[]{-77, 55, 87, -42, -124, 49, -43, 70, -98, 94, -36, 50, -26, 113});
   }

   public void G() {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      super.s();
      super.F = ac.bO;
      super.G = ac.bM;
      super.H = ac.g;
      super.I = ac.bP;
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
   private static String $d_fPvdYjHK(byte[] var0) {
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{116, 50, 127, -57, -64, 81, 96, 30, 57, -107, 8, 10, 75, -72, -80, 51};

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
      if ($op_ZbqfY0 != $op_ZbqfY0) {
         int var10000 = $op_ZbqfY0;
      }

      return $s_vuuAMc;
   }
}
