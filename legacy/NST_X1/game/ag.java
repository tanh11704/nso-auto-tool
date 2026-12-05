import javax.microedition.lcdui.Image;

public final class ag extends an {
   private static aA a;
   // $FF: synthetic field
   private static int $op_sSqWdp;
   // $FF: synthetic field
   private static String $s_3vqta3;
   private static Image g;
   // $FF: synthetic field
   private static String $s_cxAqR1;
   private static Image h;
   private int bZ;
   private byte d;
   // $FF: synthetic field
   private static String $s_q95Dvd;
   private ct m;
   // $FF: synthetic field
   private static int[] $np_DpyeFq;
   private static aA b;

   public ag(byte var1, boolean var2, int var3) {
      this.d = (byte)$np_DpyeFq[0];
      this.bZ = $np_DpyeFq[0];
      this.m = new ct();
      this.d = var1;
      this.bZ = var3;
      switch (var1) {
         case 1:
            var3 = $np_DpyeFq[1];
            if (a == null) {
               a = new aA(h, $np_DpyeFq[2], $np_DpyeFq[1]);
            }
         case 2:
         default:
            break;
         case 3:
            if (b == null) {
               b = new aA(g, $np_DpyeFq[3], $np_DpyeFq[3]);
            }
      }

      for(int var4 = $np_DpyeFq[0]; var4 < var3; ++var4) {
         bg var5 = new bg((bO.bY - $np_DpyeFq[4] + cv.A((a.h + $np_DpyeFq[5]) / $np_DpyeFq[3]) * $np_DpyeFq[3]) * $np_DpyeFq[1], (bO.fw - $np_DpyeFq[4] + cv.A(a.i / $np_DpyeFq[3]) * $np_DpyeFq[3]) * $np_DpyeFq[1]);
         if (var1 == $np_DpyeFq[6]) {
            var5.ca = cv.A($np_DpyeFq[6]);
         } else {
            var5.ca = cv.A($np_DpyeFq[7]);
         }

         var5.cc = $np_DpyeFq[2] + (cv.A($np_DpyeFq[6]) << $np_DpyeFq[8]);
         var5.a = cv.e($np_DpyeFq[9], $np_DpyeFq[10]);
         var5.cb = cv.A(var5.cc);
         this.m.addElement(var5);
      }

   }

   static {
      $init_MNnOpc();
      $npi_p8Cjp3();
      new ck();
      g = a.a($s_q95Dvd);
      h = a.a($s_cxAqR1);
   }

