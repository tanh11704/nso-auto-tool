import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class aK {
   public static int bR;
   // $FF: synthetic field
   private static String $s_QcBc5G;
   public Graphics a;
   // $FF: synthetic field
   private static int[] $np_BaN9BN;
   // $FF: synthetic field
   private static int $op_WHkrCa;

   public aK(Graphics var1) {
      this.a = var1;
   }

   public aK() {
   }

   static {
      $init_B0eJQZ();
      $npi_ZVO9hF();
      bR = $np_BaN9BN[2];
      char[] var10001 = new char[$np_BaN9BN[3]];
      var10001[$np_BaN9BN[0]] = (char)$np_BaN9BN[4];
      var10001[$np_BaN9BN[2]] = (char)$np_BaN9BN[5];
      var10001[$np_BaN9BN[6]] = (char)$np_BaN9BN[5];
      var10001[$np_BaN9BN[7]] = (char)$np_BaN9BN[8];
      var10001[$np_BaN9BN[9]] = (char)$np_BaN9BN[10];
      var10001[$np_BaN9BN[11]] = (char)$np_BaN9BN[12];
      var10001[$np_BaN9BN[13]] = (char)$np_BaN9BN[12];
      var10001[$np_BaN9BN[14]] = (char)$np_BaN9BN[15];
      var10001[$np_BaN9BN[16]] = (char)$np_BaN9BN[15];
      var10001[$np_BaN9BN[17]] = (char)$np_BaN9BN[18];
      var10001[$np_BaN9BN[19]] = (char)$np_BaN9BN[20];
      var10001[$np_BaN9BN[21]] = (char)$np_BaN9BN[15];
      var10001[$np_BaN9BN[22]] = (char)$np_BaN9BN[23];
      var10001[$np_BaN9BN[24]] = (char)$np_BaN9BN[25];
      var10001[$np_BaN9BN[26]] = (char)$np_BaN9BN[27];
      var10001[$np_BaN9BN[28]] = (char)$np_BaN9BN[29];
      var10001[$np_BaN9BN[30]] = (char)$np_BaN9BN[31];
      var10001[$np_BaN9BN[32]] = (char)$np_BaN9BN[5];
      var10001[$np_BaN9BN[33]] = (char)$np_BaN9BN[34];
      var10001[$np_BaN9BN[35]] = (char)$np_BaN9BN[36];
      var10001[$np_BaN9BN[37]] = (char)$np_BaN9BN[27];
      var10001[$np_BaN9BN[38]] = (char)$np_BaN9BN[29];
      var10001[$np_BaN9BN[39]] = (char)$np_BaN9BN[40];
      var10001[$np_BaN9BN[41]] = (char)$np_BaN9BN[20];
      var10001[$np_BaN9BN[42]] = (char)$np_BaN9BN[25];
      var10001[$np_BaN9BN[43]] = (char)$np_BaN9BN[44];
      var10001[$np_BaN9BN[45]] = (char)$np_BaN9BN[31];
      var10001[$np_BaN9BN[46]] = (char)$np_BaN9BN[47];
      var10001[$np_BaN9BN[48]] = (char)$np_BaN9BN[12];
      var10001[$np_BaN9BN[49]] = (char)$np_BaN9BN[50];
      var10001[$np_BaN9BN[51]] = (char)$np_BaN9BN[8];
      var10001[$np_BaN9BN[52]] = (char)$np_BaN9BN[40];
      var10001[$np_BaN9BN[53]] = (char)$np_BaN9BN[54];
      var10001[$np_BaN9BN[55]] = (char)$np_BaN9BN[15];
      var10001[$np_BaN9BN[56]] = (char)$np_BaN9BN[34];
      var10001[$np_BaN9BN[57]] = (char)$np_BaN9BN[58];
      var10001[$np_BaN9BN[59]] = (char)$np_BaN9BN[25];
      var10001[$np_BaN9BN[60]] = (char)$np_BaN9BN[5];
      var10001[$np_BaN9BN[61]] = (char)$np_BaN9BN[58];
      var10001[$np_BaN9BN[62]] = (char)$np_BaN9BN[5];
      new String(var10001);
   }

   public final void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      var5 *= bR;
      var6 *= bR;
      this.a.fillRoundRect(var1, var2, var3, var4, var5, var6);
   }

   public final void f(int var1, int var2, int var3, int var4) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.fillRect(var1, var2, var3, var4);
   }

   public static int a(Image var0) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      return var0.getWidth() / bR;
   }

   public final void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      var5 *= bR;
      var6 *= bR;
      this.a.drawRoundRect(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   private static void $init_B0eJQZ() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      $s_QcBc5G = $d_wRAU076w(new byte[]{63, 43, 77, 33, 89, -1, 7, 26, 55, -6, 124, -22, -89, 69, -84, -108, -17, -5, -67, 105, 105, -81, 86, 86, 103, -54, -84, 59, 87, -107, -100, 33, -97, -117, -19, 81, -71, 95, -90, 22, 87, -102, -36, 115, 7, -91, 76, -41, 79, 91, -35, 78, -55, 15, -10, 40, -121, 106, 12, -112, 55, -11, 60, 38, 127, 107, 13, 89, 25, 63, -58, 125, -9, 58, 60, -51, -25, 5, -20, 74, 47, 59, 125, -27, 41, -17, 22, -113, 39, 10, 108, -11, -105, 85, -36, -8, -33, -53, -83, 60, 121, -97, 102, 0, 23, -38, -100, 7, 71, 101, -116, -114, -113, -101, -99, -18, -119, 79, -74, 119, 71, -86, -52, 73, 119, -75, 124, 93, -65, -85, -51, -112, -39, 127, -122, -60, -73, 122, -4, 2, 39, -59, 44, 1, 111, 123, 61, -108, -23, 47, -42, -74, -25, 74, 44, -82, -41, 21, 28, 86, 31, 11, 109, -41, 57, -33, 38, 107, -41, 26, 92, -47, -121, 37, -52, -69, -49, -37, 93, -14, 73, -113, 118, 92, 7, -22, -116, 4, -73, 117, -68, -97, -1, -21, -115, -51, -103, -65, 70, 17, 119, -70, -68, 94, 103, -123, 108, -34, -81, -69, -3, -98, -87, 111, -106, -30, -89, -118, -20, 64, 23, -43, 92, 3, 95, 75, 45, -93, -7, 31, -26, -73, -105, 90, 28, -15, -57, -27, 12, 112, 15, 27, 29, 116, 9, -49, 54, -120, -57, 42, 76, -16, 51, -112});
   }

   public final void j(int var1, int var2) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      this.a.translate(var1, var2);
   }

   public final void d(int var1, int var2, int var3, int var4) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.drawLine(var1, var2, var3, var4);
   }

   public final void a(Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var7 *= bR;
      var8 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      var5 *= bR;
      this.a.drawRegion(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public final void c(int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.drawArc(var1, var2, var3, var4, $np_BaN9BN[0], $np_BaN9BN[1]);
   }

   public final void g(int var1, int var2, int var3, int var4) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.setClip(var1, var2, var3, var4);
   }

   public final void v(int var1) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      this.a.setColor(var1);
   }

   public final int w() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      return this.a.getTranslateX() / bR;
   }

   public final void a(Image var1, int var2, int var3, int var4) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var2 *= bR;
      var3 *= bR;
      this.a.drawImage(var1, var2, var3, var4);
   }

   public final void e(int var1, int var2, int var3, int var4) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.drawRect(var1, var2, var3, var4);
   }

   public final int x() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      return this.a.getTranslateY() / bR;
   }

   // $FF: synthetic method
   private static void $npi_ZVO9hF() {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      String var0 = $s_QcBc5G;
      int var1 = var0.length() / 4;
      $np_BaN9BN = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_BaN9BN[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static int b(Image var0) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      return var0.getHeight() / bR;
   }

   // $FF: synthetic method
   private static String $d_wRAU076w(byte[] var0) {
      if ($op_WHkrCa != $op_WHkrCa) {
         int var10000 = $op_WHkrCa;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{103, -32, -73, 88, 26, -46, 108, -13, 94, 56, -58, 1, -56, 36, -56, 119};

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
