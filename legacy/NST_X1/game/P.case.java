public class P extends c {
   // $FF: synthetic field
   private static int $op_naThZc;
   // $FF: synthetic field
   private static String $s_Neyqts;
   // $FF: synthetic field
   private static String $s_naYtco;
   // $FF: synthetic field
   private static int[] $np_meC6qC;
   // $FF: synthetic field
   private static String $s_BoKCNg;

   static {
      $init_Ml5MKX();
      $npi_b6HQiY();
   }

   public final void bw() {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      super.s();
   }

   // $FF: synthetic method
   private static void $init_Ml5MKX() {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      $s_BoKCNg = $d_NvPeUp0r(new byte[]{-108, 118, 105, -103, 78, 51, 17});
      $s_Neyqts = $d_NvPeUp0r(new byte[]{109, 124, 111, -111, 79, 115, -121, -10, 9, -94, 104, 83, 13, 121, -100, -64, 25, 23, -33, -97, 83, -18});
      $s_naYtco = $d_NvPeUp0r(new byte[]{44, -25, -5, 7, 111, -127, 32, -104, 23, -82, 84, -127, 112, -80, -66, -36, -4, 55, 10, -20, 95, -47, 79, -13, 122, -35, -63, 16, -35, 35, 77, -113, 100, -34, 78});
   }

   // $FF: synthetic method
   private static void $npi_b6HQiY() {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      String var0 = $s_naYtco;
      int var1 = var0.length() / 4;
      $np_meC6qC = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_meC6qC[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   protected void G() {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      if (aL.f().cz <= 0) {
         a((boolean)$np_meC6qC[0]);
      } else if (aL.f().j($np_meC6qC[1]) == $np_meC6qC[2]) {
         if (aL.f().j($np_meC6qC[3]) == $np_meC6qC[2]) {
            bO.e($np_meC6qC[4], $np_meC6qC[5], $np_meC6qC[5]);
            bJ.a().c($np_meC6qC[4], $np_meC6qC[5], $np_meC6qC[5]);
            y.b(1000L);
         } else {
            aL.g(bO.a($np_meC6qC[4]).ck, bO.a($np_meC6qC[4]).cl + $np_meC6qC[6]);
            y.b(500L);
            bJ.a().G(aL.b($np_meC6qC[3]).eQ);
            y.b(2500L);
         }
      } else {
         B.o($s_BoKCNg);
         B.c = null;
      }
   }

   // $FF: synthetic method
   private static String $d_NvPeUp0r(byte[] var0) {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-80, -109, 114, -100, 74, -33, 31, 126, -67, -22, 121, -1, -49, 78, 20, 17};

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

   public String toString() {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      return $s_Neyqts;
   }
}
