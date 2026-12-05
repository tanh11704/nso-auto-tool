import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class aJ {
   public static aJ g;
   // $FF: synthetic field
   private static String $s_t76bqu;
   // $FF: synthetic field
   private static int[] $np_rbnm6b;
   public static aJ e;
   // $FF: synthetic field
   private static String $s_pBdsUV;
   private static String q;
   public static aJ a;
   public static aJ l;
   public static aJ s;
   // $FF: synthetic field
   private static String $s_0T8LTT;
   public static aJ b;
   public static aJ t;
   // $FF: synthetic field
   private static String $s_De5ScZ;
   // $FF: synthetic field
   private static String $s_82Q7FO;
   public static aJ n;
   // $FF: synthetic field
   private static String $s_RXMvjr;
   // $FF: synthetic field
   private static String $s_WaanjO;
   // $FF: synthetic field
   private static String $s_boYJBg;
   public static aJ o;
   public static aJ q;
   private int d;
   // $FF: synthetic field
   private static String $s_2vDi5l;
   public static aJ p;
   public static aJ k;
   public static aJ m;
   public static aJ j;
   public static aJ f;
   private int e;
   // $FF: synthetic field
   private static String $s_6mNCFf;
   // $FF: synthetic field
   private static String $s_XPoZ94;
   private String p;
   // $FF: synthetic field
   private static String $s_9I3A12;
   // $FF: synthetic field
   private static String $s_pP183o;
   // $FF: synthetic field
   private static String $s_CctEr3;
   public static aJ h;
   // $FF: synthetic field
   private static String $s_nyOeal;
   public static aJ c;
   // $FF: synthetic field
   private static String $s_J9RN7e;
   // $FF: synthetic field
   private static String $s_bQPpvx;
   // $FF: synthetic field
   private static String $s_5UXxG3;
   private int[][] b;
   // $FF: synthetic field
   private static String $s_J0NJdk;
   // $FF: synthetic field
   private static String $s_kf8Rr2;
   public static aJ i;
   private String r;
   // $FF: synthetic field
   private static String $s_HKERhG;
   // $FF: synthetic field
   private static String $s_St9nyt;
   // $FF: synthetic field
   private static String $s_KcV7U9;
   // $FF: synthetic field
   private static String $s_TShazl;
   // $FF: synthetic field
   private static String $s_Xysavy;
   // $FF: synthetic field
   private static int $op_SzriQs;
   // $FF: synthetic field
   private static String $s_WloXBN;
   // $FF: synthetic field
   private static String $s_8xQbN9;
   private Image k;
   public static aJ r;
   public static aJ d;

   private aJ(String var1, String var2, String var3, int var4, byte var5) {
      try {
         this.p = var1;
         this.d = var4;
         this.r = var2;
         DataInputStream var6 = null;
         this.bV();

         try {
            var6 = new DataInputStream(this.getClass().getResourceAsStream(var3));
            this.b = new int[var6.readShort()][];

            for(int var7 = $np_rbnm6b[0]; var7 < this.b.length; ++var7) {
               this.b[var7] = new int[$np_rbnm6b[1]];
               this.b[var7][$np_rbnm6b[0]] = var6.readShort();
               this.b[var7][$np_rbnm6b[2]] = var6.readShort();
               this.b[var7][$np_rbnm6b[3]] = var6.readShort();
               this.b[var7][$np_rbnm6b[4]] = var6.readShort();
               int var8 = this.b[var7][$np_rbnm6b[4]];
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
      $init_CclOro();
      $npi_Pm2JmE();
      q = $s_XPoZ94;
      a = new aJ(q, $s_8xQbN9, $s_2vDi5l, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      b = new aJ(q, $s_kf8Rr2, $s_2vDi5l, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      c = new aJ(q, $s_J0NJdk, $s_2vDi5l, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      d = new aJ(q, $s_boYJBg, $s_2vDi5l, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      e = new aJ(q, $s_St9nyt, $s_2vDi5l, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      f = new aJ(q, $s_5UXxG3, $s_2vDi5l, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      g = new aJ(q, $s_De5ScZ, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      h = new aJ(q, $s_KcV7U9, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      i = new aJ(q, $s_CctEr3, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      j = new aJ(q, $s_RXMvjr, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      k = new aJ(q, $s_Xysavy, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      l = new aJ(q, $s_HKERhG, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      m = new aJ(q, $s_0T8LTT, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      n = new aJ(q, $s_WaanjO, $s_nyOeal, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      o = new aJ(q, $s_pBdsUV, $s_bQPpvx, $np_rbnm6b[5], (byte)$np_rbnm6b[0]);
      p = new aJ($s_82Q7FO, $s_J9RN7e, $s_t76bqu, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      q = new aJ($s_82Q7FO, $s_WloXBN, $s_t76bqu, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      r = new aJ($s_82Q7FO, $s_TShazl, $s_t76bqu, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      s = new aJ($s_82Q7FO, $s_9I3A12, $s_t76bqu, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
      t = new aJ($s_82Q7FO, $s_pP183o, $s_t76bqu, $np_rbnm6b[0], (byte)$np_rbnm6b[0]);
   }

   // $FF: synthetic method
   private static String $d_ZZfnJ8c9(byte[] var0) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-99, 23, -53, 52, 87, -24, 109, 114, -53, 19, 98, 59, -84, 56, 93, -21};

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

   public final int b(String var1) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      int var2 = $np_rbnm6b[0];

      for(int var3 = $np_rbnm6b[0]; var3 < var1.length(); ++var3) {
         int var4;
         if ((var4 = this.p.indexOf(var1.charAt(var3))) == $np_rbnm6b[5]) {
            var4 = $np_rbnm6b[0];
         }

         var2 += this.b[var4][$np_rbnm6b[3]] + this.d;
      }

      return var2;
   }

   public final int v() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      return this.e;
   }

   public final void a(aK var1, String var2, int var3, int var4, int var5) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      int var6 = var2.length();
      if (var5 == 0) {
         var5 = var3;
      } else if (var5 == $np_rbnm6b[2]) {
         var5 = var3 - this.b(var2);
      } else {
         var5 = var3 - (this.b(var2) >> $np_rbnm6b[2]);
      }

      for(int var7 = $np_rbnm6b[0]; var7 < var6; ++var7) {
         if ((var3 = this.p.indexOf(var2.charAt(var7))) == $np_rbnm6b[5]) {
            var3 = $np_rbnm6b[0];
         }

         if (var3 >= 0) {
            var1.a(this.k, this.b[var3][$np_rbnm6b[0]], this.b[var3][$np_rbnm6b[2]], this.b[var3][$np_rbnm6b[3]], this.b[var3][$np_rbnm6b[4]], $np_rbnm6b[0], var5, var4, $np_rbnm6b[6]);
         }

         var5 += this.b[var3][$np_rbnm6b[3]] + this.d;
      }

   }

   // $FF: synthetic method
   private static void $init_CclOro() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      $s_XPoZ94 = $d_ZZfnJ8c9(new byte[]{-119, 40, -15, -118, 85, 48, -44, -92, 81, -11, 10, 116, 55, -106, -60, 125, 24, -23, 4, 92, 124, 90, -70, -79, 43, 0, -98, -98, -14, 127, -17, 47, 111, -14, 88, 80, -65, -82, 24, -103, 95, 8, 51, -82, 40, -49, -98, 65, 58, -50, -15, -85, -74, 21, -95, -117, 79, -29, -24, 126, 24, -91, -16, 58, 60, -41, -56, 77, -124, -121, -8, -32, -23, -118, -51, -66, 35, 70, 14, 99, 115, -77, -111, 18, -95, 118, -74, -22, -52, -22, 70, -4, -117, 31, 43, -77, -125, 93, 65, 34, -21, -123, 49, 71, -3, 35, 50, 7, 101, -51, 102, 99, -6, 13, -109, 9, 29, -15, -120, 113, 113, -105, -24, 1, 43, -1, -124, 113, -3, 23, 11, -47, 68, 61, -72, -95, -123, 67, -36, 53, 119, -46, 18, 65, 52, -27, 0, -87, 125, -117, -106, -37, 47, -64, 46, -68, -2, -67, -10, -61, 106, -99, 115, -103, -83, 113, 24, 1, -47, -86, -84, -26, -68, 77, 0, -23, -4, 103, -101, 13, -9, -1, 10, 79, -27, 26, 34, 20, -79, 108, -128, 66, -28, 36, -115, -37, 14, -57, 16, 31, -107, 68, 118, 54, -93, -57, -100, -98, -23, 7, 59, -95, 23, 31, -2, -17, 69, 14, 66, 116, 5, 125, -74, 99, 71, -128, 41, -69, 107, 5, -66, -55, 95, -48, -24, 110, -23, -91, -64, 41, 86, -50, 31, -23, -107, 117, 118, 46, 15, -93, -91, -36, -111, -99, 25, -44, 85, -10, -95, 2, -40, -27, 81, 44, -1, 115, -123, 14, -120, 24, 96, -54, -73, 101, -80, 41, -2, -16, 104, 80, 114, 122, 93, 33, -109, -42, 105, -13, -61, 12, -96, 123, -92, 32, 43, 27, -67, 66, 20, 113, -61, -26, -87, 3, 19, -52, 49, -78, 64, 119, 113, -49, 102, -1, -94, -108, 82, 93, -42, -14, 10, -3, 2, -71, -115, -126, 5, 117, -128, 34, -12, -102, -63, 112, 32, 9, 1, -92, 78, -23, -67, 78, -47, -127, 84, 46, 49, -120, -79, 47, 14, 2, -86, 93, -76, 59, 19, -123, 62, -110, -3, 57, 50, 4, 50, -51, 102, 114, -6, 13, -126, 9, 29, -30, -120, 113, 64, 55, 35, -66, 89, -42, -80, 121, -115, 23, 11, -66, 103, 15, -5, -33, 85, -117, -93, 30, -112, -1, 111, -81, 4, -114, -13, 113, 87, 95, -75, -53, -16, -6, -36, -99, -20, 67, -48, 25, 81, -73, -85, 82, -121, -81, 79, 127, 53, -97, -14, -60, -110, 26, -117, 11, -92, 43, -79, 51, -58, -107, 46, 52, -49, 96, 123, -2, -103, 40, -7, 93, 24, 1});
      $s_8xQbN9 = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -31, 37, -21, -61, -46, 94, 40, 42, -14, -9, 30});
      $s_2vDi5l = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -31, 78, 17});
      $s_kf8Rr2 = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -31, 37, 27, 60, -67, -91, 106, 36, -3, -91, 53, 3});
      $s_J0NJdk = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -31, 37, -23, 51, -64, -104, 44, 49, -67, -98, 58, -12, -89, -27});
      $s_boYJBg = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -31, 37, -14, -61, -54, -100, 41, 35, -67, -98, 58, -12, -24, -99});
      $s_St9nyt = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -31, 37, -16, -64, -55, -108, 83, 106, -5, -100, 49, -46, 54});
      $s_5UXxG3 = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -31, 37, -32, 54, -51, -91, 42, 106, -5, -100, 49, -40, 16});
      $s_De5ScZ = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -43, 52, -17, -63, -69, 44});
      $s_nyOeal = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -64, 113});
      $s_KcV7U9 = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -30, 34, -19, 51, -51, 89, 106, 36, -3, -91, -76, -124});
      $s_CctEr3 = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -30, 13, -31, 63, -62, -91, 106, 36, -3, -91, -52, -106});
      $s_RXMvjr = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -30, 11, -26, 60, -54, -97, 33, 106, -5, -100, 49, 58, 61});
      $s_Xysavy = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -30, 61, -21, -61, -71, 94, 40, 42, -14, -2, -88});
      $s_HKERhG = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -30, 50, -26, -60, 4, -104, 42, 51, 9, 126});
      $s_0T8LTT = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -30, 34, -19, 51, -51, 94, 40, 42, -14, 110, -93});
      $s_WaanjO = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -101, -30, 61, -21, -61, -51, -98, 106, 36, -3, -91, -46, 112});
      $s_pBdsUV = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -124, -31, 118, -23, 58, -49, 81, 107});
      $s_bQPpvx = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -105, -33, 96, 60, 94, -114, -27, -124, -31, 78, 48});
      $s_82Q7FO = $d_ZZfnJ8c9(new byte[]{-119, 40, -15, -118, 85, 48, -44, -92, 81, -11, 10, 116, 55, -82, 71});
      $s_J9RN7e = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -83, -21, 107, -53, 86, -65, -27, 69, -100, 56, -19, 57, -65, 94, 40, 42, -14, 69, -108});
      $s_t76bqu = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -83, -21, 107, -53, 86, -65, 101, 122});
      $s_WloXBN = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -83, -21, 107, -53, 86, -65, -27, 94, -100, 32, 47, 56, -60, -89, -107, -121});
      $s_TShazl = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -83, -21, 107, -53, 86, -65, -27, 107, -111, 63, -26, 58, 4, -104, 42, 51, -128, 57});
      $s_9I3A12 = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -83, -21, 107, -53, 86, -65, -27, 91, -101, 59, -11, -61, 4, -104, 42, 51, 122, 95});
      $s_pP183o = $d_ZZfnJ8c9(new byte[]{-8, 18, 55, 78, 20, 59, -83, -21, 107, -53, 86, -65, -27, 83, -111, 35, -17, -63, -51, 94, 40, 42, -14, -102, 78});
      $s_6mNCFf = $d_ZZfnJ8c9(new byte[]{-87, 120, -58, -40, -120, -60, 27, 122, -104, -83, -13, 46, 66, -52, 3, -126, 121, -88, 54, 11, -11, -37, 22, 77, -115, 92, 100, 56, -78, 28, 51, -64, 9, -40, 102, 50, 104, 100, -69, 62, -75, -72});
   }

   public final void bW() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      this.k = null;
   }

   public final ct a(String var1, int var2) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      ct var3 = new ct();
      String var4 = "";

      for(int var5 = $np_rbnm6b[0]; var5 < var1.length(); ++var5) {
         if (var1.charAt(var5) == $np_rbnm6b[7]) {
            var3.addElement(var4);
            var4 = "";
         } else {
            var4 = var4 + var1.charAt(var5);
            if (this.b(var4) > var2) {
               int var6;
               for(var6 = var4.length() - $np_rbnm6b[2]; var6 >= 0 && var4.charAt(var6) != $np_rbnm6b[8]; --var6) {
               }

               if (var6 < 0) {
                  var6 = var4.length() - $np_rbnm6b[2];
               }

               var3.addElement(var4.substring($np_rbnm6b[0], var6));
               var5 = var5 - (var4.length() - var6) + $np_rbnm6b[2];
               var4 = "";
            }

            if (var5 == var1.length() - $np_rbnm6b[2] && !var4.trim().equals("")) {
               var3.addElement(var4);
            }
         }
      }

      return var3;
   }

   public final void bV() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      this.k = a.a(this.r);
   }

   public final void a(aK var1, String var2, int var3, int var4, int var5, aJ var6) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      int var7 = var2.length();
      if (var5 == 0) {
         var5 = var3;
      } else if (var5 == $np_rbnm6b[2]) {
         var5 = var3 - this.b(var2);
      } else {
         var5 = var3 - (this.b(var2) >> $np_rbnm6b[2]);
      }

      for(int var8 = $np_rbnm6b[0]; var8 < var7; ++var8) {
         if ((var3 = this.p.indexOf(var2.charAt(var8))) == $np_rbnm6b[5]) {
            var3 = $np_rbnm6b[0];
         }

         if (var3 >= 0) {
            var1.a(var6.k, this.b[var3][$np_rbnm6b[0]], this.b[var3][$np_rbnm6b[2]], this.b[var3][$np_rbnm6b[3]], this.b[var3][$np_rbnm6b[4]], $np_rbnm6b[0], var5 + $np_rbnm6b[2], var4, $np_rbnm6b[6]);
            var1.a(var6.k, this.b[var3][$np_rbnm6b[0]], this.b[var3][$np_rbnm6b[2]], this.b[var3][$np_rbnm6b[3]], this.b[var3][$np_rbnm6b[4]], $np_rbnm6b[0], var5, var4 + $np_rbnm6b[2], $np_rbnm6b[6]);
            var1.a(this.k, this.b[var3][$np_rbnm6b[0]], this.b[var3][$np_rbnm6b[2]], this.b[var3][$np_rbnm6b[3]], this.b[var3][$np_rbnm6b[4]], $np_rbnm6b[0], var5, var4, $np_rbnm6b[6]);
         }

         var5 += this.b[var3][$np_rbnm6b[3]] + this.d;
      }

   }

   // $FF: synthetic method
   private static void $npi_Pm2JmE() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      String var0 = $s_6mNCFf;
      int var1 = var0.length() / 4;
      $np_rbnm6b = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_rbnm6b[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final String[] a(String var1, int var2) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      ct var3;
      String[] var4 = new String[(var3 = this.a(var1, var2)).size()];

      for(int var5 = $np_rbnm6b[0]; var5 < var3.size(); ++var5) {
         var4[var5] = var3.elementAt(var5).toString();
      }

      return var4;
   }
}
