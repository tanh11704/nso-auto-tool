public final class bB {
   private static int fp;
   private static Thread c;
   private static final Object g;
   // $FF: synthetic field
   private static int $op_G2CnVg;
   // $FF: synthetic field
   private static int[] $np_x0kZx5;
   private static boolean cw;
   private static int fo;
   // $FF: synthetic field
   private static String $s_bXkFyV;

   static {
      $init_VtkRJt();
      $npi_Sqa0id();
      g = new Object();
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

   static int t(int var0) {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         return var0 == 0 ? fo : fp;
      }
   }

   // $FF: synthetic method
   private static String $d_D1rHQPUW(byte[] var0) {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-9, 55, -85, 69, -10, 53, -29, -9, 29, -35, 13, 25, -25, -71, -41, 16};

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

   public static void cR() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      synchronized(g) {
         fp += $np_x0kZx5[0];
         g.notifyAll();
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

   // $FF: synthetic method
   private static void $init_VtkRJt() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      $s_bXkFyV = $d_D1rHQPUW(new byte[]{-78, 55, -122, 124, -46, -105, 20, 90, 23, -127});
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
}
