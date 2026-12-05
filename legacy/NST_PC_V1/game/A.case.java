public final class A {
   private static int aq;
   private static int ar;
   private static long F;
   // $FF: synthetic field
   private static String $s_rzfoDn;
   private static long E;
   // $FF: synthetic field
   private static int[] $np_wTOa5x;
   // $FF: synthetic field
   private static int $op_XK067p;

   static {
      $init_iIR4Xv();
      $npi_NuRCjC();
      E = 0L;
      aq = $np_wTOa5x[8];
      F = 0L;
      ar = $np_wTOa5x[8];
   }

   private static boolean f(aM var0) {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      int var1 = (int)(System.currentTimeMillis() / 1000L);

      for(int var2 = $np_wTOa5x[3]; var2 < var0.A.size(); ++var2) {
         an var3;
         if ((var3 = (an)var0.A.elementAt(var2)).a.a == $np_wTOa5x[4] && var3.a - (var1 - var3.bR) >= $np_wTOa5x[5]) {
            return (boolean)$np_wTOa5x[2];
         }
      }

      return (boolean)$np_wTOa5x[3];
   }

   // $FF: synthetic method
   private static void $npi_NuRCjC() {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      String var0 = $s_rzfoDn;
      int var1 = var0.length() / 4;
      $np_wTOa5x = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_wTOa5x[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_YnHOVi7u(byte[] var0) {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-15, -111, 10, 23, -44, -86, 81, 44, 78, 74, -94, -82, 8, 97, -94, 74};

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

   private static boolean a(long var0, int var2, int var3, long var4) {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      if (var0 == 0L) {
         return (boolean)$np_wTOa5x[3];
      } else if (var3 > var2) {
         return (boolean)$np_wTOa5x[3];
      } else {
         return (boolean)(var4 - var0 < 1000L ? $np_wTOa5x[2] : $np_wTOa5x[3]);
      }
   }

   public static boolean v() {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      aM var0;
      return (boolean)((var0 = aM.f()) != null && a(E, aq, var0.cx, System.currentTimeMillis()) ? $np_wTOa5x[2] : $np_wTOa5x[3]);
   }

   public static void s() {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      E = 0L;
      aq = $np_wTOa5x[8];
      F = 0L;
      ar = $np_wTOa5x[8];
   }

   // $FF: synthetic method
   private static void $init_iIR4Xv() {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      $s_rzfoDn = $d_YnHOVi7u(new byte[]{-26, 62, -127, 76, -86, -70, 126, -66, -120, 53, 106, -47, -72, 106, -66, -127, 54, -18, 113, -107, -102, -22, 46, -47, -40, 5, -70, 17, 72, -70, -114, -63, 3, 95, -26, 95, 9, -39, -101, -60, -41, 60});
   }

   public static boolean w() {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      aM var0 = aM.f();
      if (aM.bq && e(var0)) {
         long var1;
         if ((var1 = System.currentTimeMillis()) - F >= 2000L && !a(F, ar, var0.cz, var1)) {
            if (!f(var0) && var0.k($np_wTOa5x[7])) {
               F = var1;
               ar = var0.cz;
               return (boolean)$np_wTOa5x[2];
            } else {
               return (boolean)$np_wTOa5x[3];
            }
         } else {
            return (boolean)$np_wTOa5x[3];
         }
      } else {
         return (boolean)$np_wTOa5x[3];
      }
   }

   public static boolean u() {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      aM var0 = aM.f();
      if (aM.br && e(var0)) {
         long var1;
         if ((var1 = System.currentTimeMillis()) - E >= 500L && !a(E, aq, var0.cx, var1)) {
            if (!var0.k($np_wTOa5x[6])) {
               return (boolean)$np_wTOa5x[3];
            } else {
               E = var1;
               aq = var0.cx;
               return (boolean)$np_wTOa5x[2];
            }
         } else {
            return (boolean)$np_wTOa5x[3];
         }
      } else {
         return (boolean)$np_wTOa5x[3];
      }
   }

   private static boolean e(aM var0) {
      if ($op_XK067p != $op_XK067p) {
         int var10000 = $op_XK067p;
      }

      return (boolean)(var0 != null && var0.co != $np_wTOa5x[0] && var0.co != $np_wTOa5x[1] && var0.cz > 0 ? $np_wTOa5x[2] : $np_wTOa5x[3]);
   }
}
