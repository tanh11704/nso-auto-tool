import java.io.DataInputStream;
import java.util.Random;
import nso.GameMidlet;

public final class cu {
   // $FF: synthetic field
   private static int[] $np_vv0GIv;
   // $FF: synthetic field
   private static String $s_FjI02I;
   // $FF: synthetic field
   private static String $s_JmHSEq;
   private static Random a;
   // $FF: synthetic field
   private static int $op_6H4Khw;

   static {
      $init_lAWGqN();
      $npi_21uuwF();
      a = new Random();
   }

   public static String a(String var0, String var1, String var2) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      StringBuffer var3;
      int var4;
      for(var3 = new StringBuffer(); (var4 = var0.indexOf(var1)) != $np_vv0GIv[3]; var0 = var0.substring(var4 + var1.length())) {
         var3.append(var0.substring($np_vv0GIv[4], var4) + var2);
      }

      var3.append(var0);
      return var3.toString();
   }

   public static String g(int var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      int var1 = $np_vv0GIv[4];
      if (var0 > $np_vv0GIv[9]) {
         var1 = var0 / $np_vv0GIv[9];
         var0 %= $np_vv0GIv[9];
      }

      int var2 = $np_vv0GIv[4];
      if (var1 > $np_vv0GIv[9]) {
         var2 = var1 / $np_vv0GIv[9];
         var1 %= $np_vv0GIv[9];
      }

      int var3 = $np_vv0GIv[4];
      if (var2 > $np_vv0GIv[10]) {
         var3 = var2 / $np_vv0GIv[10];
         var2 %= $np_vv0GIv[10];
      }

      String var4 = "";
      if (var3 > 0) {
         var4 = var4 + var3;
         var4 = var4 + "d";
         var4 = var4 + var2 + "h";
      } else if (var2 > 0) {
         var4 = var4 + var2;
         var4 = var4 + "h";
         var4 = var4 + var1 + "'";
      } else {
         if (var1 > $np_vv0GIv[11]) {
            var4 = var4 + var1;
         } else {
            var4 = var4 + "0" + var1;
         }

         var4 = var4 + ":";
         if (var0 > $np_vv0GIv[11]) {
            var4 = var4 + var0;
         } else {
            var4 = var4 + "0" + var0;
         }
      }

      return var4;
   }

   public static int e(int var0, int var1) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      return $np_vv0GIv[0] + a.nextInt($np_vv0GIv[1]);
   }

   public static void a(String var0, short var1) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      bE.a(var0, $s_FjI02I.concat(String.valueOf(var1)), new bY("", a.a(), $np_vv0GIv[7], (Object)null), new bY("", a.a(), $np_vv0GIv[8], (Object)null));
   }

   public static String j(String var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      String var1 = "";
      String var2 = "";
      if (var0.equals("")) {
         return var1;
      } else {
         if (var0.charAt($np_vv0GIv[4]) == $np_vv0GIv[5]) {
            var2 = "-";
            var0 = var0.substring($np_vv0GIv[2]);
         }

         for(int var3 = var0.length() - $np_vv0GIv[2]; var3 >= 0; --var3) {
            if ((var0.length() - $np_vv0GIv[2] - var3) % $np_vv0GIv[6] == 0 && var0.length() - $np_vv0GIv[2] - var3 > 0) {
               var1 = var0.charAt(var3) + "." + var1;
            } else {
               var1 = var0.charAt(var3) + var1;
            }
         }

         return var2 + var1;
      }
   }

   public static byte[] a(DataInputStream var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      try {
         byte[] var1 = new byte[var0.readInt()];
         var0.read(var1);
         return var1;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   // $FF: synthetic method
   private static String $d_jl2cAxmC(byte[] var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{88, -16, 62, -26, 0, 21, 89, 105, 87, 81, -71, 80, -68, 32, 21, 75};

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

   public static String[] b(String var0, String var1) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      ct var2 = new ct();

      for(int var3 = var0.indexOf(var1); var3 >= 0; var3 = (var0 = var0.substring(var3 + var1.length())).indexOf(var1)) {
         var2.addElement(var0.substring($np_vv0GIv[4], var3));
      }

      var2.addElement(var0);
      String[] var5 = new String[var2.size()];
      if (var2.size() > 0) {
         for(int var4 = $np_vv0GIv[4]; var4 < var2.size(); ++var4) {
            var5[var4] = (String)var2.elementAt(var4);
         }
      }

      return var5;
   }

   public static int w(int var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      return a.nextInt(var0);
   }

   public static int f(int var0, int var1) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      return var0 >= var1 ? var0 : var0 + a.nextInt(var1 - var0 + $np_vv0GIv[2]);
   }

   public static byte[] a(bx var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      try {
         byte[] var1 = new byte[var0.a().readInt()];
         var0.a().read(var1);
         return var1;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   // $FF: synthetic method
   private static void $npi_21uuwF() {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      String var0 = $s_JmHSEq;
      int var1 = var0.length() / 4;
      $np_vv0GIv = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_vv0GIv[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_lAWGqN() {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      $s_FjI02I = $d_jl2cAxmC(new byte[]{45, -23, 91, 80, 80, 92, 119, -95});
      $s_JmHSEq = $d_jl2cAxmC(new byte[]{-3, 27, -21, -43, -68, -52, 114, 121, 111, 26, 106, -119, 73, -100, -74, 51, 45, -53, 27, 5, -116, -100, 34, 3, 63, 42, -70, 87, -71, 76, -122, 87, 30, -28, 116, 121, -97, -82, 125, -41, 74, 122, -55, -35, 42, -128, 86, -108, -50, -24, 68, 38, -17, -59, -57, -94, -33, -127, -87, -41});
   }

   public static void ar(String var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      try {
         GameMidlet.a.platformRequest(var0);
         return;
      } catch (Exception var4) {
         var4.printStackTrace();
      } finally {
         GameMidlet.a.notifyDestroyed();
      }

   }

   public static byte[] b(bx var0) {
      if ($op_6H4Khw != $op_6H4Khw) {
         int var10000 = $op_6H4Khw;
      }

      try {
         byte[] var1 = new byte[var0.a().readInt()];
         var0.a().read(var1);
         return var1;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }
}
