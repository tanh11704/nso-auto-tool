public final class an {
   public bp a;
   // $FF: synthetic field
   private static int[] $np_NwreHQ;
   public static bp[] a;
   // $FF: synthetic field
   private static String $s_aTHe6f;
   // $FF: synthetic field
   private static int $op_JbgAdV;
   public int a;
   public int bR;
   public short b;

   public an(byte var1, int var2, int var3, short var4) {
      this.a = a[var1];
      this.bR = var2;
      this.a = var3 / $np_NwreHQ[0];
      this.b = var4;
   }

   static {
      $init_Spo7ad();
      $npi_jg8UJe();
   }

   // $FF: synthetic method
   private static String $d_BudfvEit(byte[] var0) {
      if ($op_JbgAdV != $op_JbgAdV) {
         int var10000 = $op_JbgAdV;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-118, 76, -36, 98, -70, -9, 97, -17, -110, 105, -84, 90, -25, -50, 1, 37};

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
   private static void $init_Spo7ad() {
      if ($op_JbgAdV != $op_JbgAdV) {
         int var10000 = $op_JbgAdV;
      }

      $s_aTHe6f = $d_BudfvEit(new byte[]{-24, -19, -119, -112, 115, 35, -120});
   }

   // $FF: synthetic method
   private static void $npi_jg8UJe() {
      if ($op_JbgAdV != $op_JbgAdV) {
         int var10000 = $op_JbgAdV;
      }

      String var0 = $s_aTHe6f;
      int var1 = var0.length() / 4;
      $np_NwreHQ = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_NwreHQ[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
