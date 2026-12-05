public final class cd {
   private static String B;
   // $FF: synthetic field
   private static int[] $np_HbLZsc;
   // $FF: synthetic field
   private static String $s_l4zNDV;
   // $FF: synthetic field
   private static int $op_69nfHj;
   public static boolean b;
   public static int bR;
   public static boolean a;
   private static String a;

   static {
      $init_MuWYSu();
      $npi_94IGYc();
   }

   public static void a(aL var0) {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      String var1 = a;
      if (cF.hC != null) {
         var1 = cF.hC;
      }

      if (a && (!b || bR <= $np_HbLZsc[2]) && !bP.cI) {
         aF.a(a.j - $np_HbLZsc[3], $np_HbLZsc[4], $np_HbLZsc[5], $np_HbLZsc[6], var0);
         if (b) {
            a.a(a.j - aK.o.c(var1) / $np_HbLZsc[7] - $np_HbLZsc[4], $np_HbLZsc[8], var0, (boolean)$np_HbLZsc[9]);
            aK.o.a(var0, var1, a.j + $np_HbLZsc[10], $np_HbLZsc[11], $np_HbLZsc[7]);
            return;
         }

         if (B != null) {
            aK.o.a(var0, var1, a.j, $np_HbLZsc[12], $np_HbLZsc[7]);
            aK.i.a(var0, B, a.j, $np_HbLZsc[13], $np_HbLZsc[7]);
            return;
         }

         aK.o.a(var0, var1, a.j, $np_HbLZsc[11], $np_HbLZsc[7]);
      }

   }

   // $FF: synthetic method
   private static void $npi_94IGYc() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      String var0 = $s_l4zNDV;
      int var1 = var0.length() / 4;
      $np_HbLZsc = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_HbLZsc[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_MuWYSu() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      $s_l4zNDV = $d_tDYg7OZc(new byte[]{-22, 117, -127, -47, 68, 27, 68, 109, -105, -128, -108, -10, -120, 42, 120, -47, -6, -91, 113, 0, 110, 75, 9, -33, 9, 48, 68, 53, -6, -110, 72, -127, 74, -41, 33, 48, -92, 93, -7, 15, 127, -32, 52, 69, -86, -49, -104, 113, -102, 122, 17, 96, -44, 25, -87, 63, -81, 48, -4, 39});
   }

   // $FF: synthetic method
   private static String $d_tDYg7OZc(byte[] var0) {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-50, -76, 47, 36, -23, 125, 39, 29, -45, -38, -52, -92, -117, 48, -77, -103};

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

   public static void ib() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      a = "";
      B = null;
      b = (boolean)$np_HbLZsc[9];
      bR = $np_HbLZsc[9];
      a = (boolean)$np_HbLZsc[9];
   }

   public static void a(String var0, String var1, int var2) {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      if (var0 != null) {
         a = (boolean)$np_HbLZsc[0];
         a = var0;
         B = var1;
         bR = var2;
      }

   }

   public static void ag(String var0) {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      a(var0, (String)null, $np_HbLZsc[1]);
      b = (boolean)$np_HbLZsc[0];
   }

   public static void ia() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      a(bM.W, (String)null, $np_HbLZsc[1]);
      b = (boolean)$np_HbLZsc[0];
   }
}
