import javax.microedition.lcdui.Image;

public final class cg extends ca implements cb {
   private int bT;
   private int bZ;
   private int bS;
   public cn h;
   // $FF: synthetic field
   private static String $s_OAKkCr;
   // $FF: synthetic field
   private static int[] $np_FxEyFF;
   private String[] m;
   private int bU;
   // $FF: synthetic field
   private static int $op_VDmNbd;
   public cn a;

   public cg() {
      new bZ("", $np_FxEyFF[0], (Object)null);
      this.a = new cn();
      this.h = new cn();
   }

   static {
      $init_hSdo8c();
      $npi_b4BpIL();
   }

   // $FF: synthetic method
   private static String $d_Y1BNebU2(byte[] var0) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{46, 115, 121, 118, 83, -11, 104, 8, -7, -20, 124, 115, -20, -51, -10, 31};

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

   public final void i(String var1, String var2) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      this.bZ = aK.o.c(var1) > aK.o.c(var2) ? aK.o.c(var1) : aK.o.c(var2);
      this.bS = $np_FxEyFF[1];
      this.bT = $np_FxEyFF[2];
      if (a.h <= $np_FxEyFF[3]) {
         this.bS = $np_FxEyFF[4];
      }

      this.a.E = this.bS + this.bZ + $np_FxEyFF[4];
      this.a.bR = a.i - $np_FxEyFF[5] * cq.ca - $np_FxEyFF[6];
      this.a.a = a.h - $np_FxEyFF[5] * this.bS - this.bZ - $np_FxEyFF[7];
      this.a.ca = cq.ca + $np_FxEyFF[5];
      this.a.d = (boolean)$np_FxEyFF[8];
      this.a.z = var1;
      this.h.E = this.bS + this.bZ + $np_FxEyFF[4];
      this.h.bR = a.i - cq.ca - $np_FxEyFF[9];
      this.h.a = a.h - $np_FxEyFF[5] * this.bS - this.bZ - $np_FxEyFF[7];
      this.h.ca = cq.ca + $np_FxEyFF[5];
      this.h.z = var2;
      super.a = this.a.ax;
   }

   public final void a(aL var1) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      a.a.a(var1, this.bS, a.i - $np_FxEyFF[11] - cq.cc - this.bU * $np_FxEyFF[12], a.h - (this.bS << $np_FxEyFF[8]), $np_FxEyFF[13] + this.bU * $np_FxEyFF[12], this.m, (Image)null);
      aK.o.a(var1, this.a.z + ": ", this.a.E - this.bZ - $np_FxEyFF[14], this.a.bR + $np_FxEyFF[14], $np_FxEyFF[2]);
      this.a.at(var1);
      var1.g($np_FxEyFF[2], $np_FxEyFF[2], a.h, a.i);
      aK.o.a(var1, this.h.z + ": ", this.h.E - this.bZ - $np_FxEyFF[14], this.h.bR + $np_FxEyFF[14], $np_FxEyFF[2]);
      this.h.at(var1);
      super.a(var1);
   }

   public final void a(int var1) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      if (this.bT == 0) {
         this.a.m(var1);
      } else {
         this.h.m(var1);
      }

      super.a(var1);
   }

   public final void a(int var1, Object var2) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

   }

   public final void a(String var1, bZ var2, bZ var3, int var4, int var5) {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      this.a.ah("");
      this.a.aJ(var4);
      this.h.ah("");
      this.h.aJ(var5);
      this.m = aK.o.a(var1, a.h - this.bS * $np_FxEyFF[10]);
      cu var6 = aK.o.a(var1, a.h - this.bS * $np_FxEyFF[10]);
      this.bU = var6.size();
      super.aw = var2;
      super.b = var3;
      a.a = this;
   }

   // $FF: synthetic method
   private static void $npi_b4BpIL() {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      String var0 = $s_OAKkCr;
      int var1 = var0.length() / 4;
      $np_FxEyFF = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_FxEyFF[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void bN() {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      if (a.a[$np_FxEyFF[5]]) {
         this.bT = $np_FxEyFF[2];
      }

      if (a.a[$np_FxEyFF[15]]) {
         this.bT = $np_FxEyFF[8];
      }

      if (this.bT == 0) {
         this.a.d = (boolean)$np_FxEyFF[8];
         this.h.d = (boolean)$np_FxEyFF[2];
         super.a = this.a.ax;
         this.a.il();
      } else {
         this.a.d = (boolean)$np_FxEyFF[2];
         this.h.d = (boolean)$np_FxEyFF[8];
         super.a = this.h.ax;
         this.h.il();
      }

      if (a.f && a.n && a.m) {
         if (a.b(this.a.E, this.a.bR, this.a.a, this.a.ca)) {
            this.bT = $np_FxEyFF[2];
         }

         if (a.b(this.h.E, this.h.bR, this.h.a, this.h.ca)) {
            this.bT = $np_FxEyFF[8];
         }
      }

      if (super.aw != null) {
         super.aw.cc = a.h / $np_FxEyFF[5] - $np_FxEyFF[16];
         super.aw.bS = a.i - $np_FxEyFF[17];
      }

      if (super.b != null) {
         super.b.cc = a.h / $np_FxEyFF[5] - $np_FxEyFF[18];
         super.b.bS = a.i - $np_FxEyFF[17];
      }

      if (super.a != null) {
         super.a.cc = a.h / $np_FxEyFF[5] + $np_FxEyFF[19];
         super.a.bS = a.i - $np_FxEyFF[17];
      }

      super.bN();
   }

   // $FF: synthetic method
   private static void $init_hSdo8c() {
      if ($op_VDmNbd != $op_VDmNbd) {
         int var10000 = $op_VDmNbd;
      }

      $s_OAKkCr = $d_Y1BNebU2(new byte[]{88, 2, 21, -25, -48, -36, -21, 0, 58, -32, 18, -46, 120, -110, -75, 48, 86, -126, -32, 120, 72, -122, -69, 112, -78, -46, -62, 2, -120, 112, -123, 96, -8, 86, -80, 72, -104, 127, 75, -96, -126, 123, -78, 114, -40, 111, 85, -112, 40, -55, -128, 24, -24, -37, 27, -112, 82, -96, 98, -94, -24, 61, 37, -64, 24, 74, 80, -24, 56, 94, 75, -64, 34, 32, -72, -110, 56, -46, 26, -16, 72, 18, -120, -114, 53});
   }
}
