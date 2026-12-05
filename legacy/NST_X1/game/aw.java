public final class aw extends an {
   private int bU;
   // $FF: synthetic field
   private static String $s_J9Cela;
   private int bS;
   // $FF: synthetic field
   private static int $op_bxkvRA;
   private aL b;
   private long ap;
   private short d;
   // $FF: synthetic field
   private static int[] $np_KnMWSC;
   private ap b;
   private int cc;
   private int bT;

   public aw() {
      this.bU = $np_KnMWSC[0];
      this.d = (short)$np_KnMWSC[1];
      this.ap = 0L;
   }

   static {
      $init_dliREf();
      $npi_z2TEdW();
   }

   public static void a(int var0, aL var1, int var2) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      aw var3;
      (var3 = new aw()).b = bO.a[var0];
      var3.b = var1;
      var3.d = (short)var2;
      an.j.addElement(var3);
   }

   // $FF: synthetic method
   private static String $d_MiTe1imt(byte[] var0) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-93, 28, 29, -114, 57, -24, 90, -28, -51, -102, 112, 107, -111, 119, -118, 96};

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

   public final void a(aK var1) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      if (this.b != null) {
         this.bS = this.b.ck;
         this.bT = this.b.cl;
      }

      int var2 = this.bS + this.b.a[this.cc].E * this.bU;
      int var3 = this.bT + this.b.a[this.cc].bR;
      if (a.b(var2, var3)) {
         aI.a(var1, this.b.a[this.cc].a, var2, var3, this.bU == $np_KnMWSC[0] ? $np_KnMWSC[1] : $np_KnMWSC[3], $np_KnMWSC[4]);
      }

   }

   public static void b(int var0, aL var1, int var2) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      aw var3;
      (var3 = new aw()).b = bO.a[var0];
      var3.b = var1;
      var3.ap = System.currentTimeMillis() + (long)(var2 * $np_KnMWSC[2]);
      an.j.addElement(var3);
   }

   public static void c(int var0, int var1, int var2, int var3) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      aw var4;
      (var4 = new aw()).b = bO.a[var0];
      var4.bS = var1;
      var4.bT = var2;
      var4.d = (short)var3;
      an.j.addElement(var4);
   }

   // $FF: synthetic method
   private static void $npi_z2TEdW() {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      String var0 = $s_J9Cela;
      int var1 = var0.length() / 4;
      $np_KnMWSC = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_KnMWSC[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void bM() {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      if (this.ap != 0L) {
         this.cc += $np_KnMWSC[0];
         if (this.cc >= this.b.a.length) {
            this.cc = $np_KnMWSC[1];
         }

         if (System.currentTimeMillis() - this.ap > 0L) {
            if (this.b.E == $np_KnMWSC[5]) {
               a.d = (boolean)$np_KnMWSC[1];
            }

            an.j.removeElement(this);
         }
      } else {
         this.cc += $np_KnMWSC[0];
         if (this.cc >= this.b.a.length) {
            this.d = (short)(this.d - $np_KnMWSC[0]);
            if (this.d <= 0) {
               if (this.b.E == $np_KnMWSC[5]) {
                  a.d = (boolean)$np_KnMWSC[1];
               }

               an.j.removeElement(this);
            } else {
               this.cc = $np_KnMWSC[1];
            }
         }
      }

      if (a.f % $np_KnMWSC[6] == 0 && this.b != null && this.b != aL.f() && !bO.Q.contains(this.b)) {
         an.j.removeElement(this);
      }

   }

   public static void a(int var0, int var1, int var2, int var3, byte var4) {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      aw var5;
      (var5 = new aw()).b = bO.a[var0];
      var5.bS = var1;
      var5.bT = var2;
      var5.d = (short)var3;
      var5.bU = var4;
      an.j.addElement(var5);
   }

   // $FF: synthetic method
   private static void $init_dliREf() {
      if ($op_bxkvRA != $op_bxkvRA) {
         int var10000 = $op_bxkvRA;
      }

      $s_J9Cela = $d_MiTe1imt(new byte[]{45, 97, 27, 101, 109, -13, 99, -122, -50, -14, 107, 2, 65, 84, -44, 50, -5, -79, -21, -76, 88, -93, 51, -10, 22, -62, -72, -105, 20, -59, 47});
   }
}
