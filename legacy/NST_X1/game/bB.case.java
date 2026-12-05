final class bB implements Runnable {
   final bC c;
   // $FF: synthetic field
   private static int[] $np_x0kZx5;
   // $FF: synthetic field
   private static int $op_G2CnVg;
   // $FF: synthetic field
   private static String $s_lOCPhR;

   public bB(bC var1) {
      this.c = var1;
      bC.a(var1, new ct());
   }

   static {
      $init_VtkRJt();
      $npi_Sqa0id();
   }

   public final void run() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      while(this.c.e) {
         try {
            if (this.c.co) {
               while(bC.a(this.c).size() > 0) {
                  bx var1 = (bx)bC.a(this.c).elementAt($np_x0kZx5[0]);
                  bC.a(this.c).removeElementAt($np_x0kZx5[0]);
                  bC.a(this.c, var1);
               }
            }

            try {
               Thread.sleep(10L);
            } catch (InterruptedException var2) {
            }
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }

   }

   // $FF: synthetic method
   private static void $npi_Sqa0id() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      String var0 = $s_lOCPhR;
      int var1 = var0.length() / 4;
      $np_x0kZx5 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_x0kZx5[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_D1rHQPUW(byte[] var0) {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-125, 33, 24, -101, 3, 107, -84, -119, 7, 7, 120, -127, -6, 34, -6, -106};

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
   private static void $init_VtkRJt() {
      if ($op_G2CnVg != $op_G2CnVg) {
         int var10000 = $op_G2CnVg;
      }

      $s_lOCPhR = $d_D1rHQPUW(new byte[]{24, 84, 35, -69, 0, 0});
   }
}
