public final class bh {
   // $FF: synthetic field
   private static int[] $np_pR3toa;
   public int cc;
   public int bR;
   // $FF: synthetic field
   private static int $op_Ndgefi;
   public int a;
   // $FF: synthetic field
   private static String $s_dIU5T6;
   public int E;
   public int cb;
   public int ca;

   public bh(int var1, int var2) {
      this.cb = $np_pR3toa[0];
      this.E = var1;
      this.bR = var2;
   }

   static {
      $init_CkrVyJ();
      $npi_DZ3GiB();
   }

   // $FF: synthetic method
   private static void $init_CkrVyJ() {
      if ($op_Ndgefi != $op_Ndgefi) {
         int var10000 = $op_Ndgefi;
      }

      $s_dIU5T6 = $d_qwe3pxsA(new byte[]{-83, -40, -50, -52, 0, 0});
   }

   // $FF: synthetic method
   private static String $d_qwe3pxsA(byte[] var0) {
      if ($op_Ndgefi != $op_Ndgefi) {
         int var10000 = $op_Ndgefi;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-120, 92, -120, 37, -49, -62, 54, 90, -50, 92, -119, -82, -128, -126, 22, -113};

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
   private static void $npi_DZ3GiB() {
      if ($op_Ndgefi != $op_Ndgefi) {
         int var10000 = $op_Ndgefi;
      }

      String var0 = $s_dIU5T6;
      int var1 = var0.length() / 4;
      $np_pR3toa = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_pR3toa[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
