final class bC implements Runnable {
   // $FF: synthetic field
   private static int $op_hUfvrs;
   final bD c;
   // $FF: synthetic field
   private static String $s_Xo6cU6;
   // $FF: synthetic field
   private static int[] $np_HgEsd1;

   public bC(bD var1) {
      this.c = var1;
      bD.a(var1, new cu());
   }

   static {
      $init_ZkOZBQ();
      $npi_vQi8b9();
   }

   // $FF: synthetic method
   private static void $init_ZkOZBQ() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      $s_Xo6cU6 = $d_3rssmd5j(new byte[]{121, 127, -79, -81, 0, 0});
   }

   // $FF: synthetic method
   private static void $npi_vQi8b9() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      String var0 = $s_Xo6cU6;
      int var1 = var0.length() / 4;
      $np_HgEsd1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_HgEsd1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void run() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      while(this.c.e) {
         try {
            if (this.c.cm) {
               while(bD.a(this.c).size() > 0) {
                  by var1 = (by)bD.a(this.c).elementAt($np_HgEsd1[0]);
                  bD.a(this.c).removeElementAt($np_HgEsd1[0]);
                  bD.a(this.c, var1);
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
   private static String $d_3rssmd5j(byte[] var0) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-111, -92, 15, -24, 96, -67, 74, -59, 96, -56, -42, 67, -70, -73, -23, 43};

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
