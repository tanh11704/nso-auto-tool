public final class aW {
   // $FF: synthetic field
   private static int[] $np_XBeS5d;
   public short L;
   public byte y;
   public boolean cl;
   public byte A;
   public String D;
   public byte z;
   public short N;
   // $FF: synthetic field
   private static int $op_zdeWDj;
   public String C;
   // $FF: synthetic field
   private static String $s_qU6De0;
   public short M;

   public aW(short var1, byte var2, byte var3, String var4, String var5, byte var6, short var7, short var8, boolean var9) {
      this.L = var1;
      this.y = var2;
      this.z = var3;
      this.C = var4 + " (" + this.L + ")";
      this.D = var5;
      this.A = var6;
      this.M = var7;
      this.N = var8;
      this.cl = var9;
   }

   static {
      $init_1fzDFh();
      $npi_EmeAPz();
   }

   // $FF: synthetic method
   private static void $init_1fzDFh() {
      if ($op_zdeWDj != $op_zdeWDj) {
         int var10000 = $op_zdeWDj;
      }

      $s_qU6De0 = $d_YLmmJduY(new byte[]{-97, -87, 47, -76, 98, 13, -10, 75, 110, -85, -51, -118, 59, -12, 31, 74, 79, 121, -33, -110, 37, 64});
   }

   public final boolean av() {
      if ($op_zdeWDj != $op_zdeWDj) {
         int var10000 = $op_zdeWDj;
      }

      return (boolean)(this.y >= 0 && this.y <= $np_XBeS5d[0] ? $np_XBeS5d[1] : $np_XBeS5d[2]);
   }

   // $FF: synthetic method
   private static void $npi_EmeAPz() {
      if ($op_zdeWDj != $op_zdeWDj) {
         int var10000 = $op_zdeWDj;
      }

      String var0 = $s_qU6De0;
      int var1 = var0.length() / 4;
      $np_XBeS5d = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_XBeS5d[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_YLmmJduY(byte[] var0) {
      if ($op_zdeWDj != $op_zdeWDj) {
         int var10000 = $op_zdeWDj;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{111, -69, -114, -16, -23, -128, -52, -8, 108, 80, 31, 106, 95, 116, 41, -65};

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

   public final boolean aw() {
      if ($op_zdeWDj != $op_zdeWDj) {
         int var10000 = $op_zdeWDj;
      }

      return (boolean)(this.y >= $np_XBeS5d[3] && this.y <= $np_XBeS5d[4] ? $np_XBeS5d[1] : $np_XBeS5d[2]);
   }
}
