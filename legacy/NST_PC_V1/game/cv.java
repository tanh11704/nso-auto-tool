import java.io.DataInputStream;
import java.util.Random;
import nso.GameMidlet;

public final class cv {
   // $FF: synthetic field
   private static int $op_dsR4FR;
   // $FF: synthetic field
   private static String $s_r8U3Xs;
   // $FF: synthetic field
   private static int[] $np_j2c7QO;
   // $FF: synthetic field
   private static String $s_M2hhC3;
   private static Random a;

   static {
      $init_oJ4jzs();
      $npi_fVJQyc();
      a = new Random();
   }

   public static byte[] a(by var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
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

   public static int w(int var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      return a.nextInt(var0);
   }

   public static byte[] a(DataInputStream var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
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
   private static void $npi_fVJQyc() {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      String var0 = $s_r8U3Xs;
      int var1 = var0.length() / 4;
      $np_j2c7QO = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_j2c7QO[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static byte[] b(by var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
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
   private static void $init_oJ4jzs() {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      $s_M2hhC3 = $d_mxFoeIaw(new byte[]{-126, -126, -34, 20, 3, 94, 119, -95});
      $s_r8U3Xs = $d_mxFoeIaw(new byte[]{-14, 48, -114, -103, -97, -18, 57, -122, 92, 34, -10, -5, 112, 65, 2, 84, 34, -32, 126, 73, -81, -66, 105, -16, 12, 18, 38, 37, -128, -111, 50, -48, -105, -33, -21, -67, -78, -116, 0, 60, 121, 66, 87, -81, -107, -3, -30, -13, 71, -61, -37, -18, -62, -75, -114, -47, -20, -85, -87, -41});
   }

   public static void a(String var0, short var1) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      bF.a(var0, $s_M2hhC3.concat(String.valueOf(var1)), new bZ("", a.a(), $np_j2c7QO[7], (Object)null), new bZ("", a.a(), $np_j2c7QO[8], (Object)null));
   }

   public static void ar(String var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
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

   public static String i(String var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      String var1 = "";
      String var2 = "";
      if (var0.equals("")) {
         return var1;
      } else {
         if (var0.charAt($np_j2c7QO[4]) == $np_j2c7QO[5]) {
            var2 = "-";
            var0 = var0.substring($np_j2c7QO[2]);
         }

         for(int var3 = var0.length() - $np_j2c7QO[2]; var3 >= 0; --var3) {
            if ((var0.length() - $np_j2c7QO[2] - var3) % $np_j2c7QO[6] == 0 && var0.length() - $np_j2c7QO[2] - var3 > 0) {
               var1 = var0.charAt(var3) + "." + var1;
            } else {
               var1 = var0.charAt(var3) + var1;
            }
         }

         return var2 + var1;
      }
   }

   public static int f(int var0, int var1) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      return var0 >= var1 ? var0 : var0 + a.nextInt(var1 - var0 + $np_j2c7QO[2]);
   }

   // $FF: synthetic method
   private static String $d_mxFoeIaw(byte[] var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-85, -56, -103, -100, 21, -82, -62, 15, -27, -50, -70, -47, -29, -14, 26, 115};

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

   public static String g(int var0) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      int var1 = $np_j2c7QO[4];
      if (var0 > $np_j2c7QO[9]) {
         var1 = var0 / $np_j2c7QO[9];
         var0 %= $np_j2c7QO[9];
      }

      int var2 = $np_j2c7QO[4];
      if (var1 > $np_j2c7QO[9]) {
         var2 = var1 / $np_j2c7QO[9];
         var1 %= $np_j2c7QO[9];
      }

      int var3 = $np_j2c7QO[4];
      if (var2 > $np_j2c7QO[10]) {
         var3 = var2 / $np_j2c7QO[10];
         var2 %= $np_j2c7QO[10];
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
         if (var1 > $np_j2c7QO[11]) {
            var4 = var4 + var1;
         } else {
            var4 = var4 + "0" + var1;
         }

         var4 = var4 + ":";
         if (var0 > $np_j2c7QO[11]) {
            var4 = var4 + var0;
         } else {
            var4 = var4 + "0" + var0;
         }
      }

      return var4;
   }

   public static String a(String var0, String var1, String var2) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      StringBuffer var3;
      int var4;
      for(var3 = new StringBuffer(); (var4 = var0.indexOf(var1)) != $np_j2c7QO[3]; var0 = var0.substring(var4 + var1.length())) {
         var3.append(var0.substring($np_j2c7QO[4], var4) + var2);
      }

      var3.append(var0);
      return var3.toString();
   }

   public static int e(int var0, int var1) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      return $np_j2c7QO[0] + a.nextInt($np_j2c7QO[1]);
   }

   public static String[] b(String var0, String var1) {
      if ($op_dsR4FR != $op_dsR4FR) {
         int var10000 = $op_dsR4FR;
      }

      cu var2 = new cu();

      for(int var3 = var0.indexOf(var1); var3 >= 0; var3 = (var0 = var0.substring(var3 + var1.length())).indexOf(var1)) {
         var2.addElement(var0.substring($np_j2c7QO[4], var3));
      }

      var2.addElement(var0);
      String[] var5 = new String[var2.size()];
      if (var2.size() > 0) {
         for(int var4 = $np_j2c7QO[4]; var4 < var2.size(); ++var4) {
            var5[var4] = (String)var2.elementAt(var4);
         }
      }

      return var5;
   }
}
