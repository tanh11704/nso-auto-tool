public class k implements Runnable {
   // $FF: synthetic field
   private static String $s_B7y1iv;
   // $FF: synthetic field
   private static String $s_tgsF26;
   // $FF: synthetic field
   private static String $s_uL71gs;
   // $FF: synthetic field
   private static String $s_n1kevT;
   // $FF: synthetic field
   private static String $s_Uhksuy;
   // $FF: synthetic field
   private static int[] $np_mmrLsA;
   // $FF: synthetic field
   private static int $op_1FgiaE;

   static {
      $init_M92kkM();
      $npi_1Qh3Mi();
   }

   // $FF: synthetic method
   private static void $npi_1Qh3Mi() {
      if ($op_1FgiaE != $op_1FgiaE) {
         int var10000 = $op_1FgiaE;
      }

      String var0 = $s_tgsF26;
      int var1 = var0.length() / 4;
      $np_mmrLsA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_mmrLsA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_bcpP1POZ(byte[] var0) {
      if ($op_1FgiaE != $op_1FgiaE) {
         int var10000 = $op_1FgiaE;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{90, 121, -101, -72, 7, 111, -102, 123, -35, 19, -109, -91, 56, 78, -41, -8};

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
      if ($op_1FgiaE != $op_1FgiaE) {
         int var10000 = $op_1FgiaE;
      }

      cu var1 = Q.a();

      for(int var2 = $np_mmrLsA[0]; var2 < var1.size(); ++var2) {
         if (!B.aH) {
            B.m($s_Uhksuy);
            return;
         }

         String var5 = (String)var1.elementAt(var2);
         String var3;
         if (y.a(var3 = var5.substring(var5.indexOf(".") + $np_mmrLsA[1]).trim()) != null) {
            int var4;
            if ((var4 = Q.b(var3)) == $np_mmrLsA[2]) {
               var4 = cv.f($np_mmrLsA[3], $np_mmrLsA[4]);
            }

            ad.a().a(var3, aM.f().i(), String.valueOf(var4));
            bK.a().f(var3, String.valueOf(var4));
            B.n(var3);
         } else {
            B.m($s_B7y1iv + var3 + $s_uL71gs);
         }
      }

      B.m($s_n1kevT);
      B.aH = (boolean)$np_mmrLsA[0];
   }

   // $FF: synthetic method
   private static void $init_M92kkM() {
      if ($op_1FgiaE != $op_1FgiaE) {
         int var10000 = $op_1FgiaE;
      }

      $s_Uhksuy = $d_bcpP1POZ(new byte[]{38, -60, 53, -103, -71, 13, -70, -128, -97, 105, -109, 16, 75, -56, -107, 64, 108, -41, 110, 13, -121, 22, -34, 118});
      $s_B7y1iv = $d_bcpP1POZ(new byte[]{29, 127, 61, -106, -71, 13, -70, -77, -120, 26, -36, -97, 86, 16, -100, -92, 72, 103, -17, 89, 88, 83, -22, -61, 61, 99, 64, -38, 79, 30, -22});
      $s_uL71gs = $d_bcpP1POZ(new byte[]{-62, 115, 110, -35, -71, 13, -70, -70, -120, 102, 34, -40, 70, 81, 75, -124, -96, -41, -100, -77, 61, -101, 83, -123, 118, -39});
      $s_n1kevT = $d_bcpP1POZ(new byte[]{-90, -105, 61, -95, -21, 56, 2, -84, 109, 83, 34, -56, 64, -62, -25, -35, 117, 18});
      $s_tgsF26 = $d_bcpP1POZ(new byte[]{-30, -25, -8, 66, -53, -76, -102, 32, 16, -3, 2, 127, -33, 48, 14, -8, 50, 55, 8, 26, 52, -119});
   }
}
