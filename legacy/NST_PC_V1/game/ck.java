public final class ck extends ca {
   // $FF: synthetic field
   private static String $s_NdJ7w4;
   private int bS;
   public boolean a;
   // $FF: synthetic field
   private static int $op_W8UVTv;
   // $FF: synthetic field
   private static int[] $np_YhNHMI;
   private String[] n;
   private int bT;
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

   public final void a(String var1, bZ var2, bZ var3, bZ var4) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      this.n = aK.o.a(var1, a.h - ((this.bT << $np_YhNHMI[3]) + $np_YhNHMI[4]));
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
      if (this.n.length >= $np_YhNHMI[12]) {
         this.bS = this.n.length * aK.o.r() + $np_YhNHMI[13];
      }

   }

   public final void a(aL var1) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      int var2 = a.i - this.bS - $np_YhNHMI[14];
      aF.a(this.bT, var2, a.h - (this.bT << $np_YhNHMI[3]), this.bS, var1);
      var2 = var2 + (this.bS - this.n.length * aK.o.r()) / $np_YhNHMI[5] - $np_YhNHMI[5];
      if (this.a) {
         var2 += 8;
         a.a(a.j, var2 - $np_YhNHMI[15], var1, (boolean)$np_YhNHMI[11]);
      }

      for(int var3 = $np_YhNHMI[11]; var3 < this.n.length; var2 += aK.o.r()) {
         aK.o.a(var1, this.n[var3], a.j, var2, $np_YhNHMI[5]);
         ++var3;
      }

      super.a(var1);
   }

   // $FF: synthetic method
   private static String $d_sjtvyJw5(byte[] var0) {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-27, 55, -18, 12, 99, -96, 91, -121, -84, 58, 104, 20, 95, -35, -124, 13};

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

   public final void ie() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      this.a(bM.W, (bZ)null, (bZ)null, (bZ)null);
      a.a = this;
   }

   // $FF: synthetic method
   private static void $init_kWfNHC() {
      if ($op_W8UVTv != $op_W8UVTv) {
         int var10000 = $op_W8UVTv;
      }

      $s_NdJ7w4 = $d_sjtvyJw5(new byte[]{-23, 82, -61, -95, 90, -70, -56, 113, 32, -95, -48, 126, 114, -16, -110, -111, 58, -126, 51, 87, -126, -22, -104, -49, -126, -111, 0, -82, 105, 32, -94, -63, 83, -14, 99, 103, 15, 26, 104, 31, -59, -63, 112, -34, 20, 16, 114, 49, -103, 34, 83, 55, -63, 74, 56, 47, 12, 49, -96, 14, 14, 64, 2, 97, -67, 65, -3});
   }
}
