public class x extends c {
   // $FF: synthetic field
   private static int[] $np_KCx41r;
   // $FF: synthetic field
   private static String $s_ODQkZD;
   // $FF: synthetic field
   private static int $op_WLkrWY;
   // $FF: synthetic field
   private static String $s_1pnpdz;

   static {
      $init_sa9UPR();
      $npi_8euKz5();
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

   protected final cC a(aM var1, int var2, int var3, aM var4, boolean var5) {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      if (B.ag && B.a[cF.W].size() > 0) {
         this.a(var3, var5);
         return c.b(var1.ck, var1.cl);
      } else {
         return c.b(var1.ck, var1.cl);
      }
   }

   // $FF: synthetic method
   private static void $init_sa9UPR() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      $s_ODQkZD = $d_eeKFb2Ba(new byte[]{-97, 104, -113, -62, -112, -28, -8, 63, -20, 50, -91, -49, -30});
      $s_1pnpdz = $d_eeKFb2Ba(new byte[]{-61, -113, -46, 114, 115, -39, 38, 59, -114, 67, -8, -4, -26, 113});
   }

   public final void F() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      if (a(aM.f())) {
         if (aM.bW) {
            a((boolean)$np_KCx41r[0]);
            return;
         }
      } else {
         if (aM.bW && (super.F != cF.W || super.G != cF.Y)) {
            this.a(super.F, super.G, super.H, super.I);
            return;
         }

         this.d($np_KCx41r[1], this.a(aM.bG, aM.bH, aM.bI));
         this.h($np_KCx41r[1]);
      }

   }

   public final String toString() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      return $s_ODQkZD;
   }

   // $FF: synthetic method
   private static String $d_eeKFb2Ba(byte[] var0) {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-121, 27, -45, 68, -104, -97, -58, 57, 16, 38, -103, 53, -18, -31, 34, 28};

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

   public final void an() {
      if ($op_WLkrWY != $op_WLkrWY) {
         int var10000 = $op_WLkrWY;
      }

      super.s();
      super.F = cF.W;
      super.G = cF.Y;
      super.H = aM.f().ck;
      super.I = aM.f().cl;
   }
}
