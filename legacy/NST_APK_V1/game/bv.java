import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import nso.GameMidlet;

public class bv implements Runnable {
   // $FF: synthetic field
   private static String $s_2yy8A9;
   // $FF: synthetic field
   private static int[] $np_kGAAXw;
   // $FF: synthetic field
   private static String $s_g7E3SB;
   // $FF: synthetic field
   private static String $s_JRJ2xf;
   // $FF: synthetic field
   private static String $s_7vEH4f;
   // $FF: synthetic field
   private static String $s_3OiTxp;
   // $FF: synthetic field
   private static String $s_IsrlnB;
   // $FF: synthetic field
   private static String $s_WUOTJw;
   // $FF: synthetic field
   private static String $s_j1RKT2;
   // $FF: synthetic field
   private static String $s_aBiBGi;
   // $FF: synthetic field
   private static String $s_BXGmcd;
   // $FF: synthetic field
   private static String $s_pgARTM;
   // $FF: synthetic field
   private static String $s_a3nLBI;
   // $FF: synthetic field
   private static String $s_c2rbmd;
   // $FF: synthetic field
   private static int $op_mTYzaY;
   private static volatile boolean cr;
   public static bv a;

   static {
      $init_nTuRIV();
      $npi_TgBdfn();
      a = new bv();
   }

