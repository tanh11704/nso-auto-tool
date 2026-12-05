import javax.microedition.lcdui.Image;

public final class ah extends ao {
   private byte d;
   private static aB b;
   private static Image h;
   private int bZ;
   // $FF: synthetic field
   private static int $op_xAZgOV;
   // $FF: synthetic field
   private static String $s_Le09p7;
   // $FF: synthetic field
   private static String $s_zhPcfY;
   private static Image g;
   // $FF: synthetic field
   private static String $s_tKf6MI;
   private cu n;
   // $FF: synthetic field
   private static int[] $np_Y1fRIn;
   private static aB a;

   public ah(byte var1, boolean var2, int var3) {
      this.d = (byte)$np_Y1fRIn[0];
      this.bZ = $np_Y1fRIn[0];
      this.n = new cu();
      this.d = var1;
      this.bZ = var3;
      switch (var1) {
         case 1:
            var3 = $np_Y1fRIn[1];
            if (a == null) {
               a = new aB(h, $np_Y1fRIn[2], $np_Y1fRIn[1]);
            }
         case 2:
         default:
            break;
         case 3:
            if (b == null) {
               b = new aB(g, $np_Y1fRIn[3], $np_Y1fRIn[3]);
            }
      }

      for(int var4 = $np_Y1fRIn[0]; var4 < var3; ++var4) {
         bh var5 = new bh((bP.bY - $np_Y1fRIn[4] + cw.A((a.h + $np_Y1fRIn[5]) / $np_Y1fRIn[3]) * $np_Y1fRIn[3]) * $np_Y1fRIn[1], (bP.fw - $np_Y1fRIn[4] + cw.A(a.i / $np_Y1fRIn[3]) * $np_Y1fRIn[3]) * $np_Y1fRIn[1]);
         if (var1 == $np_Y1fRIn[6]) {
            var5.ca = cw.A($np_Y1fRIn[6]);
         } else {
            var5.ca = cw.A($np_Y1fRIn[7]);
         }

         var5.cc = $np_Y1fRIn[2] + (cw.A($np_Y1fRIn[6]) << $np_Y1fRIn[8]);
         var5.a = cw.e($np_Y1fRIn[9], $np_Y1fRIn[10]);
         var5.cb = cw.A(var5.cc);
         this.n.addElement(var5);
      }

   }

   static {
      $init_Whcy5b();
      $npi_EPhDO3();
      new cl();
      g = a.a($s_zhPcfY);
      h = a.a($s_Le09p7);
   }

