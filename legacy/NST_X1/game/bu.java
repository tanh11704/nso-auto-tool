import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import nso.GameMidlet;

public class bu implements Runnable {
   // $FF: synthetic field
   private static String $s_LGrM4O;
   // $FF: synthetic field
   private static String $s_llC8z0;
   // $FF: synthetic field
   private static String $s_u2LiFW;
   // $FF: synthetic field
   private static String $s_g6UOfa;
   // $FF: synthetic field
   private static String $s_t0jWbb;
   // $FF: synthetic field
   private static int[] $np_hqo30N;
   private static volatile boolean ct;
   // $FF: synthetic field
   private static String $s_HMX8iS;
   // $FF: synthetic field
   private static String $s_d1qZEM;
   // $FF: synthetic field
   private static String $s_a6ihcw;
   // $FF: synthetic field
   private static String $s_eUHfgO;
   // $FF: synthetic field
   private static String $s_MpZhT4;
   // $FF: synthetic field
   private static String $s_gW8Ij7;
   // $FF: synthetic field
   private static String $s_NaWQ9E;
   // $FF: synthetic field
   private static int $op_UybNiP;
   // $FF: synthetic field
   private static String $s_cA5m9D;
   public static bu a;

   static {
      $init_KjQqdD();
      $npi_Yw1xWC();
      a = new bu();
   }

