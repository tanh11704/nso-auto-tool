public final class aH {
   public byte l;
   public byte m;
   // $FF: synthetic field
   private static int $op_BcVoxa;
   public short e;
   public short g;
   public short f;
   // $FF: synthetic field
   private static int[] $np_AJCUst;
   // $FF: synthetic field
   private static String $s_CMD35F;

   public aH(int var1, int var2, int var3) {
      this.m = (byte)$np_AJCUst[0];
      this.e = (short)var3;
      this.f = (short)var1;
      this.g = (short)var2;
   }

   static {
      $init_7VH65L();
      $npi_i2z8P0();
   }

   // $FF: synthetic method
   private static void $npi_i2z8P0() {
      if ($op_BcVoxa != $op_BcVoxa) {
         int var10000 = $op_BcVoxa;
      }

      String var0 = $s_CMD35F;
      int var1 = var0.length() / 4;
      $np_AJCUst = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_AJCUst[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_DZMwYwGH(byte[] var0) {
      if ($op_BcVoxa != $op_BcVoxa) {
         int var10000 = $op_BcVoxa;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-98, -126, -76, 68, -48, 91, 15, -123, 29, -21, -98, 83, 44, -107, 87, 108};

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
   private static void $init_7VH65L() {
      if ($op_BcVoxa != $op_BcVoxa) {
         int var10000 = $op_BcVoxa;
      }

      $s_CMD35F = $d_DZMwYwGH(new byte[]{-38, 17, 44, 126, 0, 0});
   }
}
