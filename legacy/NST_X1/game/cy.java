public final class cy {
   public int bR;
   // $FF: synthetic field
   private static String $s_ReWwmT;
   public static cB e;
   // $FF: synthetic field
   private static int $op_1aDu7w;
   public int a;
   // $FF: synthetic field
   private static int[] $np_ZELwJ3;
   public byte l;
   public int cb;
   public int E;

   public cy(int var1, int var2) {
      this.a = $np_ZELwJ3[0];
      this.l = (byte)$np_ZELwJ3[0];
      this.E = var1;
      this.bR = var2;

      for(int var3 = $np_ZELwJ3[0]; var3 < bO.T.size(); ++var3) {
         cB var4;
         if ((var4 = (cB)bO.T.elementAt(var3)).b == $np_ZELwJ3[4]) {
            e = var4;
         }
      }

   }

   static {
      $init_y8LKGB();
      $npi_sr5xnt();
   }

   public final boolean aV() {
      if ($op_1aDu7w != $op_1aDu7w) {
         int var10000 = $op_1aDu7w;
      }

      if (this.E < bO.bY) {
         return (boolean)$np_ZELwJ3[0];
      } else if (this.E > bO.bY + bO.bU) {
         return (boolean)$np_ZELwJ3[0];
      } else if (this.bR < bO.fw) {
         return (boolean)$np_ZELwJ3[0];
      } else if (this.bR > bO.fw + bO.bZ + $np_ZELwJ3[1]) {
         return (boolean)$np_ZELwJ3[0];
      } else {
         return (boolean)(e != null && e.id == $np_ZELwJ3[2] ? $np_ZELwJ3[0] : $np_ZELwJ3[3]);
      }
   }

   // $FF: synthetic method
   private static void $init_y8LKGB() {
      if ($op_1aDu7w != $op_1aDu7w) {
         int var10000 = $op_1aDu7w;
      }

      $s_ReWwmT = $d_2PSpyW1t(new byte[]{89, 117, 83, 25, -45, 12, -9, -66, 57, 104, -82, -79, 68, 45, -58, 38, -119, -91, -93, 10, 125, 26, 96});
   }

   // $FF: synthetic method
   private static String $d_2PSpyW1t(byte[] var0) {
      if ($op_1aDu7w != $op_1aDu7w) {
         int var10000 = $op_1aDu7w;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{101, 92, 21, 60, -117, -128, -51, 80, 2, 8, 36, 83, -120, 116, -16, 108};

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
   private static void $npi_sr5xnt() {
      if ($op_1aDu7w != $op_1aDu7w) {
         int var10000 = $op_1aDu7w;
      }

      String var0 = $s_ReWwmT;
      int var1 = var0.length() / 4;
      $np_ZELwJ3 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_ZELwJ3[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
