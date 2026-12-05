import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class aK {
   private Image k;
   private int e;
   // $FF: synthetic field
   private static String $s_dWYWcB;
   public static aK q;
   // $FF: synthetic field
   private static String $s_hbajYD;
   public static aK h;
   public static aK d;
   private int d;
   public static aK a;
   // $FF: synthetic field
   private static String $s_5J6Xnh;
   public static aK t;
   public static aK i;
   // $FF: synthetic field
   private static String $s_M8eOd5;
   // $FF: synthetic field
   private static String $s_3wXpjq;
   private String r;
   // $FF: synthetic field
   private static String $s_O91UwA;
   // $FF: synthetic field
   private static String $s_uvqTNB;
   public static aK k;
   // $FF: synthetic field
   private static String $s_Z0tllw;
   public static aK o;
   // $FF: synthetic field
   private static String $s_HXsHM0;
   // $FF: synthetic field
   private static String $s_oDuOE3;
   private static String q;
   // $FF: synthetic field
   private static String $s_Ea5hGj;
   public static aK f;
   // $FF: synthetic field
   private static String $s_l4s56b;
   private int[][] b;
   // $FF: synthetic field
   private static String $s_MVsrYt;
   public static aK r;
   // $FF: synthetic field
   private static String $s_TWJMWP;
   // $FF: synthetic field
   private static String $s_G8a9M2;
   // $FF: synthetic field
   private static String $s_Wug6pK;
   // $FF: synthetic field
   private static String $s_NRRg5T;
   // $FF: synthetic field
   private static String $s_g3xSsE;
   public static aK c;
   public static aK s;
   public static aK n;
   public static aK g;
   public static aK l;
   // $FF: synthetic field
   private static String $s_wc4t3n;
   public static aK e;
   public static aK m;
   // $FF: synthetic field
   private static String $s_LMctCk;
   // $FF: synthetic field
   private static String $s_BVzw70;
   // $FF: synthetic field
   private static String $s_nYbe60;
   // $FF: synthetic field
   private static int[] $np_BaN9BN;
   // $FF: synthetic field
   private static String $s_y6MHgf;
   // $FF: synthetic field
   private static String $s_hpyGeu;
   // $FF: synthetic field
   private static String $s_wYDqPn;
   public static aK b;
   public static aK p;
   // $FF: synthetic field
   private static String $s_hoDTrR;
   public static aK j;
   // $FF: synthetic field
   private static String $s_qU05RE;
   // $FF: synthetic field
   private static int $op_WHkrCa;
   private String p;

   private aK(String var1, String var2, String var3, int var4, byte var5) {
      try {
         this.p = var1;
         this.d = var4;
         this.r = var2;
         DataInputStream var6 = null;
         this.bW();

         try {
            var6 = new DataInputStream(this.getClass().getResourceAsStream(var3));
            this.b = new int[var6.readShort()][];

            for(int var7 = $np_BaN9BN[0]; var7 < this.b.length; ++var7) {
               this.b[var7] = new int[$np_BaN9BN[1]];
               this.b[var7][$np_BaN9BN[0]] = var6.readShort();
               this.b[var7][$np_BaN9BN[2]] = var6.readShort();
               this.b[var7][$np_BaN9BN[3]] = var6.readShort();
               this.b[var7][$np_BaN9BN[4]] = var6.readShort();
               int var8 = this.b[var7][$np_BaN9BN[4]];
               this.e = var8;
            }

         } catch (Exception var10) {
            try {
               var6.close();
            } catch (IOException var9) {
               var9.printStackTrace();
            }
         }
      } catch (Exception var11) {
         var11.printStackTrace();
      }
   }

   static {
      $init_B0eJQZ();
      $npi_ZVO9hF();
      q = $s_nYbe60;
      a = new aK(q, $s_O91UwA, $s_MVsrYt, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      b = new aK(q, $s_BVzw70, $s_MVsrYt, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      c = new aK(q, $s_g3xSsE, $s_MVsrYt, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      d = new aK(q, $s_hbajYD, $s_MVsrYt, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      e = new aK(q, $s_3wXpjq, $s_MVsrYt, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      f = new aK(q, $s_hpyGeu, $s_MVsrYt, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      g = new aK(q, $s_dWYWcB, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      h = new aK(q, $s_5J6Xnh, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      i = new aK(q, $s_oDuOE3, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      j = new aK(q, $s_M8eOd5, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      k = new aK(q, $s_wYDqPn, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      l = new aK(q, $s_uvqTNB, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      m = new aK(q, $s_wc4t3n, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      n = new aK(q, $s_hoDTrR, $s_Z0tllw, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      o = new aK(q, $s_Ea5hGj, $s_HXsHM0, $np_BaN9BN[5], (byte)$np_BaN9BN[0]);
      p = new aK($s_G8a9M2, $s_y6MHgf, $s_LMctCk, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      q = new aK($s_G8a9M2, $s_TWJMWP, $s_LMctCk, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      r = new aK($s_G8a9M2, $s_NRRg5T, $s_LMctCk, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      s = new aK($s_G8a9M2, $s_l4s56b, $s_LMctCk, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
      t = new aK($s_G8a9M2, $s_Wug6pK, $s_LMctCk, $np_BaN9BN[0], (byte)$np_BaN9BN[0]);
   }

   // $FF: synthetic method
   private static void $init_B0eJQZ() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      $s_nYbe60 = $d_wRAU076w(new byte[]{-82, 47, -80, 48, 100, 47, -103, 108, -34, -121, 90, 116, 82, -17, 119, -53, -71, -24, 69, -22, 35, 73, -49, 71, -28, 10, -10, -82, -73, 0, 108, -103, -56, -15, 25, -34, -114, -123, -51, 63, 16, -110, 99, 30, 97, -80, 29, -17, -97, -43, -80, -15, 101, -116, -12, 109, -128, 105, -72, -50, 81, -34, -125, -124, 101, -34, 9, -5, -53, 30, 45, 40, -90, 16, -91, -50, -90, 63, -115, -51, 36, -78, 80, 88, -24, -19, 123, 14, 67, -48, 30, -116, -18, 96, -88, 29, -44, 68, -128, 104, -78, 28, 100, -119, 114, 41, 98, 101, 36, -74, -43, -51, 95, 20, -50, -105, 76, 96, 93, -57, -2, 5, -72, -121, 78, -128, 23, -33, -70, 30, -58, 31, 11, 52, 109, 23, 10, -55, -108, 75, 18, -85, 1, -17, 109, -20, 65, 55, 44, 26, -37, 29, -32, 74, 102, -52, -69, -58, 69, -115, -49, -124, 14, 7, -4, -32, -51, -73, -98, 48, -60, -58, -35, 54, 115, 87, -27, 110, 86, -101, -90, -42, 95, -95, 106, 0, 114, 116, -56, 21, -109, -52, -67, 35, -52, -127, 93, -34, 69, -15, 26, 86, 46, 54, 38, -72, 31, 40, -82, 14, -10, 47, 70, 54, -125, 1, -54, 124, 18, 20, 100, 6, 5, -19, 16, -121, 104, -31, 50, -100, -29, 15, -112, 90, -72, -34, -96, -34, -77, -105, 3, -43, 90, -73, -60, -20, 59, 2, -64, 41, -3, -84, -24, -26, -102, 98, -62, -3, 96, 72, -25, 124, 4, -28, 48, -7, -35, -66, -63, 97, 19, 116, -32, 108, -15, -73, -83, -17, -67, -104, 61, -32, 53, 39, 22, -81, -22, 93, -108, 11, 97, 33, -21, 63, -98, -67, 50, 72, 76, 119, 70, -97, 42, -83, 68, -53, -16, -8, 15, 110, -60, 33, -23, 109, -14, -12, 23, 38, 101, 92, -81, -28, 95, 39, -36, 17, 72, -37, 15, -88, -84, -86, -72, 9, 83, -73, 22, -93, 11, 119, -20, -59, 100, 55, -37, -100, 97, 56, -56, 80, -115, 76, 15, 68, -11, 97, -38, 28, 99, -90, 114, 3, 98, 100, 87, -74, -43, 60, 95, 20, -1, -105, 76, 113, 93, -57, 15, -91, 115, 14, 16, -81, -61, -57, -86, 30, -58, 36, 54, 38, -82, 49, -38, -111, -13, -82, -23, -128, -20, 25, -99, -107, 46, -1, 6, 118, -8, 109, -65, 96, -76, -93, -115, 52, -93, -89, 6, -66, 102, -40, -42, -122, 50, -111, -70, -19, -94, -92, -9, 99, 8, -75, 61, 42, 112, 121, -11, 12, 115, -4, 0, -22, 43, 78, -48, 81, 122, -21, 24, 1});
      $s_O91UwA = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -110, -109, -84, -62, 15, -28, 23, -71, 7, -9, 30});
      $s_MVsrYt = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -110, 78, 17});
      $s_BVzw70 = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -110, -109, -68, 59, -4, 51, 81, -69, 0, 75, 53, 3});
      $s_g3xSsE = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -110, -109, -82, 50, 1, 38, 19, -96, -64, 82, -11, 102, -89, -27});
      $s_hbajYD = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -110, -109, -89, -62, 7, 42, 16, -78, -64, 82, -11, 102, -24, -99});
      $s_3wXpjq = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -110, -109, -95, -57, 8, 34, 26, 121, 14, 84, -2, -46, 54});
      $s_hpyGeu = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -110, -109, -79, 61, 12, 51, 17, 121, 14, 84, -2, -40, 16});
      $s_dWYWcB = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, 70, -126, -88, -64, -69, 44});
      $s_Z0tllw = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -64, 113});
      $s_5J6Xnh = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -111, -116, -86, 50, 12, -25, 81, -69, 0, 75, -76, -124});
      $s_oDuOE3 = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -111, -69, -74, -58, -1, 51, 81, -69, 0, 75, -52, -106});
      $s_M8eOd5 = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -111, -75, -77, 59, 7, 37, -24, 121, 14, 84, -2, 58, 61});
      $s_wYDqPn = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -111, -117, -84, -62, -8, -28, 23, -71, 7, -2, -88});
      $s_uvqTNB = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -111, -68, -77, -61, 69, 38, 17, -94, 9, 126});
      $s_wc4t3n = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -111, -116, -86, 50, 12, -28, 23, -71, 7, 110, -93});
      $s_hoDTrR = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -4, -111, -117, -84, -62, 12, 36, 81, -69, 0, 75, -46, 112});
      $s_Ea5hGj = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -3, -110, -64, -82, 57, 10, 81, 107});
      $s_HXsHM0 = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 90, 49, -81, 78, 22, 62, 100, -3, -110, 78, 48});
      $s_G8a9M2 = $d_wRAU076w(new byte[]{-82, 47, -80, 48, 100, 47, -103, 108, -34, -121, 90, 116, 82, -82, 71});
      $s_y6MHgf = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 80, 45, -92, 81, 14, -51, 100, 62, -97, -122, -86, 56, -6, -28, 23, -71, 7, 69, -108});
      $s_LMctCk = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 80, 45, -92, 81, 14, -51, 101, 122});
      $s_TWJMWP = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 80, 45, -92, 81, 14, -51, 100, 39, -97, -114, 104, 63, 5, 45, -107, -121});
      $s_NRRg5T = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 80, 45, -92, 81, 14, -51, 100, 44, -126, -119, -77, 57, 69, 38, 17, -94, -128, 57});
      $s_l4s56b = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 80, 45, -92, 81, 14, -51, 100, 60, -104, -123, -94, -62, 69, 38, 17, -94, 122, 95});
      $s_Wug6pK = $d_wRAU076w(new byte[]{-71, 17, -14, -12, -37, 42, 80, 45, -92, 81, 14, -51, 100, 36, -126, -115, -88, -64, 12, -28, 23, -71, 7, -102, 78});
      $s_qU05RE = $d_wRAU076w(new byte[]{-114, 127, -125, 6, 87, 91, -50, 94, 23, -65, -93, 94, 7, -75, 48, 44, 94, -81, 115, -47, -92, -54, 91, -29, 2, -50, 60, 72, -9, 101, 0, -114, 46, -33, 35, -8, -73, -5, 110, -46, -75, -72});
   }

   public final void a(aL var1, String var2, int var3, int var4, int var5) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      int var6 = var2.length();
      if (var5 == 0) {
         var5 = var3;
      } else if (var5 == $np_BaN9BN[2]) {
         var5 = var3 - this.c(var2);
      } else {
         var5 = var3 - (this.c(var2) >> $np_BaN9BN[2]);
      }

      for(int var7 = $np_BaN9BN[0]; var7 < var6; ++var7) {
         if ((var3 = this.p.indexOf(var2.charAt(var7))) == $np_BaN9BN[5]) {
            var3 = $np_BaN9BN[0];
         }

         if (var3 >= 0) {
            var1.a(this.k, this.b[var3][$np_BaN9BN[0]], this.b[var3][$np_BaN9BN[2]], this.b[var3][$np_BaN9BN[3]], this.b[var3][$np_BaN9BN[4]], $np_BaN9BN[0], var5, var4, $np_BaN9BN[6]);
         }

         var5 += this.b[var3][$np_BaN9BN[3]] + this.d;
      }

   }

   public final void a(aL var1, String var2, int var3, int var4, int var5, aK var6) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      int var7 = var2.length();
      if (var5 == 0) {
         var5 = var3;
      } else if (var5 == $np_BaN9BN[2]) {
         var5 = var3 - this.c(var2);
      } else {
         var5 = var3 - (this.c(var2) >> $np_BaN9BN[2]);
      }

      for(int var8 = $np_BaN9BN[0]; var8 < var7; ++var8) {
         if ((var3 = this.p.indexOf(var2.charAt(var8))) == $np_BaN9BN[5]) {
            var3 = $np_BaN9BN[0];
         }

         if (var3 >= 0) {
            var1.a(var6.k, this.b[var3][$np_BaN9BN[0]], this.b[var3][$np_BaN9BN[2]], this.b[var3][$np_BaN9BN[3]], this.b[var3][$np_BaN9BN[4]], $np_BaN9BN[0], var5 + $np_BaN9BN[2], var4, $np_BaN9BN[6]);
            var1.a(var6.k, this.b[var3][$np_BaN9BN[0]], this.b[var3][$np_BaN9BN[2]], this.b[var3][$np_BaN9BN[3]], this.b[var3][$np_BaN9BN[4]], $np_BaN9BN[0], var5, var4 + $np_BaN9BN[2], $np_BaN9BN[6]);
            var1.a(this.k, this.b[var3][$np_BaN9BN[0]], this.b[var3][$np_BaN9BN[2]], this.b[var3][$np_BaN9BN[3]], this.b[var3][$np_BaN9BN[4]], $np_BaN9BN[0], var5, var4, $np_BaN9BN[6]);
         }

         var5 += this.b[var3][$np_BaN9BN[3]] + this.d;
      }

   }

   public final int r() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      return this.e;
   }

   // $FF: synthetic method
   private static void $npi_ZVO9hF() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      String var0 = $s_qU05RE;
      int var1 = var0.length() / 4;
      $np_BaN9BN = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_BaN9BN[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final String[] a(String var1, int var2) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      cu var3;
      String[] var4 = new String[(var3 = this.a(var1, var2)).size()];

      for(int var5 = $np_BaN9BN[0]; var5 < var3.size(); ++var5) {
         var4[var5] = var3.elementAt(var5).toString();
      }

      return var4;
   }

   public final void bW() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      this.k = a.a(this.r);
   }

   public final cu a(String var1, int var2) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      cu var3 = new cu();
      String var4 = "";

      for(int var5 = $np_BaN9BN[0]; var5 < var1.length(); ++var5) {
         if (var1.charAt(var5) == $np_BaN9BN[7]) {
            var3.addElement(var4);
            var4 = "";
         } else {
            var4 = var4 + var1.charAt(var5);
            if (this.c(var4) > var2) {
               int var6;
               for(var6 = var4.length() - $np_BaN9BN[2]; var6 >= 0 && var4.charAt(var6) != $np_BaN9BN[8]; --var6) {
               }

               if (var6 < 0) {
                  var6 = var4.length() - $np_BaN9BN[2];
               }

               var3.addElement(var4.substring($np_BaN9BN[0], var6));
               var5 = var5 - (var4.length() - var6) + $np_BaN9BN[2];
               var4 = "";
            }

            if (var5 == var1.length() - $np_BaN9BN[2] && !var4.trim().equals("")) {
               var3.addElement(var4);
            }
         }
      }

      return var3;
   }

   public final void bX() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      this.k = null;
   }

   // $FF: synthetic method
   private static String $d_wRAU076w(byte[] var0) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{68, -108, 13, -54, -116, 35, 57, -123, -21, -57, -26, -108, 30, -71, -91, -17};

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

   public final int c(String var1) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      int var2 = $np_BaN9BN[0];

      for(int var3 = $np_BaN9BN[0]; var3 < var1.length(); ++var3) {
         int var4;
         if ((var4 = this.p.indexOf(var1.charAt(var3))) == $np_BaN9BN[5]) {
            var4 = $np_BaN9BN[0];
         }

         var2 += this.b[var4][$np_BaN9BN[3]] + this.d;
      }

      return var2;
   }
}
