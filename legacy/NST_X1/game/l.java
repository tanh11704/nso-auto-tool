public class l implements Runnable {
   // $FF: synthetic field
   private static String $s_a8JyWp;
   private int Z;
   // $FF: synthetic field
   private static int $op_LvQMCu;
   // $FF: synthetic field
   private static int[] $np_sKgXas;

   public l(int var1) {
      this.Z = var1;
   }

   static {
      $init_HkbeXD();
      $npi_7GccAk();
   }

   // $FF: synthetic method
   private static void $npi_7GccAk() {
      if ($op_LvQMCu != $op_LvQMCu) {
         int var10000 = $op_LvQMCu;
      }

      String var0 = $s_a8JyWp;
      int var1 = var0.length() / 4;
      $np_sKgXas = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_sKgXas[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_HkbeXD() {
      if ($op_LvQMCu != $op_LvQMCu) {
         int var10000 = $op_LvQMCu;
      }

      $s_a8JyWp = $d_O5ATc3fg(new byte[]{-45, 111, -118, 32, 31, -111, -103, -51, 0, 30});
   }

   // $FF: synthetic method
   private static String $d_O5ATc3fg(byte[] var0) {
      if ($op_LvQMCu != $op_LvQMCu) {
         int var10000 = $op_LvQMCu;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{46, 28, -116, -3, -95, 97, -79, 25, -6, -59, 126, -93, 56, 102, -27, -118};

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

   public void run() {
      if ($op_LvQMCu != $op_LvQMCu) {
         int var10000 = $op_LvQMCu;
      }

      for(int var1 = $np_sKgXas[0]; var1 < this.Z; ++var1) {
         bO.e($np_sKgXas[1], $np_sKgXas[0], $np_sKgXas[0]);
         bO.fL = $np_sKgXas[0];
         bJ.a().dE();

         try {
            Thread.sleep(B.Q);
         } catch (InterruptedException var2) {
            var2.printStackTrace();
         }

         if (var1 > B.aQ) {
            break;
         }
      }

   }
}
