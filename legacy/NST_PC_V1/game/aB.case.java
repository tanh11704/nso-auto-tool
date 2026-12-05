import javax.microedition.lcdui.Image;

public final class aB {
   private int[] O;
   private Image i;
   // $FF: synthetic field
   private static String $s_XnRl7c;
   private int cc;
   private int E;
   // $FF: synthetic field
   private static int $op_GHBMLB;
   private int bR;
   // $FF: synthetic field
   private static int[] $np_mHDEnh;
   private int a;

   public aB(Image var1, int var2, int var3) {
      this.i = var1;
      this.E = var2;
      this.bR = var3;
      this.cc = var1.getHeight();
      this.a = this.cc / var3;
      this.O = new int[this.a];

      for(int var4 = $np_mHDEnh[0]; var4 < this.a; ++var4) {
         this.O[var4] = var4 * var3;
      }

   }

   static {
      $init_dDrxha();
      $npi_GH6d3B();
   }

   // $FF: synthetic method
   private static void $init_dDrxha() {
      if ($op_GHBMLB != $op_GHBMLB) {
         int var10000 = $op_GHBMLB;
      }

      $s_XnRl7c = $d_hUBXzvfx(new byte[]{-103, -116, -36, -62, 0, 0});
   }

   // $FF: synthetic method
   private static String $d_hUBXzvfx(byte[] var0) {
      if ($op_GHBMLB != $op_GHBMLB) {
         int var10000 = $op_GHBMLB;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-62, 71, -127, 91, 17, -108, -70, -65, -66, 70, -58, -43, 56, -58, 48, 82};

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

   public final void a(int var1, int var2, int var3, int var4, int var5, aL var6) {
      if ($op_GHBMLB != $op_GHBMLB) {
         int var10000 = $op_GHBMLB;
      }

      if (var1 >= 0 && var1 < this.a) {
         var6.a(this.i, $np_mHDEnh[0], this.O[var1], this.E, this.bR, var4, var2, var3, var5);
      }

   }

   // $FF: synthetic method
   private static void $npi_GH6d3B() {
      if ($op_GHBMLB != $op_GHBMLB) {
         int var10000 = $op_GHBMLB;
      }

      String var0 = $s_XnRl7c;
      int var1 = var0.length() / 4;
      $np_mHDEnh = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_mHDEnh[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
