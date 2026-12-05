public class U implements Runnable {
   private long ac;
   // $FF: synthetic field
   private static int[] $np_qDFugT;
   private aT b;
   // $FF: synthetic field
   private static String $s_5tbDRF;
   // $FF: synthetic field
   private static int $op_DSd8L5;

   U(aT var1) {
      this.b = var1;
   }

   static {
      $init_p9PuQS();
      $npi_uLuu3h();
   }

   // $FF: synthetic method
   private static String $d_0ynCL35D(byte[] var0) {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{76, -62, 21, -20, -90, 101, -86, -4, 66, 84, 71, -33, 53, 107, 104, -63};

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
   private static void $init_p9PuQS() {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      $s_5tbDRF = $d_0ynCL35D(new byte[]{-96, -120, -51, -119, 0, 0});
   }

   // $FF: synthetic method
   private static void $npi_uLuu3h() {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      String var0 = $s_5tbDRF;
      int var1 = var0.length() / 4;
      $np_qDFugT = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qDFugT[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void run() {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      try {
         int var1 = $np_qDFugT[0];

         do {
            if (!(a.a instanceof bP)) {
               return;
            }

            if (System.currentTimeMillis() - this.ac >= n.z) {
               bK.a().F(this.b.eQ);
               Thread.sleep(n.z);
               this.ac = System.currentTimeMillis();
               ++var1;
               if (var1 >= this.b.eR) {
                  break;
               }
            }
         } while(B.j() > 0);

      } catch (InterruptedException var2) {
      }
   }
}
