import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import nso.GameMidlet;

public class bv implements Runnable {
   // $FF: synthetic field
   private static String $s_j1RKT2;
   public static bv a;
   // $FF: synthetic field
   private static int $op_mTYzaY;
   // $FF: synthetic field
   private static String $s_IsrlnB;
   // $FF: synthetic field
   private static String $s_JRJ2xf;
   // $FF: synthetic field
   private static String $s_g7E3SB;
   // $FF: synthetic field
   private static String $s_BXGmcd;
   // $FF: synthetic field
   private static String $s_3OiTxp;
   // $FF: synthetic field
   private static String $s_aBiBGi;
   // $FF: synthetic field
   private static String $s_c2rbmd;
   private static volatile boolean cr;
   // $FF: synthetic field
   private static String $s_a3nLBI;
   // $FF: synthetic field
   private static String $s_2yy8A9;
   // $FF: synthetic field
   private static String $s_pgARTM;
   // $FF: synthetic field
   private static String $s_WUOTJw;
   // $FF: synthetic field
   private static int[] $np_kGAAXw;
   // $FF: synthetic field
   private static String $s_7vEH4f;

   static {
      $init_nTuRIV();
      $npi_TgBdfn();
      a = new bv();
   }

   // $FF: synthetic method
   private static void $init_nTuRIV() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      $s_3OiTxp = $d_R78SydHc(new byte[]{-83, -82, 99, 47, 47});
      $s_WUOTJw = $d_R78SydHc(new byte[]{-108, -72, 99, -114, 76, 29, -67, -96, 95, -61, -55});
      $s_IsrlnB = $d_R78SydHc(new byte[]{-33, -68, 83, -68, 73, 8, -8, 51});
      $s_a3nLBI = $d_R78SydHc(new byte[]{-90, -81, 93, -36, 88, 9, 114});
      $s_j1RKT2 = $d_R78SydHc(new byte[]{-111, 82, 120, -110, 109, 104, -57, -41, 77, -118, -63, -85, -80, 13, -12, 73, 97, -124, -75, 90, 35, 57, -105, -32, -57, -89, -21, 59, 21, 46, 23, 90, 47, 14, -33, -124, -2, -43, 54, 124, 49, -15, -95, 5, 93, 24, 29, -1, -62, 32, 20, 57, -7, -40, 94, 70, -32, 1, 76, -101, 111, 82, -83, -12, -61, -59, 7, -109, 60, -79, 94, 18, -120, -115, 117, -31, -11, -68, 123, -114, -90, 76, 74, -114, 30, 101, -53, -14, 66, -66, 37, -2, -49, -14, 77, 30, 121, 108, -87, -1, 116, 107, -4, -73, 100, 98, -43, 65, 85, -62, 27, 46, 6, -20, -86, 110, -66, -59, 107, -110, 34, 30, -123, 94, 47, 18, -19, -66, 25, 19, -55, 95, -44, -117, 40, 109, -60, -51, -116, 21, 57, -76, -66, -120, -105, 8, 6, -52, -93, -84, 64, 103, -106, -4, 80, -59, -116, -78, -115, -34, -89, -91, 103, -63, 48, 10, -99, -10, -79, -90, 21, -127, -107, -127, 91, 110, 70, -84, 106, -82, 126, 5, -85, -46, 98, 94, -59, 30, -17, -46, 45, 126, 89, 83, -119, 31, -108, 67, -24, -105, 29, 22, -11, 97, 117, 33, -5, 14, 38, -52, -54, 14, -98, -27, 75, 114, -62, 62, -91, 126, 79, 114, -51, -98, -7, -20, 41, 127, -12, -29, 76, 55, -10, -29, 108, -11, -99, 71, -101, -22, -67, -68, 19, -83, 1, 28, -17, 123, 100, 71, 11, -37, -81, -108, 105, 52, -125, -105, 93, 100, 23, 117, -128, -64, -99, 77, 5, -22, -7, 34, -52, 91, 30, -126, -127, 64, 98, 35, -54, -92, -51, -70, -21, 59, 15, 50, 23, 93, 57, 51, -101, 91, -115, -53, 54, 96, 49, -15, -99, 72, 89, 30, -37, -85, -15, -31, -42, 111, -56, -44, 40, 61, 39, 7, 72, -27, 107, 84, -87, -26, -41, 28, 62, -38, 40, -81, 7, 83, 90, 77, 127, -95, -68, -68, 123, -62, -119, -100, 115, -53, 44, 50, -41, -95, -115, 123, -45, -115, -124, 51, -68, 88, 39, -78, -87, -7, 123, 72, -71, -9, -76, -87, 33, 14, 28, -60, 24, 110, 55, 63, -109, 81, -128, -108, 105, -59, 27, 18, -51, 16, 110, -3, 38, -29, 25, -47, -7, 37, -46, -30, 44, 64, -48, -52, -115, 38, 121, -77, 122, -41, -55, -36, 51, -117, -20, -14, 23, 97, 77, 59, -109, -41, -68, 108, 76, -104, -110, -91, -91, -15, 56, 8, -67, -4, -92, -82, 94, -99, -108, -104, -82, 105, 62, 117, 86, -21, 76, 82, -83, -69, -93, -127, -49, 19, -57, 15, -34, 43, 15, 69, -122, 25, -101, 104, -103, -41, -45, -51, -4, 85, 60, 34, -3, 78, 23, 21, -9, 49, -96, 53, 110});
      $s_BXGmcd = $d_R78SydHc(new byte[]{-105, 92, -123, -105, -96, 99, 78, 0, 70, 67, -49, -94, 110, 77, -32, 26, 96, -117, 6, -14, 27, 116, -71, 24, 79});
      $s_JRJ2xf = $d_R78SydHc(new byte[]{-53, 79, -125, -97, 70, 47, -38, -19, 72, 122, -63, -95, -66, 63, -3, 83, 102, -127, -75, 90, 35, 57, -118, -88, 3, 120, -87, 49, 79, -10, -51, -92, 80});
      $s_c2rbmd = $d_R78SydHc(new byte[]{-73, 62, -63, -99, 107, 62, 24, -12});
      $s_g7E3SB = $d_R78SydHc(new byte[]{115, 79, 127, -112, -31, -92, 74, -20, -125, 87, 125, 25, 123, -115, -90, 103, 29, -118, -56, 56});
      $s_7vEH4f = $d_R78SydHc(new byte[]{-64, 92, 126, -49, -52, 77, 40, 42, 46, 77, 7, -1, -49, -115, -89, -101, 29, -118, -53, 31, 91, 37, 120, 90, 66, -117, -47, 104, 80, -11, -98, -60, 109, 67, -45, 104, -14, -42, 73, 114, -122, 90, -86, 7, -85, -45, 76, 51, 3, -21, 29, -73});
      $s_pgARTM = $d_R78SydHc(new byte[]{23, 108, -48, 74, -96, -110, 120, 64, 30, 54, 4, -1, 111, 93, 83, -118, -30, -42, 64, 90, -112, 34, -8, -89, 27, -117, -86, -52, 124, -29, -63, 74, 109, -5, 125, -65, -14, -41, 73, -126, 100, 43, 111, 27, -20, -117, 108, -24, -60, -109, -21, -72, 87, -73, 96, 17, 59, -79, 91});
      $s_2yy8A9 = $d_R78SydHc(new byte[]{-82, 62, -74, 96, -96, 115, -111, 64, 30, 4, -49, -68, -77, -112, -71, 91, -93, -17, 86, -27, -32, -83, 22, 114, 22, -117, -48, -18, -106, -97, 42, 79});
      $s_aBiBGi = $d_R78SydHc(new byte[]{83, -61, 32, 41, 8, -34, 9, -126, -117, -37, -17, -33, 43, -82, 105, -6, -121, 19, -25, 63, -79, -114, 89, 17, -11, -21, 63, 15, -34, 126, 58, 66, -79, -51, 118, 113});
   }

   public static void cI() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      bT.ad.addElement($s_3OiTxp);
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

   public void cL() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      try {
         a.a($s_2yy8A9, new bZ("OK", a.a, $np_kGAAXw[7], (Object)null));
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
   private static String $d_R78SydHc(byte[] var0) {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{88, -97, -110, 11, -42, 101, -6, -20, -61, 60, 81, 8, 91, -67, -70, 98};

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

   public static boolean az() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      return cr;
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

   public void run() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

   }
}