   public static void cI() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      bT.ad.addElement($s_3OiTxp);
   }

   public void cJ() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      try {
         ByteBuffer.wrap(($s_WUOTJw + bR.hy + "-" + null + $s_IsrlnB).getBytes($s_a3nLBI));
         throw new NullPointerException();
      } catch (Exception var1) {
      }
   }

   public static String r() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      Class var0 = bv.class;
      synchronized(bv.class){}
      return null;
   }

   // $FF: synthetic method
   private static void $npi_TgBdfn() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      String var0 = $s_aBiBGi;
      int var1 = var0.length() / 4;
      $np_kGAAXw = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_kGAAXw[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_R78SydHc(byte[] var0) {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{35, -91, -67, 85, 84, 9, -9, -35, -99, 101, -63, 16, -62, 21, -8, 104};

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

   public void cL() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      try {
         a.a($s_2yy8A9, new bZ("OK", a.a, $np_kGAAXw[7], (Object)null));
      } catch (Exception var1) {
      }
   }

   // $FF: synthetic method
   private static void $init_nTuRIV() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      $s_3OiTxp = $d_R78SydHc(new byte[]{36, 52, -82, 47, 47});
      $s_WUOTJw = $d_R78SydHc(new byte[]{63, 38, -82, 14, -60, -4, 16, 17, 97, -61, -55});
      $s_IsrlnB = $d_R78SydHc(new byte[]{-54, 42, -66, 24, -63, -31, -8, 51});
      $s_a3nLBI = $d_R78SydHc(new byte[]{45, 53, -68, 56, -48, 9, 114});
      $s_j1RKT2 = $d_R78SydHc(new byte[]{48, -40, -105, 122, -27, -63, 106, 68, 127, 94, 8, 40, 102, 39, -38, -42, 0, 18, -92, -46, -81, -112, 58, 113, -7, 97, -62, 56, 77, -60, -67, -55, -70, -108, 58, -112, 122, 100, -103, -19, 19, 55, 104, 118, 21, -14, 51, 108, -95, -82, 3, -67, 113, 113, -15, -45, -62, -57, 101, -104, 39, -88, 3, 83, 70, 83, 18, 123, -76, 24, -15, -97, -70, -37, 92, -110, 45, 86, -39, 29, -51, -38, -91, 110, -102, -44, 110, 127, 100, -22, 12, -3, -121, 8, -29, -115, -24, -6, -88, 31, -4, -126, 87, 36, -90, 38, -4, 50, -115, 56, -71, -67, 109, 122, 69, -114, 58, 116, -50, 31, 4, 74, -84, 93, 103, -24, 67, 45, -120, -103, -56, -65, 92, 98, -125, -34, 6, -101, 69, 102, -15, -82, 20, 23, -110, -106, -47, 40, 47, 13, -21, -12, -88, -84, -103, -74, -62, 72, 35, 77, 34, 51, 114, 85, -72, -93, 48, 99, -109, -30, 60, -14, 77, 123, -7, -3, 45, 58, -123, 78, -6, -76, 14, 95, 68, 10, -20, 29, -89, 40, -125, -19, -56, -39, -120, -1, 28, -86, 67, 4, 47, 82, -36, 18, -83, -37, 89, -99, 77, 90, 37, -18, 26, 84, -18, -1, -28, 106, -116, 125, 7, -120, 99, 13, 104, 122, 40, -97, 124, 10, -25, -92, -56, -91, -91, -122, -43, -67, 57, 121, 52, 42, 30, 73, -119, -67, 66, -56, 70, -127, 34, -40, -25, 110, -57, -109, 6, 29, -68, 112, -29, -60, 43, 49, -81, 27, -52, -23, -79, -40, -30, -56, 21, 8, 80, -44, -18, -118, 109, 53, -1, 110, -62, 56, 71, -56, -67, -54, -88, -71, -10, -13, 5, 98, -103, -111, 19, 55, -76, 75, 17, -12, 121, 56, 112, 111, -63, -113, 64, 5, -125, -114, 25, -63, 97, -106, 35, -82, 7, 101, 114, -118, -39, 50, -96, 14, -86, -64, 108, -101, 86, -46, -14, 86, -39, 97, 24, 10, 126, 35, -92, -101, 122, 50, -65, -83, 26, -18, 90, -55, -110, -57, 34, 56, -88, 29, -9, -31, 28, 100, -106, 127, -24, 13, 82, 62, -74, -3, -78, -91, -98, -59, 8, 69, -52, 86, -19, 86, 100, 99, -92, -41, 12, 96, -120, 95, 24, -79, 94, 75, -121, -79, -14, -100, 68, 85, 49, -87, 88, 84, 88, 74, 62, 99, 100, 91, -70, -14, 127, -19, 90, -92, 18, -122, 98, 7, -15, 51, -76, 101, -80, -95, 16, 109, 102, -6, -9, -2, 74, 114, -124, -10, 53, -29, 65, 3, -60, -5, 0, 8, -123, 71, -26, 96, 95, -27, -12, -72, 26, -45, -111, -3, 23, -63, 60, 68, -11, 27, -43, 38, 114, -40, 83, -35, -110, -125, -30, -91, 40, 53, 110});
      $s_BXGmcd = $d_R78SydHc(new byte[]{50, -54, -108, 7, 40, -54, -31, 113, 120, 5, 6, -47, -60, -25, -50, -119, 3, 17, -47, 122, -105, -91, 28, 24, 79});
      $s_JRJ2xf = $d_R78SydHc(new byte[]{-34, -43, -114, 127, -46, -114, 125, 94, 122, 14, 8, -46, 116, -43, -45, -48, 13, 15, -92, -46, -81, -112, 45, 57, 37, 32, 0, 66, -121, 12, -29, -92, 80});
      $s_c2rbmd = $d_R78SydHc(new byte[]{-46, -92, -48, 121, -25, -97, 24, -12});
      $s_g7E3SB = $d_R78SydHc(new byte[]{22, -43, -102, 4, 105, 117, -19, 93, -59, 17, -44, 122, 51, -89, 12, 4, 20, 16, -56, 56});
      $s_7vEH4f = $d_R78SydHc(new byte[]{-61, -54, -103, -49, 68, 44, -125, -105, 80, 27, -50, -100, 103, -89, 13, 8, 20, 16, -90, 31, -41, -108, -45, -25, 100, 125, 24, 11, -122, 15, 52, 67, 100, -87, 62, -20, 126, 103, -20, -1, 120, -82, 99, 116, 3, -55, -30, -80, 102, 113, 29, -73});
      $s_pgARTM = $d_R78SydHc(new byte[]{-78, -6, 63, 66, 40, 123, -45, -79, 32, 50, -51, -100, -57, -9, 1, 25, -127, 124, 47, -46, 24, -117, 83, 52, 45, 125, 3, -81, -46, -7, -17, -39, 100, 97, -100, 95, 126, 102, -20, 15, 38, 125, -90, 120, 66, 97, -62, 119, -81, 121, 6, 60, -61, -26, -53, 98, 13, -79, 91});
      $s_2yy8A9 = $d_R78SydHc(new byte[]{37, -92, -31, 116, 40, -38, 4, -79, 32, -60, 6, -33, 107, -118, 23, -56, -58, 117, 1, 113, 104, 12, -71, -1, 40, 125, 25, -115, -52, 53, 42, 79});
      $s_aBiBGi = $d_R78SydHc(new byte[]{118, 105, 111, -83, -128, -65, -84, 15, -67, -83, 38, -68, -125, 68, 71, 105, -94, -71, -14, 63, 57, -17, -4, -94, -73, -99, -10, 108, 116, -108, -104, -63, 16, 91, 118, 113});
   }

   static String s() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      HttpURLConnection var0 = null;
      BufferedReader var1 = null;
      boolean var11 = false;

      String var4;
      label133: {
         try {
            var11 = true;
            (var0 = (HttpURLConnection)(new URL($s_JRJ2xf)).openConnection()).setConnectTimeout($np_kGAAXw[0]);
            var0.setReadTimeout($np_kGAAXw[1]);
            var1 = new BufferedReader(new InputStreamReader(var0.getInputStream(), $s_a3nLBI));
            StringBuilder var2 = new StringBuilder();

            String var3;
            while((var3 = var1.readLine()) != null) {
               var2.append(var3);
            }

            var4 = var2.toString();
            var11 = false;
            break label133;
         } catch (Exception var15) {
            var11 = false;
         } finally {
            if (var11) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Exception var12) {
                  }
               }

               if (var0 != null) {
                  var0.disconnect();
               }

            }
         }

         if (var1 != null) {
            try {
               var1.close();
            } catch (Exception var13) {
            }
         }

         if (var0 != null) {
            var0.disconnect();
         }

         return null;
      }

      try {
         var1.close();
      } catch (Exception var14) {
      }

      if (var0 != null) {
         var0.disconnect();
      }

      return var4;
   }

   public static boolean az() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      return cr;
   }

   static String e(String var0) {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      String[] var1;
      String[] var2;
      short[] var3;
      byte[] var4;
      int[] var5;
      try {
         String[] var6;
         var1 = new String[(var6 = B.a(var0, ",")).length];
         var2 = new String[var6.length];
         var3 = new short[var6.length];
         var4 = new byte[var6.length];
         var5 = new int[var6.length];

         for(int var7 = $np_kGAAXw[2]; var7 < var6.length; var5[var7] = var7++) {
            String[] var8;
            if ((var8 = B.a(var6[var7].trim(), ":")).length < $np_kGAAXw[3]) {
               throw new Exception($s_c2rbmd + (var7 + $np_kGAAXw[4]) + $s_g7E3SB);
            }

            var1[var7] = var8[$np_kGAAXw[2]];
            var2[var7] = var8[$np_kGAAXw[4]];
            var3[var7] = Short.parseShort(var8[$np_kGAAXw[5]]);
            var4[var7] = Byte.parseByte(var8[$np_kGAAXw[6]]);
         }
      } catch (Exception var10) {
         return $s_7vEH4f + var10.getMessage() + ")";
      }

      GameMidlet.a = var1;
      GameMidlet.b = var2;
      GameMidlet.a = var3;
      GameMidlet.a = var4;
      GameMidlet.a = var5;

      try {
         GameMidlet.a();
         bG.cX();
         a.b();
         a.a.bN();
         return null;
      } catch (Exception var9) {
         return $s_pgARTM + var9.getMessage() + ")";
      }
   }

   static String d(String var0) {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      if (var0 == null) {
         return e($s_j1RKT2);
      } else {
         String var1;
         return (var1 = e(var0)) == null ? null : $s_BXGmcd.concat(String.valueOf(var1));
      }
   }

   public void run() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

   }

   public static void cK() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      String var0 = s();
      cI();
      a.a = null;
      String var1;
      if ((var1 = d(var0)) != null) {
         a.e(var1);
      }

   }
}
