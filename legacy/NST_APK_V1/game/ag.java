public final class ag implements cb {
   // $FF: synthetic field
   private static String $s_IMtrWK;
   // $FF: synthetic field
   private static int $op_sSqWdp;
   private static ag a;
   private long ai;
   public bZ b;
   public bZ c;
   public String o;
   public bP a;
   public cn a;
   // $FF: synthetic field
   private static String $s_CcBPYJ;
   // $FF: synthetic field
   private static int[] $np_DpyeFq;
   public bZ a;
   public boolean bb;

   protected ag() {
      this.bb = (boolean)$np_DpyeFq[0];
      this.ai = 0L;
      this.b = new bZ(bM.aR, this, $np_DpyeFq[1], (Object)null, $np_DpyeFq[2], a.i - cq.cc + $np_DpyeFq[2]);
      this.a = new bZ(bM.ar, this, $np_DpyeFq[3], (Object)null, a.h - $np_DpyeFq[4], a.i - cq.cc + $np_DpyeFq[2]);
      this.c = null;
      this.a = new cn();
      this.a.w = $s_CcBPYJ;
      this.a.E = $np_DpyeFq[5];
      this.a.a = cj.a.T() - $np_DpyeFq[6];
      this.a.ca = cq.ca + $np_DpyeFq[7];
      this.a.d = (boolean)$np_DpyeFq[2];
      this.a.aI($np_DpyeFq[8]);
   }

   static {
      $init_MNnOpc();
      $npi_p8Cjp3();
   }

   // $FF: synthetic method
   private static void $init_MNnOpc() {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      $s_CcBPYJ = $d_y1isv3IV(new byte[]{111, -116, 75, -115, -109, 88});
      $s_IMtrWK = $d_y1isv3IV(new byte[]{-62, 116, -22, 49, -116, 125, -74, -83, -128, -79, -49, -76, -92, 91, -58, -76, 18, -92, 26, 30, -68, 45, -127, 13, -48, -127, 31, 67, 84, -117, -41, 39, 98, -44, 74, 57, -110, 19});
   }

   public static ag a() {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      return a == null ? (a = new ag()) : a;
   }

   // $FF: synthetic method
   private static String $d_y1isv3IV(byte[] var0) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{39, 74, -70, -27, -16, 16, 44, -58, -13, 126, 51, 27, -2, -77, 65, 72};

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

   public final void d(aL var1) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      if (this.bb) {
         this.a.at(var1);
      }

   }

   public final void a(int var1, bP var2, String var3) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      this.a.u = bM.ac;
      this.o = var3;
      this.a.m(var1);
      if (!this.a.w().equals("") && a.a == null) {
         this.a = var2;
         this.bb = (boolean)$np_DpyeFq[2];
      }

      this.a.E = var3;
   }

   public final void a(int var1, Object var2) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      switch (var1) {
         case 8000:
            if (this.a != null) {
               long var3;
               if ((var3 = System.currentTimeMillis()) - this.ai < 1000L) {
                  return;
               }

               this.ai = var3;
               this.a.h(this.a.w(), this.o);
               this.a.ah("");
               this.a.u = bM.ac;
               return;
            }
            break;
         case 8001:
            this.a.ii();
            if (this.a.w().equals("")) {
               this.bb = (boolean)$np_DpyeFq[0];
               this.a.fi();
            }
      }

   }

   // $FF: synthetic method
   private static void $npi_p8Cjp3() {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      String var0 = $s_IMtrWK;
      int var1 = var0.length() / 4;
      $np_DpyeFq = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_DpyeFq[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void D(String var1) {
      if ($op_sSqWdp != $op_sSqWdp) {
         int var10000 = $op_sSqWdp;
      }

      this.a.u = bM.ac;
      this.o = var1;
      if (a.a == null) {
         this.bb = (boolean)$np_DpyeFq[2];
         if (a.f) {
            this.a.ih();
         }
      }

      this.a.E = var1;
   }
}
