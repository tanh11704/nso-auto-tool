public final class aV {
   public byte A;
   public short M;
   public boolean cn;
   // $FF: synthetic field
   private static String $s_HyVRIU;
   public byte z;
   public short N;
   public String C;
   public String D;
   public byte y;
   // $FF: synthetic field
   private static int $op_5Co7rZ;
   // $FF: synthetic field
   private static int[] $np_CgxmrN;
   public short L;

   public aV(short var1, byte var2, byte var3, String var4, String var5, byte var6, short var7, short var8, boolean var9) {
      this.L = var1;
      this.y = var2;
      this.z = var3;
      this.C = var4 + " (" + this.L + ")";
      this.D = var5;
      this.A = var6;
      this.M = var7;
      this.N = var8;
      this.cn = var9;
   }

   static {
      $init_p8kNfe();
      $npi_WGHggn();
   }

   // $FF: synthetic method
   private static void $npi_WGHggn() {
      if ($op_5Co7rZ != $op_5Co7rZ) {
         int var10000 = $op_5Co7rZ;
      }

      String var0 = $s_HyVRIU;
      int var1 = var0.length() / 4;
      $np_CgxmrN = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_CgxmrN[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_gOc3HR8d(byte[] var0) {
      if ($op_5Co7rZ != $op_5Co7rZ) {
         int var10000 = $op_5Co7rZ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{109, -13, -36, -105, -23, -104, -123, -127, -65, -102, -124, 0, 82, 16, 57, -109};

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

   public final boolean ax() {
      if ($op_5Co7rZ != $op_5Co7rZ) {
         int var10000 = $op_5Co7rZ;
      }

      return (boolean)(this.y >= $np_CgxmrN[3] && this.y <= $np_CgxmrN[4] ? $np_CgxmrN[1] : $np_CgxmrN[2]);
   }

   public final boolean aw() {
      if ($op_5Co7rZ != $op_5Co7rZ) {
         int var10000 = $op_5Co7rZ;
      }

      return (boolean)(this.y >= 0 && this.y <= $np_CgxmrN[0] ? $np_CgxmrN[1] : $np_CgxmrN[2]);
   }

   // $FF: synthetic method
   private static void $init_p8kNfe() {
      if ($op_5Co7rZ != $op_5Co7rZ) {
         int var10000 = $op_5Co7rZ;
      }

      $s_HyVRIU = $d_gOc3HR8d(new byte[]{-6, 122, 53, 62, 78, 92, -37, 48, -41, 51, -100, -30, 79, -128, 23, 59, 42, -86, -59, -8, 37, 64});
   }
}
