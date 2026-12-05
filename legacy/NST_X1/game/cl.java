public final class cl {
   public boolean b;
   public int bR;
   // $FF: synthetic field
   private static int[] $np_U3pgs3;
   // $FF: synthetic field
   private static String $s_7H5mAp;
   // $FF: synthetic field
   private static int $op_edBMgM;
   public boolean a;

   public cl() {
      this.bR = $np_U3pgs3[0];
      this.b = (boolean)$np_U3pgs3[1];
   }

   static {
      $init_pZy4pq();
      $npi_K1JsLp();
   }

   // $FF: synthetic method
   private static void $npi_K1JsLp() {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      String var0 = $s_7H5mAp;
      int var1 = var0.length() / 4;
      $np_U3pgs3 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_U3pgs3[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_pZy4pq() {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      $s_7H5mAp = $d_hmUKayyd(new byte[]{-117, 114, -73, 15, -21, 29, -19, -90, -97, -121, 34, 103, 63, 112});
   }

   // $FF: synthetic method
   private static String $d_hmUKayyd(byte[] var0) {
      if ($op_edBMgM != $op_edBMgM) {
         int var10000 = $op_edBMgM;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{95, -94, 76, -87, -70, -8, -21, -120, 64, -66, 30, -73, 54, 13, -123, -94};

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
