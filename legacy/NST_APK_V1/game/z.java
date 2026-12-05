public class z extends c {
   public static int ap;
   // $FF: synthetic field
   private static String $s_9c6h0V;
   // $FF: synthetic field
   private static int[] $np_knfjIt;
   // $FF: synthetic field
   private static String $s_AmhbLn;
   private int ao;
   // $FF: synthetic field
   private static String $s_fwZfkC;
   private int S;
   // $FF: synthetic field
   private static int $op_SLh4bv;

   static {
      $init_KyJbkB();
      $npi_SKRggf();
   }

   void as() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      aM var1 = aM.f();

      for(int var2 = $np_knfjIt[0]; var2 < var1.b.length; ++var2) {
         aT var3;
         if ((var3 = var1.b[var2]) != null && !var3.cg && H.a(var3.a.L) && G.a(var3.eQ, var3)) {
            y.b(50L);
         }
      }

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
      this.S = var1;
      super.F = cF.W;
      super.G = cF.Y;
      this.ao = var2;
   }

   public String toString() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      return $s_fwZfkC;
   }

   private static cC c() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      cC var0 = null;

      for(int var1 = $np_knfjIt[0]; var1 < bP.U.size(); ++var1) {
         cC var2;
         if ((var2 = (cC)bP.U.elementAt(var1)).id != 0 && var2.id != $np_knfjIt[1] && var2.b == ap) {
            var0 = var2;
         }
      }

      return var0;
   }

   boolean t() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      aM var1 = aM.f();

      for(int var2 = $np_knfjIt[0]; var2 < var1.b.length; ++var2) {
         aT var3 = var1.b[var2];

         for(int var4 = $np_knfjIt[0]; var4 < B.b.length; ++var4) {
            if (var3 != null && B.b[var4] > 0 && var3.a.L == B.b[var4] && !var3.cg) {
               return (boolean)$np_knfjIt[1];
            }
         }
      }

      return (boolean)$np_knfjIt[0];
   }

   protected void F() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      if (a(aM.f())) {
         if (aM.bW) {
            a((boolean)$np_knfjIt[0]);
            return;
         }
      } else {
         if (aM.f().bf && aM.bY) {
            this.C();
            return;
         }

         if (super.F == cF.W && super.G == cF.Y) {
            if (B.j() <= $np_knfjIt[2]) {
               if (this.t()) {
                  this.as();
                  y.b(200L);
               }

               return;
            }

            if (this.ao == 0) {
               if (B.e(this.S)) {
                  if (c() == null) {
                     bK.a().F(B.a(this.S).eQ);
                     y.b(300L);
                  } else {
                     this.d(ap, this.a(aM.bG, aM.bH, aM.bI));
                  }
               } else {
                  B.m($s_9c6h0V);
                  B.c = null;
               }
            }

            if (this.ao == $np_knfjIt[1]) {
               if (B.e(this.S)) {
                  bK.a().F(B.a(this.S).eQ);
                  y.b(25L);
                  return;
               }

               B.m($s_9c6h0V);
               B.c = null;
               return;
            }
         } else {
            this.a(super.F, super.G, $np_knfjIt[3], $np_knfjIt[3]);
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
      byte[] var7 = new byte[]{84, 92, -81, -122, -58, -87, -49, -58, -66, 103, -33, -18, 72, 81, -64, -102};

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
   private static void $init_KyJbkB() {
      if ($op_SLh4bv != $op_SLh4bv) {
         int var10000 = $op_SLh4bv;
      }

      $s_9c6h0V = $d_V9jJcNoa(new byte[]{-98, 62, 52, -80, 72, -97, -81, 29, -5, 1, 26, -65, 115, 98, 114, -123, 34, -50, -95, 46, 30, -116, 115, 11, -9, -94, -84, -98, 28, -56, 28, -96, 41, 123, 41, -109, -23, 74, -53, 9, -61, -26, 96});
      $s_fwZfkC = $d_V9jJcNoa(new byte[]{19, 3, 101, 108, 72, -111, 32, -92, -81, -66, 67});
      $s_AmhbLn = $d_V9jJcNoa(new byte[]{-46, -114, -23, 31, 104, 39, -48, 90, 56, -67, 58, 40, 81, 121, -100, -46, 65, 25, -60, 12, -88, -10});
   }
}
