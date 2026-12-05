public class R extends c {
   private static boolean aU;
   // $FF: synthetic field
   private static String $s_QhQMmB;
   // $FF: synthetic field
   private static String $s_MG69ra;
   private static int bs;
   // $FF: synthetic field
   private static int[] $np_7gWgRT;
   // $FF: synthetic field
   private static int $op_JIbEfJ;
   // $FF: synthetic field
   private static String $s_PwqoAM;

   static {
      $init_JyKCYw();
      $npi_T8J507();
   }

   // $FF: synthetic method
   private static String $d_Mau6Qjwd(byte[] var0) {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-68, 72, -89, 6, -7, 60, 86, 36, -55, -74, -94, 20, 80, 115, -59, -29};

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
   private static void $npi_T8J507() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      String var0 = $s_QhQMmB;
      int var1 = var0.length() / 4;
      $np_7gWgRT = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_7gWgRT[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public String toString() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      return $s_PwqoAM;
   }

   public void run() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      super.s();
      super.F = $np_7gWgRT[0];
      super.G = $np_7gWgRT[1];
      bs = aL.i($np_7gWgRT[2]);
      aU = (boolean)$np_7gWgRT[3];
   }

   protected void G() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      if (c.c()) {
         a((boolean)$np_7gWgRT[3]);
      } else {
         if (super.F == cE.W) {
            if (aL.i($np_7gWgRT[2]) >= $np_7gWgRT[4]) {
               B.o($s_MG69ra);
               B.c = null;
               return;
            }

            if (aL.f().ck != $np_7gWgRT[5] || aL.f().cl != $np_7gWgRT[6]) {
               aL.g($np_7gWgRT[5], $np_7gWgRT[6]);
               return;
            }

            if (aU) {
               bJ.a().G(aL.b($np_7gWgRT[7]).eQ);
               y.b(1000L);
               aU = (boolean)$np_7gWgRT[1];
            }

            if (aL.i($np_7gWgRT[2]) > bs) {
               bs = aL.i($np_7gWgRT[2]);
               aU = (boolean)$np_7gWgRT[3];
               return;
            }
         } else {
            this.a($np_7gWgRT[0], $np_7gWgRT[8], $np_7gWgRT[8], $np_7gWgRT[8]);
         }

      }
   }

   // $FF: synthetic method
   private static void $init_JyKCYw() {
      if ($op_JIbEfJ != $op_JIbEfJ) {
         int var10000 = $op_JIbEfJ;
      }

      $s_MG69ra = $d_Mau6Qjwd(new byte[]{18, 24, 71, -125, -51, 51, 17});
      $s_PwqoAM = $d_Mau6Qjwd(new byte[]{-5, 18, 73, -101, -50, -99, -111, -26, -126, 57, 78, 103});
      $s_QhQMmB = $d_Mau6Qjwd(new byte[]{-70, -25, -11, -16, 46, 43, 107, -122, -75, 100, -106, -28, 84, 31, 79, 112, 107, 55, 5, 56, 92, -107, 59, -10, -26, -63, 70, -9, 25, 126, 127, 32, 26, 4, -80, -57, -113, 72, -120, -27, -108, -53, -11, -13, 124});
   }
}
