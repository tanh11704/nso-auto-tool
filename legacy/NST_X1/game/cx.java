public final class cx {
   public String A;
   // $FF: synthetic field
   private static String $s_2nnS6I;
   // $FF: synthetic field
   private static int $op_OMc3se;
   public boolean c;
   public short e;
   public short f;
   // $FF: synthetic field
   private static int[] $np_GZxihB;

   public cx(String var1, short var2, short var3) {
      this.c = (boolean)$np_GZxihB[0];
      this.e = var2;
      this.f = var3;
      this.A = var1;
   }

   static {
      $init_0G0hhC();
      $npi_S82irb();
   }

   // $FF: synthetic method
   private static String $d_5ikVYdJX(byte[] var0) {
      if ($op_OMc3se != $op_OMc3se) {
         int var10000 = $op_OMc3se;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{100, 24, 83, -78, -113, 54, 10, 37, 30, 49, -75, -122, 6, -60, -15, 90};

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
   private static void $init_0G0hhC() {
      if ($op_OMc3se != $op_OMc3se) {
         int var10000 = $op_OMc3se;
      }

      $s_2nnS6I = $d_5ikVYdJX(new byte[]{-42, -96, 81, -117, 0, 0});
   }

   // $FF: synthetic method
   private static void $npi_S82irb() {
      if ($op_OMc3se != $op_OMc3se) {
         int var10000 = $op_OMc3se;
      }

      String var0 = $s_2nnS6I;
      int var1 = var0.length() / 4;
      $np_GZxihB = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_GZxihB[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
