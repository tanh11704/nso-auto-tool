public class e extends c {
   // $FF: synthetic field
   private static int $op_CAAQUy;
   // $FF: synthetic field
   private static int[] $np_J6tb2h;
   // $FF: synthetic field
   private static String $s_H68xcW;
   // $FF: synthetic field
   private static String $s_D22bgY;
   private int S;

   public e(int var1) {
      this.s();
      this.S = var1;
   }

   static {
      $init_mT9mCd();
      $npi_seRQo6();
   }

   // $FF: synthetic method
   private static void $npi_seRQo6() {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      String var0 = $s_H68xcW;
      int var1 = var0.length() / 4;
      $np_J6tb2h = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_J6tb2h[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_mT9mCd() {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      $s_D22bgY = $d_WgxFUh4f(new byte[]{-120, -55, -122, -112, -66, 21, -90, -127, -43, 66, -120, 0, -9});
      $s_H68xcW = $d_WgxFUh4f(new byte[]{69, -88, 76, 53, 42, 117, 106, 53, 52, -7, -3, -82, -50, -77, -68, -10, -40, 59, 127, 90, -35, -26, -11, 15, 24, -113});
   }

   // $FF: synthetic method
   private static String $d_WgxFUh4f(byte[] var0) {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{69, 94, 8, 0, -78, -78, -122, -41, 18, -124, -5, 78, -123, -94, -72, -84};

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

   protected void F() {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      if (a(aM.f())) {
         a((boolean)$np_J6tb2h[0]);
      } else {
         if (bP.b($np_J6tb2h[1]) != null && (Math.abs(bP.b($np_J6tb2h[1]).ck - aM.f().ck) > $np_J6tb2h[2] || Math.abs(bP.b($np_J6tb2h[1]).cl - aM.f().cl) > $np_J6tb2h[2])) {
            aM.g(bP.b($np_J6tb2h[1]).ck, bP.b($np_J6tb2h[1]).cl);
         }

         bP.a().aw($np_J6tb2h[3]);
         if (B.k() > 0) {
            for(int var1 = $np_J6tb2h[0]; var1 < aM.f().b.length; ++var1) {
               aT var2 = aM.f().b[var1];
               if (this.S == $np_J6tb2h[4]) {
                  if (var2 != null) {
                     bK.a().E(var2.eQ);
                     y.b(10L);
                  }
               } else if (var2 != null && var2.a.L == this.S) {
                  bK.a().E(var2.eQ);
                  y.b(10L);
               }
            }
         }

         y.b(1000L);
         B.c = null;
      }
   }

   public String toString() {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      return $s_D22bgY;
   }
}
