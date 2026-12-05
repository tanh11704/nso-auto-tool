public final class bl {
   public short[] g;
   // $FF: synthetic field
   private static String $s_ilG4sx;
   public short h;
   // $FF: synthetic field
   private static int[] $np_VAjYG7;
   public String[] k;
   public String[] l;
   // $FF: synthetic field
   private static int $op_4YdLb7;
   public String[] m;
   public int E;

   public bl(short var1, byte var2, String var3, String var4, String[] var5, short[] var6, short var7) {
      this.E = var2;
      this.k = aJ.e.a(var3, $np_VAjYG7[0]);
      this.l = aJ.g.a(var4, $np_VAjYG7[0]);
      this.m = var5;
      this.g = var6;
      this.h = var7;
   }

   static {
      $init_WTmX6z();
      $npi_vSFBOr();
   }

   // $FF: synthetic method
   private static String $d_N8ZDCfd5(byte[] var0) {
      if ($op_4YdLb7 != $op_4YdLb7) {
         int var10000 = $op_4YdLb7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{50, 82, 38, -4, 99, 16, 66, -52, 83, 26, -84, 26, 2, -69, -15, 108};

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
   private static void $npi_vSFBOr() {
      if ($op_4YdLb7 != $op_4YdLb7) {
         int var10000 = $op_4YdLb7;
      }

      String var0 = $s_ilG4sx;
      int var1 = var0.length() / 4;
      $np_VAjYG7 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_VAjYG7[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_WTmX6z() {
      if ($op_4YdLb7 != $op_4YdLb7) {
         int var10000 = $op_4YdLb7;
      }

      $s_ilG4sx = $d_N8ZDCfd5(new byte[]{-50, -13, 110, -54, -90, 24, 25});
   }
}
