public class bI {
   // $FF: synthetic field
   private static int[] $np_qFRFGh;
   // $FF: synthetic field
   private static int $op_jU3IDi;
   // $FF: synthetic field
   private static String $s_RgPmiE;

   static {
      $init_kgbYJY();
      $npi_egWRJd();
   }

   // $FF: synthetic method
   private static String $d_7T9BmDZV(byte[] var0) {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{39, -64, -44, -58, 121, 18, -57, -94, 39, 101, 100, 103, 78, 119, -42, 38};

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
   private static void $npi_egWRJd() {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      String var0 = $s_RgPmiE;
      int var1 = var0.length() / 4;
      $np_qFRFGh = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qFRFGh[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_kgbYJY() {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      $s_RgPmiE = $d_7T9BmDZV(new byte[]{-31, -87, 14, -58, 46, 87, -77, 67, -27, -123, -64, -114, 112, 8, 114, -86, 63, 113});
   }

   public static boolean n(String var0) {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      if (bH.H.size() > 0) {
         for(int var1 = $np_qFRFGh[0]; var1 < bH.H.size(); ++var1) {
            String var2 = (String)bH.H.elementAt(var1);
            if (var0.toLowerCase().indexOf(var2) != $np_qFRFGh[1]) {
               return (boolean)$np_qFRFGh[2];
            }
         }
      }

      return (boolean)$np_qFRFGh[0];
   }
}
