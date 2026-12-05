public class h extends c {
   // $FF: synthetic field
   private static int[] $np_AfTME8;
   // $FF: synthetic field
   private static String $s_ur4t9R;
   private static long u;
   // $FF: synthetic field
   private static int $op_DcfhbE;
   // $FF: synthetic field
   private static String $s_xxhR8d;

   static {
      $init_i9h91D();
      $npi_XuzbQU();
   }

   public String toString() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      return $s_ur4t9R;
   }

   private void I() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      if (System.currentTimeMillis() - u >= 300L) {
         int var1 = a != null ? a.fj : $np_AfTME8[0];
         cu var2 = new cu();
         aM var3 = aM.f();

         for(int var4 = $np_AfTME8[2]; var4 < bP.R.size() && var2.size() < var1; ++var4) {
            aM var5;
            if ((var5 = (aM)bP.R.elementAt(var4)) != null && var5.cq != var3.cq && var5.cz > 0 && var5.co != $np_AfTME8[3] && var5.co != $np_AfTME8[4] && var5.co != $np_AfTME8[5] && var5.r == $np_AfTME8[6] && Math.abs(var3.ck - var5.ck) <= $np_AfTME8[7] && Math.abs(var3.cl - var5.cl) <= $np_AfTME8[7] && !B.d(var5.s) && !L.g(var5.s)) {
               var2.addElement(var5);
            }
         }

         if (var2.size() > 0) {
            bK.a().a(new cu(), var2, $np_AfTME8[8]);
            u = System.currentTimeMillis();
         }

      }
   }

   // $FF: synthetic method
   private static void $init_i9h91D() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      $s_ur4t9R = $d_9FBqhmFV(new byte[]{-110, -14, 7, -83, 121, -109, -48, -93, -10, 39, 103, -78, 87, -65, 102, -91});
      $s_xxhR8d = $d_9FBqhmFV(new byte[]{93, 121, -77, 31, -34, -116, 2, -81, -108, -106, -62, 17, -25, 106, -12, -96, -115, -87, 67, -36, 41, -97, 17, 21, 1, -27, 47, 17, 23, -70, -60, -51, -3, -39, 19, -120, -7, 111, -31, -64, -53, -54});
   }

   // $FF: synthetic method
   private static void $npi_XuzbQU() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      String var0 = $s_xxhR8d;
      int var1 = var0.length() / 4;
      $np_AfTME8 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_AfTME8[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void H() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      super.s();
      super.F = ac.bO;
      super.G = ac.bN;
      super.H = ac.g;
      super.I = ac.bP;
   }

   protected void F() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      if (a(aM.f())) {
         a((boolean)$np_AfTME8[0]);
      } else if (cF.W == super.F && cF.Y == super.G) {
         if (aM.f().ck == ac.g && aM.f().cl == ac.bP) {
            this.I();
            B.bg();
         } else {
            if (ac.g != $np_AfTME8[1] && ac.bP != $np_AfTME8[1]) {
               aM.g(ac.g, ac.bP);
            } else {
               ac.g = aM.f().ck;
               ac.bP = aM.f().cl;
            }

            y.b(500L);
         }
      } else {
         this.a(super.F, super.G, $np_AfTME8[1], $np_AfTME8[1]);
      }
   }

   // $FF: synthetic method
   private static String $d_9FBqhmFV(byte[] var0) {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{119, -53, 98, 42, -78, 78, -64, -121, 19, -62, -65, 42, -4, -49, 12, -97};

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
