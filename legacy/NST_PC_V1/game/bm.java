public final class bm {
   public int E;
   public String[] m;
   public short[] g;
   public String[] k;
   public short h;
   public String[] l;
   // $FF: synthetic field
   private static int[] $np_Qd41Up;
   // $FF: synthetic field
   private static String $s_6vaUuj;
   // $FF: synthetic field
   private static int $op_c7HLpI;

   public bm(short var1, byte var2, String var3, String var4, String[] var5, short[] var6, short var7) {
      this.E = var2;
      this.k = aK.e.a(var3, $np_Qd41Up[0]);
      this.l = aK.g.a(var4, $np_Qd41Up[0]);
      this.m = var5;
      this.g = var6;
      this.h = var7;
   }

   static {
      $init_KtgwX8();
      $npi_ocF1PD();
   }

   // $FF: synthetic method
   private static void $init_KtgwX8() {
      if ($op_c7HLpI != $op_c7HLpI) {
         int var10000 = $op_c7HLpI;
      }

      $s_6vaUuj = $d_vhefAq7z(new byte[]{-42, 63, 74, 110, -44, 24, 25});
   }

   // $FF: synthetic method
   private static String $d_vhefAq7z(byte[] var0) {
      if ($op_c7HLpI != $op_c7HLpI) {
         int var10000 = $op_c7HLpI;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-24, -39, -119, 62, 4, 115, 44, 95, 73, -91, -21, -35, 35, 14, 80, 127};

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
   private static void $npi_ocF1PD() {
      if ($op_c7HLpI != $op_c7HLpI) {
         int var10000 = $op_c7HLpI;
      }

      String var0 = $s_6vaUuj;
      int var1 = var0.length() / 4;
      $np_Qd41Up = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Qd41Up[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
