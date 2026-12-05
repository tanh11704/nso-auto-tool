public final class cz {
   public aV a;
   public int bP;
   public int hS;
   public int hT;
   public byte T;
   public int hW;
   public int g;
   // $FF: synthetic field
   private static int[] $np_neMJqP;
   // $FF: synthetic field
   private static int $op_CgO9qm;
   // $FF: synthetic field
   private static String $s_J9DPzp;
   public long ap;
   public boolean bg;
   public int hU;
   public aD b;
   public int hV;

   public cz(short var1, short var2, int var3, int var4, int var5, int var6) {
      this.bg = (boolean)$np_neMJqP[0];
      this.ap = 0L;
      this.hW = var1;
      this.a = aW.a(var2);
      this.g = var5;
      this.bP = var4;
      this.hS = var5;
      this.hT = var6;
      this.hU = var5 - var3 >> $np_neMJqP[1];
      this.hV = $np_neMJqP[2];
   }

   public cz(short var1, short var2, int var3, int var4) {
      this.bg = (boolean)$np_neMJqP[0];
      this.ap = 0L;
      this.hW = var1;
      this.a = aW.a(var2);
      this.g = this.hS = var3;
      this.bP = this.hT = var4;
      this.T = (byte)$np_neMJqP[3];
   }

   static {
      $init_MQm8ba();
      $npi_vRFLge();
   }

   // $FF: synthetic method
   private static void $npi_vRFLge() {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      String var0 = $s_J9DPzp;
      int var1 = var0.length() / 4;
      $np_neMJqP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_neMJqP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_wPWgAWHH(byte[] var0) {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{71, 46, -25, 8, 41, -20, -68, -9, 1, -99, -17, -72, 78, -124, -74, -78};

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
   private static void $init_MQm8ba() {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      $s_J9DPzp = $d_wPWgAWHH(new byte[]{79, -52, -45, 46, -81, 17, 118, -117, -47, 15, -16, 117, 37, -101, -20, 62, 83, -120});
   }

   public final void z(int var1, int var2) {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      this.hS = var1;
      this.hT = var2;
      this.hU = var1 - this.g >> $np_neMJqP[1];
      this.hV = var2 - this.bP >> $np_neMJqP[1];
      this.T = (byte)$np_neMJqP[1];
   }
}
