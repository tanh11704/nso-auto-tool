public class T extends c {
   // $FF: synthetic field
   private static String $s_bLrKvq;
   // $FF: synthetic field
   private static String $s_T5ZgCI;
   // $FF: synthetic field
   private static int[] $np_nV5Hha;
   private static boolean aT;
   // $FF: synthetic field
   private static String $s_tkwYz1;
   private static int bu;
   // $FF: synthetic field
   private static int $op_4mtckY;

   static {
      $init_DaF9Lq();
      $npi_YgB9U1();
   }

   // $FF: synthetic method
   private static String $d_u2LlFwaX(byte[] var0) {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{91, 5, 15, -25, -51, -108, -61, 58, -128, 98, -89, -21, -83, 18, -106, -18};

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

   public String toString() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      return $s_T5ZgCI;
   }

   // $FF: synthetic method
   private static void $init_DaF9Lq() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      $s_tkwYz1 = $d_u2LlFwaX(new byte[]{84, -34, 98, -23, 52, 51, 17});
      $s_T5ZgCI = $d_u2LlFwaX(new byte[]{123, -48, -100, -15, 55, 96, 69, -52, 54, -19, 78, 103});
      $s_bLrKvq = $d_u2LlFwaX(new byte[]{-68, -81, 16, 88, 23, 22, -97, -84, 3, 24, 71, 122, -17, 45, -76, -128, 107, 127, -32, -112, 101, -8, -49, -36, 82, -123, -105, -17, -8, -114, -124, -48, 28, -62, 21, -19, -74, 117, 126, -53, -36, 63, 38, -13, 124});
   }
}
