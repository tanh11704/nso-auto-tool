public class i extends c {
   private int T;
   // $FF: synthetic field
   private static int $op_X0X416;
   // $FF: synthetic field
   private static String $s_tqAhbJ;
   // $FF: synthetic field
   private static int[] $np_Q6HR4c;
   // $FF: synthetic field
   private static String $s_I92rFW;
   private volatile boolean H;
   // $FF: synthetic field
   private static String $s_rYOWPS;
   // $FF: synthetic field
   private static String $s_egCixd;
   // $FF: synthetic field
   private static String $s_dmIEIo;

   public i() {
      this.s();
   }

   static {
      $init_YihKtV();
      $npi_sh03em();
   }

   // $FF: synthetic method
   private static void $npi_sh03em() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      String var0 = $s_egCixd;
      int var1 = var0.length() / 4;
      $np_Q6HR4c = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Q6HR4c[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public int g() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      return this.T;
   }

   public void i(String var1) {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      this.H = (boolean)$np_Q6HR4c[0];
   }

   // $FF: synthetic method
   private static String $d_iGkLOcx1(byte[] var0) {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-84, -127, 103, 70, 9, 108, 85, 68, -16, 104, 108, 78, -30, -10, -121, -10};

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

   private void j(String var1) {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      if (B.c == this) {
         B.c = null;
      }

      B.o(var1);
   }

   // $FF: synthetic method
   private static void $init_YihKtV() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      $s_dmIEIo = $d_iGkLOcx1(new byte[]{-79, -120, -79, 45, -75, -57, -51, -22, 126, 91, -52, -48, -125, 56, 1, 126, -7, -102, -66, 97, -123, 9, -8, -47, 125, -101});
      $s_tqAhbJ = $d_iGkLOcx1(new byte[]{54, 112, -79, 62, -21, 36, 94, 119, -115, -17, 63, 77, -109, 49});
      $s_I92rFW = $d_iGkLOcx1(new byte[]{-118, -126, -45, -42, 96, -104, 0, -2, -9, 49, -15, 59, -19});
      $s_rYOWPS = $d_iGkLOcx1(new byte[]{54, 112, -45, -42, 92, -63, -51, -11, 126, 91, -51, -34, -20, 10});
      $s_egCixd = $d_iGkLOcx1(new byte[]{-22, -32, -4, -112, -53, 120, -19, 55, -42, 122, -122, 109, 58, -40, 93, -37, 85, -90});
   }

   protected void G() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      if (bO.b($np_Q6HR4c[1]) == null) {
         this.j($s_dmIEIo);
      } else {
         int var1 = aL.f().de;
         this.H = (boolean)$np_Q6HR4c[2];
         bO.e($np_Q6HR4c[1], $np_Q6HR4c[3], $np_Q6HR4c[2]);
         long var2 = System.currentTimeMillis() + 3000L;

         while(B.c == this && !this.H && aL.f().de <= var1 && System.currentTimeMillis() < var2) {
            y.b(50L);
         }

         if (B.c == this) {
            if (aL.f().de > var1) {
               this.T += $np_Q6HR4c[0];
            } else {
               this.j($s_tqAhbJ + this.T + $s_I92rFW);
            }
         }
      }
   }

   public String toString() {
      if ($op_X0X416 != $op_X0X416) {
         int var10000 = $op_X0X416;
      }

      return $s_rYOWPS;
   }
}
