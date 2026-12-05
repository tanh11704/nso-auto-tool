public final class cd {
   private static String a;
   // $FF: synthetic field
   private static int $op_69nfHj;
   public static boolean b;
   public static int bR;
   // $FF: synthetic field
   private static String $s_l4zNDV;
   private static String B;
   // $FF: synthetic field
   private static int[] $np_HbLZsc;
   public static boolean a;

   static {
      $init_MuWYSu();
      $npi_94IGYc();
   }

   // $FF: synthetic method
   private static String $d_tDYg7OZc(byte[] var0) {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{23, -119, -2, -103, 28, 123, -42, -96, 56, -56, 96, 30, -70, 55, 111, 67};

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

   public static void ia() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      a(bM.W, (String)null, $np_HbLZsc[1]);
      b = (boolean)$np_HbLZsc[0];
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

   public static void ag(String var0) {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      a(var0, (String)null, $np_HbLZsc[1]);
      b = (boolean)$np_HbLZsc[0];
   }

   // $FF: synthetic method
   private static void $init_MuWYSu() {
      if ($op_69nfHj != $op_69nfHj) {
         int var10000 = $op_69nfHj;
      }

      $s_l4zNDV = $d_tDYg7OZc(new byte[]{-114, -28, 109, -123, 107, -20, -112, 37, -74, 67, 42, -87, 4, -15, -94, 58, 30, 52, -99, 86, 97, -68, -1, -105, -36, -13, -6, 86, 118, 73, -110, 106, 46, 70, -51, 102, -117, -82, 15, 71, 46, 35, -118, 38, 38, 26, 66, -102, -2, -67, -3, 54, -5, -22, 95, 119, -2, -13, -4, 39});
   }
}
