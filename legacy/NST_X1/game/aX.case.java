import javax.microedition.lcdui.Image;

public final class aX {
   // $FF: synthetic field
   private static String $s_059L5I;
   public int E;
   private int bR;
   // $FF: synthetic field
   private static int[] $np_bnrtEf;
   // $FF: synthetic field
   private static int $op_LEOwBg;
   private int a;

   public aX(int var1, int var2) {
      this.bR = var1 * $np_bnrtEf[0] + $np_bnrtEf[1];
      this.a = var2 * $np_bnrtEf[0] + $np_bnrtEf[0] + $np_bnrtEf[2];
   }

   static {
      $init_0fctW2();
      $npi_tVzl6U();
   }

   // $FF: synthetic method
   private static String $d_k0C4MnS8(byte[] var0) {
      if ($op_LEOwBg != $op_LEOwBg) {
         int var10000 = $op_LEOwBg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{120, -5, -6, 48, -82, 95, -101, 61, -29, 14, -62, 32, -41, -77, -42, 126};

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
   private static void $init_0fctW2() {
      if ($op_LEOwBg != $op_LEOwBg) {
         int var10000 = $op_LEOwBg;
      }

      $s_059L5I = $d_k0C4MnS8(new byte[]{72, 52, 27, -116, -28, -123, 102, -68, -85, -127, 78, -44, 118, -52, 63, -117, 22, -56});
   }

   public final void n(aK var1) {
      if ($op_LEOwBg != $op_LEOwBg) {
         int var10000 = $op_LEOwBg;
      }

      if (!a.a && this.a() != null) {
         var1.a((Image)this.a(), this.bR, this.a, $np_bnrtEf[3]);
      }

   }

   private Object a() {
      if ($op_LEOwBg != $op_LEOwBg) {
         int var10000 = $op_LEOwBg;
      }

      Object var1;
      return (var1 = cE.b.a(String.valueOf(this.E))) != null ? var1 : null;
   }

   // $FF: synthetic method
   private static void $npi_tVzl6U() {
      if ($op_LEOwBg != $op_LEOwBg) {
         int var10000 = $op_LEOwBg;
      }

      String var0 = $s_059L5I;
      int var1 = var0.length() / 4;
      $np_bnrtEf = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_bnrtEf[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
