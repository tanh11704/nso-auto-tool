public class R extends c {
   // $FF: synthetic field
   private static int[] $np_7gWgRT;
   // $FF: synthetic field
   private static String $s_MG69ra;
   // $FF: synthetic field
   private static String $s_ijRxcp;
   // $FF: synthetic field
   private static int $op_JIbEfJ;
   // $FF: synthetic field
   private static String $s_rsWql3;

   static {
      $init_JyKCYw();
      $npi_T8J507();
   }

   // $FF: synthetic method
   private static void $npi_T8J507() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      String var0 = $s_ijRxcp;
      int var1 = var0.length() / 4;
      $np_7gWgRT = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_7gWgRT[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_Mau6Qjwd(byte[] var0) {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-101, -101, 41, -39, 80, -77, -53, -89, -5, -111, -26, 98, -91, 10, -28, 62};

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
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      if (aM.f().cz <= 0) {
         a((boolean)$np_7gWgRT[0]);
      } else if (aM.f().j($np_7gWgRT[1]) == $np_7gWgRT[2]) {
         if (aM.f().j($np_7gWgRT[3]) == $np_7gWgRT[2]) {
            bP.e($np_7gWgRT[4], $np_7gWgRT[5], $np_7gWgRT[5]);
            bK.a().c($np_7gWgRT[4], $np_7gWgRT[5], $np_7gWgRT[5]);
            y.b(1000L);
         } else {
            aM.g(bP.a($np_7gWgRT[4]).ck, bP.a($np_7gWgRT[4]).cl + $np_7gWgRT[6]);
            y.b(500L);
            bK.a().F(aM.b($np_7gWgRT[3]).eQ);
            y.b(2500L);
         }
      } else {
         B.m($s_MG69ra);
         B.c = null;
      }
   }

   public String toString() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      return $s_rsWql3;
   }

   // $FF: synthetic method
   private static void $init_JyKCYw() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      $s_MG69ra = $d_Mau6Qjwd(new byte[]{42, -31, 22, -100, 123, 51, 17});
      $s_rsWql3 = $d_Mau6Qjwd(new byte[]{5, -5, 28, -108, 122, -117, 119, 27, -42, 16, 126, -37, -2, -51, -64, -97, 73, -128, 44, 30, 83, -18});
      $s_ijRxcp = $d_Mau6Qjwd(new byte[]{66, 112, -88, 6, 90, 57, -120, -71, -76, 12, -70, 53, 83, -124, -94, -101, -110, -96, 91, -17, 106, 105, -33, -64, -95, -3, 37, -90, 110, -105, -47, 54, 58, -34, 78});
   }

   public final void bx() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      super.s();
   }
}
