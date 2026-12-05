public final class cA {
   // $FF: synthetic field
   private static int $op_sqtzSg;
   public byte T;
   public int bP;
   // $FF: synthetic field
   private static int[] $np_ekLQa1;
   public aE b;
   public int hT;
   public int hS;
   public int g;
   public long ao;
   public boolean be;
   public aW a;
   public int hW;
   // $FF: synthetic field
   private static String $s_FpYYdG;
   public int hU;
   public int hV;

   public cA(short var1, short var2, int var3, int var4, int var5, int var6) {
      this.be = (boolean)$np_ekLQa1[0];
      this.ao = 0L;
      this.hW = var1;
      this.a = aX.a(var2);
      this.g = var5;
      this.bP = var4;
      this.hS = var5;
      this.hT = var6;
      this.hU = var5 - var3 >> $np_ekLQa1[1];
      this.hV = $np_ekLQa1[2];
   }

   public cA(short var1, short var2, int var3, int var4) {
      this.be = (boolean)$np_ekLQa1[0];
      this.ao = 0L;
      this.hW = var1;
      this.a = aX.a(var2);
      this.g = this.hS = var3;
      this.bP = this.hT = var4;
      this.T = (byte)$np_ekLQa1[3];
   }

   static {
      $init_N6VF74();
      $npi_Am86gU();
   }

   public final void z(int var1, int var2) {
      if ($op_sqtzSg != $op_sqtzSg) {
         int var10000 = $op_sqtzSg;
      }

      this.hS = var1;
      this.hT = var2;
      this.hU = var1 - this.g >> $np_ekLQa1[1];
      this.hV = var2 - this.bP >> $np_ekLQa1[1];
      this.T = (byte)$np_ekLQa1[1];
   }

   // $FF: synthetic method
   private static void $npi_Am86gU() {
      if ($op_sqtzSg != $op_sqtzSg) {
         int var10000 = $op_sqtzSg;
      }

      String var0 = $s_FpYYdG;
      int var1 = var0.length() / 4;
      $np_ekLQa1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_ekLQa1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_JBu1NT7B(byte[] var0) {
      if ($op_sqtzSg != $op_sqtzSg) {
         int var10000 = $op_sqtzSg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{1, 99, 120, 61, 76, 82, -27, -10, -63, 10, -88, -121, -54, 1, 43, 46};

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
   private static void $init_N6VF74() {
      if ($op_sqtzSg != $op_sqtzSg) {
         int var10000 = $op_sqtzSg;
      }

      $s_FpYYdG = $d_JBu1NT7B(new byte[]{60, -58, 1, -37, 86, -10, -86, -17, 46, 7, 32, 2, -96, -125, -49, 38, 83, -120});
   }
}
