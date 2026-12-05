public final class bA {
   // $FF: synthetic field
   private static int[] $np_fre7mO;
   private static int fp;
   // $FF: synthetic field
   private static String $s_rauKP0;
   private static int fo;
   // $FF: synthetic field
   private static int $op_gl6B69;
   private static Thread c;
   private static boolean cy;
   private static final Object g;

   static {
      $init_amx9Ht();
      $npi_4xUcS6();
      g = new Object();
   }

   // $FF: synthetic method
   private static void $npi_4xUcS6() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      String var0 = $s_rauKP0;
      int var1 = var0.length() / 4;
      $np_fre7mO = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_fre7mO[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   static boolean aD() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         cy = (boolean)$np_fre7mO[0];
         bz.cu = (boolean)$np_fre7mO[0];
         int var1;
         if ((var1 = c != null && c.isAlive() ? $np_fre7mO[1] : $np_fre7mO[0]) != 0) {
            (c = new Thread(new bz())).start();
         }

         g.notifyAll();
         return (boolean)var1;
      }
   }

   public static void cQ() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         fp += $np_fre7mO[0];
         g.notifyAll();
      }
   }

   static boolean a(Thread var0, boolean var1) {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         if (cy && !var1) {
            return (boolean)$np_fre7mO[0];
         } else {
            if (c == var0) {
               c = null;
               cy = (boolean)$np_fre7mO[1];
               bz.cu = (boolean)$np_fre7mO[1];
            }

            return (boolean)$np_fre7mO[1];
         }
      }
   }

   public static void cP() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         fo += $np_fre7mO[0];
         g.notifyAll();
      }
   }

   public static void az() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         cy = (boolean)$np_fre7mO[1];
         bz.cu = (boolean)$np_fre7mO[1];
         g.notifyAll();
      }
   }

   static void e(long var0) {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         try {
            g.wait(var0);
         } catch (InterruptedException var4) {
            Thread.currentThread().interrupt();
         }

      }
   }

   static boolean aE() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         return cy;
      }
   }

   // $FF: synthetic method
   private static String $d_dDqRQGlJ(byte[] var0) {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{7, -38, 25, -9, -79, -123, -112, 104, -121, 61, -41, -24, 62, -49, -5, -24};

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
   private static void $init_amx9Ht() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      $s_rauKP0 = $d_dDqRQGlJ(new byte[]{-16, 0, -39, 88, 109, 84, 17, -126, 23, -127});
   }

   static int t(int var0) {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      synchronized(g) {
         return var0 == 0 ? fo : fp;
      }
   }

   static void cR() {
      if ($op_gl6B69 != $op_gl6B69) {
         int var10000 = $op_gl6B69;
      }

      Thread var0;
      synchronized(g) {
         var0 = c;
      }

      if (var0 != null) {
         var0.interrupt();
      }

   }
}
