public class t extends c {
   // $FF: synthetic field
   private static int[] $np_YcT0Fg;
   // $FF: synthetic field
   private static String $s_885Gho;
   public static c b;
   // $FF: synthetic field
   private static int $op_IcwLXL;
   private boolean o;
   private static long y;
   // $FF: synthetic field
   private static String $s_efSlw3;
   // $FF: synthetic field
   private static String $s_IdqWtP;

   public t() {
      this.o = (boolean)$np_YcT0Fg[0];
   }

   static {
      $init_RBuhH3();
      $npi_Wo5ED4();
      y = 0L;
   }

   // $FF: synthetic method
   private static String $d_dbbB5EPN(byte[] var0) {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-68, 2, -96, 1, 51, 88, 15, -33, -92, 104, -58, -77, 58, -62, 120, 81};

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

   protected void G() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      long var1 = (aL.f().at > 0L ? aL.f().at : aL.f().au) * 100L / bO.f[aL.f().cw];
      if (aL.f().at > 0L && Math.abs(var1) <= 15L || aL.f().at <= 0L && Math.abs(var1) >= 0L) {
         if (aL.f().q <= $np_YcT0Fg[2] && !this.o) {
            if (a(aL.f())) {
               a((boolean)$np_YcT0Fg[1]);
            } else if (cE.W == ab.bO && cE.Y == ab.bM) {
               if (aL.f().ck == ab.g && aL.f().cl == ab.bP) {
                  if (System.currentTimeMillis() - y >= 300L) {
                     ct var3 = new ct();

                     for(int var4 = $np_YcT0Fg[0]; var4 < bO.Q.size(); ++var4) {
                        aL var5;
                        if ((var5 = (aL)bO.Q.elementAt(var4)).cz > 0 && Math.abs(aL.f().ck - var5.ck) <= $np_YcT0Fg[3] && Math.abs(aL.f().cl - var5.cl) <= $np_YcT0Fg[3] && var3.size() <= a.fj) {
                           var3.addElement(var5);
                           if (var5.cz > 0 && Math.abs(aL.f().ck - var5.ck) <= $np_YcT0Fg[3] && Math.abs(aL.f().cl - var5.cl) <= $np_YcT0Fg[3]) {
                              bJ.a().a(new ct(), var3, $np_YcT0Fg[4]);
                              y = System.currentTimeMillis();
                           }
                        }
                     }
                  }

                  y.b(100L);
               } else {
                  bJ.a().aa($np_YcT0Fg[5]);
                  if (ab.g != $np_YcT0Fg[6] && ab.bP != $np_YcT0Fg[6]) {
                     aL.g(ab.g, ab.bP);
                  } else {
                     ab.g = aL.f().ck;
                     ab.bP = aL.f().cl;
                  }

                  y.b(500L);
               }
            } else {
               this.a(ab.bO, ab.bM, $np_YcT0Fg[6], $np_YcT0Fg[6]);
            }
         } else {
            this.o = (boolean)(aL.f().q > $np_YcT0Fg[7] ? $np_YcT0Fg[1] : $np_YcT0Fg[0]);
            if (a(aL.f())) {
               a((boolean)$np_YcT0Fg[1]);
            } else if (cE.W == ab.bO && cE.Y == ab.bN) {
               if (aL.f().ck == ab.g && aL.f().cl == ab.bP) {
                  B.bi();
               } else {
                  bJ.a().aa($np_YcT0Fg[5]);
                  if (ab.g != $np_YcT0Fg[6] && ab.bP != $np_YcT0Fg[6]) {
                     aL.g(ab.g, ab.bP);
                  } else {
                     ab.g = aL.f().ck;
                     ab.bP = aL.f().cl;
                  }

                  y.b(500L);
               }
            } else {
               this.a(ab.bO, ab.bN, $np_YcT0Fg[6], $np_YcT0Fg[6]);
            }
         }
      } else {
         bJ.a().aa($np_YcT0Fg[0]);
         B.o($s_IdqWtP);
         if (b != null) {
            B.c = b;
            B.aY += $np_YcT0Fg[1];
            b = null;
         } else {
            B.aA();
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

   public void ad() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      super.s();
      super.G = ab.bN;
      super.F = ab.bO;
   }

   public String toString() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      return $s_885Gho;
   }

   // $FF: synthetic method
   private static void $init_RBuhH3() {
      if ($op_IcwLXL != $op_IcwLXL) {
         int var10000 = $op_IcwLXL;
      }

      $s_IdqWtP = $d_dbbB5EPN(new byte[]{-127, 89, 123, 39, 54, -122, -10, -105, -57, 2, -34, 41, 24, 50, -17, 65});
      $s_885Gho = $d_dbbB5EPN(new byte[]{-4, -68, 12, -13, 54, -26, -42, -105, -68, -33, -39, 79, -38});
      $s_efSlw3 = $d_dbbB5EPN(new byte[]{-67, -55, -72, -126, 86, 22, -125, -120, 127, -67, 44, -114, 121, 19, -106, 122, 109, 25, 72, 80, 102, 70, -45, -6, -20, -62, -77, -111, 78, -128, -27, -71, 29, 105, 24, 100, -24, -72});
   }
}
