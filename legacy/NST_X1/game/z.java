public class z extends c {
   private int ao;
   // $FF: synthetic field
   private static String $s_AmhbLn;
   public static int ap;
   // $FF: synthetic field
   private static String $s_fwZfkC;
   // $FF: synthetic field
   private static String $s_9c6h0V;
   // $FF: synthetic field
   private static int[] $np_knfjIt;
   // $FF: synthetic field
   private static int $op_SLh4bv;
   private int R;

   static {
      $init_KyJbkB();
      $npi_SKRggf();
   }

   void at() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      aL var1 = aL.f();

      for(int var2 = $np_knfjIt[0]; var2 < var1.b.length; ++var2) {
         aS var3;
         if ((var3 = var1.b[var2]) != null && !var3.ci && G.a(var3.a.L) && F.a(var3.eQ, var3)) {
            y.b(50L);
         }
      }

   }

   // $FF: synthetic method
   private static String $d_V9jJcNoa(byte[] var0) {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-40, -16, -84, -116, 121, 80, -10, -88, -1, 86, -97, -86, -46, -2, -6, 103};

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

   public String toString() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      return $s_fwZfkC;
   }

   // $FF: synthetic method
   private static void $init_KyJbkB() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      $s_9c6h0V = $d_V9jJcNoa(new byte[]{16, 18, -123, -9, -54, 15, 103, 64, 124, 19, 107, 119, -121, -21, 65, -54, -92, 34, 14, 101, 80, 30, -125, -102, -16, -34, 93, -42, -124, -99, -69, 9, -65, -81, -122, -56, -23, 28, -117, -108, -60, -26, 96});
      $s_fwZfkC = $d_V9jJcNoa(new byte[]{-107, -9, -54, 35, -54, 113, -42, 57, -88, -66, 67});
      $s_AmhbLn = $d_V9jJcNoa(new byte[]{84, 98, 70, 84, 42, -25, 70, -117, 61, -113, 75, -8, -95, -18, 91, 55, -57, -19, 117, 67, -88, -10});
   }

   boolean u() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      aL var1 = aL.f();

      for(int var2 = $np_knfjIt[0]; var2 < var1.b.length; ++var2) {
         aS var3 = var1.b[var2];

         for(int var4 = $np_knfjIt[0]; var4 < B.b.length; ++var4) {
            if (var3 != null && B.b[var4] > 0 && var3.a.L == B.b[var4] && !var3.ci) {
               return (boolean)$np_knfjIt[1];
            }
         }
      }

      return (boolean)$np_knfjIt[0];
   }

   protected void G() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      if (a(aL.f())) {
         if (aL.bY) {
            a((boolean)$np_knfjIt[0]);
            return;
         }
      } else {
         if (aL.f().bh && aL.ca) {
            this.D();
            return;
         }

         if (super.F == cE.W && super.G == cE.Y) {
            if (B.k() <= $np_knfjIt[2]) {
               if (this.u()) {
                  this.at();
                  y.b(200L);
               }

               return;
            }

            if (this.ao == 0) {
               if (B.g(this.R)) {
                  if (c() == null) {
                     bJ.a().G(B.a(this.R).eQ);
                     y.b(300L);
                  } else {
                     this.d(ap, this.a(aL.bI, aL.bJ, aL.bK));
                  }
               } else {
                  B.o($s_9c6h0V);
                  B.c = null;
               }
            }

            if (this.ao == $np_knfjIt[1]) {
               if (B.g(this.R)) {
                  bJ.a().G(B.a(this.R).eQ);
                  y.b(25L);
                  return;
               }

               B.o($s_9c6h0V);
               B.c = null;
               return;
            }
         } else {
            this.a(super.F, super.G, $np_knfjIt[3], $np_knfjIt[3]);
         }
      }

   }

   private static cB c() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      cB var0 = null;

      for(int var1 = $np_knfjIt[0]; var1 < bO.T.size(); ++var1) {
         cB var2;
         if ((var2 = (cB)bO.T.elementAt(var1)).id != 0 && var2.id != $np_knfjIt[1] && var2.b == ap) {
            var0 = var2;
         }
      }

      return var0;
   }

   // $FF: synthetic method
   private static void $npi_SKRggf() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      String var0 = $s_AmhbLn;
      int var1 = var0.length() / 4;
      $np_knfjIt = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_knfjIt[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void h(int var1, int var2) {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      super.s();
      this.R = var1;
      super.F = cE.W;
      super.G = cE.Y;
      this.ao = var2;
   }
}
