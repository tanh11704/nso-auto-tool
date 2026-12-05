import javax.microedition.lcdui.Image;

public final class bK {
   public static cw d;
   // $FF: synthetic field
   private static String $s_ljUpdC;
   // $FF: synthetic field
   private static String $s_rDWIZ6;
   public static cw c;
   // $FF: synthetic field
   private static int $op_Hmo9M0;
   // $FF: synthetic field
   private static String $s_8rXBgU;
   // $FF: synthetic field
   private static String $s_amMffv;
   // $FF: synthetic field
   private static int[] $np_G9OIxO;

   static {
      $init_YKX7zI();
      $npi_eiM5Gb();
      c = new cw();
      d = new cw();
   }

   public static aB a(short var0) {
      if ($op_Hmo9M0 != $op_Hmo9M0) {
         int var10000 = $op_Hmo9M0;
      }

      try {
         aB var1;
         if ((var1 = (aB)c.a(String.valueOf(var0))) == null || var1 != null && var1.j == null) {
            if (var1 == null) {
               var1 = new aB();
               c.a(String.valueOf(var0), var1);
            }

            var1.j = bG.a(bF.a($s_ljUpdC.concat(String.valueOf(var0))));
            if (var1.j == null && System.currentTimeMillis() / 1000L - var1.f > 10L) {
               var1.f = (long)((int)(System.currentTimeMillis() / 1000L));
               if (var0 >= 0) {
                  var1.j = a.a($s_rDWIZ6 + var0 + $s_8rXBgU);
               }

               if (var1.j == null && bC.a().aF()) {
                  bJ.a().c(var0);
                  var1.f = (long)((int)(System.currentTimeMillis() / 1000L));
               }

               System.currentTimeMillis();
            }
         } else {
            System.currentTimeMillis();
         }

         return var1;
      } catch (Exception var2) {
         return null;
      }
   }

   public static void c(short var0, byte[] var1) {
      if ($op_Hmo9M0 != $op_Hmo9M0) {
         int var10000 = $op_Hmo9M0;
      }

      try {
         aB var2;
         if ((var2 = (aB)c.a(String.valueOf(var0))) == null) {
            var2 = new aB();
         }

         c.a(String.valueOf(var0), var2);
         if (var1.length > 0) {
            var2.j = Image.createImage(var1, $np_G9OIxO[0], var1.length);
         } else {
            var2.f = (long)((int)(System.currentTimeMillis() / 1000L));
         }

         System.currentTimeMillis();
      } catch (Exception var3) {
      }
   }

   // $FF: synthetic method
   private static void $npi_eiM5Gb() {
      if ($op_Hmo9M0 != $op_Hmo9M0) {
         int var10000 = $op_Hmo9M0;
      }

      String var0 = $s_amMffv;
      int var1 = var0.length() / 4;
      $np_G9OIxO = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_G9OIxO[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_YKX7zI() {
      if ($op_Hmo9M0 != $op_Hmo9M0) {
         int var10000 = $op_Hmo9M0;
      }

      $s_ljUpdC = $d_SLLSOU4X(new byte[]{93, 42, -35, 24, 36, 0, 78, 120, -81});
      $s_rDWIZ6 = $d_SLLSOU4X(new byte[]{-121, 53, -35, 27, 32, 29, -71, 25, -85, 6, 72, 55});
      $s_8rXBgU = $d_SLLSOU4X(new byte[]{-122, 32, -59, 26, -101, 59});
      $s_amMffv = $d_SLLSOU4X(new byte[]{-8, -112, -73, -3, 0, 0});
   }

   // $FF: synthetic method
   private static String $d_SLLSOU4X(byte[] var0) {
      if ($op_Hmo9M0 != $op_Hmo9M0) {
         int var10000 = $op_Hmo9M0;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-88, -86, 7, 80, -77, -124, -71, 125, -118, 69, 55, 58, -119, -39, 112, 6};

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
