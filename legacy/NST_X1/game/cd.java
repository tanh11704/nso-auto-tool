public final class cd {
   public String u;
   public int a;
   // $FF: synthetic field
   private static int[] $np_HbLZsc;
   // $FF: synthetic field
   private static String $s_frHr8a;
   // $FF: synthetic field
   private static int $op_69nfHj;
   aJ b;

   public cd(String var1) {
      this.b = aJ.i;
      this.u = var1;
      this.a = $np_HbLZsc[0];
   }

   public cd(String var1, aJ var2, int var3) {
      this.b = var2;
      this.u = var1;
      this.a = var3;
   }

   static {
      $init_MuWYSu();
      $npi_94IGYc();
   }

   // $FF: synthetic method
   private static String $d_tDYg7OZc(byte[] var0) {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-16, -117, -72, -79, -84, -127, 116, 56, 4, -15, 126, 23, -63, 32, 117, 3};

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
   private static void $npi_94IGYc() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      String var0 = $s_frHr8a;
      int var1 = var0.length() / 4;
      $np_HbLZsc = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_HbLZsc[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_MuWYSu() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      $s_frHr8a = $d_tDYg7OZc(new byte[]{65, -8, 41, -26, 0, 20});
   }
}
