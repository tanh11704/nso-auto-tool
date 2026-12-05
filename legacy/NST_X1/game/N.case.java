public class N implements Runnable {
   // $FF: synthetic field
   private static String $s_2rGXCt;
   private aS a;
   private long aa;
   private int Z;
   // $FF: synthetic field
   private static int $op_RAId9c;
   // $FF: synthetic field
   private static int[] $np_TgbbsF;

   public N(aS var1) {
      this.Z = $np_TgbbsF[0];
      this.a = var1;
   }

   static {
      $init_7u2dJi();
      $npi_0dU8QF();
   }

   public void run() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      while(this.Z < n.aa && a.a instanceof bO && B.k() > 0) {
         if (System.currentTimeMillis() - this.aa >= n.x) {
            bJ.a().G(this.a.eQ);
            this.Z += $np_TgbbsF[1];
            y.b(n.x);
            this.aa = System.currentTimeMillis();
         }
      }

   }

   // $FF: synthetic method
   private static void $init_7u2dJi() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      $s_2rGXCt = $d_30hWTZYu(new byte[]{-23, -116, 74, -70, 2, 84, 98, -13, 0, 1});
   }

   // $FF: synthetic method
   private static String $d_30hWTZYu(byte[] var0) {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-123, -29, -77, 108, -56, -43, -64, 95, -15, 91, 98, 111, -2, -20, -78, -2};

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
   private static void $npi_0dU8QF() {
      if ($op_RAId9c != $op_RAId9c) {
         int var10000 = $op_RAId9c;
      }

      String var0 = $s_2rGXCt;
      int var1 = var0.length() / 4;
      $np_TgbbsF = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_TgbbsF[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
