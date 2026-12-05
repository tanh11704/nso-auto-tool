public final class cc {
   // $FF: synthetic field
   private static String $s_3szT5k;
   public static int bR;
   // $FF: synthetic field
   private static int[] $np_0xlyo1;
   // $FF: synthetic field
   private static int $op_XdFbrc;
   public static boolean a;
   private static String B;
   public static boolean b;
   private static String a;

   static {
      $init_8cStJH();
      $npi_DjVrTf();
   }

   public static void ag(String var0) {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      a(var0, (String)null, $np_0xlyo1[1]);
      b = (boolean)$np_0xlyo1[0];
   }

   public static void a(String var0, String var1, int var2) {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      if (var0 != null) {
         a = (boolean)$np_0xlyo1[0];
         a = var0;
         B = var1;
         bR = var2;
      }

   }

   public static void a(aK var0) {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      String var1 = a;
      if (cE.hC != null) {
         var1 = cE.hC;
      }

      if (a && (!b || bR <= $np_0xlyo1[2]) && !bO.cK) {
         aE.a(a.j - $np_0xlyo1[3], $np_0xlyo1[4], $np_0xlyo1[5], $np_0xlyo1[6], var0);
         if (b) {
            a.a(a.j - aJ.o.b(var1) / $np_0xlyo1[7] - $np_0xlyo1[4], $np_0xlyo1[8], var0, (boolean)$np_0xlyo1[9]);
            aJ.o.a(var0, var1, a.j + $np_0xlyo1[10], $np_0xlyo1[11], $np_0xlyo1[7]);
            return;
         }

         if (B != null) {
            aJ.o.a(var0, var1, a.j, $np_0xlyo1[12], $np_0xlyo1[7]);
            aJ.i.a(var0, B, a.j, $np_0xlyo1[13], $np_0xlyo1[7]);
            return;
         }

         aJ.o.a(var0, var1, a.j, $np_0xlyo1[11], $np_0xlyo1[7]);
      }

   }

   // $FF: synthetic method
   private static void $npi_DjVrTf() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      String var0 = $s_3szT5k;
      int var1 = var0.length() / 4;
      $np_0xlyo1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_0xlyo1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_8cStJH() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      $s_3szT5k = $d_4DW5frNw(new byte[]{75, -84, -102, -22, 97, 46, -44, -37, -4, 124, -86, 23, 85, 105, -112, 31, -37, 124, 106, 59, 103, 126, -105, -23, -10, -52, 122, -44, 39, 65, -96, 79, -21, 10, 58, 11, -127, -84, 103, 57, 4, 28, 10, -92, 119, -106, 112, -65, 59, -11, 10, 91, -15, -56, 55, 9, -44, -52, -4, 39});
   }

   public static void hZ() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      a(bL.W, (String)null, $np_0xlyo1[1]);
      b = (boolean)$np_0xlyo1[0];
   }

   public static void ia() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      a = "";
      B = null;
      b = (boolean)$np_0xlyo1[9];
      bR = $np_0xlyo1[9];
      a = (boolean)$np_0xlyo1[9];
   }

   // $FF: synthetic method
   private static String $d_4DW5frNw(byte[] var0) {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-85, 27, -101, -32, 22, 11, 100, -44, 44, -110, -70, 32, -97, -19, 45, 67};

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
