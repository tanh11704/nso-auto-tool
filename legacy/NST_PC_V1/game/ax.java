public final class ax extends ao {
   private aM b;
   // $FF: synthetic field
   private static String $s_UnfRT5;
   private int bT;
   // $FF: synthetic field
   private static int[] $np_yp7Glf;
   private long ao;
   // $FF: synthetic field
   private static int $op_J56qKX;
   private int bS;
   private int bU;
   private int cc;
   private short d;
   private aq b;

   public ax() {
      this.bU = $np_yp7Glf[0];
      this.d = (short)$np_yp7Glf[1];
      this.ao = 0L;
   }

   static {
      $init_uzKzvo();
      $npi_vWD7ER();
   }

   public static void b(int var0, aM var1, int var2) {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      ax var3;
      (var3 = new ax()).b = bP.a[var0];
      var3.b = var1;
      var3.ao = System.currentTimeMillis() + (long)(var2 * $np_yp7Glf[2]);
      ao.k.addElement(var3);
   }

   // $FF: synthetic method
   private static void $init_uzKzvo() {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      $s_UnfRT5 = $d_6Zq27CJY(new byte[]{102, 70, -85, -117, -25, 54, -58, 117, 88, -38, -44, -87, -83, -90, 70, 87, -76, -106, 91, 68, -48, 102, -106, 5, -128, -22, 7, -70, -16, -59, 47});
   }

   public static void a(int var0, int var1, int var2, int var3, byte var4) {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      ax var5;
      (var5 = new ax()).b = bP.a[var0];
      var5.bS = var1;
      var5.bT = var2;
      var5.d = (short)var3;
      var5.bU = var4;
      ao.k.addElement(var5);
   }

   // $FF: synthetic method
   private static String $d_6Zq27CJY(byte[] var0) {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{105, 111, -34, 15, -70, -13, -124, -108, -68, 113, 36, -116, -3, 12, 3, 105};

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

   public static void c(int var0, int var1, int var2, int var3) {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      ax var4;
      (var4 = new ax()).b = bP.a[var0];
      var4.bS = var1;
      var4.bT = var2;
      var4.d = (short)var3;
      ao.k.addElement(var4);
   }

   public final void bN() {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      if (this.ao != 0L) {
         this.cc += $np_yp7Glf[0];
         if (this.cc >= this.b.a.length) {
            this.cc = $np_yp7Glf[1];
         }

         if (System.currentTimeMillis() - this.ao > 0L) {
            if (this.b.E == $np_yp7Glf[5]) {
               a.d = (boolean)$np_yp7Glf[1];
            }

            ao.k.removeElement(this);
         }
      } else {
         this.cc += $np_yp7Glf[0];
         if (this.cc >= this.b.a.length) {
            this.d = (short)(this.d - $np_yp7Glf[0]);
            if (this.d <= 0) {
               if (this.b.E == $np_yp7Glf[5]) {
                  a.d = (boolean)$np_yp7Glf[1];
               }

               ao.k.removeElement(this);
            } else {
               this.cc = $np_yp7Glf[1];
            }
         }
      }

      if (a.f % $np_yp7Glf[6] == 0 && this.b != null && this.b != aM.f() && !bP.R.contains(this.b)) {
         ao.k.removeElement(this);
      }

   }

   public final void a(aL var1) {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      if (this.b != null) {
         this.bS = this.b.ck;
         this.bT = this.b.cl;
      }

      int var2 = this.bS + this.b.a[this.cc].E * this.bU;
      int var3 = this.bT + this.b.a[this.cc].bR;
      if (a.b(var2, var3)) {
         aJ.a(var1, this.b.a[this.cc].a, var2, var3, this.bU == $np_yp7Glf[0] ? $np_yp7Glf[1] : $np_yp7Glf[3], $np_yp7Glf[4]);
      }

   }

   public static void a(int var0, aM var1, int var2) {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      ax var3;
      (var3 = new ax()).b = bP.a[var0];
      var3.b = var1;
      var3.d = (short)var2;
      ao.k.addElement(var3);
   }

   // $FF: synthetic method
   private static void $npi_vWD7ER() {
      if ($op_J56qKX != $op_J56qKX) {
         int var10000 = $op_J56qKX;
      }

      String var0 = $s_UnfRT5;
      int var1 = var0.length() / 4;
      $np_yp7Glf = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_yp7Glf[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
