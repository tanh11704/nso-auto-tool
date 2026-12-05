public final class ck extends ca {
   // $FF: synthetic field
   private static String $s_NdJ7w4;
   public boolean a;
   private int bT;
   private int bS;
   // $FF: synthetic field
   private static int[] $np_YhNHMI;
   // $FF: synthetic field
   private static int $op_W8UVTv;
   private String[] m;
   public int bR;

   public ck() {
      this.bT = $np_YhNHMI[0];
      if (a.h <= $np_YhNHMI[1]) {
         this.bT = $np_YhNHMI[2];
      }

   }

   static {
      $init_kWfNHC();
      $npi_k92nND();
   }

   public final void ie() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      this.a(bM.W, (bZ)null, (bZ)null, (bZ)null);
      a.a = this;
   }

   // $FF: synthetic method
   private static String $d_sjtvyJw5(byte[] var0) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-23, 40, 62, 31, -12, 0, 44, -119, 87, -53, -88, 48, 66, -101, 27, 21};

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

   public final void bN() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      if (this.bR > 0) {
         this.bR -= $np_YhNHMI[3];
         if (this.bR == $np_YhNHMI[3]) {
            a.k();
            this.bR = $np_YhNHMI[11];
         }
      }

      super.bN();
   }

   public final void a(aL var1) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      int var2 = a.i - this.bS - $np_YhNHMI[14];
      aF.a(this.bT, var2, a.h - (this.bT << $np_YhNHMI[3]), this.bS, var1);
      var2 = var2 + (this.bS - this.m.length * aK.o.r()) / $np_YhNHMI[5] - $np_YhNHMI[5];
      if (this.a) {
         var2 += 8;
         a.a(a.j, var2 - $np_YhNHMI[15], var1, (boolean)$np_YhNHMI[11]);
      }

      for(int var3 = $np_YhNHMI[11]; var3 < this.m.length; var2 += aK.o.r()) {
         aK.o.a(var1, this.m[var3], a.j, var2, $np_YhNHMI[5]);
         ++var3;
      }

      super.a(var1);
   }

   // $FF: synthetic method
   private static void $init_kWfNHC() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      $s_NdJ7w4 = $d_sjtvyJw5(new byte[]{-10, -115, 12, 77, -43, 109, -7, -28, 95, -128, -31, 86, 89, 41, -83, -108, 37, 93, -4, -65, 13, 61, -87, 86, 81, -80, 49, -122, -128, -7, -99, -60, -68, 45, -84, -113, -90, -51, 89, -122, -68, -32, 65, -10, 39, -55, 77, 52, -122, -3, -100, -33, 72, -99, 9, -74, -125, 16, -111, 38, -19, -103, 61, 100, -86, 65, -3});
   }

   // $FF: synthetic method
   private static void $npi_k92nND() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      String var0 = $s_NdJ7w4;
      int var1 = var0.length() / 4;
      $np_YhNHMI = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_YhNHMI[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(String var1, bZ var2, bZ var3, bZ var4) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      this.m = aK.o.a(var1, a.h - ((this.bT << $np_YhNHMI[3]) + $np_YhNHMI[4]));
      super.aw = var2;
      super.b = var3;
      super.a = var4;
      if (var3 != null) {
         super.b.cc = a.h / $np_YhNHMI[5] - $np_YhNHMI[6];
         super.b.bS = a.i - $np_YhNHMI[7];
         if (var2 != null) {
            super.aw.cc = a.h / $np_YhNHMI[5] - $np_YhNHMI[8];
            super.aw.bS = a.i - $np_YhNHMI[7];
         }

         if (var4 != null) {
            super.a.cc = a.h / $np_YhNHMI[5] + $np_YhNHMI[9];
            super.a.bS = a.i - $np_YhNHMI[7];
         }
      } else {
         if (var2 != null) {
            super.aw.cc = a.h / $np_YhNHMI[5] - $np_YhNHMI[10];
            super.aw.bS = a.i - $np_YhNHMI[7];
         }

         if (var4 != null) {
            super.a.cc = a.h / $np_YhNHMI[5] + $np_YhNHMI[2];
            super.a.bS = a.i - $np_YhNHMI[7];
         }
      }

      this.a = (boolean)$np_YhNHMI[11];
      this.bS = $np_YhNHMI[10];
      if (this.m.length >= $np_YhNHMI[12]) {
         this.bS = this.m.length * aK.o.r() + $np_YhNHMI[13];
      }

   }
}
