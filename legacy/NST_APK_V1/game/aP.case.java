public final class aP {
   public String z;
   // $FF: synthetic field
   private static int $op_yAeYj5;
   public cu l;
   // $FF: synthetic field
   private static String $s_fdVNqT;
   public byte n;
   public long aC;
   public String u = "";
   public int bT;
   public int cb;
   // $FF: synthetic field
   private static int[] $np_Hu7bKg;
   public int bU;
   public short b;
   public short g;

   public aP(String var1, byte var2, short var3, short var4, int var5, String var6, cu var7, int var8, int var9) {
      this.cb = $np_Hu7bKg[0];
      this.z = "";
      this.l = new cu();
      this.bT = $np_Hu7bKg[0];
      this.bU = $np_Hu7bKg[0];
      this.u = var1;
      this.g = var3;
      this.b = var4;
      this.cb = var5;
      this.z = var6;
      this.l = var7;
      this.bT = var8;
      this.bU = var9;
      this.aC = System.currentTimeMillis();
      this.n = var2;
   }

   static {
      $init_vJibld();
      $npi_IFYOdT();
   }

   // $FF: synthetic method
   private static String $d_RHYSPLSm(byte[] var0) {
      if ($op_yAeYj5 != $op_yAeYj5) {
         int var10000 = $op_yAeYj5;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{24, 58, -117, 111, -69, -32, 127, 109, -115, -26, 118, -128, -62, -100, 119, -80};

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
   private static void $npi_IFYOdT() {
      if ($op_yAeYj5 != $op_yAeYj5) {
         int var10000 = $op_yAeYj5;
      }

      String var0 = $s_fdVNqT;
      int var1 = var0.length() / 4;
      $np_Hu7bKg = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Hu7bKg[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_vJibld() {
      if ($op_yAeYj5 != $op_yAeYj5) {
         int var10000 = $op_yAeYj5;
      }

      $s_fdVNqT = $d_RHYSPLSm(new byte[]{-76, -126, 110, -124, -6, -95, -112, -52, 119, 112});
   }
}
