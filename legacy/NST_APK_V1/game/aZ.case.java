public class aZ {
   // $FF: synthetic field
   private static String $s_uv0BPk;
   // $FF: synthetic field
   private static int $op_okbirD;
   // $FF: synthetic field
   private static int[] $np_eF7Rwy;
   public cu k = new cu();

   static {
      $init_fhcEaO();
      $npi_7fJQ8v();
   }

   public final void b(byte var1, int var2) {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      for(int var3 = $np_eF7Rwy[0]; var3 < this.k.size(); ++var3) {
         ak var4;
         if ((var4 = (ak)this.k.elementAt(var3)) != null) {
            var4.bQ();
            if (var4.bc) {
               this.k.removeElement(var4);
            }
         }
      }

      if (var1 == 0 && var2 == $np_eF7Rwy[2]) {
         this.k.removeAllElements();
      }

      if (var1 == $np_eF7Rwy[3] && var2 == 0) {
         this.k.removeAllElements();
      }

   }

   // $FF: synthetic method
   private static void $npi_7fJQ8v() {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      String var0 = $s_uv0BPk;
      int var1 = var0.length() / 4;
      $np_eF7Rwy = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_eF7Rwy[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void l(aL var1, int var2, int var3, int var4) {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      for(int var5 = $np_eF7Rwy[0]; var5 < this.k.size(); ++var5) {
         ak var6;
         if ((var6 = (ak)this.k.elementAt(var5)) != null) {
            int var7 = var3;
            if (var6.e) {
               var7 = var3 + var4 + $np_eF7Rwy[1];
            }

            var6.a(var1, var2, var7);
         }
      }

   }

   public final void m(aL var1, int var2, int var3, int var4) {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      for(int var5 = $np_eF7Rwy[0]; var5 < this.k.size(); ++var5) {
         ak var6;
         if ((var6 = (ak)this.k.elementAt(var5)) != null) {
            int var7 = var3;
            if (var6.e) {
               var7 = var3 + var4 + $np_eF7Rwy[1];
            }

            var6.b(var1, var2, var7);
         }
      }

   }

   public final void a(byte var1, int var2) {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      for(int var3 = $np_eF7Rwy[0]; var3 < this.k.size(); ++var3) {
         ak var4;
         if ((var4 = (ak)this.k.elementAt(var3)) != null) {
            var4.bQ();
            if (var4.bc) {
               this.k.removeElement(var4);
            }
         }
      }

      if (var1 == 0 && var2 == $np_eF7Rwy[2]) {
         this.k.removeAllElements();
      }

      if (var1 == $np_eF7Rwy[3] && var2 == 0) {
         this.k.removeAllElements();
      }

   }

   // $FF: synthetic method
   private static String $d_boRyyMxN(byte[] var0) {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{121, -110, 6, 58, 56, 123, -118, 79, -127, -48, 98, 46, -10, 116, -91, 122};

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
   private static void $init_fhcEaO() {
      if ($op_okbirD != $op_okbirD) {
         int var10000 = $op_okbirD;
      }

      $s_uv0BPk = $d_boRyyMxN(new byte[]{67, -3, -114, -100, 118, -80, -80, 48, -57, -93, 48, -54, 37, 120, 104, 78, 5, 19});
   }
}
