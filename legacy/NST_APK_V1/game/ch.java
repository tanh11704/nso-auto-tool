import javax.microedition.lcdui.Image;

public final class ch extends ca {
   // $FF: synthetic field
   private static int $op_ZwKVpO;
   // $FF: synthetic field
   private static int[] $np_mZuYUl;
   private int cc;
   // $FF: synthetic field
   private static String $s_0Nt9Ve;
   private String[] bi;
   public cn a;

   public ch() {
      this.cc = $np_mZuYUl[0];
      if (a.h <= $np_mZuYUl[1]) {
         this.cc = $np_mZuYUl[2];
      }

      this.a = new cn();
      this.a.E = this.cc + $np_mZuYUl[2];
      this.a.bR = a.i - cq.ca - $np_mZuYUl[3];
      this.a.a = a.h - $np_mZuYUl[4] * (this.cc + $np_mZuYUl[2]);
      this.a.ca = cq.ca + $np_mZuYUl[4];
      this.a.d = (boolean)$np_mZuYUl[5];
      super.a = this.a.ax;
   }

   static {
      $init_msFXUl();
      $npi_OUMP7V();
   }

   public final void b(String var1, bZ var2, int var3) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      try {
         this.a.ah("");
         this.a.aJ(var3);
         this.bi = aK.o.a(var1, a.h - (this.cc << $np_mZuYUl[5]));
         super.b = var2;
         super.a = null;
         if (super.b != null) {
            super.b.cc = a.h / $np_mZuYUl[4] - $np_mZuYUl[9];
            super.b.bS = a.i - $np_mZuYUl[8];
         }

         a.a = this;
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }

   public final void a(int var1) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      this.a.m(var1);
      super.a(var1);
   }

   // $FF: synthetic method
   private static void $npi_OUMP7V() {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      String var0 = $s_0Nt9Ve;
      int var1 = var0.length() / 4;
      $np_mZuYUl = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_mZuYUl[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_msFXUl() {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      $s_0Nt9Ve = $d_nQLTry5S(new byte[]{-128, 117, -128, 112, -36, 44, -42, 42, 64, -88, -67, -8, -89, 27, -15, 41, -123, -91, 112, 120, -22, 124, -122, 24, 65, -104, 109, 10, 31, 57, -63, 121, 32, 23, -128, 72, 60, -116, 12, -56, 112, -56, -32, 88, 13, -5, 121, -119, -16, 5, 67, 24, 76, -36, 99, 57, 113});
   }

   public final void a(String var1, bZ var2, int var3) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      try {
         this.a.ah("");
         this.a.aJ(var3);
         this.bi = aK.o.a(var1, a.h - (this.cc << $np_mZuYUl[5]));
         super.aw = new bZ(bM.ac, a.a(), $np_mZuYUl[6], (Object)null);
         super.b = var2;
         if (super.aw != null) {
            super.aw.cc = a.h / $np_mZuYUl[4] - $np_mZuYUl[7];
            super.aw.bS = a.i - $np_mZuYUl[8];
         }

         if (super.b != null) {
            super.b.cc = a.h / $np_mZuYUl[4] - $np_mZuYUl[9];
            super.b.bS = a.i - $np_mZuYUl[8];
         }

         if (super.a != null) {
            super.a.cc = a.h / $np_mZuYUl[4] + $np_mZuYUl[10];
            super.a.bS = a.i - $np_mZuYUl[8];
         }

         a.a = this;
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }

   public final void a(aL var1) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      a.a.a(var1, this.cc, a.i - $np_mZuYUl[11] - cq.cc, a.h - (this.cc << $np_mZuYUl[5]), $np_mZuYUl[12], this.bi, (Image)null);
      this.a.at(var1);
      super.a(var1);
   }

   public final void bN() {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      this.a.il();
      super.bN();
   }

   // $FF: synthetic method
   private static String $d_nQLTry5S(byte[] var0) {
      if ($op_ZwKVpO != $op_ZwKVpO) {
         int var10000 = $op_ZwKVpO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{127, -107, 15, -1, -13, 93, 48, -64, 112, -46, -19, 8, -15, -88, 26, 27};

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
