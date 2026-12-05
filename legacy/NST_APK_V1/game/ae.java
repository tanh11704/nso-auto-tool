public final class ae extends ao implements cb {
   // $FF: synthetic field
   private static int[] $np_badAI6;
   private int bX;
   private int bY;
   // $FF: synthetic field
   private static int $op_zeKZid;
   private int bT;
   private String[] i;
   private int bU;
   // $FF: synthetic field
   private static String $s_b4hfpZ;
   private int bS;
   private int bW;
   public bZ a;
   public static ae a;
   private aM a;
   private int bV;
   private String[] h;

   public ae() {
      this.bS = $np_badAI6[0];
   }

   static {
      $init_4htDef();
      $npi_ijgWH5();
   }

   public static void a(String var0, int var1, aM var2) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      String[] var3;
      if ((var3 = cw.a(var0, "\n", $np_badAI6[1])).length == $np_badAI6[2]) {
         a(var3[$np_badAI6[1]], $np_badAI6[3], var2);
      } else {
         (a = a(var3[$np_badAI6[1]], $np_badAI6[3], var2)).bY = $np_badAI6[1];
         a.i = var3;
         a.a = new bZ(bM.aw, a, $np_badAI6[4], (Object)null);
      }
   }

   // $FF: synthetic method
   private static void $npi_ijgWH5() {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      String var0 = $s_b4hfpZ;
      int var1 = var0.length() / 4;
      $np_badAI6 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_badAI6[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static ae a(String var0, int var1, aM var2) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      ae var3 = new ae();
      if (var0.length() < $np_badAI6[5]) {
         var3.bS = $np_badAI6[6];
      }

      if (a.h == $np_badAI6[7]) {
         var3.bS = $np_badAI6[7];
      }

      var3.h = aK.l.a(var0, var3.bS - $np_badAI6[5]);
      var3.bT = var1;
      var3.a = var2;
      var3.bV = var2.ck;
      var3.bW = var2.cl;
      var2.a = var3;
      var3.bU = $np_badAI6[8];
      ao.k.addElement(var3);
      return var3;
   }

   // $FF: synthetic method
   private static String $d_TL0szeWi(byte[] var0) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{50, -76, 65, 126, 99, -32, 84, 15, 34, -85, -77, 121, -52, 24, 102, 32};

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

   public final void bN() {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      if (this.a != null) {
         this.bV = this.a.ck;
         this.bW = this.a.cl;
         this.bX = this.a.l + $np_badAI6[5];
      }

      if (this.bT > 0) {
         this.bT -= $np_badAI6[2];
      }

      if (this.bU > $np_badAI6[2]) {
         this.bU -= $np_badAI6[2];
      }

      if (this.a != null && this.a.a != null && this.a.a != this || this.a != null && this.a.a == null || this.bT == 0) {
         ao.m.removeElement(this);
         ao.k.removeElement(this);
      }

   }

   public final void a(int var1, Object var2) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      if (var1 == $np_badAI6[4]) {
         int var3 = a.bY;
         ++var3;
         if (var3 >= a.i.length) {
            a.a.a = null;
            a = null;
            return;
         }

         ae var4;
         (var4 = a(a.i[var3], a.bT, a.a)).bY = var3;
         var4.i = a.i;
         var4.a = a.a;
         a = var4;
      }

   }

   public final void a(aL var1) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      int var2 = this.bV;
      int var3 = this.bW;
      var1.u($np_badAI6[9]);
      var1.b(var2 - this.bS / $np_badAI6[10] - $np_badAI6[2], var3 - this.bX - $np_badAI6[11] + this.bU - this.h.length * $np_badAI6[12] - $np_badAI6[5], this.bS + $np_badAI6[10], (this.h.length + $np_badAI6[2]) * $np_badAI6[12] + $np_badAI6[2], $np_badAI6[12], $np_badAI6[12]);
      var1.u($np_badAI6[1]);
      var1.a(var2 - this.bS / $np_badAI6[10] - $np_badAI6[2], var3 - this.bX - $np_badAI6[11] + this.bU - this.h.length * $np_badAI6[12] - $np_badAI6[5], this.bS + $np_badAI6[2], (this.h.length + $np_badAI6[2]) * $np_badAI6[12], $np_badAI6[12], $np_badAI6[12]);
      aJ.a(var1, $np_badAI6[13], var2 - $np_badAI6[14], var3 - this.bX - $np_badAI6[11] + this.bU + $np_badAI6[10], $np_badAI6[1], $np_badAI6[15]);

      for(int var4 = $np_badAI6[1]; var4 < this.h.length; ++var4) {
         aK.g.a(var1, this.h[var4], var2, var3 - this.bX - $np_badAI6[11] + this.bU + var4 * $np_badAI6[12] - this.h.length * $np_badAI6[12] - $np_badAI6[16], $np_badAI6[10]);
      }

   }

   // $FF: synthetic method
   private static void $init_4htDef() {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      $s_b4hfpZ = $d_TL0szeWi(new byte[]{76, 10, -17, -25, 119, -11, 2, 55, 51, -97, -102, -57, 95, -41, 63, -20, 116, -38, 31, 72, -121, -91, 82, 71, 109, -81, 74, 20, 111, 7, 0, 127, 42, 42, 79, -101, -105, 82, -94, 74, -112, 58, -5, 33, -72, 55, -48, -113, 58, 122, 127, -53, -10, 5, -14, -89, -113, 15, -22, -79, -115, -70, -96, -33, 12, 73, -81, 59, 55, 36, -62, -9, -13, 91, -57, -84});
   }
}
