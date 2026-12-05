public final class aG {
   // $FF: synthetic field
   private static int[] $np_prq93n;
   public aI[] a;
   // $FF: synthetic field
   private static String $s_CtMorE;
   // $FF: synthetic field
   private static int $op_Yo6OjK;

   public aG(int var1) {
      if (var1 == 0) {
         this.a = new aI[$np_prq93n[0]];
      }

      if (var1 == $np_prq93n[1]) {
         this.a = new aI[$np_prq93n[2]];
      }

      if (var1 == $np_prq93n[3]) {
         this.a = new aI[$np_prq93n[4]];
      }

      if (var1 == $np_prq93n[5]) {
         this.a = new aI[$np_prq93n[3]];
      }

   }

   static {
      $init_A7wfpn();
      $npi_rBppqB();
   }

   // $FF: synthetic method
   private static void $npi_rBppqB() {
      if ($op_Yo6OjK != $op_Yo6OjK) {
         int var10000 = $op_Yo6OjK;
      }

      String var0 = $s_CtMorE;
      int var1 = var0.length() / 4;
      $np_prq93n = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_prq93n[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_A7wfpn() {
      if ($op_Yo6OjK != $op_Yo6OjK) {
         int var10000 = $op_Yo6OjK;
      }

      $s_CtMorE = $d_OjhU1IUW(new byte[]{16, 58, -49, 16, 117, -35, -51, 56, 56, -42, -61, -110, -79, 13, 13, -51, -64, -22, 63, -50, 69, -115, -99, 78, -56, 42});
   }

   // $FF: synthetic method
   private static String $d_OjhU1IUW(byte[] var0) {
      if ($op_Yo6OjK != $op_Yo6OjK) {
         int var10000 = $op_Yo6OjK;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-82, 37, -16, -66, 65, 85, -55, 33, -15, 83, 18, -95, 12, 74, -18, 0};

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
