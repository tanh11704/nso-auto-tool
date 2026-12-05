public final class bB {
   // $FF: synthetic field
   private static int $op_G2CnVg;
   private static Thread c;
   // $FF: synthetic field
   private static int[] $np_x0kZx5;
   private static int fp;
   private static final Object g;
   // $FF: synthetic field
   private static String $s_bXkFyV;
   private static int fo;
   private static boolean cw;

   static {
      $init_VtkRJt();
      $npi_Sqa0id();
      g = new Object();
   }

   static boolean aC() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         cw = (boolean)$np_x0kZx5[0];
         bA.cs = (boolean)$np_x0kZx5[0];
         int var1;
         if ((var1 = c != null && c.isAlive() ? $np_x0kZx5[1] : $np_x0kZx5[0]) != 0) {
            (c = new Thread(new bA())).start();
         }

         g.notifyAll();
         return (boolean)var1;
      }
   }

   static int t(int var0) {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         return var0 == 0 ? fo : fp;
      }
   }

   static void cS() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      Thread var0;
      synchronized(g) {
         var0 = c;
      }

      if (var0 != null) {
         var0.interrupt();
      }

   }

   // $FF: synthetic method
   private static void $npi_Sqa0id() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      String var0 = $s_bXkFyV;
      int var1 = var0.length() / 4;
      $np_x0kZx5 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_x0kZx5[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void cQ() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         fo += $np_x0kZx5[0];
         g.notifyAll();
      }
   }

   static void e(long var0) {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         try {
            g.wait(var0);
         } catch (InterruptedException var4) {
            Thread.currentThread().interrupt();
         }

      }
   }

   static boolean aD() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         return cw;
      }
   }

   public static void cR() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         fp += $np_x0kZx5[0];
         g.notifyAll();
      }
   }

   public static void ay() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         cw = (boolean)$np_x0kZx5[1];
         bA.cs = (boolean)$np_x0kZx5[1];
         g.notifyAll();
      }
   }

   // $FF: synthetic method
   private static void $init_VtkRJt() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      $s_bXkFyV = $d_D1rHQPUW(new byte[]{-114, 90, 122, 28, -82, 124, 37, -113, 23, -127});
   }

   static boolean a(Thread var0, boolean var1) {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         if (cw && !var1) {
            return (boolean)$np_x0kZx5[0];
         } else {
            if (c == var0) {
               c = null;
               cw = (boolean)$np_x0kZx5[1];
               bA.cs = (boolean)$np_x0kZx5[1];
            }

            return (boolean)$np_x0kZx5[1];
         }
      }
   }

   // $FF: synthetic method
   private static String $d_D1rHQPUW(byte[] var0) {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{68, -115, -19, -54, 9, -105, -86, -35, -16, -42, -38, -105, -10, -63, -38, -109};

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
