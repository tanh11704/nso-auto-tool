public final class v extends c {
   // $FF: synthetic field
   private static String $s_BXbmTa;
   // $FF: synthetic field
   private static int $op_UAn8XP;
   // $FF: synthetic field
   private static String $s_3OzpPI;
   // $FF: synthetic field
   private static int[] $np_zV9djb;
   // $FF: synthetic field
   private static String $s_U1tFQK;
   private bm a;
   private int E;

   static {
      $init_VFfgnY();
      $npi_Uc7Q3L();
   }

   // $FF: synthetic method
   private static String $d_hIdgVwlM(byte[] var0) {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-38, 17, 0, -36, 89, 10, 26, 30, 109, -109, 20, 11, 10, 53, 28, 65};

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

   public final void G() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      if (this.a == null) {
         if (cE.r(cE.W)) {
            bO.e($np_zV9djb[2], $np_zV9djb[3], $np_zV9djb[4]);
            u.a(2000L);
            this.a = aL.a($np_zV9djb[0]);
            this.E = this.a.cc;
            super.F = this.a.bS;
            if (cE.W == this.a.bS && cE.Y % $np_zV9djb[1] == 0) {
               super.G = cE.Y;
               return;
            }

            return;
         }

         this.a($np_zV9djb[0], $np_zV9djb[5], $np_zV9djb[6], $np_zV9djb[6]);
      }

      if (super.F >= 0) {
         if (c.a(aL.f())) {
            if (aL.bY) {
               c.a((boolean)$np_zV9djb[0]);
               return;
            }
         } else {
            if (cE.W != super.F || cE.Y != super.G) {
               this.a(super.F, super.G, super.H, super.I);
               return;
            }

            if (this.a != null && this.a.bR >= this.a.a) {
               B.o($s_U1tFQK);
               B.aA();
               return;
            }

            this.d(this.E, $np_zV9djb[7]);
            if (aL.f().cx < aL.f().cy * aL.do / $np_zV9djb[8]) {
               A.v();
            }

            if (aL.f().cz < aL.f().cB * aL.dn / $np_zV9djb[8]) {
               int var1 = (int)(System.currentTimeMillis() / 1000L);

               for(int var2 = $np_zV9djb[4]; var2 < aL.f().z.size(); ++var2) {
                  am var3;
                  if ((var3 = (am)aL.f().z.elementAt(var2)).a.a == $np_zV9djb[9] && var3.a - (var1 - var3.bR) >= $np_zV9djb[3]) {
                     return;
                  }
               }

               A.x();
               return;
            }
         }
      } else {
         B.aA();
      }

   }

   // $FF: synthetic method
   private static void $init_VFfgnY() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      $s_U1tFQK = $d_hIdgVwlM(new byte[]{-18, -103, 101, 9, 12, 5, -90, -68, -18, -110, 109, -101, 70, 32, 42});
      $s_BXbmTa = $d_hIdgVwlM(new byte[]{-57, -97, 127, 1, 12, 5, -90, -68, -18, -110, 109, -101, 70, 36, 75});
      $s_3OzpPI = $d_hIdgVwlM(new byte[]{6, 8, 11, -105, 44, 81, 97, 33, 14, -26, 5, 113, -120, -128, -96, -118, -42, -40, -5, 70, 89, -62, -10, -81, 3, 23, 22, 76, -65, -111, 83, -103, -31, 105, 104, 49, -52, -15, -63, -124, 110, -122, -91, -102, 40, 96, 64, 63, -103, 1});
   }

   // $FF: synthetic method
   private static void $npi_Uc7Q3L() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      String var0 = $s_3OzpPI;
      int var1 = var0.length() / 4;
      $np_zV9djb = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_zV9djb[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void am() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      super.s();
      this.a = aL.a($np_zV9djb[0]);
      if (this.a != null) {
         this.E = this.a.cc;
         super.F = this.a.bS;
         if (cE.W == this.a.bS && cE.Y % $np_zV9djb[1] == 0) {
            super.G = cE.Y;
            return;
         }
      }

      super.G = $np_zV9djb[1];
   }

   public final String toString() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      return $s_BXbmTa;
   }

   public void t() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      this.a = aL.a($np_zV9djb[0]);
      super.t();
   }
}
