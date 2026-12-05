public class m extends c {
   // $FF: synthetic field
   private static String $s_Z5j3AX;
   // $FF: synthetic field
   private static String $s_RxvwLW;
   private int R;
   // $FF: synthetic field
   private static int[] $np_0ly4F3;
   // $FF: synthetic field
   private static int $op_BhcRQ3;

   public m(int var1) {
      this.s();
      this.R = var1;
   }

   static {
      $init_i29ss1();
      $npi_5YdThL();
   }

   protected void G() {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      if (a(aL.f())) {
         a((boolean)$np_0ly4F3[0]);
      } else {
         if (bO.b($np_0ly4F3[1]) != null && (Math.abs(bO.b($np_0ly4F3[1]).ck - aL.f().ck) > $np_0ly4F3[2] || Math.abs(bO.b($np_0ly4F3[1]).cl - aL.f().cl) > $np_0ly4F3[2])) {
            aL.g(bO.b($np_0ly4F3[1]).ck, bO.b($np_0ly4F3[1]).cl);
         }

         bO.a().ax($np_0ly4F3[3]);
         if (B.k() > 0) {
            for(int var1 = $np_0ly4F3[0]; var1 < aL.f().c.length; ++var1) {
               aS var2 = aL.f().c[var1];
               if (this.R == $np_0ly4F3[4]) {
                  if (var2 != null) {
                     bJ.a().E(var2.eQ);
                     y.b(10L);
                  }
               } else if (var2 != null && var2.a.L == this.R) {
                  bJ.a().E(var2.eQ);
                  y.b(10L);
               }
            }
         }

         y.b(1000L);
         B.c = null;
      }
   }

   public String toString() {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      return $s_Z5j3AX;
   }

   // $FF: synthetic method
   private static String $d_WVZLYfGl(byte[] var0) {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{8, -13, 13, 45, -65, -34, -94, 107, -119, 80, -124, -108, -108, -36, -104, -65};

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
   private static void $npi_5YdThL() {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      String var0 = $s_RxvwLW;
      int var1 = var0.length() / 4;
      $np_0ly4F3 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_0ly4F3[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_i29ss1() {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      $s_Z5j3AX = $d_WVZLYfGl(new byte[]{121, 93, 46, 124, -77, 29, -12, 24, -106, 115, -59, 114, 5});
      $s_RxvwLW = $d_WVZLYfGl(new byte[]{37, 122, -28, -125, 52, 61, 48, -108, 117, 40, 86, 45, 99, -19, -16, -108, 54, -21, -55, -110, 57, 46, -89, -66, 24, -113});
   }
}
