public final class v extends c {
   private int E;
   // $FF: synthetic field
   private static String $s_U1tFQK;
   // $FF: synthetic field
   private static String $s_3OzpPI;
   private bn a;
   // $FF: synthetic field
   private static int $op_UAn8XP;
   // $FF: synthetic field
   private static int[] $np_zV9djb;
   // $FF: synthetic field
   private static String $s_BXbmTa;

   static {
      $init_VFfgnY();
      $npi_Uc7Q3L();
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

   // $FF: synthetic method
   private static void $init_VFfgnY() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      $s_U1tFQK = $d_hIdgVwlM(new byte[]{-106, 60, -1, -65, -31, -14, 7, -13, 23, -98, -78, -46, 83, 32, 42});
      $s_BXbmTa = $d_hIdgVwlM(new byte[]{-65, 58, -63, -73, -31, -14, 7, -13, 23, -98, -78, -46, 83, 36, 75});
      $s_3OzpPI = $d_hIdgVwlM(new byte[]{-2, -83, 77, 25, -63, -82, 66, 94, 55, 42, 42, 40, -87, 103, -101, 9, 46, 125, -67, -56, 50, 57, 87, -28, 58, -37, 63, 31, -100, -10, 110, 26, -127, -52, -78, -89, 33, 14, -30, -5, 87, 74, -118, -43, 9, -121, 123, -68, -103, 1});
   }

   public void t() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      this.a = aM.a($np_zV9djb[0]);
      super.t();
   }

   public final String toString() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      return $s_BXbmTa;
   }

   public final void F() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      if (this.a == null) {
         if (cF.p(cF.W)) {
            bP.e($np_zV9djb[2], $np_zV9djb[3], $np_zV9djb[4]);
            u.a(2000L);
            this.a = aM.a($np_zV9djb[0]);
            this.E = this.a.cc;
            super.F = this.a.bS;
            if (cF.W == this.a.bS && cF.Y % $np_zV9djb[1] == 0) {
               super.G = cF.Y;
               return;
            }

            return;
         }

         this.a($np_zV9djb[0], $np_zV9djb[5], $np_zV9djb[6], $np_zV9djb[6]);
      }

      if (super.F >= 0) {
         if (c.a(aM.f())) {
            if (aM.bW) {
               c.a((boolean)$np_zV9djb[0]);
               return;
            }
         } else {
            if (cF.W != super.F || cF.Y != super.G) {
               this.a(super.F, super.G, super.H, super.I);
               return;
            }

            if (this.a != null && this.a.bR >= this.a.a) {
               B.m($s_U1tFQK);
               B.az();
               return;
            }

            this.d(this.E, $np_zV9djb[7]);
            if (aM.f().cx < aM.f().cy * aM.do / $np_zV9djb[8]) {
               A.u();
            }

            if (aM.f().cz < aM.f().cB * aM.dn / $np_zV9djb[8]) {
               int var1 = (int)(System.currentTimeMillis() / 1000L);

               for(int var2 = $np_zV9djb[4]; var2 < aM.f().A.size(); ++var2) {
                  an var3;
                  if ((var3 = (an)aM.f().A.elementAt(var2)).a.a == $np_zV9djb[9] && var3.a - (var1 - var3.bR) >= $np_zV9djb[3]) {
                     return;
                  }
               }

               A.w();
               return;
            }
         }
      } else {
         B.az();
      }

   }

   public final void al() {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      super.s();
      this.a = aM.a($np_zV9djb[0]);
      if (this.a != null) {
         this.E = this.a.cc;
         super.F = this.a.bS;
         if (cF.W == this.a.bS && cF.Y % $np_zV9djb[1] == 0) {
            super.G = cF.Y;
            return;
         }
      }

      super.G = $np_zV9djb[1];
   }

   // $FF: synthetic method
   private static String $d_hIdgVwlM(byte[] var0) {
      if ($op_UAn8XP != $op_UAn8XP) {
         int var10000 = $op_UAn8XP;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-114, 57, 110, 112, 28, -124, 107, 20, 79, 49, -103, 16, 33, 103, -87, -23};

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
}
