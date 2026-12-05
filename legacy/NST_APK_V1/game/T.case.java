public class T extends c {
   // $FF: synthetic field
   private static String $s_T5ZgCI;
   // $FF: synthetic field
   private static int[] $np_nV5Hha;
   // $FF: synthetic field
   private static String $s_bLrKvq;
   private static int bu;
   // $FF: synthetic field
   private static String $s_tkwYz1;
   private static boolean aT;
   // $FF: synthetic field
   private static int $op_4mtckY;

   static {
      $init_DaF9Lq();
      $npi_YgB9U1();
   }

   // $FF: synthetic method
   private static void $npi_YgB9U1() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      String var0 = $s_bLrKvq;
      int var1 = var0.length() / 4;
      $np_nV5Hha = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_nV5Hha[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_DaF9Lq() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      $s_tkwYz1 = $d_u2LlFwaX(new byte[]{-2, 53, 109, -102, 103, 51, 17});
      $s_T5ZgCI = $d_u2LlFwaX(new byte[]{-27, 63, 119, -126, 120, -91, -15, 37, -120, 27, 78, 103});
      $s_bLrKvq = $d_u2LlFwaX(new byte[]{38, -86, -61, 107, -104, 23, 95, -59, -45, 78, -57, -123, -108, -37, -125, 93, -11, 122, 51, -93, -10, -83, 15, -75, -124, -29, 23, -106, -61, -68, -77, 13, -122, 73, -2, -34, 57, 114, -66, 32, 114, -23, 38, -13, 124});
   }

   public void run() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      super.s();
      super.F = $np_nV5Hha[0];
      super.G = $np_nV5Hha[1];
      bu = aM.i($np_nV5Hha[2]);
      aT = (boolean)$np_nV5Hha[3];
   }

   public String toString() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      return $s_T5ZgCI;
   }

   // $FF: synthetic method
   private static String $d_u2LlFwaX(byte[] var0) {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-31, -8, 33, -57, 111, 59, 109, -15, -109, 26, 95, 40, 93, 124, 14, -61};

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

   protected void F() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      if (c.c()) {
         a((boolean)$np_nV5Hha[3]);
      } else {
         if (super.F == cF.W) {
            if (aM.i($np_nV5Hha[2]) >= $np_nV5Hha[4]) {
               B.m($s_tkwYz1);
               B.c = null;
               return;
            }

            if (aM.f().ck != $np_nV5Hha[5] || aM.f().cl != $np_nV5Hha[6]) {
               aM.g($np_nV5Hha[5], $np_nV5Hha[6]);
               return;
            }

            if (aT) {
               bK.a().F(aM.b($np_nV5Hha[7]).eQ);
               y.b(1000L);
               aT = (boolean)$np_nV5Hha[1];
            }

            if (aM.i($np_nV5Hha[2]) > bu) {
               bu = aM.i($np_nV5Hha[2]);
               aT = (boolean)$np_nV5Hha[3];
               return;
            }
         } else {
            this.a($np_nV5Hha[0], $np_nV5Hha[8], $np_nV5Hha[8], $np_nV5Hha[8]);
         }

      }
   }
}
