import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class aK {
   // $FF: synthetic field
   private static String $s_wc4t3n;
   // $FF: synthetic field
   private static String $s_Z0tllw;
   // $FF: synthetic field
   private static String $s_LMctCk;
   // $FF: synthetic field
   private static int[] $np_BaN9BN;
   public static aK q;
   public static aK g;
   private int e;
   // $FF: synthetic field
   private static String $s_5J6Xnh;
   // $FF: synthetic field
   private static String $s_nYbe60;
   private String r;
   public static aK e;
   // $FF: synthetic field
   private static String $s_BVzw70;
   private int[][] b;
   // $FF: synthetic field
   private static String $s_3wXpjq;
   // $FF: synthetic field
   private static String $s_G8a9M2;
   public static aK n;
   // $FF: synthetic field
   private static String $s_hbajYD;
   public static aK s;
   // $FF: synthetic field
   private static String $s_wYDqPn;
   // $FF: synthetic field
   private static String $s_HXsHM0;
   public static aK m;
   public static aK l;
   public static aK d;
   // $FF: synthetic field
   private static String $s_MVsrYt;
   public static aK t;
   // $FF: synthetic field
   private static String $s_M8eOd5;
   // $FF: synthetic field
   private static String $s_Ea5hGj;
   // $FF: synthetic field
   private static String $s_NRRg5T;
   // $FF: synthetic field
   private static String $s_l4s56b;
   private String p;
   // $FF: synthetic field
   private static int $op_WHkrCa;
   public static aK a;
   // $FF: synthetic field
   private static String $s_oDuOE3;
   public static aK p;
   // $FF: synthetic field
   private static String $s_y6MHgf;
   public static aK f;
   private Image k;
   public static aK b;
   public static aK k;
   // $FF: synthetic field
   private static String $s_qU05RE;
   public static aK j;
   // $FF: synthetic field
   private static String $s_TWJMWP;
   // $FF: synthetic field
   private static String $s_hoDTrR;
   // $FF: synthetic field
   private static String $s_O91UwA;
   public static aK h;
   public static aK r;
   // $FF: synthetic field
   private static String $s_dWYWcB;
   private int d;
   private static String q;
   // $FF: synthetic field
   private static String $s_Wug6pK;
   // $FF: synthetic field
   private static String $s_g3xSsE;
   public static aK i;
   // $FF: synthetic field
   private static String $s_hpyGeu;
   public static aK o;
   public static aK c;
   // $FF: synthetic field
   private static String $s_uvqTNB;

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

   // $FF: synthetic method
   private static void $init_B0eJQZ() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      $s_nYbe60 = $d_wRAU076w(new byte[]{82, -108, 55, 30, -35, 64, -102, 96, -15, 25, -8, -5, 56, -33, -123, 44, 67, 85, -54, -12, -12, 30, -64, 45, -117, -28, -28, 53, 63, 54, -52, 126, 12, 14, -98, -64, 55, -22, -58, 85, -1, -20, -15, -123, 21, -122, -5, 0, 97, 114, 55, 61, -2, 93, -17, -121, -17, 11, 26, 85, 37, -20, -87, 75, -97, 43, -50, -37, 12, 51, 38, 60, -87, 114, 55, 53, 44, 15, 75, 34, -40, 15, 87, -122, 41, 2, 116, 102, 82, 50, 60, 19, -108, 86, 0, -14, 40, -31, -121, -74, 99, -51, 127, -125, 93, -53, 112, -22, -82, -124, 35, -30, -95, -79, 17, -97, -107, 65, 86, -83, -15, 127, -102, 12, 52, -74, -91, 112, 94, -21, 9, 71, -52, 85, 102, 125, 5, -85, -90, 56, 120, -109, 55, 64, -105, 89, -58, 63, -11, 47, -44, 23, -113, 36, 20, 83, -61, -12, -77, 66, 49, 33, -15, 15, 37, -63, -58, -35, 113, 82, 86, 77, 97, 4, 89, -104, 31, -101, -103, -101, -65, -69, 80, -53, 69, -30, 96, -5, -78, 37, 89, 3, 71, 24, 51, 77, -122, -13, 94, -101, 53, -88, 76, -67, -84, -114, -67, -113, 82, -5, 57, 55, 95, 91, -68, 107, -27, -106, 0, -101, 14, 52, -13, 34, -28, -68, -81, 45, -29, 77, -4, 5, -1, 52, 26, 69, 42, -20, -103, 88, -11, -14, -99, 127, 29, 61, 52, -22, -81, 75, 95, 51, -46, -44, 82, -107, 54, -54, 103, -106, 80, -83, 31, -24, 95, -101, 127, 37, -75, 73, 57, -69, 20, -39, 54, -65, 118, -128, -74, -116, 48, -126, -89, -84, -100, -97, 66, -78, 104, -80, -90, -19, 44, 16, -111, -41, 29, -86, 46, -4, -52, -81, -30, 66, -72, 112, -9, 38, -56, 67, -65, 75, -60, 7, -32, 123, 31, 20, -109, 115, 81, 65, -128, 47, 5, 54, 75, -79, 6, -54, -50, 25, 2, 49, 121, 120, -22, 24, -116, 127, 53, -22, -97, 125, -38, -10, 19, -121, 114, 102, 107, -125, -15, -31, 58, -83, 91, -51, 124, 110, 93, -35, 112, -21, 127, -124, 35, -13, -95, -79, 0, -97, -107, 86, 86, -83, -26, -33, -31, -107, -102, -97, -23, 8, 110, -21, 9, 42, 47, 75, -95, 91, -11, 115, -127, 21, 93, -74, 44, -34, 103, 114, -15, -25, 31, 27, -5, 7, -74, 2, 38, 48, 49, 2, -119, 104, -6, 75, -87, -58, -49, -21, 13, -5, -107, 7, -80, 43, -97, 75, -64, 122, -57, -41, 119, -91, 78, -35, 108, -16, 111, -124, -119, -43, 90, 121, -78, 44, 24, 1});
      $s_O91UwA = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -70, 100, 80, 63, 16, -54, 32, 78, 56, -9, 30});
      $s_MVsrYt = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -70, 78, 17});
      $s_BVzw70 = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -70, 100, 64, 0, 3, 51, -30, 76, 3, 33, 53, 3});
      $s_g3xSsE = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -70, 100, 82, 15, 6, 8, 36, 65, -61, 90, -8, 24, -89, -27});
      $s_hbajYD = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -70, 100, 89, 63, 8, 52, 33, 87, -61, 90, -8, 24, -24, -99});
      $s_3wXpjq = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -70, 100, 91, 60, 15, 12, 27, 14, 1, 88, -15, -46, 54});
      $s_hpyGeu = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -70, 100, 75, 10, 19, 51, 34, 14, 1, 88, -15, -40, 16});
      $s_dWYWcB = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -10, 117, 76, 61, -69, 44});
      $s_Z0tllw = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -64, 113});
      $s_5J6Xnh = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -89, 99, 78, 15, 19, -49, -30, 76, 3, 33, -76, -124});
      $s_oDuOE3 = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -89, 124, 74, 3, 0, 51, -30, 76, 3, 33, -52, -106});
      $s_M8eOd5 = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -89, 122, 69, 0, 8, 9, 41, 14, 1, 88, -15, 58, 61});
      $s_wYDqPn = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -89, 108, 80, 63, 63, -54, 32, 78, 56, -2, -88});
      $s_uvqTNB = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -89, 115, 69, 56, -54, 8, 34, 71, 9, 126});
      $s_wc4t3n = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -89, 99, 78, 15, 19, -54, 32, 78, 56, 110, -93});
      $s_hoDTrR = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -54, -89, 108, 80, 63, 19, 10, -30, 76, 3, 33, -46, 112});
      $s_Ea5hGj = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -51, -70, 55, 82, 6, 13, 81, 107});
      $s_HXsHM0 = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 85, 91, -90, 32, 36, -91, -18, -51, -70, 78, 48});
      $s_G8a9M2 = $d_wRAU076w(new byte[]{82, -108, 55, 30, -35, 64, -102, 96, -15, 25, -8, -5, 56, -82, 71});
      $s_y6MHgf = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 83, 39, -85, 51, 44, -78, -18, 12, -67, 105, 78, 5, 61, -54, 32, 78, 56, 69, -108});
      $s_LMctCk = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 83, 39, -85, 51, 44, -78, 101, 122});
      $s_TWJMWP = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 83, 39, -85, 51, 44, -78, -18, 23, -67, 97, -116, 4, 10, 49, -107, -121});
      $s_NRRg5T = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 83, 39, -85, 51, 44, -78, -18, 26, 74, 110, 69, 6, -54, 8, 34, 71, -128, 57});
      $s_l4s56b = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 83, 39, -85, 51, 44, -78, -18, 10, -80, 106, 86, 63, -54, 8, 34, 71, 122, 95});
      $s_Wug6pK = $d_wRAU076w(new byte[]{67, -18, -11, -38, 28, 95, 83, 39, -85, 51, 44, -78, -18, 18, 74, 98, 76, 61, 19, -54, 32, 78, 56, -102, 78});
      $s_qU05RE = $d_wRAU076w(new byte[]{114, 68, 68, 72, -128, -116, -63, -74, 62, 81, -79, -59, 15, -123, -40, 3, -94, -108, -76, -99, 125, -97, 84, -119, 45, -96, 94, -41, -1, 85, -24, 65, -46, -28, -28, -90, 96, 44, 97, 58, -75, -72});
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

   // $FF: synthetic method
   private static String $d_wRAU076w(byte[] var0) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{65, -9, -87, 51, 55, 126, -77, -42, 92, -115, -66, 10, 69, 60, 16, -125};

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

   public final void bX() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      this.k = null;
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

   public final int r() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      return this.e;
   }

   public final void bW() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      this.k = a.a(this.r);
   }
}