   public static boolean aA() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return ct;
   }

   public static String r() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      Class var0 = bu.class;
      synchronized(bu.class){}
      return null;
   }

   // $FF: synthetic method
   private static void $npi_Yw1xWC() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      String var0 = $s_a6ihcw;
      int var1 = var0.length() / 4;
      $np_hqo30N = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_hqo30N[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void cJ() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      String var0 = s();
      cH();
      a.a = null;
      String var1;
      if ((var1 = d(var0)) != null) {
         a.e(var1);
      }

   }

   public static String e(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      HttpURLConnection var1 = null;
      BufferedReader var2 = null;
      boolean var12 = false;

      String var5;
      label133: {
         try {
            var12 = true;
            (var1 = (HttpURLConnection)(new URL(var0)).openConnection()).setConnectTimeout($np_hqo30N[0]);
            var1.setReadTimeout($np_hqo30N[1]);
            var2 = new BufferedReader(new InputStreamReader(var1.getInputStream(), $s_HMX8iS));
            StringBuilder var3 = new StringBuilder();

            String var4;
            while((var4 = var2.readLine()) != null) {
               var3.append(var4);
            }

            var5 = var3.toString();
            var12 = false;
            break label133;
         } catch (Exception var16) {
            var12 = false;
         } finally {
            if (var12) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Exception var13) {
                  }
               }

               if (var1 != null) {
                  var1.disconnect();
               }

            }
         }

         if (var2 != null) {
            try {
               var2.close();
            } catch (Exception var14) {
            }
         }

         if (var1 != null) {
            var1.disconnect();
         }

         return null;
      }

      try {
         var2.close();
      } catch (Exception var15) {
      }

      if (var1 != null) {
         var1.disconnect();
      }

      return var5;
   }

   public void cK() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      try {
         a.a($s_cA5m9D, new bY("OK", a.a, $np_hqo30N[7], (Object)null));
      } catch (Exception var1) {
      }
   }

   public static void cH() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      bS.ac.addElement($s_gW8Ij7);
   }

   public void cI() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      try {
         ByteBuffer.wrap(($s_t0jWbb + bQ.hy + "-" + null + $s_g6UOfa).getBytes($s_HMX8iS));
         throw new NullPointerException();
      } catch (Exception var1) {
      }
   }

   public void run() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

   }

   // $FF: synthetic method
   private static String $d_8QKfHn5Y(byte[] var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-83, 57, 78, -93, -68, 78, 53, 127, -62, 71, 30, 102, 65, -27, -2, -110};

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

   static String s() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return e($s_MpZhT4);
   }

   static String f(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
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

         for(int var7 = $np_hqo30N[2]; var7 < var6.length; var5[var7] = var7++) {
            String[] var8;
            if ((var8 = B.a(var6[var7].trim(), ":")).length < $np_hqo30N[3]) {
               throw new Exception($s_LGrM4O + (var7 + $np_hqo30N[4]) + $s_u2LiFW);
            }

            var1[var7] = var8[$np_hqo30N[2]];
            var2[var7] = var8[$np_hqo30N[4]];
            var3[var7] = Short.parseShort(var8[$np_hqo30N[5]]);
            var4[var7] = Byte.parseByte(var8[$np_hqo30N[6]]);
         }
      } catch (Exception var10) {
         return $s_d1qZEM + var10.getMessage() + ")";
      }

      GameMidlet.a = var1;
      GameMidlet.b = var2;
      GameMidlet.a = var3;
      GameMidlet.a = var4;
      GameMidlet.a = var5;

      try {
         GameMidlet.a();
         bF.cW();
         a.b();
         a.a.bM();
         return null;
      } catch (Exception var9) {
         return $s_NaWQ9E + var9.getMessage() + ")";
      }
   }

   // $FF: synthetic method
   private static void $init_KjQqdD() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      $s_gW8Ij7 = $d_8QKfHn5Y(new byte[]{88, -97, -127, 47, 47});
      $s_t0jWbb = $d_8QKfHn5Y(new byte[]{87, 109, -127, -25, -90, -5, 34, 39, 48, -61, -55});
      $s_g6UOfa = $d_8QKfHn5Y(new byte[]{-118, 105, -79, 21, -93, -24, -8, 51});
      $s_HMX8iS = $d_8QKfHn5Y(new byte[]{-95, -98, -73, 53, 82, 9, 114});
      $s_eUHfgO = $d_8QKfHn5Y(new byte[]{76, -69, -102, -21, -121, -56, -60, 10, 34, 67, -119, -8, 69, 17, -109, -125, 124, 97, -81, 51, -67, -97, -108, 39, -88, 112, 71, 104, 104, -110, -16, 16, -38, 63, 53, 29, 104, 99, -85, -93, 94, -38, -23, 82, 48, -92, 106, -43, -35, -59, 14, 80, 19, -8, -61, -103, -111, 42, -6, -56, 6, -2, 90, -66, 62, 32, 29, 106, -10, 7, -61, -43, -23, 78, -35, -74, 8, 0, -108, 68, -95, -103, -88, -25, -56, -45, -40, 53, 47, 127, -115, -91, -90, 94, -70, 84, -92, -103, 75, 22, 110, -115, 97, 106, 13, -85, 125, 22, -88, 110, -12, -28, 1, 57, 72, 7, 104, 115, 120, 85, 79, -33, 45, 5, 70, -66, 26, -12, -60, -6, 43, -74, -50, 109, -67, -108, -83, 14, 58, 2, -52, -104, 73, -62, -46, -35, -4, -91, 61, 20, -27, -70, -5, 61, 30, -46, -31, 30, 122, -108, 98, 64, 125, 88, 42, 46, 2, 41, -34, 119, -67, -42, 104, 45, -76, -92, 65, 121, -120, -57, -88, -77, -72, 21, 15, -97, 109, 69, -122, 126, -38, 52, -124, -70, 107, -10, -114, -107, 125, 74, 114, -57, 93, 54, -120, -115, 20, -60, 33, 25, 40, 103, 72, 83, 88, -75, -81, -1, 13, 37, 38, -34, 58, -44, 36, 25, -53, -106, -18, 53, -47, -22, -101, 52, -38, -30, -16, -21, 116, -96, 72, 73, -15, 68, 27, -60, -4, -114, 13, -112, -89, -120, -58, 56, -122, 126, 126, 118, -73, -3, -127, -61, 5, 7, -14, -114, 77, -71, -116, 14, -101, 113, 105, 107, 99, 57, 124, -107, 95, 123, -94, 115, 71, 104, 102, -98, -16, 23, -28, -38, -7, -14, 103, 109, -85, -89, 94, -38, 53, 31, 44, -94, 52, -31, 12, 4, -52, -122, -62, 12, 61, -60, 72, -48, -26, -14, 2, -8, 70, -52, 18, -55, -44, -77, -62, 9, 4, -106, 55, -114, -53, -10, -47, 0, -108, -120, 84, 105, -111, 34, 38, -26, -44, 120, -30, -68, -97, -102, 121, 31, -21, -110, 98, 91, 75, 16, 117, 104, -82, 42, -35, 98, 105, 85, 113, 104, -9, 36, -14, -50, 113, -56, -102, 76, 126, 28, 116, -37, -27, 71, -121, -31, 65, -55, -60, 52, 27, -68, -52, 54, -79, -121, -95, 13, -59, 109, 12, -97, 21, -3, 20, 41, -47, 98, -26, 38, 20, -72, 34, -4, -33, -36, 49, 80, 59, 82, -115, 64, -65, -120, 50, 40, 34, 35, -51, 111, 104, -54, 105, 36, -7, -93, 73, -112, 76, 2, 70, -122, -78, 78, -52, -86, 123, 64, 126, 51, -119, 1, 122, -96, -100, -16, -107, 72, -114, 10, -68, 14, 74, 66, 81, -114, 10, 4, -46, -16, -19, -88, -70, 53, 110});
      $s_llC8z0 = $d_8QKfHn5Y(new byte[]{82, -119, -97, -18, 122, -75, 83, -57, 43, -108, -5, -15, -25, -47, -113, 48, 99, 98, -4, 107, -11, -84, -82, 24, 79});
      $s_MpZhT4 = $d_8QKfHn5Y(new byte[]{-74, -66, -31, -10, 80, 9, -49, 20, 41, -109, -119, -10, 87, 3, -118, 121, 97, 100, -81, 51, -67, -97, -97, 127, 108, -79, -127, 102, -90, -38, -70, -92, 80});
      $s_LGrM4O = $d_8QKfHn5Y(new byte[]{-78, -17, 35, -12, -123, 26, 24, -12});
      $s_u2LiFW = $d_8QKfHn5Y(new byte[]{110, -66, -107, -23, 59, 124, 95, 19, -20, -128, 85, 14, 18, -111, 65, -83, 104, 99, -56, 56});
      $s_d1qZEM = $d_8QKfHn5Y(new byte[]{-125, -119, -108, 38, 38, -85, -67, -35, 67, -114, 67, -92, 70, -111, 64, -79, 104, 99, -87, -10, -75, -109, -19, -83, 47, 108, -103, 63, -91, -39, 9, -18, 24, -22, 49, 1, 108, 98, 94, -75, -21, -77, -28, 76, 34, -1, -37, 25, 30, 2, 29, -73});
      $s_NaWQ9E = $d_8QKfHn5Y(new byte[]{-46, -39, 50, -93, 122, 102, 109, -121, 115, -25, 66, -92, -26, 33, 60, -64, -3, 55, 34, 51, 74, -106, 109, 122, 116, 108, -124, -37, -15, -49, -82, 96, 24, 18, -105, 86, 108, 97, 94, 5, 13, -20, 91, 72, 97, 23, -69, 34, -57, 58, 9, -47, 65, 97, -59, -24, 84, -79, 91});
      $s_cA5m9D = $d_8QKfHn5Y(new byte[]{89, -17, -52, -7, 122, -59, 54, -121, 115, -43, -5, -21, 74, -4, 86, 113, -66, 62, 12, 92, -6, 11, 11, -75, 123, 108, -98, -75, -17, 3, 42, 79});
      $s_a6ihcw = $d_8QKfHn5Y(new byte[]{14, 42, 66, -128, -30, 58, -98, 69, -28, 124, -37, 68, -94, -78, 6, 16, -62, -6, -99, -106, 43, 106, -50, -24, -102, 76, 11, -108, 87, 98, -43, 104, 108, 120, 118, 113});
   }

   static String d(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (var0 == null) {
         return f($s_eUHfgO);
      } else {
         String var1;
         return (var1 = f(var0)) == null ? null : $s_llC8z0.concat(String.valueOf(var1));
      }
   }
}
