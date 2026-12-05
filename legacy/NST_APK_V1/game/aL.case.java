import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class aL {
   public static int bR;
   public Graphics a;
   // $FF: synthetic field
   private static int[] $np_pirbCa;
   // $FF: synthetic field
   private static String $s_bczl4x;
   // $FF: synthetic field
   private static int $op_lYj7Vi;

   public aL(Graphics var1) {
      this.a = var1;
   }

   public aL() {
   }

   static {
      $init_C91JDs();
      $npi_KbAfc2();
      bR = $np_pirbCa[2];
      char[] var10001 = new char[$np_pirbCa[3]];
      var10001[$np_pirbCa[0]] = (char)$np_pirbCa[4];
      var10001[$np_pirbCa[2]] = (char)$np_pirbCa[5];
      var10001[$np_pirbCa[6]] = (char)$np_pirbCa[5];
      var10001[$np_pirbCa[7]] = (char)$np_pirbCa[8];
      var10001[$np_pirbCa[9]] = (char)$np_pirbCa[10];
      var10001[$np_pirbCa[11]] = (char)$np_pirbCa[12];
      var10001[$np_pirbCa[13]] = (char)$np_pirbCa[12];
      var10001[$np_pirbCa[14]] = (char)$np_pirbCa[15];
      var10001[$np_pirbCa[16]] = (char)$np_pirbCa[15];
      var10001[$np_pirbCa[17]] = (char)$np_pirbCa[18];
      var10001[$np_pirbCa[19]] = (char)$np_pirbCa[20];
      var10001[$np_pirbCa[21]] = (char)$np_pirbCa[15];
      var10001[$np_pirbCa[22]] = (char)$np_pirbCa[23];
      var10001[$np_pirbCa[24]] = (char)$np_pirbCa[25];
      var10001[$np_pirbCa[26]] = (char)$np_pirbCa[27];
      var10001[$np_pirbCa[28]] = (char)$np_pirbCa[29];
      var10001[$np_pirbCa[30]] = (char)$np_pirbCa[31];
      var10001[$np_pirbCa[32]] = (char)$np_pirbCa[5];
      var10001[$np_pirbCa[33]] = (char)$np_pirbCa[34];
      var10001[$np_pirbCa[35]] = (char)$np_pirbCa[36];
      var10001[$np_pirbCa[37]] = (char)$np_pirbCa[27];
      var10001[$np_pirbCa[38]] = (char)$np_pirbCa[29];
      var10001[$np_pirbCa[39]] = (char)$np_pirbCa[40];
      var10001[$np_pirbCa[41]] = (char)$np_pirbCa[20];
      var10001[$np_pirbCa[42]] = (char)$np_pirbCa[25];
      var10001[$np_pirbCa[43]] = (char)$np_pirbCa[44];
      var10001[$np_pirbCa[45]] = (char)$np_pirbCa[31];
      var10001[$np_pirbCa[46]] = (char)$np_pirbCa[47];
      var10001[$np_pirbCa[48]] = (char)$np_pirbCa[12];
      var10001[$np_pirbCa[49]] = (char)$np_pirbCa[50];
      var10001[$np_pirbCa[51]] = (char)$np_pirbCa[8];
      var10001[$np_pirbCa[52]] = (char)$np_pirbCa[40];
      var10001[$np_pirbCa[53]] = (char)$np_pirbCa[54];
      var10001[$np_pirbCa[55]] = (char)$np_pirbCa[15];
      var10001[$np_pirbCa[56]] = (char)$np_pirbCa[34];
      var10001[$np_pirbCa[57]] = (char)$np_pirbCa[58];
      var10001[$np_pirbCa[59]] = (char)$np_pirbCa[25];
      var10001[$np_pirbCa[60]] = (char)$np_pirbCa[5];
      var10001[$np_pirbCa[61]] = (char)$np_pirbCa[58];
      var10001[$np_pirbCa[62]] = (char)$np_pirbCa[5];
      new String(var10001);
   }

   public final int s() {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return this.a.getTranslateX() / bR;
   }

   public final void g(int var1, int var2, int var3, int var4) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.setClip(var1, var2, var3, var4);
   }

   public final int t() {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return this.a.getTranslateY() / bR;
   }

   public final void c(int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.drawArc(var1, var2, var3, var4, $np_pirbCa[0], $np_pirbCa[1]);
   }

   // $FF: synthetic method
   private static void $npi_KbAfc2() {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      String var0 = $s_bczl4x;
      int var1 = var0.length() / 4;
      $np_pirbCa = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_pirbCa[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void e(int var1, int var2, int var3, int var4) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.drawRect(var1, var2, var3, var4);
   }

   public final void f(int var1, int var2, int var3, int var4) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.fillRect(var1, var2, var3, var4);
   }

   public final void a(Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var7 *= bR;
      var8 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      var5 *= bR;
      this.a.drawRegion(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public final void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      var5 *= bR;
      var6 *= bR;
      this.a.drawRoundRect(var1, var2, var3, var4, var5, var6);
   }

   public final void d(int var1, int var2, int var3, int var4) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      this.a.drawLine(var1, var2, var3, var4);
   }

   public static int a(Image var0) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return var0.getWidth() / bR;
   }

   // $FF: synthetic method
   private static void $init_C91JDs() {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      $s_bczl4x = $d_8tQOm1ho(new byte[]{-67, 74, -89, -50, 32, -42, -51, -23, 7, 64, 77, -75, -108, -89, -81, 61, 109, -102, 87, -122, 16, -122, -98, -115, 87, 112, -99, -102, 100, 119, -97, -112, 29, -22, 7, -66, -64, 118, 110, -19, 103, 32, -19, -46, 52, 71, 79, 98, -51, 58, 55, -95, -80, 38, 62, -37, -73, -48, 61, 63, 4, 23, 63, -109, -3, 10, -25, 118, 96, 22, 14, -106, -57, -128, 13, 104, -44, -25, -17, 31, -83, 90, -105, 10, 80, -58, -34, 100, 23, -80, 93, 80, -92, -73, -33, 105, 93, -86, 71, 19, 0, -74, -82, -45, 39, 96, -83, -90, 116, -121, -113, 27, 13, -6, 119, -63, -16, 102, 126, -84, 119, 16, -3, -12, 68, 87, 127, -60, 61, -54, 39, -65, -96, 86, 78, -33, -121, -64, -51, -83, 20, 39, 47, 80, -19, 26, -41, 59, -112, 6, 30, -83, -41, -16, 29, 9, -28, -9, 31, 3, -99, 106, -121, 56, 64, -10, -18, 120, -25, -96, 109, 124, -76, -57, -49, 14, 77, -70, -73, 93, 48, -90, -66, -73, 55, 80, -67, -93, -124, -105, -65, 10, 125, -118, 103, -30, -32, -106, -114, -30, 71, 0, -115, -7, 84, 103, 111, 107, 45, -38, 23, -79, -48, 70, 94, 17, -105, 48, -35, -17, 36, 55, 95, -74, -35, 42, -57, -116, -128, 54, 46, 76, -89, -32, 45, 92, -12, 7, 15, -63, -115, 122, -9, 91, 112, -26, -2, 123, -9, -112, 125, 95, 51, -112});
   }

   // $FF: synthetic method
   private static String $d_8tQOm1ho(byte[] var0) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-59, -91, 24, 120, -3, -2, 105, -25, -111, 45, -30, -2, -17, -23, -25, -23};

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

   public final void j(int var1, int var2) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      this.a.translate(var1, var2);
   }

   public final void u(int var1) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      this.a.setColor(var1);
   }

   public static int b(Image var0) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return var0.getHeight() / bR;
   }

   public final void a(Image var1, int var2, int var3, int var4) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var2 *= bR;
      var3 *= bR;
      this.a.drawImage(var1, var2, var3, var4);
   }

   public final void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      var3 *= bR;
      var4 *= bR;
      var5 *= bR;
      var6 *= bR;
      this.a.fillRoundRect(var1, var2, var3, var4, var5, var6);
   }
}
