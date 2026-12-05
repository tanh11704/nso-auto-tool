public class e extends c {
   // $FF: synthetic field
   private static String $s_D22bgY;
   // $FF: synthetic field
   private static int $op_CAAQUy;
   // $FF: synthetic field
   private static int[] $np_J6tb2h;
   // $FF: synthetic field
   private static String $s_H68xcW;
   private int R;

   public e(int var1) {
      this.s();
      this.R = var1;
   }

   static {
      $init_mT9mCd();
      $npi_seRQo6();
   }

   public String toString() {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      return $s_D22bgY;
   }

   protected void G() {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      if (a(aL.f())) {
         a((boolean)$np_J6tb2h[0]);
      } else {
         if (bO.b($np_J6tb2h[1]) != null && (Math.abs(bO.b($np_J6tb2h[1]).ck - aL.f().ck) > $np_J6tb2h[2] || Math.abs(bO.b($np_J6tb2h[1]).cl - aL.f().cl) > $np_J6tb2h[2])) {
            aL.g(bO.b($np_J6tb2h[1]).ck, bO.b($np_J6tb2h[1]).cl);
         }

         bO.a().ax($np_J6tb2h[3]);
         if (B.l() > 0) {
            for(int var1 = $np_J6tb2h[0]; var1 < aL.f().b.length; ++var1) {
               aS var2 = aL.f().b[var1];
               if (this.R == $np_J6tb2h[4]) {
                  if (var2 != null) {
                     bJ.a().F(var2.eQ);
                     y.b(10L);
                  }
               } else if (var2 != null && var2.a.L == this.R) {
                  bJ.a().F(var2.eQ);
                  y.b(10L);
               }
            }
         }

         y.b(1000L);
         B.c = null;
      }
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

      $s_D22bgY = $d_WgxFUh4f(new byte[]{-86, -53, -121, 55, 111, -118, -11, -42, -15, 9, -94, 0, -9});
      $s_H68xcW = $d_WgxFUh4f(new byte[]{-23, 36, -35, 104, -45, -86, 49, 98, -48, 84, 77, -69, 34, -88, 35, -96, -6, 53, 110, -7, -82, -75, -92, 84, 24, -113});
   }

   // $FF: synthetic method
   private static String $d_WgxFUh4f(byte[] var0) {
      if ($op_CAAQUy != $op_CAAQUy) {
         int var10000 = $op_CAAQUy;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-108, -105, 80, 125, 103, -40, 51, 89, 50, 113, -66, -118, -25, 76, 77, -128};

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
}
