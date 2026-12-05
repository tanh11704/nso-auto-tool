public final class bf {
   // $FF: synthetic field
   private static String $s_uuNjZh;
   // $FF: synthetic field
   private static int $op_1aaypw;
   // $FF: synthetic field
   private static int[] $np_GKeCmB;
   public int bR;
   public boolean d;
   public short g;
   public int bS;
   public int E;
   public String a;
   public aL i;

   public bf(byte var1, int var2, String var3, int var4) {
      switch (var1) {
         case 0:
            this.g = (short)$np_GKeCmB[0];
            break;
         case 1:
            this.g = (short)$np_GKeCmB[1];
            break;
         case 2:
            this.g = (short)$np_GKeCmB[2];
            break;
         case 3:
            this.g = (short)$np_GKeCmB[3];
            break;
         case 4:
            this.g = (short)$np_GKeCmB[4];
            break;
         case 5:
            this.g = (short)$np_GKeCmB[5];
            break;
         case 6:
            this.g = (short)$np_GKeCmB[6];
      }

      this.a = var3;
      this.bR = var2;
      this.bS = var4;
   }

   public bf(int var1, byte var2, String var3, boolean var4) {
      this.E = var1;
      this.d = var4;
      switch (var2) {
         case 0:
            this.g = (short)$np_GKeCmB[0];
            break;
         case 1:
            this.g = (short)$np_GKeCmB[1];
            break;
         case 2:
            this.g = (short)$np_GKeCmB[2];
            break;
         case 3:
            this.g = (short)$np_GKeCmB[3];
            break;
         case 4:
            this.g = (short)$np_GKeCmB[4];
            break;
         case 5:
            this.g = (short)$np_GKeCmB[5];
            break;
         case 6:
            this.g = (short)$np_GKeCmB[6];
      }

      this.a = var3;
      if (var1 == aL.f().cq) {
         this.i = aL.f();
      } else {
         this.i = bO.a(var1);
      }
   }

   static {
      $init_cJVc9d();
      $npi_4dp9NB();
   }

   public static void cF() {
      if ($op_1aaypw != $op_1aaypw) {
         int var10000 = $op_1aaypw;
      }

      for(int var0 = $np_GKeCmB[7]; var0 < bO.K.size(); ++var0) {
         bf var1;
         if ((var1 = (bf)bO.K.elementAt(var0)).E != aL.f().cq) {
            var1.i = bO.a(var1.E);
         }
      }

   }

   // $FF: synthetic method
   private static String $d_gK01OlPz(byte[] var0) {
      if ($op_1aaypw != $op_1aaypw) {
         int var10000 = $op_1aaypw;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-108, 116, 123, -23, 49, 27, 90, -103, 51, 60, -127, 14, -117, 73, 33, 52};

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
   private static void $init_cJVc9d() {
      if ($op_1aaypw != $op_1aaypw) {
         int var10000 = $op_1aaypw;
      }

      $s_uuNjZh = $d_gK01OlPz(new byte[]{125, -8, 19, -65, -72, 0, 93, -9, -109, -44, 63, 21, -118, -125, 19, 124, -83, 42, -93, -88, 1, 80, 11, 65, -114, 2, -17, -37, -72, -75, -68, 44, -47, -1, -75, 29, -47, -96, 102, -41});
   }

   public static void A(int var0) {
      if ($op_1aaypw != $op_1aaypw) {
         int var10000 = $op_1aaypw;
      }

      for(int var1 = $np_GKeCmB[7]; var1 < bO.K.size(); ++var1) {
         bf var2;
         if ((var2 = (bf)bO.K.elementAt(var1)).E == var0) {
            var2.i = null;
            return;
         }
      }

   }

   // $FF: synthetic method
   private static void $npi_4dp9NB() {
      if ($op_1aaypw != $op_1aaypw) {
         int var10000 = $op_1aaypw;
      }

      String var0 = $s_uuNjZh;
      int var1 = var0.length() / 4;
      $np_GKeCmB = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_GKeCmB[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