   // $FF: synthetic method
   private static String $d_WShE12va(byte[] var0) {
      if ($op_xAZgOV != $op_xAZgOV) {
         int var10000 = $op_xAZgOV;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{14, -102, 127, 25, 117, -39, -31, -60, -49, 6, 113, 31, -103, -104, -48, -84};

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

   private void a(bh var1) {
      if ($op_xAZgOV != $op_xAZgOV) {
         int var10000 = $op_xAZgOV;
      }

      var1.E = (bP.bY - $np_Y1fRIn[4] + cw.A((a.h + $np_Y1fRIn[5]) / $np_Y1fRIn[3]) * $np_Y1fRIn[3]) * $np_Y1fRIn[1];
      var1.bR = (bP.fw - a.k + cw.A(a.i / $np_Y1fRIn[3]) * $np_Y1fRIn[3]) * $np_Y1fRIn[1];
      if (this.d == $np_Y1fRIn[6]) {
         var1.ca = cw.A($np_Y1fRIn[6]);
      } else {
         var1.ca = cw.A($np_Y1fRIn[7]);
      }
   }

   // $FF: synthetic method
   private static void $npi_EPhDO3() {
      if ($op_xAZgOV != $op_xAZgOV) {
         int var10000 = $op_xAZgOV;
      }

      String var0 = $s_tKf6MI;
      int var1 = var0.length() / 4;
      $np_Y1fRIn = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Y1fRIn[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_Whcy5b() {
      if ($op_xAZgOV != $op_xAZgOV) {
         int var10000 = $op_xAZgOV;
      }

      $s_zhPcfY = $d_WShE12va(new byte[]{36, 115, 46, 101, 114, -14, -112, 22, -118, 124, 91, 7, 91, -39});
      $s_Le09p7 = $d_WShE12va(new byte[]{36, 115, 46, -108, 124, -101, -108, 19, -118, 124, 91, 7, -81, -64});
      $s_tKf6MI = $d_WShE12va(new byte[]{23, -26, -1, -15, -19, 121, 55, -32, -72, 12, -11, -82, -63, -31, -65, -21, -57, 54, 15, 21, -35, 41, 103, -78, -24, 60, 37, 115, 49, 49, -113, -70, -73, 70, 95, 19, 64, -104, -46, 13, -123, -81, 16, -1, 97, 1, 95, 87, -72, 85, 82, -128, 48, -56, 63, 122, 8, -100, -64, 86, 81, 81, 47, -114, 87, -90, -65, -103, -83, -71, -9, 12, 29, -124});
   }

   public final void bN() {
      if ($op_xAZgOV != $op_xAZgOV) {
         int var10000 = $op_xAZgOV;
      }

      switch (this.d) {
         case 1:
            ah var7 = this;

            for(int var5 = $np_Y1fRIn[0]; var5 < var7.bZ; ++var5) {
               bh var6;
               bh var9 = var6 = (bh)var7.n.elementAt(var5);
               var9.bR += $np_Y1fRIn[1];
               var6.E += var6.a * $np_Y1fRIn[1];
               var6.cb += $np_Y1fRIn[10];
               if (var6.cb >= var6.cc) {
                  var6.cb = $np_Y1fRIn[0];
               }

               if (var6.bR / $np_Y1fRIn[1] > bP.fw + a.i - ($np_Y1fRIn[6] - var6.ca) * $np_Y1fRIn[5] || var6.E / $np_Y1fRIn[1] < bP.bY - a.j || var6.E / $np_Y1fRIn[1] > bP.bY + a.h + a.j) {
                  if (var6.bR / $np_Y1fRIn[1] > $np_Y1fRIn[14]) {
                     cw.A($np_Y1fRIn[7]);
                  }

                  var7.a(var6);
               }
            }

            return;
         case 3:
            ah var3 = this;

            for(int var1 = $np_Y1fRIn[0]; var1 < var3.bZ; ++var1) {
               bh var2;
               bh var8 = var2 = (bh)var3.n.elementAt(var1);
               var8.bR += (var2.ca + $np_Y1fRIn[10]) * $np_Y1fRIn[3];
               var2.E += var2.ca + $np_Y1fRIn[10] << $np_Y1fRIn[10];
               if (var2.bR / $np_Y1fRIn[1] > bP.fw + a.i - ($np_Y1fRIn[6] - var2.ca) * $np_Y1fRIn[15]) {
                  var3.a(var2);
               }

               int var4 = bP.bY * ($np_Y1fRIn[8] - var2.ca) * $np_Y1fRIn[4] / $np_Y1fRIn[13];
               if (var2.E / $np_Y1fRIn[1] + var4 < bP.bY - $np_Y1fRIn[1]) {
                  var2.E += (a.h + $np_Y1fRIn[4]) * $np_Y1fRIn[1];
               }

               if (var2.E / $np_Y1fRIn[1] + var4 > bP.bY + a.h + $np_Y1fRIn[1]) {
                  var2.E -= (a.h + $np_Y1fRIn[4]) * $np_Y1fRIn[1];
               }
            }
         case 2:
         default:
      }
   }

   public final void a(aL var1) {
      if ($op_xAZgOV != $op_xAZgOV) {
         int var10000 = $op_xAZgOV;
      }

      var1.j(-var1.s(), -var1.t());
      var1.g($np_Y1fRIn[0], $np_Y1fRIn[11], a.h, $np_Y1fRIn[12] + a.i);
      switch (this.d) {
         case 1:
            ah var4 = this;

            for(int var6 = $np_Y1fRIn[0]; var6 < var4.bZ; ++var6) {
               bh var7 = (bh)var4.n.elementAt(var6);
               a.a(var7.cb / (var7.cc / $np_Y1fRIn[7]), var7.E / $np_Y1fRIn[1] - bP.bY, var7.bR / $np_Y1fRIn[1] - bP.fw, $np_Y1fRIn[0], $np_Y1fRIn[6], var1);
            }

            return;
         case 3:
            for(int var2 = $np_Y1fRIn[0]; var2 < this.bZ; ++var2) {
               bh var3;
               if ((var3 = (bh)this.n.elementAt(var2)).ca > 0) {
                  bP.a();
                  if (cl.d == null) {
                     cl.d = new cl();
                  }

                  int var5 = cl.d.E * ($np_Y1fRIn[8] - var3.ca) * $np_Y1fRIn[4] / $np_Y1fRIn[13] - bP.bY;
                  b.a(var3.ca, var5 + var3.E / $np_Y1fRIn[1], var3.bR / $np_Y1fRIn[1] - bP.fw, $np_Y1fRIn[8], $np_Y1fRIn[0], var1);
               }
            }
         case 2:
         default:
      }
   }
}
