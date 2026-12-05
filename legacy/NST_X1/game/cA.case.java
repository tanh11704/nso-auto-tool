public final class cA {
   public int ca;
   public int bR;
   public boolean d;
   public int E;
   // $FF: synthetic field
   private static int[] $np_ekLQa1;
   // $FF: synthetic field
   private static int $op_sqtzSg;
   public int a;
   // $FF: synthetic field
   private static String $s_QFilsd;

   public cA(int var1, int var2) {
      this.a = $np_ekLQa1[0];
      this.E = var1;
      this.bR = this.ca = var2;
      this.d = (boolean)$np_ekLQa1[1];
   }

   static {
      $init_N6VF74();
      $npi_Am86gU();
   }

   // $FF: synthetic method
   private static String $d_JBu1NT7B(byte[] var0) {
      if ($op_sqtzSg != $op_sqtzSg) {
         int var10000 = $op_sqtzSg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-121, -15, 102, -42, 42, -66, -42, -52, 25, 61, 120, 83, -81, -45, 25, -21};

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
   private static void $npi_Am86gU() {
      if ($op_sqtzSg != $op_sqtzSg) {
         int var10000 = $op_sqtzSg;
      }

      String var0 = $s_QFilsd;
      int var1 = var0.length() / 4;
      $np_ekLQa1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_ekLQa1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_N6VF74() {
      if ($op_sqtzSg != $op_sqtzSg) {
         int var10000 = $op_sqtzSg;
      }

      $s_QFilsd = $d_JBu1NT7B(new byte[]{81, -124, -115, -25, -11, 41, 75, -67, 70, -125});
   }
}
