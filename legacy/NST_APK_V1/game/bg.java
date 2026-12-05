public final class bg {
   // $FF: synthetic field
   private static int $op_xTo7hO;
   // $FF: synthetic field
   private static int[] $np_IqfmLR;
   public short g;
   public int bR;
   public String a;
   public aM i;
   public int bS;
   public boolean d;
   public int E;
   // $FF: synthetic field
   private static String $s_BfLbOe;

   public bg(byte var1, int var2, String var3, int var4) {
      switch (var1) {
         case 0:
            this.g = (short)$np_IqfmLR[0];
            break;
         case 1:
            this.g = (short)$np_IqfmLR[1];
            break;
         case 2:
            this.g = (short)$np_IqfmLR[2];
            break;
         case 3:
            this.g = (short)$np_IqfmLR[3];
            break;
         case 4:
            this.g = (short)$np_IqfmLR[4];
            break;
         case 5:
            this.g = (short)$np_IqfmLR[5];
            break;
         case 6:
            this.g = (short)$np_IqfmLR[6];
      }

      this.a = var3;
      this.bR = var2;
      this.bS = var4;
   }

   public bg(int var1, byte var2, String var3, boolean var4) {
      this.E = var1;
      this.d = var4;
      switch (var2) {
         case 0:
            this.g = (short)$np_IqfmLR[0];
            break;
         case 1:
            this.g = (short)$np_IqfmLR[1];
            break;
         case 2:
            this.g = (short)$np_IqfmLR[2];
            break;
         case 3:
            this.g = (short)$np_IqfmLR[3];
            break;
         case 4:
            this.g = (short)$np_IqfmLR[4];
            break;
         case 5:
            this.g = (short)$np_IqfmLR[5];
            break;
         case 6:
            this.g = (short)$np_IqfmLR[6];
      }

      this.a = var3;
      if (var1 == aM.f().cq) {
         this.i = aM.f();
      } else {
         this.i = bP.a(var1);
      }
   }

   static {
      $init_ckkv1d();
      $npi_wB99sI();
   }

   public static void cG() {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      for(int var0 = $np_IqfmLR[7]; var0 < bP.L.size(); ++var0) {
         bg var1;
         if ((var1 = (bg)bP.L.elementAt(var0)).E != aM.f().cq) {
            var1.i = bP.a(var1.E);
         }
      }

   }

   public static void z(int var0) {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      for(int var1 = $np_IqfmLR[7]; var1 < bP.L.size(); ++var1) {
         bg var2;
         if ((var2 = (bg)bP.L.elementAt(var1)).E == var0) {
            var2.i = null;
            return;
         }
      }

   }

   // $FF: synthetic method
   private static void $init_ckkv1d() {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      $s_BfLbOe = $d_LP976isE(new byte[]{-62, 122, 27, -64, 73, -84, 62, -84, 67, 57, 0, -127, -120, 19, -12, -42, 18, -88, 43, -47, -14, -4, 108, 26, -50, -81, -48, 83, -66, -3, 99, -122, 102, 101, -91, 98, 34, 12, 102, -41});
   }

   // $FF: synthetic method
   private static void $npi_wB99sI() {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      String var0 = $s_BfLbOe;
      int var1 = var0.length() / 4;
      $np_IqfmLR = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_IqfmLR[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_LP976isE(byte[] var0) {
      if ($op_xTo7hO != $op_xTo7hO) {
         int var10000 = $op_xTo7hO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-86, -80, -81, 104, -30, -80, 93, 17, -51, 69, -57, -92, 1, 45, 85, 20};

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
