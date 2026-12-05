public abstract class bZ {
   bY a;
   // $FF: synthetic field
   private static int $op_yXHvL2;
   // $FF: synthetic field
   private static int[] $np_cMFwVt;
   public bY b;
   // $FF: synthetic field
   private static String $s_5pmdh8;
   bY aw;

   static {
      $init_WpqpLS();
      $npi_osiClX();
   }

   public void a(aK var1) {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      var1.j(-var1.w(), -var1.x());
      var1.g($np_cMFwVt[0], $np_cMFwVt[0], a.h, a.i);
      aE.g(var1);
      aE.a(var1, this.aw, this.b, this.a);
   }

   // $FF: synthetic method
   private static void $init_WpqpLS() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      $s_5pmdh8 = $d_Av0rLIFT(new byte[]{-39, -55, 102, 45, -60, 74, -117, 57, -9, 77, 2, -64, 21, 21, -60, -42, 9, 25, -106, -120, -12, 26, -37, 77, -89, 125, -46, 20, 38, 4, 49, 65, 52, -82, -123, 10, -110, -103});
   }

   // $FF: synthetic method
   private static void $npi_osiClX() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      String var0 = $s_5pmdh8;
      int var1 = var0.length() / 4;
      $np_cMFwVt = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_cMFwVt[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void a(int var1) {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      switch (var1) {
         case -39:
         case -2:
            a.c[$np_cMFwVt[1]] = (boolean)$np_cMFwVt[2];
            a.a[$np_cMFwVt[1]] = (boolean)$np_cMFwVt[2];
            return;
         case -38:
         case -1:
            a.c[$np_cMFwVt[3]] = (boolean)$np_cMFwVt[2];
            a.a[$np_cMFwVt[3]] = (boolean)$np_cMFwVt[2];
            return;
         case -22:
         case -7:
            a.c[$np_cMFwVt[4]] = (boolean)$np_cMFwVt[2];
            a.a[$np_cMFwVt[4]] = (boolean)$np_cMFwVt[2];
            return;
         case -21:
         case -6:
            a.c[$np_cMFwVt[5]] = (boolean)$np_cMFwVt[2];
            a.a[$np_cMFwVt[5]] = (boolean)$np_cMFwVt[2];
            return;
         case -5:
         case 10:
            a.c[$np_cMFwVt[6]] = (boolean)$np_cMFwVt[2];
            a.a[$np_cMFwVt[6]] = (boolean)$np_cMFwVt[2];
            return;
         default:
      }
   }

   public void bM() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      if (this.b != null && (a.a[$np_cMFwVt[6]] || cp.a(this.b))) {
         a.a[$np_cMFwVt[6]] = (boolean)$np_cMFwVt[0];
         a.m = (boolean)$np_cMFwVt[0];
         cp.bS = $np_cMFwVt[7];
         a.n = (boolean)$np_cMFwVt[0];
         if (this.b != null) {
            this.b.hX();
         }

         cp.bS = $np_cMFwVt[7];
      }

      if (this.aw != null && (a.a[$np_cMFwVt[5]] || cp.a(this.aw))) {
         a.a[$np_cMFwVt[5]] = (boolean)$np_cMFwVt[0];
         a.m = (boolean)$np_cMFwVt[0];
         cp.bS = $np_cMFwVt[7];
         a.n = (boolean)$np_cMFwVt[0];
         if (this.aw != null) {
            this.aw.hX();
         }

         cp.bS = $np_cMFwVt[7];
      }

      if (this.a != null && (a.a[$np_cMFwVt[4]] || cp.a(this.a))) {
         a.a[$np_cMFwVt[4]] = (boolean)$np_cMFwVt[0];
         a.m = (boolean)$np_cMFwVt[0];
         a.n = (boolean)$np_cMFwVt[0];
         cp.bS = $np_cMFwVt[7];
         if (this.a != null) {
            this.a.hX();
         }

         cp.bS = $np_cMFwVt[7];
      }

      a.h();
      a.i();
   }

   // $FF: synthetic method
   private static String $d_Av0rLIFT(byte[] var0) {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{101, 44, 80, -68, -5, 115, 120, -111, -74, 104, -24, 41, 24, -67, 1, 11};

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
