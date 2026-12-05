public class Q extends c {
   private static int br;
   // $FF: synthetic field
   private static int $op_WGNIcY;
   // $FF: synthetic field
   private static String $s_ujMnwI;
   // $FF: synthetic field
   private static String $s_WjEcUy;
   private static int bq;
   private int[] F;
   // $FF: synthetic field
   private static int[] $np_LSH6bu;
   private int[] E;
   // $FF: synthetic field
   private static String $s_06CQcX;
   private int[] D;
   private int[] G;

   public Q() {
      int[] var10001 = new int[$np_LSH6bu[0]];
      var10001[$np_LSH6bu[1]] = $np_LSH6bu[2];
      var10001[$np_LSH6bu[3]] = $np_LSH6bu[4];
      this.D = var10001;
      var10001 = new int[$np_LSH6bu[0]];
      var10001[$np_LSH6bu[1]] = $np_LSH6bu[5];
      var10001[$np_LSH6bu[3]] = $np_LSH6bu[6];
      this.E = var10001;
      var10001 = new int[$np_LSH6bu[0]];
      var10001[$np_LSH6bu[1]] = $np_LSH6bu[7];
      var10001[$np_LSH6bu[3]] = $np_LSH6bu[8];
      this.F = var10001;
      var10001 = new int[$np_LSH6bu[0]];
      var10001[$np_LSH6bu[1]] = $np_LSH6bu[5];
      var10001[$np_LSH6bu[3]] = $np_LSH6bu[9];
      this.G = var10001;
   }

   static {
      $init_RnhYV5();
      $npi_E58Zhb();
      bq = $np_LSH6bu[1];
   }

   void bx() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      for(int var1 = $np_LSH6bu[1]; var1 < bO.R.size(); ++var1) {
         cz var2;
         if ((var2 = (cz)bO.R.elementAt(var1)) != null && !var2.bg && var2.a.L == $np_LSH6bu[11] && var2.hS == this.F[bq] && var2.hT == this.G[bq]) {
            aL.f().a = var2;
            bJ.a().R(var2.hW);
         }
      }

   }

   public void run() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      super.s();
      super.F = $np_LSH6bu[10];
      super.G = $np_LSH6bu[1];
      br = aL.i($np_LSH6bu[11]);
   }

   public String toString() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      return $s_WjEcUy;
   }

   protected void G() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      if (c.c()) {
         a((boolean)$np_LSH6bu[3]);
      } else {
         if (super.F == cE.W) {
            if (aL.i($np_LSH6bu[11]) >= $np_LSH6bu[12]) {
               B.o($s_06CQcX);
               B.c = null;
               return;
            }

            if (aL.f().ck != this.D[bq] || aL.f().cl != this.E[bq]) {
               aL.g(this.D[bq], this.E[bq]);
               return;
            }

            this.bx();
            if (aL.i($np_LSH6bu[11]) > br) {
               br = aL.i($np_LSH6bu[11]);
               if ((bq += $np_LSH6bu[3]) >= this.D.length) {
                  bq = $np_LSH6bu[1];
                  super.G += $np_LSH6bu[3];
                  if (super.G > $np_LSH6bu[13]) {
                     super.G = $np_LSH6bu[1];
                  }

                  this.f(super.G);
                  return;
               }
            }
         } else {
            this.a($np_LSH6bu[10], $np_LSH6bu[14], $np_LSH6bu[14], $np_LSH6bu[14]);
         }

      }
   }

   // $FF: synthetic method
   private static void $npi_E58Zhb() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      String var0 = $s_ujMnwI;
      int var1 = var0.length() / 4;
      $np_LSH6bu = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_LSH6bu[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_XE0Z8GIq(byte[] var0) {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-69, -123, 73, 80, -60, 91, -1, 7, -67, 82, -93, -110, -17, -53, 94, -82};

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
   private static void $init_RnhYV5() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      $s_06CQcX = $d_XE0Z8GIq(new byte[]{67, 90, 40, 45, 127, 51, 17});
      $s_WjEcUy = $d_XE0Z8GIq(new byte[]{-84, 84, 34, 37, 126, 23, -48, -72, 8, -71, 78, 101});
      $s_ujMnwI = $d_XE0Z8GIq(new byte[]{-21, 43, -42, -56, 94, -27, 122, -104, 71, 110, 117, -99, 116, 60, -77, -125, 59, -5, 36, 89, -42, -75, 42, -26, 103, 94, -93, 119, -39, -92, -125, -46, 76, 70, 63, 42, -66, 67, -25, -113, 39, 14, -44, -63, -76, -36, 83, 34, -59, 91, 70, 123, 21, 21, -118, 8, 106, -2, 3, -42, 7, -55, 96, -83, 106, -90, -41, -55, 89, 92, -106});
   }
}
