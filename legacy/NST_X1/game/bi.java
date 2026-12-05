public final class bi {
   // $FF: synthetic field
   private static int[] $np_2kMvgp;
   public int fg;
   public long aI;
   public short O;
   public int ds;
   public bs a;
   public int fk;
   // $FF: synthetic field
   private static int $op_xyswcs;
   public boolean co;
   public int fi;
   public int dr;
   // $FF: synthetic field
   private static String $s_liDui6;
   public int fh;
   public bj[] a;
   public int fj;

   public bi() {
      this.co = (boolean)$np_2kMvgp[0];
   }

   static {
      $init_OqgVSP();
      $npi_FlSGd8();
   }

   public final void a(int var1, int var2, aK var3) {
      if ($op_xyswcs != $op_xyswcs) {
         int var10000 = $op_xyswcs;
      }

      aI.a(var3, this.a.cb, var1, var2, $np_2kMvgp[0], cD.bS);
      long var4;
      if ((var4 = System.currentTimeMillis() - this.aI) < (long)this.fi) {
         var3.v($np_2kMvgp[1]);
         if (this.co && a.f % $np_2kMvgp[2] > $np_2kMvgp[3]) {
            var3.v($np_2kMvgp[4]);
         }

         int var6 = (int)(var4 * 18L / (long)this.fi);
         var3.f(var1 - $np_2kMvgp[5], var2 - $np_2kMvgp[5] + var6, $np_2kMvgp[6], $np_2kMvgp[6] - var6);
      } else {
         this.co = (boolean)$np_2kMvgp[0];
      }
   }

   // $FF: synthetic method
   private static void $init_OqgVSP() {
      if ($op_xyswcs != $op_xyswcs) {
         int var10000 = $op_xyswcs;
      }

      $s_liDui6 = $d_CLycI3fk(new byte[]{66, 45, 112, 32, 11, 110, 65, 62, 7, 71, -6, -65, 115, -48, 111, 1, -110, -79, 92, -68, 59, -13, 92, 52, 87, 119, 42, 91, -125, 0, 95, 82, -55, -69});
   }

   public final boolean ay() {
      if ($op_xyswcs != $op_xyswcs) {
         int var10000 = $op_xyswcs;
      }

      return (boolean)(System.currentTimeMillis() - this.aI < (long)this.fi ? $np_2kMvgp[7] : $np_2kMvgp[0]);
   }

   public final int T() {
      if ($op_xyswcs != $op_xyswcs) {
         int var10000 = $op_xyswcs;
      }

      return B.an ? B.aH : this.dr;
   }

   // $FF: synthetic method
   private static String $d_CLycI3fk(byte[] var0) {
      if ($op_xyswcs != $op_xyswcs) {
         int var10000 = $op_xyswcs;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-28, 5, 111, -90, -77, -3, 31, -93, -95, 93, 37, -50, 76, 93, 36, -116};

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

   public final int U() {
      if ($op_xyswcs != $op_xyswcs) {
         int var10000 = $op_xyswcs;
      }

      return B.am ? B.aG : this.ds;
   }

   // $FF: synthetic method
   private static void $npi_FlSGd8() {
      if ($op_xyswcs != $op_xyswcs) {
         int var10000 = $op_xyswcs;
      }

      String var0 = $s_liDui6;
      int var1 = var0.length() / 4;
      $np_2kMvgp = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_2kMvgp[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