   public final void a(aK var1) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      var1.j(-var1.w(), -var1.x());
      var1.g($np_DpyeFq[0], $np_DpyeFq[11], a.h, $np_DpyeFq[12] + a.i);
      switch (this.d) {
         case 1:
            ag var4 = this;

            for(int var6 = $np_DpyeFq[0]; var6 < var4.bZ; ++var6) {
               bg var7 = (bg)var4.m.elementAt(var6);
               a.a(var7.cb / (var7.cc / $np_DpyeFq[7]), var7.E / $np_DpyeFq[1] - bO.bY, var7.bR / $np_DpyeFq[1] - bO.fw, $np_DpyeFq[0], $np_DpyeFq[6], var1);
            }

            return;
         case 3:
            for(int var2 = $np_DpyeFq[0]; var2 < this.bZ; ++var2) {
               bg var3;
               if ((var3 = (bg)this.m.elementAt(var2)).ca > 0) {
                  bO.a();
                  if (ck.d == null) {
                     ck.d = new ck();
                  }

                  int var5 = ck.d.E * ($np_DpyeFq[8] - var3.ca) * $np_DpyeFq[4] / $np_DpyeFq[13] - bO.bY;
                  b.a(var3.ca, var5 + var3.E / $np_DpyeFq[1], var3.bR / $np_DpyeFq[1] - bO.fw, $np_DpyeFq[8], $np_DpyeFq[0], var1);
               }
            }
         case 2:
         default:
      }
   }

   public final void bM() {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      switch (this.d) {
         case 1:
            ag var7 = this;

            for(int var5 = $np_DpyeFq[0]; var5 < var7.bZ; ++var5) {
               bg var6;
               bg var9 = var6 = (bg)var7.m.elementAt(var5);
               var9.bR += $np_DpyeFq[1];
               var6.E += var6.a * $np_DpyeFq[1];
               var6.cb += $np_DpyeFq[10];
               if (var6.cb >= var6.cc) {
                  var6.cb = $np_DpyeFq[0];
               }

               if (var6.bR / $np_DpyeFq[1] > bO.fw + a.i - ($np_DpyeFq[6] - var6.ca) * $np_DpyeFq[5] || var6.E / $np_DpyeFq[1] < bO.bY - a.j || var6.E / $np_DpyeFq[1] > bO.bY + a.h + a.j) {
                  if (var6.bR / $np_DpyeFq[1] > $np_DpyeFq[14]) {
                     cv.A($np_DpyeFq[7]);
                  }

                  var7.a(var6);
               }
            }

            return;
         case 3:
            ag var3 = this;

            for(int var1 = $np_DpyeFq[0]; var1 < var3.bZ; ++var1) {
               bg var2;
               bg var8 = var2 = (bg)var3.m.elementAt(var1);
               var8.bR += (var2.ca + $np_DpyeFq[10]) * $np_DpyeFq[3];
               var2.E += var2.ca + $np_DpyeFq[10] << $np_DpyeFq[10];
               if (var2.bR / $np_DpyeFq[1] > bO.fw + a.i - ($np_DpyeFq[6] - var2.ca) * $np_DpyeFq[15]) {
                  var3.a(var2);
               }

               int var4 = bO.bY * ($np_DpyeFq[8] - var2.ca) * $np_DpyeFq[4] / $np_DpyeFq[13];
               if (var2.E / $np_DpyeFq[1] + var4 < bO.bY - $np_DpyeFq[1]) {
                  var2.E += (a.h + $np_DpyeFq[4]) * $np_DpyeFq[1];
               }

               if (var2.E / $np_DpyeFq[1] + var4 > bO.bY + a.h + $np_DpyeFq[1]) {
                  var2.E -= (a.h + $np_DpyeFq[4]) * $np_DpyeFq[1];
               }
            }
         case 2:
         default:
      }
   }

   // $FF: synthetic method
   private static String $d_y1isv3IV(byte[] var0) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-119, 67, -55, -121, -70, -23, -99, 56, 116, 32, 79, 76, 108, 92, 54, -78};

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
   private static void $npi_p8Cjp3() {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      String var0 = $s_3vqta3;
      int var1 = var0.length() / 4;
      $np_DpyeFq = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_DpyeFq[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private void a(bg var1) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      var1.E = (bO.bY - $np_DpyeFq[4] + cv.A((a.h + $np_DpyeFq[5]) / $np_DpyeFq[3]) * $np_DpyeFq[3]) * $np_DpyeFq[1];
      var1.bR = (bO.fw - a.k + cv.A(a.i / $np_DpyeFq[3]) * $np_DpyeFq[3]) * $np_DpyeFq[1];
      if (this.d == $np_DpyeFq[6]) {
         var1.ca = cv.A($np_DpyeFq[6]);
      } else {
         var1.ca = cv.A($np_DpyeFq[7]);
      }
   }

   // $FF: synthetic method
   private static void $init_MNnOpc() {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      $s_q95Dvd = $d_y1isv3IV(new byte[]{63, -6, -95, -88, -87, -66, 16, 77, -122, 44, 31, -75, 91, -39});
      $s_cxAqR1 = $d_y1isv3IV(new byte[]{63, -6, -95, -71, -81, -105, -20, 80, -122, 44, 31, -75, -81, -64});
      $s_3vqta3 = $d_y1isv3IV(new byte[]{14, 1, -112, -44, 60, 53, -113, -93, 80, -100, -19, 90, -56, -61, 105, 24, -34, -47, 96, 24, 12, 101, -33, -15, 0, -84, 61, -103, 56, 19, 89, 73, -82, -95, 48, 58, 27, -44, -46, -74, 115, 3, 16, -83, 104, 35, -119, -68, -69, 48, 69, -91, 107, -124, 55, 73, -32, 12, -64, -94, 88, 115, -7, 117, 78, 65, -48, -116, 124, -11, 79, 119, 29, -124});
   }
}
