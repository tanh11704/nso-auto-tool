public abstract class ca {
   public bZ b;
   bZ a;
   // $FF: synthetic field
   private static String $s_zCmh4a;
   // $FF: synthetic field
   private static int $op_Rt7Uaj;
   // $FF: synthetic field
   private static int[] $np_AkQVdx;
   bZ aw;

   static {
      $init_9ZewDt();
      $npi_9D6a6Z();
   }

   // $FF: synthetic method
   private static String $d_VLVxWN0M(byte[] var0) {
      if ($op_Rt7Uaj != $op_Rt7Uaj) {
         int var10000 = $op_Rt7Uaj;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-61, -20, -29, -50, 66, -28, 120, 1, -123, -101, 1, 37, -6, -126, 36, -111};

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

   public void bN() {
      if ($op_Rt7Uaj != $op_Rt7Uaj) {
         int var10000 = $op_Rt7Uaj;
      }

      if (this.b != null && (a.a[$np_AkQVdx[6]] || cq.a(this.b))) {
         a.a[$np_AkQVdx[6]] = (boolean)$np_AkQVdx[0];
         a.m = (boolean)$np_AkQVdx[0];
         cq.bS = $np_AkQVdx[7];
         a.n = (boolean)$np_AkQVdx[0];
         if (this.b != null) {
            this.b.hY();
         }

         cq.bS = $np_AkQVdx[7];
      }

      if (this.aw != null && (a.a[$np_AkQVdx[5]] || cq.a(this.aw))) {
         a.a[$np_AkQVdx[5]] = (boolean)$np_AkQVdx[0];
         a.m = (boolean)$np_AkQVdx[0];
         cq.bS = $np_AkQVdx[7];
         a.n = (boolean)$np_AkQVdx[0];
         if (this.aw != null) {
            this.aw.hY();
         }

         cq.bS = $np_AkQVdx[7];
      }

      if (this.a != null && (a.a[$np_AkQVdx[4]] || cq.a(this.a))) {
         a.a[$np_AkQVdx[4]] = (boolean)$np_AkQVdx[0];
         a.m = (boolean)$np_AkQVdx[0];
         a.n = (boolean)$np_AkQVdx[0];
         cq.bS = $np_AkQVdx[7];
         if (this.a != null) {
            this.a.hY();
         }

         cq.bS = $np_AkQVdx[7];
      }

      a.h();
      a.i();
   }

   // $FF: synthetic method
   private static void $npi_9D6a6Z() {
      if ($op_Rt7Uaj != $op_Rt7Uaj) {
         int var10000 = $op_Rt7Uaj;
      }

      String var0 = $s_zCmh4a;
      int var1 = var0.length() / 4;
      $np_AkQVdx = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_AkQVdx[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void a(aL var1) {
      if ($op_Rt7Uaj != $op_Rt7Uaj) {
         int var10000 = $op_Rt7Uaj;
      }

      var1.j(-var1.s(), -var1.t());
      var1.g($np_AkQVdx[0], $np_AkQVdx[0], a.h, a.i);
      aF.g(var1);
      aF.a(var1, this.aw, this.b, this.a);
   }

   public void a(int var1) {
      if ($op_Rt7Uaj != $op_Rt7Uaj) {
         int var10000 = $op_Rt7Uaj;
      }

      switch (var1) {
         case -39:
         case -2:
            a.c[$np_AkQVdx[1]] = (boolean)$np_AkQVdx[2];
            a.a[$np_AkQVdx[1]] = (boolean)$np_AkQVdx[2];
            return;
         case -38:
         case -1:
            a.c[$np_AkQVdx[3]] = (boolean)$np_AkQVdx[2];
            a.a[$np_AkQVdx[3]] = (boolean)$np_AkQVdx[2];
            return;
         case -22:
         case -7:
            a.c[$np_AkQVdx[4]] = (boolean)$np_AkQVdx[2];
            a.a[$np_AkQVdx[4]] = (boolean)$np_AkQVdx[2];
            return;
         case -21:
         case -6:
            a.c[$np_AkQVdx[5]] = (boolean)$np_AkQVdx[2];
            a.a[$np_AkQVdx[5]] = (boolean)$np_AkQVdx[2];
            return;
         case -5:
         case 10:
            a.c[$np_AkQVdx[6]] = (boolean)$np_AkQVdx[2];
            a.a[$np_AkQVdx[6]] = (boolean)$np_AkQVdx[2];
            return;
         default:
      }
   }

   // $FF: synthetic method
   private static void $init_9ZewDt() {
      if ($op_Rt7Uaj != $op_Rt7Uaj) {
         int var10000 = $op_Rt7Uaj;
      }

      $s_zCmh4a = $d_VLVxWN0M(new byte[]{13, -32, 21, 108, -25, -35, -76, 16, -56, 13, 24, 106, 103, 15, 118, -86, -35, 48, -27, -87, -41, -115, -28, 100, -104, 61, -56, -74, -48, 28, -123, 57, -24, 7, -16, -49, -110, -103});
   }
}
