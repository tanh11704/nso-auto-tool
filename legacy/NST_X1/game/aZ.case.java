public final class aZ {
   public int cc;
   public String a;
   // $FF: synthetic field
   private static int $op_okbirD;
   // $FF: synthetic field
   private static String $s_8IfD2K;
   public int a;
   public int bR;
   public int E;
   public boolean d;
   public int bS;
   // $FF: synthetic field
   private static int[] $np_eF7Rwy;

   public aZ(int var1, int var2, int var3, String var4, int var5, boolean var6) {
      switch (var1) {
         case 0:
            this.E = $np_eF7Rwy[0];
            break;
         case 1:
            this.E = $np_eF7Rwy[1];
            break;
         case 2:
            this.E = $np_eF7Rwy[2];
            break;
         case 3:
            this.E = $np_eF7Rwy[3];
            break;
         case 4:
            this.E = $np_eF7Rwy[4];
            break;
         case 5:
            this.E = $np_eF7Rwy[5];
            break;
         case 6:
            this.E = $np_eF7Rwy[6];
      }

      this.bR = var2;
      this.a = var3;
      this.a = var4;
      this.cc = var5;
      this.d = var6;
   }

   static {
      $init_fhcEaO();
      $npi_7fJQ8v();
   }

   // $FF: synthetic method
   private static void $init_fhcEaO() {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      $s_8IfD2K = $d_boRyyMxN(new byte[]{4, 89, 1, -5, 32, 33, -62, -47, 54, -6, 38, 5, -28, 117, -33, -78, -44, -105, 49, 108, -97, 113, -100, 99, 35, -88, -10, -37, 86, -57, 112, -30, -40, -102, 106, 87});
   }

   // $FF: synthetic method
   private static void $npi_7fJQ8v() {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      String var0 = $s_8IfD2K;
      int var1 = var0.length() / 4;
      $np_eF7Rwy = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_eF7Rwy[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_boRyyMxN(byte[] var0) {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{61, 14, 19, 57, -92, 119, 23, 42, 39, -2, 90, -73, 78, -101, -127, 63};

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
