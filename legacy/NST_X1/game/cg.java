import javax.microedition.lcdui.Image;

public final class cg extends bZ {
   // $FF: synthetic field
   private static String $s_vi9E3i;
   // $FF: synthetic field
   private static int $op_VDmNbd;
   public cm a;
   // $FF: synthetic field
   private static int[] $np_FxEyFF;
   private int cc;
   private String[] bj;

   public cg() {
      this.cc = $np_FxEyFF[0];
      if (a.h <= $np_FxEyFF[1]) {
         this.cc = $np_FxEyFF[2];
      }

      this.a = new cm();
      this.a.E = this.cc + $np_FxEyFF[2];
      this.a.bR = a.i - cp.ca - $np_FxEyFF[3];
      this.a.a = a.h - $np_FxEyFF[4] * (this.cc + $np_FxEyFF[2]);
      this.a.ca = cp.ca + $np_FxEyFF[4];
      this.a.d = (boolean)$np_FxEyFF[5];
      super.a = this.a.ax;
   }

   static {
      $init_hSdo8c();
      $npi_b4BpIL();
   }

   // $FF: synthetic method
   private static void $npi_b4BpIL() {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      String var0 = $s_vi9E3i;
      int var1 = var0.length() / 4;
      $np_FxEyFF = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_FxEyFF[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void b(String var1, bY var2, int var3) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      try {
         this.a.ah("");
         this.a.aK(var3);
         this.bj = aJ.o.a(var1, a.h - (this.cc << $np_FxEyFF[5]));
         super.b = var2;
         super.a = null;
         if (super.b != null) {
            super.b.cc = a.h / $np_FxEyFF[4] - $np_FxEyFF[9];
            super.b.bS = a.i - $np_FxEyFF[8];
         }

         a.a = this;
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }

   public final void bM() {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      this.a.ik();
      super.bM();
   }

   // $FF: synthetic method
   private static String $d_Y1BNebU2(byte[] var0) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-39, 21, 37, 68, -76, 19, 68, -21, -74, -66, 118, -122, -17, 0, 57, -74};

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

   public final void a(int var1) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      this.a.o(var1);
      super.a(var1);
   }

   // $FF: synthetic method
   private static void $init_hSdo8c() {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      $s_vi9E3i = $d_Y1BNebU2(new byte[]{-99, 110, 42, -3, 54, 22, 10, 66, -120, -18, 74, -48, -114, -112, -100, -102, -112, -66, -38, 5, 4, 70, 90, 116, 9, -34, -102, 46, 54, -14, -84, -54, 61, 12, 106, 53, -42, -74, -80, -92, 56, -114, 5, 112, 56, 112, -44, 58, -19, 30, -19, 101, -90, -26, 55, 57, 113});
   }

   public final void a(aK var1) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      a.a.a(var1, this.cc, a.i - $np_FxEyFF[11] - cp.cc, a.h - (this.cc << $np_FxEyFF[5]), $np_FxEyFF[12], this.bj, (Image)null);
      this.a.at(var1);
      super.a(var1);
   }

   public final void a(String var1, bY var2, int var3) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      try {
         this.a.ah("");
         this.a.aK(var3);
         this.bj = aJ.o.a(var1, a.h - (this.cc << $np_FxEyFF[5]));
         super.aw = new bY(bL.ac, a.a(), $np_FxEyFF[6], (Object)null);
         super.b = var2;
         if (super.aw != null) {
            super.aw.cc = a.h / $np_FxEyFF[4] - $np_FxEyFF[7];
            super.aw.bS = a.i - $np_FxEyFF[8];
         }

         if (super.b != null) {
            super.b.cc = a.h / $np_FxEyFF[4] - $np_FxEyFF[9];
            super.b.bS = a.i - $np_FxEyFF[8];
         }

         if (super.a != null) {
            super.a.cc = a.h / $np_FxEyFF[4] + $np_FxEyFF[10];
            super.a.bS = a.i - $np_FxEyFF[8];
         }

         a.a = this;
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }
}
