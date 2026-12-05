public final class ad {
   public static boolean aY;
   public int bR;
   // $FF: synthetic field
   private static int[] $np_SpX7kH;
   private static ad a;
   // $FF: synthetic field
   private static int $op_haZ4V8;
   public static boolean ba;
   public static boolean aZ;
   public cu l;
   // $FF: synthetic field
   private static String $s_htkDaP;
   public static boolean b;
   public static boolean c;
   public cu k = new cu();
   public static boolean e;
   public static boolean d;
   // $FF: synthetic field
   private static String $s_Jus5Bf;

   public ad() {
      this.bR = $np_SpX7kH[1];
      this.l = new cu();
      this.k.addElement(new af(bM.aQ[$np_SpX7kH[1]], $np_SpX7kH[1]));
      this.k.addElement(new af(bM.aR[$np_SpX7kH[1]], $np_SpX7kH[0]));
      this.k.addElement(new af(bM.aS[$np_SpX7kH[1]], $np_SpX7kH[2]));
      this.k.addElement(new af(bM.aT[$np_SpX7kH[1]], $np_SpX7kH[3]));
      af var1;
      (var1 = this.a(bM.aS[$np_SpX7kH[1]])).C("c8" + bM.aS[$np_SpX7kH[0]]);
      var1.C("c8" + bM.aS[$np_SpX7kH[4]]);
      var1.C("c8" + bM.aS[$np_SpX7kH[2]]);
      this.a(bM.aR[$np_SpX7kH[1]]).C("c8" + bM.aR[$np_SpX7kH[0]]);
      this.a(bM.aT[$np_SpX7kH[1]]).C("c8" + bM.aT[$np_SpX7kH[0]]);
      this.a(bM.aQ[$np_SpX7kH[1]]).C("c8" + bM.aQ[$np_SpX7kH[0]]);
   }

   static {
      $init_vUb7Od();
      $npi_6WhhaJ();
   }

   public final void bL() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      this.bR = this.k.size() - $np_SpX7kH[0];
   }

   public final af a() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      return (af)this.k.elementAt(this.bR);
   }

   public final void bJ() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      this.bR += $np_SpX7kH[0];
      if (this.bR > this.k.size() - $np_SpX7kH[0]) {
         this.bR = $np_SpX7kH[1];
      }

   }

   public final boolean i(String var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      for(int var2 = $np_SpX7kH[1]; var2 < this.l.size(); ++var2) {
         if (((String)this.l.elementAt(var2)).equals(var1)) {
            return (boolean)$np_SpX7kH[0];
         }
      }

      return (boolean)$np_SpX7kH[1];
   }

   public final void A(String var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      for(int var2 = $np_SpX7kH[1]; var2 < this.l.size(); ++var2) {
         if (((String)this.l.elementAt(var2)).equals(var1)) {
            return;
         }
      }

      this.l.addElement(var1);
   }

   public final void bK() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      this.bR -= $np_SpX7kH[0];
      if (this.bR < 0) {
         this.bR = this.k.size() - $np_SpX7kH[0];
      }

   }

   public static void e(boolean var0) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      b = var0;
      c = var0;
      aZ = var0;
      aY = var0;
   }

   // $FF: synthetic method
   private static String $d_mkyUkdsJ(byte[] var0) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-31, -6, 77, -67, -123, 91, 13, -8, 67, 52, -127, -94, -90, 30, -29, 24};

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

   public static String b(String var0) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      aM var1 = aM.f();
      return ba && var1 != null && var0 != null && var0.equals(var1.s) ? $s_Jus5Bf : var0;
   }

   public static void bM() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      a = null;
   }

   public static boolean T() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      return (boolean)(b && c && aZ && aY ? $np_SpX7kH[0] : $np_SpX7kH[1]);
   }

   public static ad a() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      return a == null ? (a = new ad()) : a;
   }

   public final af b(String var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      af var2 = new af(var1, $np_SpX7kH[4]);
      if (!a.f) {
         var2.C("c2" + bM.fz);
      }

      this.k.addElement(var2);
      return var2;
   }

   public final void a(String var1, String var2, String var3) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      af var4;
      if ((var4 = this.a(var1)) == null) {
         var4 = this.b(var1);
      }

      var4.d(var2, var3);
   }

   public final void a(af var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      this.bR = this.k.indexOf(var1);
   }

   public final void B(String var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      for(int var2 = $np_SpX7kH[1]; var2 < this.l.size(); ++var2) {
         if (((String)this.l.elementAt(var2)).equals(var1)) {
            this.l.removeElementAt(var2);
            return;
         }
      }

   }

   // $FF: synthetic method
   private static void $npi_6WhhaJ() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      String var0 = $s_htkDaP;
      int var1 = var0.length() / 4;
      $np_SpX7kH = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_SpX7kH[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_vUb7Od() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      $s_Jus5Bf = $d_mkyUkdsJ(new byte[]{-14, -31, 92, 85, -62, -116, 43, -78, 115, -20, -86});
      $s_htkDaP = $d_mkyUkdsJ(new byte[]{92, 118, -83, -38, -87, 23, 93, 38, -119, 12, 55, -53, -62, 84, 14, 121, -116, -90, 93, 11, -119, 10});
   }

   public final af a(String var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      for(int var2 = $np_SpX7kH[1]; var2 < this.k.size(); ++var2) {
         af var3;
         if ((var3 = (af)this.k.elementAt(var2)).n.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public static boolean h(String var0) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      return aZ;
   }

   public final void t(int var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      this.bR = var1;
   }
}
