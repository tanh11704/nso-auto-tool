public class x extends c {
   // $FF: synthetic field
   private static String $s_ODQkZD;
   // $FF: synthetic field
   private static int[] $np_KCx41r;
   // $FF: synthetic field
   private static int $op_WLkrWY;
   // $FF: synthetic field
   private static String $s_1pnpdz;

   static {
      $init_sa9UPR();
      $npi_8euKz5();
   }

   // $FF: synthetic method
   private static String $d_eeKFb2Ba(byte[] var0) {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{36, 38, -93, -41, -57, 33, -49, -4, 80, -81, -37, 35, 110, 54, 102, 85};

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
   private static void $init_sa9UPR() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      $s_ODQkZD = $d_eeKFb2Ba(new byte[]{-81, -47, 98, -1, -122, 107, 24, 35, -70, -53, 110, -49, -30});
      $s_1pnpdz = $d_eeKFb2Ba(new byte[]{-13, -16, -97, -81, -21, 110, -22, 39, 88, -72, -77, 73, -26, 113});
   }

   public final void G() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      if (a(aL.f())) {
         if (aL.bY) {
            a((boolean)$np_KCx41r[0]);
            return;
         }
      } else {
         if (aL.bY && (super.F != cE.W || super.G != cE.Y)) {
            this.a(super.F, super.G, super.H, super.I);
            return;
         }

         this.d($np_KCx41r[1], this.a(aL.bI, aL.bJ, aL.bK));
         this.h($np_KCx41r[1]);
      }

   }

   public final void ao() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      super.s();
      super.F = cE.W;
      super.G = cE.Y;
      super.H = aL.f().ck;
      super.I = aL.f().cl;
   }

   protected final cB a(aL var1, int var2, int var3, aL var4, boolean var5) {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      if (B.ai && B.a[cE.W].size() > 0) {
         this.a(var3, var5);
         return c.b(var1.ck, var1.cl);
      } else {
         return c.b(var1.ck, var1.cl);
      }
   }

   // $FF: synthetic method
   private static void $npi_8euKz5() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      String var0 = $s_1pnpdz;
      int var1 = var0.length() / 4;
      $np_KCx41r = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_KCx41r[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final String toString() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      return $s_ODQkZD;
   }
}
