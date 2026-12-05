import javax.microedition.lcdui.Image;

public final class bZ {
   public Object h;
   public String[] bi;
   public int bS;
   public int cc;
   // $FF: synthetic field
   private static int $op_yXHvL2;
   // $FF: synthetic field
   private static String $s_3Plebn;
   public cb a;
   public Image R;
   public String u;
   // $FF: synthetic field
   private static int[] $np_cMFwVt;
   public int ca;
   public int bU;
   public int bT;
   public boolean j;

   public bZ(String var1, cb var2, int var3, Object var4, int var5, int var6) {
      this.cc = $np_cMFwVt[0];
      this.bS = $np_cMFwVt[0];
      this.bT = cq.cb;
      this.bU = cq.cc;
      this.j = (boolean)$np_cMFwVt[0];
      this.u = var1;
      this.ca = var3;
      this.a = var2;
      this.h = var4;
      this.cc = var5;
      this.bS = var6;
      this.bT = cq.cb;
      this.bU = cq.cc;
   }

   public bZ(String var1, cb var2, int var3, Object var4) {
      this.cc = $np_cMFwVt[0];
      this.bS = $np_cMFwVt[0];
      this.bT = cq.cb;
      this.bU = cq.cc;
      this.j = (boolean)$np_cMFwVt[0];
      this.u = var1;
      this.ca = var3;
      this.a = var2;
      this.h = var4;
   }

   public bZ(String var1, int var2, Object var3) {
      this.cc = $np_cMFwVt[0];
      this.bS = $np_cMFwVt[0];
      this.bT = cq.cb;
      this.bU = cq.cc;
      this.j = (boolean)$np_cMFwVt[0];
      this.u = var1;
      this.ca = var2;
      this.h = var3;
   }

   public bZ(String var1, int var2) {
      this.cc = $np_cMFwVt[0];
      this.bS = $np_cMFwVt[0];
      this.bT = cq.cb;
      this.bU = cq.cc;
      this.j = (boolean)$np_cMFwVt[0];
      this.u = var1;
      this.ca = var2;
   }

   public bZ(String var1, int var2, int var3, int var4) {
      this.cc = $np_cMFwVt[0];
      this.bS = $np_cMFwVt[0];
      this.bT = cq.cb;
      this.bU = cq.cc;
      this.j = (boolean)$np_cMFwVt[0];
      this.u = var1;
      this.ca = $np_cMFwVt[0];
      this.cc = var3;
      this.bS = var4;
   }

   static {
      $init_WpqpLS();
      $npi_osiClX();
   }

   // $FF: synthetic method
   private static void $init_WpqpLS() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      $s_3Plebn = $d_Av0rLIFT(new byte[]{-82, -84, -101, 46, -104, -7, 61, -14, 84, 114, -91, 17, 126, -1, 43, -62, 126, 124, 107, -60, -88, -87, 109, -125, -8, -80});
   }

   public final void hZ() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      if (this.cc > 0 && this.bS > 0 && this.aQ()) {
         this.hY();
         a.l = (boolean)$np_cMFwVt[0];
         this.j = (boolean)$np_cMFwVt[0];
      }

   }

   public final void hY() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      if (this.ca > 0) {
         if (this.a != null) {
            this.a.a(this.ca, this.h);
            return;
         }

         bP.a().b(this.ca, this.h);
      }

   }

   public final boolean aQ() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      this.j = (boolean)$np_cMFwVt[0];
      if (a.b(this.cc - $np_cMFwVt[2], this.bS - $np_cMFwVt[2], this.bT + $np_cMFwVt[4], this.bU + $np_cMFwVt[4])) {
         if (a.l) {
            this.j = (boolean)$np_cMFwVt[5];
         }

         if (a.n && a.m) {
            return (boolean)$np_cMFwVt[5];
         }
      }

      return (boolean)$np_cMFwVt[0];
   }

   public final void aq(aL var1) {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      if (this.R != null) {
         var1.a(this.R, this.cc + aL.a(this.R) / $np_cMFwVt[1], this.bS + aL.b(this.R) / $np_cMFwVt[1], $np_cMFwVt[2]);
      } else {
         if (this.u != "") {
            if (!this.j) {
               var1.a(bP.E, this.cc, this.bS, $np_cMFwVt[0]);
            } else {
               var1.a(bP.F, this.cc, this.bS, $np_cMFwVt[0]);
            }
         }

         aK.d.a(var1, this.u, this.cc + $np_cMFwVt[3], this.bS + $np_cMFwVt[4], $np_cMFwVt[1]);
      }
   }

   // $FF: synthetic method
   private static void $npi_osiClX() {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      String var0 = $s_3Plebn;
      int var1 = var0.length() / 4;
      $np_cMFwVt = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_cMFwVt[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_Av0rLIFT(byte[] var0) {
      if ($op_yXHvL2 != $op_yXHvL2) {
         int var10000 = $op_yXHvL2;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{48, 46, -81, -98, 70, 107, -45, -19, -105, -88, -113, -85, 15, -96, -10, -22};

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
