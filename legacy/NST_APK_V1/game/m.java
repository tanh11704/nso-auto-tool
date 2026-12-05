public class m extends c {
   // $FF: synthetic field
   private static String $s_Z5j3AX;
   private int S;
   // $FF: synthetic field
   private static String $s_RxvwLW;
   // $FF: synthetic field
   private static int $op_BhcRQ3;
   // $FF: synthetic field
   private static int[] $np_0ly4F3;

   public m(int var1) {
      this.s();
      this.S = var1;
   }

   static {
      $init_i29ss1();
      $npi_5YdThL();
   }

   // $FF: synthetic method
   private static void $init_i29ss1() {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      $s_Z5j3AX = $d_WVZLYfGl(new byte[]{16, -55, -23, 36, -9, 110, -45, 86, 72, -13, 54, 114, 5});
      $s_RxvwLW = $d_WVZLYfGl(new byte[]{-84, -24, 35, -113, 110, 78, 31, -38, 87, -120, -93, -94, 84, -92, -27, -55, 57, -1, 46, 30, 25, -33, -116, -12, 24, -113});
   }

   public String toString() {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      return $s_Z5j3AX;
   }

   protected void F() {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      if (a(aM.f())) {
         a((boolean)$np_0ly4F3[0]);
      } else {
         if (bP.b($np_0ly4F3[1]) != null && (Math.abs(bP.b($np_0ly4F3[1]).ck - aM.f().ck) > $np_0ly4F3[2] || Math.abs(bP.b($np_0ly4F3[1]).cl - aM.f().cl) > $np_0ly4F3[2])) {
            aM.g(bP.b($np_0ly4F3[1]).ck, bP.b($np_0ly4F3[1]).cl);
         }

         bP.a().aw($np_0ly4F3[3]);
         if (B.j() > 0) {
            for(int var1 = $np_0ly4F3[0]; var1 < aM.f().c.length; ++var1) {
               aT var2 = aM.f().c[var1];
               if (this.S == $np_0ly4F3[4]) {
                  if (var2 != null) {
                     bK.a().D(var2.eQ);
                     y.b(10L);
                  }
               } else if (var2 != null && var2.a.L == this.S) {
                  bK.a().D(var2.eQ);
                  y.b(10L);
               }
            }
         }

         y.b(1000L);
         B.c = null;
      }
   }

   // $FF: synthetic method
   private static String $d_WVZLYfGl(byte[] var0) {
      if ($op_BhcRQ3 != $op_BhcRQ3) {
         int var10000 = $op_BhcRQ3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-5, -92, -99, 87, -14, -117, -124, 110, -1, 96, 65, -64, -90, -43, -40, -88};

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
}
