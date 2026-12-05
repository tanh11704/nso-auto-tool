public class O implements Runnable {
   private aT a;
   // $FF: synthetic field
   private static String $s_IUtsGb;
   // $FF: synthetic field
   private static int[] $np_WnPUqR;
   // $FF: synthetic field
   private static int $op_EszQf3;
   private int Z;
   private long ac;

   public O(aT var1) {
      this.Z = $np_WnPUqR[0];
      this.a = var1;
   }

   static {
      $init_mp1fQR();
      $npi_PlNhDx();
   }

   // $FF: synthetic method
   private static String $d_peyWwcnK(byte[] var0) {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-77, -47, -69, 91, -1, -60, 73, -118, -118, -88, -33, -108, 15, 92, 98, -118};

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
   private static void $npi_PlNhDx() {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      String var0 = $s_IUtsGb;
      int var1 = var0.length() / 4;
      $np_WnPUqR = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_WnPUqR[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void run() {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      while(this.Z < n.aa && a.a instanceof bP && B.j() > 0) {
         if (System.currentTimeMillis() - this.ac >= n.z) {
            bK.a().F(this.a.eQ);
            this.Z += $np_WnPUqR[1];
            y.b(n.z);
            this.ac = System.currentTimeMillis();
         }
      }

   }

   // $FF: synthetic method
   private static void $init_mp1fQR() {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      $s_IUtsGb = $d_peyWwcnK(new byte[]{-24, 3, 112, -10, 65, -52, 91, 47, 0, 1});
   }
}
