public final class af implements ca {
   public String o;
   // $FF: synthetic field
   private static String $s_x0c9HE;
   public cm a;
   public bO a;
   private static af a;
   // $FF: synthetic field
   private static int $op_On751Y;
   public bY b;
   // $FF: synthetic field
   private static int[] $np_qIisOq;
   // $FF: synthetic field
   private static String $s_CZFTFB;
   private long aj;
   public bY c;
   public bY a;
   public boolean bd;

   protected af() {
      this.bd = (boolean)$np_qIisOq[0];
      this.aj = 0L;
      this.b = new bY(bL.aR, this, $np_qIisOq[1], (Object)null, $np_qIisOq[2], a.i - cp.cc + $np_qIisOq[2]);
      this.a = new bY(bL.ar, this, $np_qIisOq[3], (Object)null, a.h - $np_qIisOq[4], a.i - cp.cc + $np_qIisOq[2]);
      this.c = null;
      this.a = new cm();
      this.a.w = $s_CZFTFB;
      this.a.E = $np_qIisOq[5];
      this.a.a = ci.a.X() - $np_qIisOq[6];
      this.a.ca = cp.ca + $np_qIisOq[7];
      this.a.d = (boolean)$np_qIisOq[2];
      this.a.aJ($np_qIisOq[8]);
   }

   static {
      $init_WjYd39();
      $npi_QL25cB();
   }

   public final void D(String var1) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      this.a.u = bL.ac;
      this.o = var1;
      if (a.a == null) {
         this.bd = (boolean)$np_qIisOq[2];
         if (a.f) {
            this.a.ig();
         }
      }

      this.a.E = var1;
   }

   public final void d(aK var1) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      if (this.bd) {
         this.a.at(var1);
      }

   }

   // $FF: synthetic method
   private static void $npi_QL25cB() {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      String var0 = $s_x0c9HE;
      int var1 = var0.length() / 4;
      $np_qIisOq = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qIisOq[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_6Qu3qmVM(byte[] var0) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{84, 79, 85, 75, -39, -99, 41, -55, 80, 52, 0, 17, 109, -47, -29, 104};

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

   public static af a() {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      return a == null ? (a = new af()) : a;
   }

   // $FF: synthetic method
   private static void $init_WjYd39() {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      $s_CZFTFB = $d_6Qu3qmVM(new byte[]{-4, -70, -29, -56, -109, 88});
      $s_x0c9HE = $d_6Qu3qmVM(new byte[]{31, 66, 0, 60, -123, -11, -41, -117, 41, 20, -74, -55, 56, -101, 41, 7, -49, -110, -16, 39, -75, -91, -26, 43, 121, 36, 102, 58, -56, 75, -8, -108, -65, -30, -96, -28, -110, 19});
   }

   public final void a(int var1, bO var2, String var3) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      this.a.u = bL.ac;
      this.o = var3;
      this.a.o(var1);
      if (!this.a.w().equals("") && a.a == null) {
         this.a = var2;
         this.bd = (boolean)$np_qIisOq[2];
      }

      this.a.E = var3;
   }

   public final void a(int var1, Object var2) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      switch (var1) {
         case 8000:
            if (this.a != null) {
               long var3;
               if ((var3 = System.currentTimeMillis()) - this.aj < 1000L) {
                  return;
               }

               this.aj = var3;
               this.a.h(this.a.w(), this.o);
               this.a.ah("");
               this.a.u = bL.ac;
               return;
            }
            break;
         case 8001:
            this.a.ih();
            if (this.a.w().equals("")) {
               this.bd = (boolean)$np_qIisOq[0];
               this.a.fh();
            }
      }

   }
}
