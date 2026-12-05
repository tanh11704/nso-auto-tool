public final class ad extends an implements ca {
   private int bU;
   private int bV;
   private aL a;
   private int bS;
   // $FF: synthetic field
   private static int[] $np_SpX7kH;
   private int bX;
   private int bY;
   // $FF: synthetic field
   private static String $s_MM3zCO;
   public bY a;
   private int bW;
   private String[] i;
   private int bT;
   // $FF: synthetic field
   private static int $op_haZ4V8;
   public static ad a;
   private String[] j;

   public ad() {
      this.bS = $np_SpX7kH[0];
   }

   static {
      $init_vUb7Od();
      $npi_6WhhaJ();
   }

   // $FF: synthetic method
   private static void $init_vUb7Od() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      $s_MM3zCO = $d_mkyUkdsJ(new byte[]{-95, -123, -83, 44, 75, -82, 47, 64, 46, -87, 97, -50, 42, -102, 8, 46, -39, 85, 93, -79, 59, -2, 127, 48, 116, -103, -79, 31, -102, 74, 59, 65, 79, -91, 13, 96, -85, 23, -113, 39, -15, 12, -126, -96, 77, 122, -21, -79, -33, -11, 61, 48, -54, 94, -33, -48, -110, 57, 17, -80, 120, -103, -101, -31, -31, -62, -19, -64, 11, 125, -17, -128, -18, 109, -57, -84});
   }

   public static ad a(String var0, int var1, aL var2) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      ad var3 = new ad();
      if (var0.length() < $np_SpX7kH[5]) {
         var3.bS = $np_SpX7kH[6];
      }

      if (a.h == $np_SpX7kH[7]) {
         var3.bS = $np_SpX7kH[7];
      }

      var3.i = aJ.l.a(var0, var3.bS - $np_SpX7kH[5]);
      var3.bT = var1;
      var3.a = var2;
      var3.bV = var2.ck;
      var3.bW = var2.cl;
      var2.a = var3;
      var3.bU = $np_SpX7kH[8];
      an.j.addElement(var3);
      return var3;
   }

   public final void bM() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      if (this.a != null) {
         this.bV = this.a.ck;
         this.bW = this.a.cl;
         this.bX = this.a.l + $np_SpX7kH[5];
      }

      if (this.bT > 0) {
         this.bT -= $np_SpX7kH[2];
      }

      if (this.bU > $np_SpX7kH[2]) {
         this.bU -= $np_SpX7kH[2];
      }

      if (this.a != null && this.a.a != null && this.a.a != this || this.a != null && this.a.a == null || this.bT == 0) {
         an.l.removeElement(this);
         an.j.removeElement(this);
      }

   }

   public final void a(aK var1) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      int var2 = this.bV;
      int var3 = this.bW;
      var1.v($np_SpX7kH[9]);
      var1.b(var2 - this.bS / $np_SpX7kH[10] - $np_SpX7kH[2], var3 - this.bX - $np_SpX7kH[11] + this.bU - this.i.length * $np_SpX7kH[12] - $np_SpX7kH[5], this.bS + $np_SpX7kH[10], (this.i.length + $np_SpX7kH[2]) * $np_SpX7kH[12] + $np_SpX7kH[2], $np_SpX7kH[12], $np_SpX7kH[12]);
      var1.v($np_SpX7kH[1]);
      var1.a(var2 - this.bS / $np_SpX7kH[10] - $np_SpX7kH[2], var3 - this.bX - $np_SpX7kH[11] + this.bU - this.i.length * $np_SpX7kH[12] - $np_SpX7kH[5], this.bS + $np_SpX7kH[2], (this.i.length + $np_SpX7kH[2]) * $np_SpX7kH[12], $np_SpX7kH[12], $np_SpX7kH[12]);
      aI.a(var1, $np_SpX7kH[13], var2 - $np_SpX7kH[14], var3 - this.bX - $np_SpX7kH[11] + this.bU + $np_SpX7kH[10], $np_SpX7kH[1], $np_SpX7kH[15]);

      for(int var4 = $np_SpX7kH[1]; var4 < this.i.length; ++var4) {
         aJ.g.a(var1, this.i[var4], var2, var3 - this.bX - $np_SpX7kH[11] + this.bU + var4 * $np_SpX7kH[12] - this.i.length * $np_SpX7kH[12] - $np_SpX7kH[16], $np_SpX7kH[10]);
      }

   }

   // $FF: synthetic method
   private static String $d_mkyUkdsJ(byte[] var0) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{70, -54, 125, -25, -127, -119, 102, -102, 64, -95, 66, 6, 44, 7, 52, -2};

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

   public static void a(String var0, int var1, aL var2) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      String[] var3;
      if ((var3 = cv.a(var0, "\n", $np_SpX7kH[1])).length == $np_SpX7kH[2]) {
         a(var3[$np_SpX7kH[1]], $np_SpX7kH[3], var2);
      } else {
         (a = a(var3[$np_SpX7kH[1]], $np_SpX7kH[3], var2)).bY = $np_SpX7kH[1];
         a.j = var3;
         a.a = new bY(bL.aw, a, $np_SpX7kH[4], (Object)null);
      }
   }

   public final void a(int var1, Object var2) {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      if (var1 == $np_SpX7kH[4]) {
         int var3 = a.bY;
         ++var3;
         if (var3 >= a.j.length) {
            a.a.a = null;
            a = null;
            return;
         }

         ad var4;
         (var4 = a(a.j[var3], a.bT, a.a)).bY = var3;
         var4.j = a.j;
         var4.a = a.a;
         a = var4;
      }

   }

   // $FF: synthetic method
   private static void $npi_6WhhaJ() {
      if ($op_haZ4V8 != $op_haZ4V8) {
         int var10000 = $op_haZ4V8;
      }

      String var0 = $s_MM3zCO;
      int var1 = var0.length() / 4;
      $np_SpX7kH = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_SpX7kH[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
