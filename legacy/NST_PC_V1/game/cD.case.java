public final class cD extends aM {
   public static bf[] a;
   // $FF: synthetic field
   private static int[] $np_OzX7tY;
   // $FF: synthetic field
   private static String $s_k5fbCY;
   // $FF: synthetic field
   private static int $op_XFkNHx;
   public bf a;

   public cD(int var1, int var2, int var3, int var4, int var5) {
      super.ck = var3;
      super.cl = var4;
      super.co = var2;
      this.a = a[var5];
   }

   static {
      $init_cQfpf0();
      $npi_3oZgMU();
   }

   // $FF: synthetic method
   private static void $init_cQfpf0() {
      if ($op_XFkNHx != $op_XFkNHx) {
         int var10000 = $op_XFkNHx;
      }

      $s_k5fbCY = $d_FauqbGrv(new byte[]{24, 76, 92, -54, -101, 63, 52, -124, -59, -77, 71, 107, -117, 30, 3, -71, -56, -100, -84, 27, -18, -82, -93, -126, -24, 66, 82, 100, 123, -50, 51, -11, -72, -20, -4, 36, 62, 94, 83, 89, -40, 18, 34, 17, 43, -2, -29, 29, 104, 60, -52, 112, 78, 14, 3, -105, 8, -30, -14, -99, 27, -82, -109, 65, 88, 12, 28, -121, -98, 62, 52, 120, -36, -78, -62, -22, -22, 94, 67, 100, 108, 92, 108, -38, -113, -18, -29, -50, -99, -126, -110, -70, -112, 14, 115, -76, 63, 36, -68, -22, -2, -10, 90, -63});
   }

   // $FF: synthetic method
   private static void $npi_3oZgMU() {
      if ($op_XFkNHx != $op_XFkNHx) {
         int var10000 = $op_XFkNHx;
      }

      String var0 = $s_k5fbCY;
      int var1 = var0.length() / 4;
      $np_OzX7tY = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_OzX7tY[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(aL var1) {
      if ($op_XFkNHx != $op_XFkNHx) {
         int var10000 = $op_XFkNHx;
      }

      if (this.Z() && super.co != $np_OzX7tY[14]) {
         if (super.r != 0) {
            super.a(var1);
            return;
         }

         if (this.a != null) {
            if (this.a.fc == $np_OzX7tY[15]) {
               if (aM.f().a != null && aM.f().a.equals(this)) {
                  aJ.a(var1, $np_OzX7tY[16], super.ck, super.cl - super.l - $np_OzX7tY[3], $np_OzX7tY[0], $np_OzX7tY[17]);
               }

               aJ.a(var1, $np_OzX7tY[18], super.ck, super.cl, $np_OzX7tY[0], $np_OzX7tY[17]);
               aK.i.a(var1, String.valueOf(cF.Y), super.ck, super.cl - $np_OzX7tY[7] - $np_OzX7tY[5] - aK.g.r(), $np_OzX7tY[5]);
               return;
            }

            if (this.a.fc == $np_OzX7tY[19]) {
               if (aM.f().a != null && aM.f().a.equals(this)) {
                  aJ.a(var1, $np_OzX7tY[16], super.ck, super.cl - super.l - $np_OzX7tY[3], $np_OzX7tY[0], $np_OzX7tY[17]);
               }

               aJ.a(var1, $np_OzX7tY[20], super.ck, super.cl, $np_OzX7tY[0], $np_OzX7tY[17]);
               return;
            }

            if (this.a.fc == $np_OzX7tY[21]) {
               if (aM.f().a != null && aM.f().a.equals(this)) {
                  aJ.a(var1, $np_OzX7tY[16], super.ck, super.cl - super.l - $np_OzX7tY[3], $np_OzX7tY[0], $np_OzX7tY[17]);
               }

               aJ.a(var1, $np_OzX7tY[22], super.ck, super.cl, $np_OzX7tY[0], $np_OzX7tY[17]);
               return;
            }

            aG var2 = bP.a[this.a.fd];
            aG var3 = bP.a[this.a.ff];
            aG var4 = bP.a[this.a.fe];
            if (super.cp == $np_OzX7tY[3]) {
               aJ.a(var1, var2.a[aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[0]]].e, super.ck + aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[3]] + var2.a[aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[0]]].n, super.cl - aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[5]] + var2.a[aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[0]]].o, $np_OzX7tY[0], $np_OzX7tY[0]);
               aJ.a(var1, var3.a[aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[0]]].e, super.ck + aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[3]] + var3.a[aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[0]]].n, super.cl - aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[5]] + var3.a[aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[0]]].o, $np_OzX7tY[0], $np_OzX7tY[0]);
               aJ.a(var1, var4.a[aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[0]]].e, super.ck + aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[3]] + var4.a[aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[0]]].n, super.cl - aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[5]] + var4.a[aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[0]]].o, $np_OzX7tY[0], $np_OzX7tY[0]);
            } else {
               aJ.a(var1, var2.a[aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[0]]].e, super.ck - aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[3]] - var2.a[aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[0]]].n, super.cl - aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[5]] + var2.a[aM.a[super.p][$np_OzX7tY[0]][$np_OzX7tY[0]]].o, $np_OzX7tY[5], $np_OzX7tY[23]);
               aJ.a(var1, var3.a[aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[0]]].e, super.ck - aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[3]] - var3.a[aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[0]]].n, super.cl - aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[5]] + var3.a[aM.a[super.p][$np_OzX7tY[3]][$np_OzX7tY[0]]].o, $np_OzX7tY[5], $np_OzX7tY[23]);
               aJ.a(var1, var4.a[aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[0]]].e, super.ck - aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[3]] - var4.a[aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[0]]].n, super.cl - aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[5]] + var4.a[aM.a[super.p][$np_OzX7tY[5]][$np_OzX7tY[0]]].o, $np_OzX7tY[5], $np_OzX7tY[23]);
            }

            if (super.dF >= 0 && super.d != null && super.r == 0) {
               aJ.a(var1, super.d.a[super.dF].a, super.ck + super.d.a[super.dF].E, super.cl + super.d.a[super.dF].bR, $np_OzX7tY[0], $np_OzX7tY[6]);
               if (a.f % $np_OzX7tY[5] == 0) {
                  super.dF += $np_OzX7tY[3];
                  if (super.dF >= super.d.a.length) {
                     super.dF = $np_OzX7tY[0];
                  }
               }
            }

            if (aM.f().a != null && aM.f().a.equals(this)) {
               aK.j.a(var1, this.a.C, super.ck, super.cl - super.l - aK.g.r() - $np_OzX7tY[2], $np_OzX7tY[5], aK.k);
               aJ.a(var1, $np_OzX7tY[16], super.ck, super.cl - super.l - $np_OzX7tY[5], $np_OzX7tY[0], $np_OzX7tY[17]);
               return;
            }

            aK.j.a(var1, this.a.C, super.ck, super.cl - super.l - $np_OzX7tY[6] - aK.g.r(), $np_OzX7tY[5], aK.k);
         }
      }

   }

   public static void iz() {
      if ($op_XFkNHx != $op_XFkNHx) {
         int var10000 = $op_XFkNHx;
      }

      for(int var0 = $np_OzX7tY[0]; var0 < bP.V.size(); ++var0) {
         cD var1;
         (var1 = (cD)bP.V.elementAt(var0)).d = null;
         var1.dF = $np_OzX7tY[1];
      }

   }

   // $FF: synthetic method
   private static String $d_FauqbGrv(byte[] var0) {
      if ($op_XFkNHx != $op_XFkNHx) {
         int var10000 = $op_XFkNHx;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-86, -30, -92, -78, 65, -67, 2, -33, 95, -93, -93, -113, -56, -65, 8, -85};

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

   public final void bN() {
      if ($op_XFkNHx != $op_XFkNHx) {
         int var10000 = $op_XFkNHx;
      }

      if (super.d == null) {
         label48: {
            label56: {
               byte[] var3 = new byte[$np_OzX7tY[2]];
               var3[$np_OzX7tY[0]] = (byte)$np_OzX7tY[1];
               var3[$np_OzX7tY[3]] = (byte)$np_OzX7tY[4];
               var3[$np_OzX7tY[5]] = (byte)$np_OzX7tY[4];
               var3[$np_OzX7tY[6]] = (byte)$np_OzX7tY[7];
               var3[$np_OzX7tY[8]] = (byte)$np_OzX7tY[7];
               var3[$np_OzX7tY[9]] = (byte)$np_OzX7tY[10];
               var3[$np_OzX7tY[11]] = (byte)$np_OzX7tY[10];
               byte[] var1 = var3;
               if (aM.f().cs >= $np_OzX7tY[4] && aM.f().cs <= $np_OzX7tY[7] && aM.f().a.E > 0 && var1[aM.f().a.E] == this.a.fc) {
                  if (aM.f().a != null) {
                     if (aM.f().a == null || aM.f().a.E + $np_OzX7tY[3] != aM.f().a.m.length) {
                        break label48;
                     }

                     super.d = bP.a[$np_OzX7tY[12]];
                     break label56;
                  }
               } else {
                  bP.a();
                  byte var2 = bP.c();
                  if (aM.f().a != null || var2 != this.a.fc) {
                     if (aM.f().a == null || var2 != this.a.fc) {
                        break label48;
                     }

                     if (aM.f().a.E + $np_OzX7tY[3] == aM.f().a.m.length) {
                        super.d = bP.a[$np_OzX7tY[12]];
                        break label56;
                     }
                  }
               }

               super.d = bP.a[$np_OzX7tY[13]];
            }

            super.dF = $np_OzX7tY[0];
         }
      }

      super.bN();
   }
}
