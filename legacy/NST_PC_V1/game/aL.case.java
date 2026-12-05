import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class aL {
   public Graphics a;
   // $FF: synthetic field
   private static String $s_bczl4x;
   // $FF: synthetic field
   private static int $op_lYj7Vi;
   // $FF: synthetic field
   private static int[] $np_pirbCa;
   public static int bR;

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

   public final void a(Image var1, int var2, int var3, int var4) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var2 *= bR;
      var3 *= bR;
      this.a.drawImage(var1, var2, var3, var4);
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

   public static int a(Image var0) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return var0.getWidth() / bR;
   }

   public final int s() {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return this.a.getTranslateX() / bR;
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

   public static int b(Image var0) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return var0.getHeight() / bR;
   }

   public final void u(int var1) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      this.a.setColor(var1);
   }

   // $FF: synthetic method
   private static String $d_8tQOm1ho(byte[] var0) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{127, -36, 27, -20, -111, 124, 69, -8, 62, -23, -93, 17, 55, 10, -83, -111};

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

   public final int t() {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      return this.a.getTranslateY() / bR;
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

   public final void j(int var1, int var2) {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      var1 *= bR;
      var2 *= bR;
      this.a.translate(var1, var2);
   }

   // $FF: synthetic method
   private static void $init_C91JDs() {
      if ($op_lYj7Vi != $op_lYj7Vi) {
         int var10000 = $op_lYj7Vi;
      }

      $s_bczl4x = $d_8tQOm1ho(new byte[]{-109, 114, -35, -11, 52, 120, 2, -86, 71, -121, -56, -30, 83, 14, 103, 77, 67, -94, 45, -99, 4, 40, 81, -42, 23, -73, 24, 51, -93, -34, 87, 48, 51, -46, 125, -91, -44, -40, -95, -106, 39, -25, 104, 27, -13, -18, -121, -62, -29, 2, 77, -78, -92, -120, -15, -92, -9, 23, -72, -104, -61, -66, -9, -13, -45, 50, -99, -83, 116, -72, -63, 11, -121, 71, -120, -59, 19, 78, 39, -81, -125, 98, -19, 41, 68, 104, 17, -7, 87, 119, -40, -3, 99, 30, 23, 25, 115, -110, 61, -64, 20, 24, 97, -116, 103, -89, 40, 15, -77, 46, 71, 107, 35, -62, 13, 18, -28, -56, -79, -15, 55, -41, 120, 97, -125, -2, -73, 68, 19, -14, 93, 100, -76, -8, -127, 64, -57, 7, 72, 10, -45, -114, -25, -48, -61, 34, -83, 24, -124, -88, -47, 54, -105, 55, -104, -122, 35, 94, -41, -125, -77, 82, -3, 27, 84, 88, 33, -27, -89, 103, -24, -7, 115, 110, 7, 126, 99, -126, -51, 102, 36, 8, 113, -56, 119, -105, 56, 44, 67, 62, 119, 122, 83, -78, 29, -47, -12, 56, 65, -97, 7, -57, 8, -74, -109, -50, -89, 27, 3, -30, 109, -126, -60, -24, -111, 98, -41, -9, 88, 40, -29, -98, -105, -42, -13, 18, -67, -73, -108, -104, -31, 49, -25, 39, -88, 25, 51, -82, -57, -95, -93, 66, -115, 120, 100, 72, 49, 4, -73, 87, -8, -8, 51, -112});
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
}
