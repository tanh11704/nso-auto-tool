public class bH {
   // $FF: synthetic field
   private static String $s_wdvDjI;
   // $FF: synthetic field
   private static int[] $np_03iXOx;
   // $FF: synthetic field
   private static int $op_az18y4;

   static {
      $init_TO2lTn();
      $npi_fCUhLC();
   }

   // $FF: synthetic method
   private static String $d_V3Eh0qv1(byte[] var0) {
      if ($op_az18y4 != $op_az18y4) {
         int var10000 = $op_az18y4;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{46, 20, 59, -127, 29, -92, 19, -40, -80, 28, 45, 0, -127, 18, 97, -79};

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

   public static boolean o(String var0) {
      if ($op_az18y4 != $op_az18y4) {
         int var10000 = $op_az18y4;
      }

      if (bG.G.size() > 0) {
         for(int var1 = $np_03iXOx[0]; var1 < bG.G.size(); ++var1) {
            String var2 = (String)bG.G.elementAt(var1);
            if (var0.toLowerCase().indexOf(var2) != $np_03iXOx[1]) {
               return (boolean)$np_03iXOx[2];
            }
         }
      }

      return (boolean)$np_03iXOx[0];
   }

   // $FF: synthetic method
   private static void $init_TO2lTn() {
      if ($op_az18y4 != $op_az18y4) {
         int var10000 = $op_az18y4;
      }

      $s_wdvDjI = $d_V3Eh0qv1(new byte[]{-81, 52, 53, 22, 101, 49, -118, -47, 27, -107, 110, 30, -59, -38, 115, -16, 63, 113});
   }

   // $FF: synthetic method
   private static void $npi_fCUhLC() {
      if ($op_az18y4 != $op_az18y4) {
         int var10000 = $op_az18y4;
      }

      String var0 = $s_wdvDjI;
      int var1 = var0.length() / 4;
      $np_03iXOx = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_03iXOx[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
