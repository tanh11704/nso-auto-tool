public final class ba {
   // $FF: synthetic field
   private static int $op_PZ7gDb;
   public int E;
   public int bR;
   public boolean d;
   // $FF: synthetic field
   private static String $s_PUnJS0;
   public int a;
   public int bS;
   public String a;
   // $FF: synthetic field
   private static int[] $np_cKWQgx;
   public int cc;

   public ba(int var1, int var2, int var3, String var4, int var5, boolean var6) {
      switch (var1) {
         case 0:
            this.E = $np_cKWQgx[0];
            break;
         case 1:
            this.E = $np_cKWQgx[1];
            break;
         case 2:
            this.E = $np_cKWQgx[2];
            break;
         case 3:
            this.E = $np_cKWQgx[3];
            break;
         case 4:
            this.E = $np_cKWQgx[4];
            break;
         case 5:
            this.E = $np_cKWQgx[5];
            break;
         case 6:
            this.E = $np_cKWQgx[6];
      }

      this.bR = var2;
      this.a = var3;
      this.a = var4;
      this.cc = var5;
      this.d = var6;
   }

   static {
      $init_FMG8Od();
      $npi_V01Lz6();
   }

   // $FF: synthetic method
   private static String $d_qPoUGwOe(byte[] var0) {
      if ($op_PZ7gDb != $op_PZ7gDb) {
         int var10000 = $op_PZ7gDb;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{83, 22, -59, 50, -108, 29, 25, 120, -10, -74, 94, -31, -56, 33, 27, -57};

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
   private static void $npi_V01Lz6() {
      if ($op_PZ7gDb != $op_PZ7gDb) {
         int var10000 = $op_PZ7gDb;
      }

      String var0 = $s_PUnJS0;
      int var1 = var0.length() / 4;
      $np_cKWQgx = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_cKWQgx[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_FMG8Od() {
      if ($op_PZ7gDb != $op_PZ7gDb) {
         int var10000 = $op_PZ7gDb;
      }

      $s_PUnJS0 = $d_qPoUGwOe(new byte[]{97, 69, -53, 37, -24, 69, 118, -77, 49, -28, 106, 61, 40, 81, 19, -52, -79, -101, 123, -76, 87, 21, 36, -123, -94, 54, -70, -17, -98, -89, -128, -100, -59, -122, 106, 87});
   }
}
