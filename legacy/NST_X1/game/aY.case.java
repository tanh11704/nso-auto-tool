public class aY {
   // $FF: synthetic field
   private static String $s_boTjbx;
   public ct j = new ct();
   // $FF: synthetic field
   private static int[] $np_N41Kgh;
   // $FF: synthetic field
   private static int $op_tEiAKA;

   static {
      $init_FI7YIc();
      $npi_RJBnMi();
   }

   public final void m(aK var1, int var2, int var3, int var4) {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      for(int var5 = $np_N41Kgh[0]; var5 < this.j.size(); ++var5) {
         aj var6;
         if ((var6 = (aj)this.j.elementAt(var5)) != null) {
            int var7 = var3;
            if (var6.e) {
               var7 = var3 + var4 + $np_N41Kgh[1];
            }

            var6.b(var1, var2, var7);
         }
      }

   }

   public final void a(byte var1, int var2) {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      for(int var3 = $np_N41Kgh[0]; var3 < this.j.size(); ++var3) {
         aj var4;
         if ((var4 = (aj)this.j.elementAt(var3)) != null) {
            var4.bP();
            if (var4.be) {
               this.j.removeElement(var4);
            }
         }
      }

      if (var1 == 0 && var2 == $np_N41Kgh[2]) {
         this.j.removeAllElements();
      }

      if (var1 == $np_N41Kgh[3] && var2 == 0) {
         this.j.removeAllElements();
      }

   }

   // $FF: synthetic method
   private static String $d_TJG8sAcY(byte[] var0) {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{18, 46, 32, 52, -34, -91, -99, 47, -124, -82, -64, -5, -99, -18, 34, -23};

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

   public final void l(aK var1, int var2, int var3, int var4) {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      for(int var5 = $np_N41Kgh[0]; var5 < this.j.size(); ++var5) {
         aj var6;
         if ((var6 = (aj)this.j.elementAt(var5)) != null) {
            int var7 = var3;
            if (var6.e) {
               var7 = var3 + var4 + $np_N41Kgh[1];
            }

            var6.a(var1, var2, var7);
         }
      }

   }

   // $FF: synthetic method
   private static void $npi_RJBnMi() {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      String var0 = $s_boTjbx;
      int var1 = var0.length() / 4;
      $np_N41Kgh = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_N41Kgh[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void b(byte var1, int var2) {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      for(int var3 = $np_N41Kgh[0]; var3 < this.j.size(); ++var3) {
         aj var4;
         if ((var4 = (aj)this.j.elementAt(var3)) != null) {
            var4.bP();
            if (var4.be) {
               this.j.removeElement(var4);
            }
         }
      }

      if (var1 == 0 && var2 == $np_N41Kgh[2]) {
         this.j.removeAllElements();
      }

      if (var1 == $np_N41Kgh[3] && var2 == 0) {
         this.j.removeAllElements();
      }

   }

   // $FF: synthetic method
   private static void $init_FI7YIc() {
      if ($op_tEiAKA != $op_tEiAKA) {
         int var10000 = $op_tEiAKA;
      }

      $s_boTjbx = $d_TJG8sAcY(new byte[]{38, -29, 20, -105, 3, 121, 61, -74, 23, -5, -20, -108, 46, 101, 49, -76, 5, 19});
   }
}
