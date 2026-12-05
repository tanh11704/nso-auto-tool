public final class ai {
   // $FF: synthetic field
   private static int[] $np_1EHxJs;
   // $FF: synthetic field
   private static int $op_p7kGZJ;
   // $FF: synthetic field
   private static String $s_SvQl6Z;
   public int[] N;

   public ai() {
      this.N = new int[$np_1EHxJs[0]];
   }

   static {
      $init_17qLi8();
      $npi_H2QiAV();
   }

   // $FF: synthetic method
   private static void $init_17qLi8() {
      if ($op_p7kGZJ != $op_p7kGZJ) {
         int var10000 = $op_p7kGZJ;
      }

      $s_SvQl6Z = $d_IehFA1ED(new byte[]{93, 75, 57, -105, 0, 3});
   }

   // $FF: synthetic method
   private static void $npi_H2QiAV() {
      if ($op_p7kGZJ != $op_p7kGZJ) {
         int var10000 = $op_p7kGZJ;
      }

      String var0 = $s_SvQl6Z;
      int var1 = var0.length() / 4;
      $np_1EHxJs = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_1EHxJs[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_IehFA1ED(byte[] var0) {
      if ($op_p7kGZJ != $op_p7kGZJ) {
         int var10000 = $op_p7kGZJ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-8, -25, -60, -91, 81, -67, 1, -74, 24, -74, -95, 99, -121, -40, -72, -104};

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
