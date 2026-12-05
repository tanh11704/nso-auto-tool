public final class cB {
   public boolean d;
   public int a;
   public int ca;
   public int bR;
   // $FF: synthetic field
   private static int $op_Z9y62Q;
   public int E;
   // $FF: synthetic field
   private static int[] $np_y6Y7At;
   // $FF: synthetic field
   private static String $s_wvWtPk;

   public cB(int var1, int var2) {
      this.a = $np_y6Y7At[0];
      this.E = var1;
      this.bR = this.ca = var2;
      this.d = (boolean)$np_y6Y7At[1];
   }

   static {
      $init_R8ntb1();
      $npi_PlOj7C();
   }

   // $FF: synthetic method
   private static void $npi_PlOj7C() {
      if ($op_Z9y62Q != $op_Z9y62Q) {
         int var10000 = $op_Z9y62Q;
      }

      String var0 = $s_wvWtPk;
      int var1 = var0.length() / 4;
      $np_y6Y7At = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_y6Y7At[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_occhQSFX(byte[] var0) {
      if ($op_Z9y62Q != $op_Z9y62Q) {
         int var10000 = $op_Z9y62Q;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-123, -39, 124, -110, -1, 14, -19, -64, 92, -96, -1, -72, -62, 55, 50, -56};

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
   private static void $init_R8ntb1() {
      if ($op_Z9y62Q != $op_Z9y62Q) {
         int var10000 = $op_Z9y62Q;
      }

      $s_wvWtPk = $d_occhQSFX(new byte[]{23, 43, -65, -18, 3, -94, -108, 100, 70, -125});
   }
}
