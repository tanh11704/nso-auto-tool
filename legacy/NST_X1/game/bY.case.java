import javax.microedition.lcdui.Image;

public final class bY {
   public ca a;
   // $FF: synthetic field
   private static int[] $np_p628jv;
   public Object h;
   public Image R;
   public int cc;
   public boolean j;
   public String[] bj;
   public int bU;
   public int bS;
   public String u;
   // $FF: synthetic field
   private static String $s_T668G3;
   public int ca;
   // $FF: synthetic field
   private static int $op_rga1XJ;
   public int bT;

   public bY(String var1, ca var2, int var3, Object var4, int var5, int var6) {
      this.cc = $np_p628jv[0];
      this.bS = $np_p628jv[0];
      this.bT = cp.cb;
      this.bU = cp.cc;
      this.j = (boolean)$np_p628jv[0];
      this.u = var1;
      this.ca = var3;
      this.a = var2;
      this.h = var4;
      this.cc = var5;
      this.bS = var6;
      this.bT = cp.cb;
      this.bU = cp.cc;
   }

   public bY(String var1, ca var2, int var3, Object var4) {
      this.cc = $np_p628jv[0];
      this.bS = $np_p628jv[0];
      this.bT = cp.cb;
      this.bU = cp.cc;
      this.j = (boolean)$np_p628jv[0];
      this.u = var1;
      this.ca = var3;
      this.a = var2;
      this.h = var4;
   }

   public bY(String var1, int var2, Object var3) {
      this.cc = $np_p628jv[0];
      this.bS = $np_p628jv[0];
      this.bT = cp.cb;
      this.bU = cp.cc;
      this.j = (boolean)$np_p628jv[0];
      this.u = var1;
      this.ca = var2;
      this.h = var3;
   }

   public bY(String var1, int var2) {
      this.cc = $np_p628jv[0];
      this.bS = $np_p628jv[0];
      this.bT = cp.cb;
      this.bU = cp.cc;
      this.j = (boolean)$np_p628jv[0];
      this.u = var1;
      this.ca = var2;
   }

   public bY(String var1, int var2, int var3, int var4) {
      this.cc = $np_p628jv[0];
      this.bS = $np_p628jv[0];
      this.bT = cp.cb;
      this.bU = cp.cc;
      this.j = (boolean)$np_p628jv[0];
      this.u = var1;
      this.ca = $np_p628jv[0];
      this.cc = var3;
      this.bS = var4;
   }

   static {
      $init_TT4csM();
      $npi_5CkJj7();
   }

   // $FF: synthetic method
   private static void $npi_5CkJj7() {
      if ($op_rga1XJ != $op_rga1XJ) {
         int var10000 = $op_rga1XJ;
      }

      String var0 = $s_T668G3;
      int var1 = var0.length() / 4;
      $np_p628jv = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_p628jv[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void hX() {
      if ($op_rga1XJ != $op_rga1XJ) {
         int var10000 = $op_rga1XJ;
      }

      if (this.ca > 0) {
         if (this.a != null) {
            this.a.a(this.ca, this.h);
            return;
         }

         bO.a().b(this.ca, this.h);
      }

   }

   // $FF: synthetic method
   private static String $d_47xlLlSB(byte[] var0) {
      if ($op_rga1XJ != $op_rga1XJ) {
         int var10000 = $op_rga1XJ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{52, -106, 121, -96, -101, -109, 99, -100, 12, -2, 91, -122, -117, -3, 103, 115};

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

   public final boolean aR() {
      if ($op_rga1XJ != $op_rga1XJ) {
         int var10000 = $op_rga1XJ;
      }

      this.j = (boolean)$np_p628jv[0];
      if (a.b(this.cc - $np_p628jv[2], this.bS - $np_p628jv[2], this.bT + $np_p628jv[4], this.bU + $np_p628jv[4])) {
         if (a.l) {
            this.j = (boolean)$np_p628jv[5];
         }

         if (a.n && a.m) {
            return (boolean)$np_p628jv[5];
         }
      }

      return (boolean)$np_p628jv[0];
   }

   public final void aq(aK var1) {
      if ($op_rga1XJ != $op_rga1XJ) {
         int var10000 = $op_rga1XJ;
      }

      if (this.R != null) {
         var1.a(this.R, this.cc + aK.a(this.R) / $np_p628jv[1], this.bS + aK.b(this.R) / $np_p628jv[1], $np_p628jv[2]);
      } else {
         if (this.u != "") {
            if (!this.j) {
               var1.a(bO.E, this.cc, this.bS, $np_p628jv[0]);
            } else {
               var1.a(bO.F, this.cc, this.bS, $np_p628jv[0]);
            }
         }

         aJ.d.a(var1, this.u, this.cc + $np_p628jv[3], this.bS + $np_p628jv[4], $np_p628jv[1]);
      }
   }

   // $FF: synthetic method
   private static void $init_TT4csM() {
      if ($op_rga1XJ != $op_rga1XJ) {
         int var10000 = $op_rga1XJ;
      }

      $s_T668G3 = $d_47xlLlSB(new byte[]{-108, -64, -11, -117, -36, -79, -48, 94, -30, -14, 39, 50, -117, 51, 66, -33, 68, 16, 5, 93, -20, -31, -128, 45, -8, -80});
   }

   public final void hY() {
      if ($op_rga1XJ != $op_rga1XJ) {
         int var10000 = $op_rga1XJ;
      }

      if (this.cc > 0 && this.bS > 0 && this.aR()) {
         this.hX();
         a.l = (boolean)$np_p628jv[0];
         this.j = (boolean)$np_p628jv[0];
      }

   }
}
