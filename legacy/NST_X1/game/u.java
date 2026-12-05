public final class u {
   private static boolean X;
   private static boolean Z;
   private static boolean Y;
   private static final Object c;
   // $FF: synthetic field
   private static int $op_9Xg8K9;
   private static final Object e;
   private static final Object d;
   private static final Object b;
   // $FF: synthetic field
   private static int[] $np_x8tYqE;
   // $FF: synthetic field
   private static String $s_a5xlfc;
   public static boolean W;
   private static final Object a;

   static {
      $init_dNa2iN();
      $npi_1kFy11();
      a = new Object();
      b = new Object();
      c = new Object();
      d = new Object();
      e = new Object();
      W = (boolean)$np_x8tYqE[1];
      X = (boolean)$np_x8tYqE[1];
      Y = (boolean)$np_x8tYqE[1];
      Z = (boolean)$np_x8tYqE[1];
   }

   public static void ai() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      if (Y) {
         a(c);
         Y = (boolean)$np_x8tYqE[1];
      }

   }

   private static void a(Object var0) {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      synchronized(var0) {
         var0.notifyAll();
      }
   }

   // $FF: synthetic method
   private static String $d_lTPSusJG(byte[] var0) {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{56, 18, 24, 107, 6, -9, -93, 74, 88, 64, 16, 96, 44, -108, 74, -110};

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

   public static void ae() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      if (W) {
         a(a);
         W = (boolean)$np_x8tYqE[1];
      }

   }

   public static void af() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      X = (boolean)$np_x8tYqE[0];
      a(b, 2000L);
   }

   public static void ak() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      if (Z) {
         a(d);
         Z = (boolean)$np_x8tYqE[1];
      }

   }

   public static boolean s() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      W = (boolean)$np_x8tYqE[0];
      long var0 = System.currentTimeMillis();
      a(a, 400L);
      return (boolean)(System.currentTimeMillis() - var0 < 400L ? $np_x8tYqE[0] : $np_x8tYqE[1]);
   }

   public static void ag() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      if (X) {
         a(b);
         X = (boolean)$np_x8tYqE[1];
      }

   }

   public static void ah() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      Y = (boolean)$np_x8tYqE[0];
      a(c, 2000L);
   }

   public static void aj() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      Z = (boolean)$np_x8tYqE[0];
      a(d, 3000L);
   }

   private static void a(Object var0, long var1) {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      synchronized(var0) {
         try {
            var0.wait(var1);
         } catch (InterruptedException var5) {
         }

      }
   }

   public static void a(long var0) {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      a(e, var0);
   }

   // $FF: synthetic method
   private static void $npi_1kFy11() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      String var0 = $s_a5xlfc;
      int var1 = var0.length() / 4;
      $np_x8tYqE = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_x8tYqE[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_dNa2iN() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      $s_a5xlfc = $d_lTPSusJG(new byte[]{83, 15, 16, 19, -96, 21, 121, 23, 23, -127});
   }

   public static void al() {
      if ($op_9Xg8K9 != $op_9Xg8K9) {
         int var10000 = $op_9Xg8K9;
      }

      a(e);
   }
}
