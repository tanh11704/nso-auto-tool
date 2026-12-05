import javax.microedition.lcdui.Image;

public final class aA {
   // $FF: synthetic field
   private static int $op_Pl2Jox;
   private int a;
   private int cc;
   private Image i;
   private int bR;
   // $FF: synthetic field
   private static String $s_7dyjZw;
   private int E;
   private int[] O;
   // $FF: synthetic field
   private static int[] $np_lAIuAz;

   public aA(Image var1, int var2, int var3) {
      this.i = var1;
      this.E = var2;
      this.bR = var3;
      this.cc = var1.getHeight();
      this.a = this.cc / var3;
      this.O = new int[this.a];

      for(int var4 = $np_lAIuAz[0]; var4 < this.a; ++var4) {
         this.O[var4] = var4 * var3;
      }

   }

   static {
      $init_syaoYX();
      $npi_5L4Apm();
   }

   public final void a(int var1, int var2, int var3, int var4, int var5, aK var6) {
      if ($op_Pl2Jox != $op_Pl2Jox) {
         int var10000 = $op_Pl2Jox;
      }

      if (var1 >= 0 && var1 < this.a) {
         var6.a(this.i, $np_lAIuAz[0], this.O[var1], this.E, this.bR, var4, var2, var3, var5);
      }

   }

   // $FF: synthetic method
   private static void $init_syaoYX() {
      if ($op_Pl2Jox != $op_Pl2Jox) {
         int var10000 = $op_Pl2Jox;
      }

      $s_7dyjZw = $d_g7NDOWDL(new byte[]{-71, 124, -91, -1, 0, 0});
   }

   // $FF: synthetic method
   private static String $d_g7NDOWDL(byte[] var0) {
      if ($op_Pl2Jox != $op_Pl2Jox) {
         int var10000 = $op_Pl2Jox;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{45, 113, -50, -108, 5, 11, -3, 92, 76, 75, 0, 94, 18, 31, -113, 26};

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
   private static void $npi_5L4Apm() {
      if ($op_Pl2Jox != $op_Pl2Jox) {
         int var10000 = $op_Pl2Jox;
      }

      String var0 = $s_7dyjZw;
      int var1 = var0.length() / 4;
      $np_lAIuAz = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_lAIuAz[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
