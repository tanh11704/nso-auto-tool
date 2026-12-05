public final class aj {
   // $FF: synthetic field
   private static String $s_zW50Yo;
   // $FF: synthetic field
   private static int $op_vk0VDc;
   public int[] I;
   // $FF: synthetic field
   private static int[] $np_eSWZNS;

   public aj() {
      this.I = new int[$np_eSWZNS[0]];
   }

   static {
      $init_5zWgnm();
      $npi_VkKPwe();
   }

   // $FF: synthetic method
   private static void $npi_VkKPwe() {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      String var0 = $s_zW50Yo;
      int var1 = var0.length() / 4;
      $np_eSWZNS = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_eSWZNS[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_5zWgnm() {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      $s_zW50Yo = $d_EVV9Ocw6(new byte[]{11, -114, -14, 32, 0, 3});
   }

   // $FF: synthetic method
   private static String $d_EVV9Ocw6(byte[] var0) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-38, 65, -87, -47, 102, -114, -122, 118, -45, -30, -62, 27, 80, 56, -3, -101};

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
