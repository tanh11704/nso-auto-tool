public class h extends c {
   // $FF: synthetic field
   private static String $s_xxhR8d;
   // $FF: synthetic field
   private static int[] $np_AfTME8;
   // $FF: synthetic field
   private static int $op_DcfhbE;
   private static long s;
   // $FF: synthetic field
   private static String $s_ur4t9R;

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

   // $FF: synthetic method
   private static String $d_9FBqhmFV(byte[] var0) {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-31, -66, 95, -95, -122, 36, -7, -67, 72, 94, 13, -45, 79, 118, -6, 120};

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

   private void J() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      if (System.currentTimeMillis() - s >= 300L) {
         int var1 = a != null ? a.fj : $np_AfTME8[0];
         ct var2 = new ct();
         aL var3 = aL.f();

         for(int var4 = $np_AfTME8[2]; var4 < bO.Q.size() && var2.size() < var1; ++var4) {
            aL var5;
            if ((var5 = (aL)bO.Q.elementAt(var4)) != null && var5.cq != var3.cq && var5.cz > 0 && var5.co != $np_AfTME8[3] && var5.co != $np_AfTME8[4] && var5.co != $np_AfTME8[5] && var5.r == $np_AfTME8[6] && Math.abs(var3.ck - var5.ck) <= $np_AfTME8[7] && Math.abs(var3.cl - var5.cl) <= $np_AfTME8[7] && !B.d(var5.s) && !K.g(var5.s)) {
               var2.addElement(var5);
            }
         }

         if (var2.size() > 0) {
            bJ.a().a(new ct(), var2, $np_AfTME8[8]);
            s = System.currentTimeMillis();
         }

      }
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

   public void I() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      super.s();
      super.F = ab.bO;
      super.G = ab.bN;
      super.H = ab.g;
      super.I = ab.bP;
   }

   protected void G() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      if (a(aL.f())) {
         a((boolean)$np_AfTME8[0]);
      } else if (cE.W == super.F && cE.Y == super.G) {
         if (aL.f().ck == ab.g && aL.f().cl == ab.bP) {
            this.J();
            B.bi();
         } else {
            if (ab.g != $np_AfTME8[1] && ab.bP != $np_AfTME8[1]) {
               aL.g(ab.g, ab.bP);
            } else {
               ab.g = aL.f().ck;
               ab.bP = aL.f().cl;
            }

            y.b(500L);
         }
      } else {
         this.a(super.F, super.G, $np_AfTME8[1], $np_AfTME8[1]);
      }
   }

   // $FF: synthetic method
   private static void $init_i9h91D() {
      if ($op_DcfhbE != $op_DcfhbE) {
         int var10000 = $op_DcfhbE;
      }

      $s_ur4t9R = $d_9FBqhmFV(new byte[]{-125, 51, 119, 127, -22, 80, -78, 93, 82, -26, -87, -99, -66, -110, 102, -91});
      $s_xxhR8d = $d_9FBqhmFV(new byte[]{64, -66, -5, -51, 5, 91, -124, -95, -80, 55, 12, -4, 110, 37, 104, -12, -112, 110, 11, 16, -6, -52, -111, 111, -93, 68, 1, 92, -98, -11, 88, -89, -32, 30, 91, 92, 42, 60, 97, -62, -53, -54});
   }
}
