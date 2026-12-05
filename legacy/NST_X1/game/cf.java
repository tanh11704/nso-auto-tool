import javax.microedition.lcdui.Image;

public final class cf extends bZ implements ca {
   private int bS;
   public cm h;
   public cm a;
   private String[] n;
   private int bU;
   // $FF: synthetic field
   private static int $op_hjAxWB;
   private int bT;
   // $FF: synthetic field
   private static String $s_f9VMwr;
   private int bZ;
   // $FF: synthetic field
   private static int[] $np_uRjIbd;

   public cf() {
      new bY("", $np_uRjIbd[0], (Object)null);
      this.a = new cm();
      this.h = new cm();
   }

   static {
      $init_LIiHBv();
      $npi_2KSLts();
   }

   public final void i(String var1, String var2) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      this.bZ = aJ.o.b(var1) > aJ.o.b(var2) ? aJ.o.b(var1) : aJ.o.b(var2);
      this.bS = $np_uRjIbd[1];
      this.bT = $np_uRjIbd[2];
      if (a.h <= $np_uRjIbd[3]) {
         this.bS = $np_uRjIbd[4];
      }

      this.a.E = this.bS + this.bZ + $np_uRjIbd[4];
      this.a.bR = a.i - $np_uRjIbd[5] * cp.ca - $np_uRjIbd[6];
      this.a.a = a.h - $np_uRjIbd[5] * this.bS - this.bZ - $np_uRjIbd[7];
      this.a.ca = cp.ca + $np_uRjIbd[5];
      this.a.d = (boolean)$np_uRjIbd[8];
      this.a.z = var1;
      this.h.E = this.bS + this.bZ + $np_uRjIbd[4];
      this.h.bR = a.i - cp.ca - $np_uRjIbd[9];
      this.h.a = a.h - $np_uRjIbd[5] * this.bS - this.bZ - $np_uRjIbd[7];
      this.h.ca = cp.ca + $np_uRjIbd[5];
      this.h.z = var2;
      super.a = this.a.ax;
   }

   public final void bM() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      if (a.a[$np_uRjIbd[5]]) {
         this.bT = $np_uRjIbd[2];
      }

      if (a.a[$np_uRjIbd[15]]) {
         this.bT = $np_uRjIbd[8];
      }

      if (this.bT == 0) {
         this.a.d = (boolean)$np_uRjIbd[8];
         this.h.d = (boolean)$np_uRjIbd[2];
         super.a = this.a.ax;
         this.a.ik();
      } else {
         this.a.d = (boolean)$np_uRjIbd[2];
         this.h.d = (boolean)$np_uRjIbd[8];
         super.a = this.h.ax;
         this.h.ik();
      }

      if (a.f && a.n && a.m) {
         if (a.b(this.a.E, this.a.bR, this.a.a, this.a.ca)) {
            this.bT = $np_uRjIbd[2];
         }

         if (a.b(this.h.E, this.h.bR, this.h.a, this.h.ca)) {
            this.bT = $np_uRjIbd[8];
         }
      }

      if (super.aw != null) {
         super.aw.cc = a.h / $np_uRjIbd[5] - $np_uRjIbd[16];
         super.aw.bS = a.i - $np_uRjIbd[17];
      }

      if (super.b != null) {
         super.b.cc = a.h / $np_uRjIbd[5] - $np_uRjIbd[18];
         super.b.bS = a.i - $np_uRjIbd[17];
      }

      if (super.a != null) {
         super.a.cc = a.h / $np_uRjIbd[5] + $np_uRjIbd[19];
         super.a.bS = a.i - $np_uRjIbd[17];
      }

      super.bM();
   }

   public final void a(aK var1) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      a.a.a(var1, this.bS, a.i - $np_uRjIbd[11] - cp.cc - this.bU * $np_uRjIbd[12], a.h - (this.bS << $np_uRjIbd[8]), $np_uRjIbd[13] + this.bU * $np_uRjIbd[12], this.n, (Image)null);
      aJ.o.a(var1, this.a.z + ": ", this.a.E - this.bZ - $np_uRjIbd[14], this.a.bR + $np_uRjIbd[14], $np_uRjIbd[2]);
      this.a.at(var1);
      var1.g($np_uRjIbd[2], $np_uRjIbd[2], a.h, a.i);
      aJ.o.a(var1, this.h.z + ": ", this.h.E - this.bZ - $np_uRjIbd[14], this.h.bR + $np_uRjIbd[14], $np_uRjIbd[2]);
      this.h.at(var1);
      super.a(var1);
   }

   public final void a(String var1, bY var2, bY var3, int var4, int var5) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      this.a.ah("");
      this.a.aK(var4);
      this.h.ah("");
      this.h.aK(var5);
      this.n = aJ.o.a(var1, a.h - this.bS * $np_uRjIbd[10]);
      ct var6 = aJ.o.a(var1, a.h - this.bS * $np_uRjIbd[10]);
      this.bU = var6.size();
      super.aw = var2;
      super.b = var3;
      a.a = this;
   }

   public final void a(int var1, Object var2) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

   }

   // $FF: synthetic method
   private static void $npi_2KSLts() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      String var0 = $s_f9VMwr;
      int var1 = var0.length() / 4;
      $np_uRjIbd = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_uRjIbd[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_elq4OIGy(byte[] var0) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-104, -38, 106, 9, 3, -115, -12, -121, 40, 75, -62, -15, 0, 32, -61, -89};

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
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      if (this.bT == 0) {
         this.a.o(var1);
      } else {
         this.h.o(var1);
      }

      super.a(var1);
   }

   // $FF: synthetic method
   private static void $init_LIiHBv() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      $s_f9VMwr = $d_elq4OIGy(new byte[]{-111, 21, -83, -61, 56, 56, -102, -33, -55, 84, 11, -26, 27, 74, -8, 100, -125, -107, 90, -42, -96, 114, -54, -81, -31, 98, -37, 54, -21, -24, -56, 52, 49, -127, 10, -26, 112, -101, 58, 127, -47, 9, -85, 70, -69, -87, 24, -60, -31, -112, 58, -74, 0, -33, 106, 79, 1, 20, 123, -106, -117, -1, 104, -108, -47, 109, -22, 70, -48, 58, 58, 31, 113, -108, 85, -90, 91, 10, -99, -92, -127, 5, 50, -114, 53});
   }
}
