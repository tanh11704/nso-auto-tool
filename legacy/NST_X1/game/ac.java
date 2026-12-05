public final class ac {
   // $FF: synthetic field
   private static String $s_dB2XaS;
   // $FF: synthetic field
   private static int[] $np_nAOxP4;
   // $FF: synthetic field
   private static int $op_oW4ndf;
   public ct j = new ct();
   public static boolean c;
   public static boolean d;
   public static boolean e;
   public static boolean bb;
   public static boolean bc;
   private static ac a;
   public static boolean ba;
   // $FF: synthetic field
   private static String $s_pwNVqM;
   public static boolean b;
   public ct k;
   public int bR;

   public ac() {
      this.bR = $np_nAOxP4[1];
      this.k = new ct();
      this.j.addElement(new ae(bL.aQ[$np_nAOxP4[1]], $np_nAOxP4[1]));
      this.j.addElement(new ae(bL.aR[$np_nAOxP4[1]], $np_nAOxP4[0]));
      this.j.addElement(new ae(bL.aS[$np_nAOxP4[1]], $np_nAOxP4[2]));
      this.j.addElement(new ae(bL.aT[$np_nAOxP4[1]], $np_nAOxP4[3]));
      ae var1;
      (var1 = this.a(bL.aS[$np_nAOxP4[1]])).C("c8" + bL.aS[$np_nAOxP4[0]]);
      var1.C("c8" + bL.aS[$np_nAOxP4[4]]);
      var1.C("c8" + bL.aS[$np_nAOxP4[2]]);
      this.a(bL.aR[$np_nAOxP4[1]]).C("c8" + bL.aR[$np_nAOxP4[0]]);
      this.a(bL.aT[$np_nAOxP4[1]]).C("c8" + bL.aT[$np_nAOxP4[0]]);
      this.a(bL.aQ[$np_nAOxP4[1]]).C("c8" + bL.aQ[$np_nAOxP4[0]]);
   }

   static {
      $init_Zp6bvY();
      $npi_bIL1vJ();
   }

   public final ae a(String var1) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      for(int var2 = $np_nAOxP4[1]; var2 < this.j.size(); ++var2) {
         ae var3;
         if ((var3 = (ae)this.j.elementAt(var2)).n.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public final void A(String var1) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      for(int var2 = $np_nAOxP4[1]; var2 < this.k.size(); ++var2) {
         if (((String)this.k.elementAt(var2)).equals(var1)) {
            return;
         }
      }

      this.k.addElement(var1);
   }

   public final boolean i(String var1) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      for(int var2 = $np_nAOxP4[1]; var2 < this.k.size(); ++var2) {
         if (((String)this.k.elementAt(var2)).equals(var1)) {
            return (boolean)$np_nAOxP4[0];
         }
      }

      return (boolean)$np_nAOxP4[1];
   }

   public final void bJ() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      this.bR -= $np_nAOxP4[0];
      if (this.bR < 0) {
         this.bR = this.j.size() - $np_nAOxP4[0];
      }

   }

   public final void bI() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      this.bR += $np_nAOxP4[0];
      if (this.bR > this.j.size() - $np_nAOxP4[0]) {
         this.bR = $np_nAOxP4[1];
      }

   }

   public final void B(String var1) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      for(int var2 = $np_nAOxP4[1]; var2 < this.k.size(); ++var2) {
         if (((String)this.k.elementAt(var2)).equals(var1)) {
            this.k.removeElementAt(var2);
            return;
         }
      }

   }

   public final ae a() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      return (ae)this.j.elementAt(this.bR);
   }

   public final ae b(String var1) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      ae var2 = new ae(var1, $np_nAOxP4[4]);
      if (!a.f) {
         var2.C("c2" + bL.fz);
      }

      this.j.addElement(var2);
      return var2;
   }

   public final void a(ae var1) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      this.bR = this.j.indexOf(var1);
   }

   // $FF: synthetic method
   private static void $npi_bIL1vJ() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      String var0 = $s_dB2XaS;
      int var1 = var0.length() / 4;
      $np_nAOxP4 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_nAOxP4[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void e(boolean var0) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      b = var0;
      c = var0;
      bb = var0;
      ba = var0;
   }

   // $FF: synthetic method
   private static void $init_Zp6bvY() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      $s_pwNVqM = $d_iumws5DY(new byte[]{-1, 89, 12, -114, 92, -66, 42, 85, 96, -20, -86});
      $s_dB2XaS = $d_iumws5DY(new byte[]{65, -54, -99, 57, -61, 89, -60, 33, -2, -47, 102, 66, -47, 80, -35, 31, -111, 26, 109, -24, -119, 10});
   }

   public static void bL() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      a = null;
   }

   public static String b(String var0) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      aL var1 = aL.f();
      return bc && var1 != null && var0 != null && var0.equals(var1.s) ? $s_pwNVqM : var0;
   }

   public static boolean h(String var0) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      return bb;
   }

   public final void bK() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      this.bR = this.j.size() - $np_nAOxP4[0];
   }

   public final void a(String var1, String var2, String var3) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      ae var4;
      if ((var4 = this.a(var1)) == null) {
         var4 = this.b(var1);
      }

      var4.d(var2, var3);
   }

   public static boolean U() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      return (boolean)(b && c && bb && ba ? $np_nAOxP4[0] : $np_nAOxP4[1]);
   }

   public final void u(int var1) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      this.bR = var1;
   }

   // $FF: synthetic method
   private static String $d_iumws5DY(byte[] var0) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{104, 16, -105, 41, -5, 89, 65, -127, 52, 51, -41, -94, -52, -53, 50, 12};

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

   public static ac a() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      return a == null ? (a = new ac()) : a;
   }
}
