public final class bj {
   // $FF: synthetic field
   private static int[] $np_atjATc;
   public int ds;
   public int fi;
   public int fh;
   public int fg;
   public bk[] a;
   public long aH;
   public int fk;
   // $FF: synthetic field
   private static String $s_kyDiwd;
   public bt a;
   public int dr;
   public int fj;
   public short O;
   public boolean cm;
   // $FF: synthetic field
   private static int $op_cTeYhr;

   public bj() {
      this.cm = (boolean)$np_atjATc[0];
   }

   static {
      $init_NyppTq();
      $npi_xm4aZZ();
   }

   // $FF: synthetic method
   private static void $npi_xm4aZZ() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      String var0 = $s_kyDiwd;
      int var1 = var0.length() / 4;
      $np_atjATc = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_atjATc[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_NyppTq() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      $s_kyDiwd = $d_WfDD3E1D(new byte[]{18, 108, -111, -93, 8, -8, -61, -32, -39, -97, -126, -90, 90, 85, -6, 115, -62, -8, 37, -73, 56, -37, 100, 126, -119, -81, 82, -118, -86, -123, -54, 36, -55, -69});
   }

   public final int P() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      return B.al ? B.aH : this.dr;
   }

   public final boolean ax() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      return (boolean)(System.currentTimeMillis() - this.aH < (long)this.fi ? $np_atjATc[7] : $np_atjATc[0]);
   }

   public final void a(int var1, int var2, aL var3) {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      aJ.a(var3, this.a.cb, var1, var2, $np_atjATc[0], cE.bS);
      long var4;
      if ((var4 = System.currentTimeMillis() - this.aH) < (long)this.fi) {
         var3.u($np_atjATc[1]);
         if (this.cm && a.f % $np_atjATc[2] > $np_atjATc[3]) {
            var3.u($np_atjATc[4]);
         }

         int var6 = (int)(var4 * 18L / (long)this.fi);
         var3.f(var1 - $np_atjATc[5], var2 - $np_atjATc[5] + var6, $np_atjATc[6], $np_atjATc[6] - var6);
      } else {
         this.cm = (boolean)$np_atjATc[0];
      }
   }

   // $FF: synthetic method
   private static String $d_WfDD3E1D(byte[] var0) {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-46, 19, -104, -64, -90, 40, -30, -22, 68, 114, 114, -11, 44, -104, 100, -102};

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

   public final int Q() {
      if ($op_cTeYhr != $op_cTeYhr) {
         int var10000 = $op_cTeYhr;
      }

      return B.ak ? B.aG : this.ds;
   }
}
