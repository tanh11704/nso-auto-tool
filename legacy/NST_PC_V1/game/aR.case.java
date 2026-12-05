public final class aR {
   public byte o;
   // $FF: synthetic field
   private static String $s_EbF95R;
   public int E;
   // $FF: synthetic field
   private static int[] $np_Xo1Ly5;
   public int bR;
   public byte l;
   public short a;
   // $FF: synthetic field
   private static int $op_zQtGrn;

   public aR(int var1, int var2) {
      this.l = (byte)$np_Xo1Ly5[0];
      this.a = (short)$np_Xo1Ly5[1];
      this.E = var1;
      this.bR = var2;
   }

   public aR(int var1, int var2, int var3) {
      this.l = (byte)$np_Xo1Ly5[0];
      this.a = (short)$np_Xo1Ly5[1];
      this.E = var1;
      this.bR = var2;
      this.o = (byte)var3;
   }

   public aR() {
      this.l = (byte)$np_Xo1Ly5[0];
      this.a = (short)$np_Xo1Ly5[1];
   }

   static {
      $init_jfcGm5();
      $npi_LgvxAe();
   }

   // $FF: synthetic method
   private static void $init_jfcGm5() {
      if ($op_zQtGrn != $op_zQtGrn) {
         int var10000 = $op_zQtGrn;
      }

      $s_EbF95R = $d_GKgQzpHy(new byte[]{113, 66, -79, -34, 100, 75, 104, -125, 42, -78, 37, 71, 119, 112});
   }

   // $FF: synthetic method
   private static String $d_GKgQzpHy(byte[] var0) {
      if ($op_zQtGrn != $op_zQtGrn) {
         int var10000 = $op_zQtGrn;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-8, 124, -41, -119, -115, 57, -14, -106, 112, 81, 51, 113, -103, -109, -80, 0};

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
   private static void $npi_LgvxAe() {
      if ($op_zQtGrn != $op_zQtGrn) {
         int var10000 = $op_zQtGrn;
      }

      String var0 = $s_EbF95R;
      int var1 = var0.length() / 4;
      $np_Xo1Ly5 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Xo1Ly5[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
