import javax.microedition.lcdui.Image;

public final class bL {
   public static cx c;
   // $FF: synthetic field
   private static String $s_fotJYR;
   // $FF: synthetic field
   private static String $s_EoR6fc;
   // $FF: synthetic field
   private static int $op_uoLhh4;
   // $FF: synthetic field
   private static int[] $np_RchHiv;
   public static cx d;
   // $FF: synthetic field
   private static String $s_d0QVCb;
   // $FF: synthetic field
   private static String $s_R69VA5;

   static {
      $init_LTptT3();
      $npi_DThfVd();
      c = new cx();
      d = new cx();
   }

   public static aC a(short var0) {
      if ($op_uoLhh4 != $op_uoLhh4) {
         int var10000 = $op_uoLhh4;
      }

      try {
         aC var1;
         if ((var1 = (aC)c.a(String.valueOf(var0))) == null || var1 != null && var1.j == null) {
            if (var1 == null) {
               var1 = new aC();
               c.a(String.valueOf(var0), var1);
            }

            var1.j = bH.a(bG.a($s_R69VA5.concat(String.valueOf(var0))));
            if (var1.j == null && System.currentTimeMillis() / 1000L - var1.f > 10L) {
               var1.f = (long)((int)(System.currentTimeMillis() / 1000L));
               if (var0 >= 0) {
                  var1.j = a.a($s_fotJYR + var0 + $s_EoR6fc);
               }

               if (var1.j == null && bD.a().aE()) {
                  bK.a().c(var0);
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

   // $FF: synthetic method
   private static String $d_iS8kKS41(byte[] var0) {
      if ($op_uoLhh4 != $op_uoLhh4) {
         int var10000 = $op_uoLhh4;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-104, 71, 106, 7, 55, 83, -58, -21, -59, -23, 26, -10, -14, 89, -28, 68};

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
   private static void $npi_DThfVd() {
      if ($op_uoLhh4 != $op_uoLhh4) {
         int var10000 = $op_uoLhh4;
      }

      String var0 = $s_d0QVCb;
      int var1 = var0.length() / 4;
      $np_RchHiv = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_RchHiv[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_LTptT3() {
      if ($op_uoLhh4 != $op_uoLhh4) {
         int var10000 = $op_uoLhh4;
      }

      $s_R69VA5 = $d_iS8kKS41(new byte[]{-6, -70, -115, -114, -22, 64, -15, 120, -81});
      $s_fotJYR = $d_iS8kKS41(new byte[]{-64, -69, -115, -113, -26, 51, 44, 51, -86, 7, 72, 55});
      $s_EoR6fc = $d_iS8kKS41(new byte[]{-63, -96, -123, -116, -101, 59});
      $s_d0QVCb = $d_iS8kKS41(new byte[]{-97, 80, 55, -27, 0, 0});
   }

   public static void c(short var0, byte[] var1) {
      if ($op_uoLhh4 != $op_uoLhh4) {
         int var10000 = $op_uoLhh4;
      }

      try {
         aC var2;
         if ((var2 = (aC)c.a(String.valueOf(var0))) == null) {
            var2 = new aC();
         }

         c.a(String.valueOf(var0), var2);
         if (var1.length > 0) {
            var2.j = Image.createImage(var1, $np_RchHiv[0], var1.length);
         } else {
            var2.f = (long)((int)(System.currentTimeMillis() / 1000L));
         }

         System.currentTimeMillis();
      } catch (Exception var3) {
      }
   }
}
