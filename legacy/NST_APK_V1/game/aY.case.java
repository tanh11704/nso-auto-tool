import javax.microedition.lcdui.Image;

public final class aY {
   private int bR;
   // $FF: synthetic field
   private static int $op_tEiAKA;
   // $FF: synthetic field
   private static int[] $np_N41Kgh;
   public int E;
   private int a;
   // $FF: synthetic field
   private static String $s_zbiEPW;

   public aY(int var1, int var2) {
      this.bR = var1 * $np_N41Kgh[0] + $np_N41Kgh[1];
      this.a = var2 * $np_N41Kgh[0] + $np_N41Kgh[0] + $np_N41Kgh[2];
   }

   static {
      $init_FI7YIc();
      $npi_RJBnMi();
   }

   // $FF: synthetic method
   private static void $npi_RJBnMi() {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      String var0 = $s_zbiEPW;
      int var1 = var0.length() / 4;
      $np_N41Kgh = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_N41Kgh[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_FI7YIc() {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      $s_zbiEPW = $d_TJG8sAcY(new byte[]{-70, -57, 103, -49, 79, -110, 122, -17, -59, -114, -50, 93, 4, -104, 96, -81, 22, -56});
   }

   public final void n(aL var1) {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      if (!a.a && this.a() != null) {
         var1.a((Image)this.a(), this.bR, this.a, $np_N41Kgh[3]);
      }

   }

   // $FF: synthetic method
   private static String $d_TJG8sAcY(byte[] var0) {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-28, 91, 38, 94, -20, -19, 62, 76, -98, -35, -111, 51, -44, 10, 59, -105};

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

   private Object a() {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      Object var1;
      return (var1 = cF.b.a(String.valueOf(this.E))) != null ? var1 : null;
   }
}
