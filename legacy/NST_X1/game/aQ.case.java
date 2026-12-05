public final class aQ {
   // $FF: synthetic field
   private static int $op_gGWsQn;
   // $FF: synthetic field
   private static String $s_Hwg3dQ;
   public short a;
   public int bR;
   // $FF: synthetic field
   private static int[] $np_sXUVwE;
   public byte l;
   public int E;
   public byte o;

   public aQ(int var1, int var2) {
      this.l = (byte)$np_sXUVwE[0];
      this.a = (short)$np_sXUVwE[1];
      this.E = var1;
      this.bR = var2;
   }

   public aQ(int var1, int var2, int var3) {
      this.l = (byte)$np_sXUVwE[0];
      this.a = (short)$np_sXUVwE[1];
      this.E = var1;
      this.bR = var2;
      this.o = (byte)var3;
   }

   public aQ() {
      this.l = (byte)$np_sXUVwE[0];
      this.a = (short)$np_sXUVwE[1];
   }

   static {
      $init_l0O0hb();
      $npi_1EcZhX();
   }

   // $FF: synthetic method
   private static String $d_JrZBittd(byte[] var0) {
      if ($op_gGWsQn != $op_gGWsQn) {
         int var10000 = $op_gGWsQn;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{34, 6, -87, -105, 65, 46, -31, -64, 87, 69, -1, -118, -11, 60, 37, -45};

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
   private static void $init_l0O0hb() {
      if ($op_gGWsQn != $op_gGWsQn) {
         int var10000 = $op_gGWsQn;
      }

      $s_Hwg3dQ = $d_JrZBittd(new byte[]{-75, -12, -75, -25, -29, 77, -42, 101, -8, -40, 5, -28, 119, 112});
   }

   // $FF: synthetic method
   private static void $npi_1EcZhX() {
      if ($op_gGWsQn != $op_gGWsQn) {
         int var10000 = $op_gGWsQn;
      }

      String var0 = $s_Hwg3dQ;
      int var1 = var0.length() / 4;
      $np_sXUVwE = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_sXUVwE[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
