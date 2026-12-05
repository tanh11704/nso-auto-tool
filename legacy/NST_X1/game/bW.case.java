public final class bW extends cp {
   // $FF: synthetic field
   private static String $s_wFvY30;
   // $FF: synthetic field
   private static String $s_j3z6N0;
   public static int hM;
   // $FF: synthetic field
   private static String $s_qggxe5;
   // $FF: synthetic field
   private static String $s_Qz0oM1;
   // $FF: synthetic field
   private static int $op_f80xLR;
   private static long aQ;
   // $FF: synthetic field
   private static String $s_hA9K08;
   // $FF: synthetic field
   private static int[] $np_H4Kf8L;

   static {
      $init_JkqbnE();
      $npi_ggv79l();
   }

   // $FF: synthetic method
   private static void $npi_ggv79l() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      String var0 = $s_wFvY30;
      int var1 = var0.length() / 4;
      $np_H4Kf8L = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_H4Kf8L[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void dG() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      if (aQ == 0L) {
         aQ = System.currentTimeMillis();
      }

      if (System.currentTimeMillis() - aQ >= 2000L) {
         a.b();
         bS.a().bM();
      }
   }

   // $FF: synthetic method
   private static void $init_JkqbnE() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      $s_Qz0oM1 = $d_l9QqI0UT(new byte[]{-26, 47, 8, 38, 19, -6, -54, 47, 77, -103, -102, 57, -1, 37, 104, -102, 101, 114, 18, -39, -101, -52, -87, 88, 98, 14, -114, -20, -80, -29, -48, 103, 40, -62, 7, -110, -9, -47, -9});
      $s_j3z6N0 = $d_l9QqI0UT(new byte[]{86, -36, -95, 115, 45, -6, -51, 80, -77, -67, 16, 0, 62, 40, -20, -18, 24, -78, -26, 70});
      $s_hA9K08 = $d_l9QqI0UT(new byte[]{86, -36, -95, 115, 45, -6, -51, 80, -77, -67, 16, 0, 62, 40, -20, 27, 40});
      $s_qggxe5 = $d_l9QqI0UT(new byte[]{-56, 98, -100, -78, 110});
      $s_wFvY30 = $d_l9QqI0UT(new byte[]{26, 76, -62, -123, -124, -38, 90, -117, -12, 94, 48, -83, -33, -57, 87, -45, -54, -100, 50, 75, 67, -107});
   }

   public final void a(aK var1) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      var1.v($np_H4Kf8L[0]);
      var1.f($np_H4Kf8L[0], $np_H4Kf8L[0], a.h, a.i);
      aJ.d.a(var1, $s_Qz0oM1, a.j, a.k - $np_H4Kf8L[1], $np_H4Kf8L[2]);
      int var2 = a.j - (aJ.e.b($s_j3z6N0) >> $np_H4Kf8L[3]);
      aJ.e.a(var1, $s_hA9K08 + v(), var2, a.k + $np_H4Kf8L[4], $np_H4Kf8L[0]);
   }

   private static String v() {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      switch ((int)(System.currentTimeMillis() / 400L % 4L)) {
         case 1:
            return ".";
         case 2:
            return "..";
         case 3:
            return $s_qggxe5;
         default:
            return "";
      }
   }

   // $FF: synthetic method
   private static String $d_l9QqI0UT(byte[] var0) {
      if ($op_f80xLR != $op_f80xLR) {
         int var10000 = $op_f80xLR;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-42, 65, -103, -52, -9, -50, 85, 27, 110, -78, 0, -14, 88, 65, 47, 71};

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
