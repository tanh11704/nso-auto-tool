public final class cC extends aL {
   // $FF: synthetic field
   private static int[] $np_EOXcGK;
   // $FF: synthetic field
   private static String $s_agCd0A;
   // $FF: synthetic field
   private static int $op_7KKLRO;
   public be a;
   public static be[] a;

   public cC(int var1, int var2, int var3, int var4, int var5) {
      super.ck = var3;
      super.cl = var4;
      super.co = var2;
      this.a = a[var5];
   }

   static {
      $init_fh6vqm();
      $npi_kICG6E();
   }

   // $FF: synthetic method
   private static void $init_fh6vqm() {
      if ($op_7KKLRO != $op_7KKLRO) {
         int var10000 = $op_7KKLRO;
      }

      $s_agCd0A = $d_ReAEUy7Z(new byte[]{-42, 36, -11, -14, 1, 70, -9, 81, -57, -30, -45, -65, 72, -119, -84, -71, 6, -12, 5, 35, -2, 87, 98, -101, -54, 17, -64, -112, -72, 89, -100, -11, 118, -124, 85, 104, 46, -89, -110, 76, -6, 65, -80, -27, -24, 105, 76, 29, -90, 84, 101, 68, 94, -9, -62, 70, 42, -79, 96, 73, -40, 57, 60, 65, -106, 100, -75, -49, -114, -57, -9, -19, 62, -31, 80, 62, 107, -55, -20, 122, 58, 52, -59, -30, -35, 23, 34, -33, -97, -47, 0, 110, 21, -103, -36, -86, 105, 92, 21, -46, -18, -113, 90, -63});
   }

   // $FF: synthetic method
   private static void $npi_kICG6E() {
      if ($op_7KKLRO != $op_7KKLRO) {
         int var10000 = $op_7KKLRO;
      }

      String var0 = $s_agCd0A;
      int var1 = var0.length() / 4;
      $np_EOXcGK = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_EOXcGK[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void iy() {
      if ($op_7KKLRO != $op_7KKLRO) {
         int var10000 = $op_7KKLRO;
      }

      for(int var0 = $np_EOXcGK[0]; var0 < bO.U.size(); ++var0) {
         cC var1;
         (var1 = (cC)bO.U.elementAt(var0)).d = null;
         var1.dF = $np_EOXcGK[1];
      }

   }

   public final void bM() {
      if ($op_7KKLRO != $op_7KKLRO) {
         int var10000 = $op_7KKLRO;
      }

      if (super.d == null) {
         label48: {
            label56: {
               byte[] var3 = new byte[$np_EOXcGK[2]];
               var3[$np_EOXcGK[0]] = (byte)$np_EOXcGK[1];
               var3[$np_EOXcGK[3]] = (byte)$np_EOXcGK[4];
               var3[$np_EOXcGK[5]] = (byte)$np_EOXcGK[4];
               var3[$np_EOXcGK[6]] = (byte)$np_EOXcGK[7];
               var3[$np_EOXcGK[8]] = (byte)$np_EOXcGK[7];
               var3[$np_EOXcGK[9]] = (byte)$np_EOXcGK[10];
               var3[$np_EOXcGK[11]] = (byte)$np_EOXcGK[10];
               byte[] var1 = var3;
               if (aL.f().cs >= $np_EOXcGK[4] && aL.f().cs <= $np_EOXcGK[7] && aL.f().a.E > 0 && var1[aL.f().a.E] == this.a.fc) {
                  if (aL.f().a != null) {
                     if (aL.f().a == null || aL.f().a.E + $np_EOXcGK[3] != aL.f().a.m.length) {
                        break label48;
                     }

                     super.d = bO.a[$np_EOXcGK[12]];
                     break label56;
                  }
               } else {
                  bO.a();
                  byte var2 = bO.c();
                  if (aL.f().a != null || var2 != this.a.fc) {
                     if (aL.f().a == null || var2 != this.a.fc) {
                        break label48;
                     }

                     if (aL.f().a.E + $np_EOXcGK[3] == aL.f().a.m.length) {
                        super.d = bO.a[$np_EOXcGK[12]];
                        break label56;
                     }
                  }
               }

               super.d = bO.a[$np_EOXcGK[13]];
            }

            super.dF = $np_EOXcGK[0];
         }
      }

      super.bM();
   }

   // $FF: synthetic method
   private static String $d_ReAEUy7Z(byte[] var0) {
      if ($op_7KKLRO != $op_7KKLRO) {
         int var10000 = $op_7KKLRO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{110, 45, -62, -72, -74, 127, 57, -3, 109, -106, 4, -97, 41, 69, 101, 76};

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

   public final void a(aK var1) {
      if ($op_7KKLRO != $op_7KKLRO) {
         int var10000 = $op_7KKLRO;
      }

      if (this.aa() && super.co != $np_EOXcGK[14]) {
         if (super.r != 0) {
            super.a(var1);
            return;
         }

         if (this.a != null) {
            if (this.a.fc == $np_EOXcGK[15]) {
               if (aL.f().a != null && aL.f().a.equals(this)) {
                  aI.a(var1, $np_EOXcGK[16], super.ck, super.cl - super.l - $np_EOXcGK[3], $np_EOXcGK[0], $np_EOXcGK[17]);
               }

               aI.a(var1, $np_EOXcGK[18], super.ck, super.cl, $np_EOXcGK[0], $np_EOXcGK[17]);
               aJ.i.a(var1, String.valueOf(cE.Y), super.ck, super.cl - $np_EOXcGK[7] - $np_EOXcGK[5] - aJ.g.v(), $np_EOXcGK[5]);
               return;
            }

            if (this.a.fc == $np_EOXcGK[19]) {
               if (aL.f().a != null && aL.f().a.equals(this)) {
                  aI.a(var1, $np_EOXcGK[16], super.ck, super.cl - super.l - $np_EOXcGK[3], $np_EOXcGK[0], $np_EOXcGK[17]);
               }

               aI.a(var1, $np_EOXcGK[20], super.ck, super.cl, $np_EOXcGK[0], $np_EOXcGK[17]);
               return;
            }

            if (this.a.fc == $np_EOXcGK[21]) {
               if (aL.f().a != null && aL.f().a.equals(this)) {
                  aI.a(var1, $np_EOXcGK[16], super.ck, super.cl - super.l - $np_EOXcGK[3], $np_EOXcGK[0], $np_EOXcGK[17]);
               }

               aI.a(var1, $np_EOXcGK[22], super.ck, super.cl, $np_EOXcGK[0], $np_EOXcGK[17]);
               return;
            }

            aF var2 = bO.a[this.a.fd];
            aF var3 = bO.a[this.a.ff];
            aF var4 = bO.a[this.a.fe];
            if (super.cp == $np_EOXcGK[3]) {
               aI.a(var1, var2.a[aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[0]]].e, super.ck + aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[3]] + var2.a[aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[0]]].n, super.cl - aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[5]] + var2.a[aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[0]]].o, $np_EOXcGK[0], $np_EOXcGK[0]);
               aI.a(var1, var3.a[aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[0]]].e, super.ck + aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[3]] + var3.a[aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[0]]].n, super.cl - aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[5]] + var3.a[aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[0]]].o, $np_EOXcGK[0], $np_EOXcGK[0]);
               aI.a(var1, var4.a[aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[0]]].e, super.ck + aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[3]] + var4.a[aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[0]]].n, super.cl - aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[5]] + var4.a[aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[0]]].o, $np_EOXcGK[0], $np_EOXcGK[0]);
            } else {
               aI.a(var1, var2.a[aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[0]]].e, super.ck - aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[3]] - var2.a[aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[0]]].n, super.cl - aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[5]] + var2.a[aL.a[super.p][$np_EOXcGK[0]][$np_EOXcGK[0]]].o, $np_EOXcGK[5], $np_EOXcGK[23]);
               aI.a(var1, var3.a[aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[0]]].e, super.ck - aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[3]] - var3.a[aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[0]]].n, super.cl - aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[5]] + var3.a[aL.a[super.p][$np_EOXcGK[3]][$np_EOXcGK[0]]].o, $np_EOXcGK[5], $np_EOXcGK[23]);
               aI.a(var1, var4.a[aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[0]]].e, super.ck - aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[3]] - var4.a[aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[0]]].n, super.cl - aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[5]] + var4.a[aL.a[super.p][$np_EOXcGK[5]][$np_EOXcGK[0]]].o, $np_EOXcGK[5], $np_EOXcGK[23]);
            }

            if (super.dF >= 0 && super.d != null && super.r == 0) {
               aI.a(var1, super.d.a[super.dF].a, super.ck + super.d.a[super.dF].E, super.cl + super.d.a[super.dF].bR, $np_EOXcGK[0], $np_EOXcGK[6]);
               if (a.f % $np_EOXcGK[5] == 0) {
                  super.dF += $np_EOXcGK[3];
                  if (super.dF >= super.d.a.length) {
                     super.dF = $np_EOXcGK[0];
                  }
               }
            }

            if (aL.f().a != null && aL.f().a.equals(this)) {
               aJ.j.a(var1, this.a.C, super.ck, super.cl - super.l - aJ.g.v() - $np_EOXcGK[2], $np_EOXcGK[5], aJ.k);
               aI.a(var1, $np_EOXcGK[16], super.ck, super.cl - super.l - $np_EOXcGK[5], $np_EOXcGK[0], $np_EOXcGK[17]);
               return;
            }

            aJ.j.a(var1, this.a.C, super.ck, super.cl - super.l - $np_EOXcGK[6] - aJ.g.v(), $np_EOXcGK[5], aJ.k);
         }
      }

   }
}
