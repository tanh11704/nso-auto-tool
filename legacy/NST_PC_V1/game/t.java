public class t extends c {
   // $FF: synthetic field
   private static String $s_885Gho;
   private boolean o;
   private static long A;
   public static c b;
   // $FF: synthetic field
   private static String $s_IdqWtP;
   // $FF: synthetic field
   private static int $op_IcwLXL;
   // $FF: synthetic field
   private static int[] $np_YcT0Fg;
   // $FF: synthetic field
   private static String $s_efSlw3;

   public t() {
      this.o = (boolean)$np_YcT0Fg[0];
   }

   static {
      $init_RBuhH3();
      $npi_Wo5ED4();
      A = 0L;
   }

   protected void F() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      long var1 = (aM.f().as > 0L ? aM.f().as : aM.f().at) * 100L / bP.c[aM.f().cw];
      if (aM.f().as > 0L && Math.abs(var1) <= 15L || aM.f().as <= 0L && Math.abs(var1) >= 0L) {
         if (aM.f().q <= $np_YcT0Fg[2] && !this.o) {
            if (a(aM.f())) {
               a((boolean)$np_YcT0Fg[1]);
            } else if (cF.W == ac.bO && cF.Y == ac.bM) {
               if (aM.f().ck == ac.g && aM.f().cl == ac.bP) {
                  if (System.currentTimeMillis() - A >= 300L) {
                     cu var3 = new cu();

                     for(int var4 = $np_YcT0Fg[0]; var4 < bP.R.size(); ++var4) {
                        aM var5;
                        if ((var5 = (aM)bP.R.elementAt(var4)).cz > 0 && Math.abs(aM.f().ck - var5.ck) <= $np_YcT0Fg[3] && Math.abs(aM.f().cl - var5.cl) <= $np_YcT0Fg[3] && var3.size() <= a.fj) {
                           var3.addElement(var5);
                           if (var5.cz > 0 && Math.abs(aM.f().ck - var5.ck) <= $np_YcT0Fg[3] && Math.abs(aM.f().cl - var5.cl) <= $np_YcT0Fg[3]) {
                              bK.a().a(new cu(), var3, $np_YcT0Fg[4]);
                              A = System.currentTimeMillis();
                           }
                        }
                     }
                  }

                  y.b(100L);
               } else {
                  bK.a().Z($np_YcT0Fg[5]);
                  if (ac.g != $np_YcT0Fg[6] && ac.bP != $np_YcT0Fg[6]) {
                     aM.g(ac.g, ac.bP);
                  } else {
                     ac.g = aM.f().ck;
                     ac.bP = aM.f().cl;
                  }

                  y.b(500L);
               }
            } else {
               this.a(ac.bO, ac.bM, $np_YcT0Fg[6], $np_YcT0Fg[6]);
            }
         } else {
            this.o = (boolean)(aM.f().q > $np_YcT0Fg[7] ? $np_YcT0Fg[1] : $np_YcT0Fg[0]);
            if (a(aM.f())) {
               a((boolean)$np_YcT0Fg[1]);
            } else if (cF.W == ac.bO && cF.Y == ac.bN) {
               if (aM.f().ck == ac.g && aM.f().cl == ac.bP) {
                  B.bg();
               } else {
                  bK.a().Z($np_YcT0Fg[5]);
                  if (ac.g != $np_YcT0Fg[6] && ac.bP != $np_YcT0Fg[6]) {
                     aM.g(ac.g, ac.bP);
                  } else {
                     ac.g = aM.f().ck;
                     ac.bP = aM.f().cl;
                  }

                  y.b(500L);
               }
            } else {
               this.a(ac.bO, ac.bN, $np_YcT0Fg[6], $np_YcT0Fg[6]);
            }
         }
      } else {
         bK.a().Z($np_YcT0Fg[0]);
         B.m($s_IdqWtP);
         if (b != null) {
            B.c = b;
            B.ba += $np_YcT0Fg[1];
            b = null;
         } else {
            B.az();
         }
      }
   }

   public String toString() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      return $s_885Gho;
   }

   public void ac() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      super.s();
      super.G = ac.bN;
      super.F = ac.bO;
   }

   // $FF: synthetic method
   private static String $d_dbbB5EPN(byte[] var0) {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-102, -8, 80, -104, 27, -82, -71, -73, -14, -95, -108, -32, 41, 12, -44, -91};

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
   private static void $npi_Wo5ED4() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      String var0 = $s_efSlw3;
      int var1 = var0.length() / 4;
      $np_YcT0Fg = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_YcT0Fg[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_RBuhH3() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      $s_IdqWtP = $d_dbbB5EPN(new byte[]{-58, 17, -15, -18, -86, -26, 102, -105, -30, 53, 33, 82, 97, 80, -17, 65});
      $s_885Gho = $d_dbbB5EPN(new byte[]{67, -12, 38, -46, -86, 6, 70, -105, 61, 102, 34, 79, -38});
      $s_efSlw3 = $d_dbbB5EPN(new byte[]{2, 97, -78, 77, -118, 86, -5, -8, 122, -124, -73, -1, 2, 113, -52, 61, -46, -79, 66, -97, -70, 6, -85, -118, 109, 117, -92, 90, 55, 102, -65, -34, -94, -63, 18, -85, -24, -72});
   }
}
