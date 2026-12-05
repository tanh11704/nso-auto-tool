public final class cf {
   private static int bS;
   private static int bT;
   private static cu k;
   private static int cb;
   private static int ca;
   private static int cc;
   // $FF: synthetic field
   private static int[] $np_uRjIbd;
   // $FF: synthetic field
   private static int $op_hjAxWB;
   private static int a;
   // $FF: synthetic field
   private static String $s_gJ1aJm;
   private static ce b;

   static {
      $init_LIiHBv();
      $npi_2KSLts();
      k = new cu();
      a = $np_uRjIbd[16];
      bS = $np_uRjIbd[8];
      bT = $np_uRjIbd[14];
   }

   public static boolean aR() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      return (boolean)(a == $np_uRjIbd[16] && k.size() == 0 ? $np_uRjIbd[13] : $np_uRjIbd[9]);
   }

   // $FF: synthetic method
   private static String $d_elq4OIGy(byte[] var0) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-49, 79, 54, 90, -127, -120, -3, -90, -17, 101, 39, -85, -115, 14, 125, -10};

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

   public static void bM() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      k.removeAllElements();
      b = null;
      a = $np_uRjIbd[16];
      ca = $np_uRjIbd[9];
   }

   private static boolean o(String var0) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      if (b != null && b.u != null && var0.equals(b.u)) {
         return (boolean)$np_uRjIbd[13];
      } else if (k.size() > 0 && var0.equals(((ce)k.lastElement()).u)) {
         return (boolean)$np_uRjIbd[13];
      } else if (var0.length() < $np_uRjIbd[11]) {
         return (boolean)$np_uRjIbd[9];
      } else {
         if (b != null && b.u != null && a < $np_uRjIbd[12] && b.u.length() >= $np_uRjIbd[11]) {
            String var1 = var0.substring($np_uRjIbd[9], $np_uRjIbd[11]);
            String var2 = b.u.substring($np_uRjIbd[9], $np_uRjIbd[11]);
            if (var1.equals(var2)) {
               int var9;
               for(var9 = $np_uRjIbd[18]; var9 < var0.length() && var9 < b.u.length() && (var0.charAt(var9) < $np_uRjIbd[19] || var0.charAt(var9) > $np_uRjIbd[20]) && var0.charAt(var9) == b.u.charAt(var9); ++var9) {
               }

               var2 = var0.substring(var9, var0.length());
               ce var10;
               (var10 = b).u = var10.u + ", " + var2;
               a = $np_uRjIbd[8];
               ca = $np_uRjIbd[9];
               return (boolean)$np_uRjIbd[13];
            }
         }

         String var6;
         if (k.size() > 0 && (var6 = ((ce)k.lastElement()).u).length() >= $np_uRjIbd[11]) {
            String var7 = var0.substring($np_uRjIbd[9], $np_uRjIbd[11]);
            String var3 = var6.substring($np_uRjIbd[9], $np_uRjIbd[11]);
            if (var7.equals(var3)) {
               int var4;
               for(var4 = $np_uRjIbd[18]; var4 < var0.length() && var4 < var6.length() && (var0.charAt(var4) < $np_uRjIbd[19] || var0.charAt(var4) > $np_uRjIbd[20]) && var0.charAt(var4) == var6.charAt(var4); ++var4) {
               }

               var0 = var0.substring(var4, var0.length());
               (new StringBuffer(String.valueOf(var6))).append(", ").append(var0);
               return (boolean)$np_uRjIbd[13];
            }
         }

         return (boolean)$np_uRjIbd[9];
      }
   }

   public static void a(String var0, int var1, aK var2) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      if (!ad.h(var0)) {
         if (!o(var0)) {
            if (a.h == $np_uRjIbd[17]) {
               bS = $np_uRjIbd[13];
            }

            if (k.size() > $np_uRjIbd[6]) {
               k.removeElementAt($np_uRjIbd[9]);
            }

            k.addElement(new ce(var0, var2, var1));
         }

      }
   }

   // $FF: synthetic method
   private static void $npi_2KSLts() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      String var0 = $s_gJ1aJm;
      int var1 = var0.length() / 4;
      $np_uRjIbd = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_uRjIbd[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void a(aL var0) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      int var1 = bS;
      int var2 = a.i - $np_uRjIbd[0];
      int var3 = a.h;
      if (a.f) {
         if (a.h >= $np_uRjIbd[1]) {
            var1 = $np_uRjIbd[2];
            var3 = a.h - $np_uRjIbd[3];
         } else {
            var1 = $np_uRjIbd[4];
            var3 = a.h - $np_uRjIbd[5] - $np_uRjIbd[6];
         }

         var2 = a.i - $np_uRjIbd[7];
         bS = var1 + $np_uRjIbd[8];
      }

      if (b != null && (a.a == null || a.a.b == null)) {
         var0.g($np_uRjIbd[9], $np_uRjIbd[9], a.h, a.i);
         if (a.f) {
            aF.a(var1, var2 - $np_uRjIbd[10], var3 + $np_uRjIbd[6], bT + $np_uRjIbd[11], var0);
         } else {
            var0.u($np_uRjIbd[9]);
            var0.f(var1 - $np_uRjIbd[8], var2, var3 + $np_uRjIbd[8], bT);
         }

         var0.g(var1, var2, var3, bT);
         b.b.a(var0, b.u, cb, var2 + $np_uRjIbd[12], $np_uRjIbd[9]);
      }

   }

   public static void bN() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      if (a == 0) {
         if ((cb += (bS - cb) / $np_uRjIbd[12]) - bS < $np_uRjIbd[12]) {
            cb = bS + $np_uRjIbd[8];
            a = $np_uRjIbd[8];
            ca = $np_uRjIbd[9];
            return;
         }
      } else if (a == $np_uRjIbd[8]) {
         if ((ca += $np_uRjIbd[13]) > b.a) {
            a = $np_uRjIbd[12];
            ca = $np_uRjIbd[9];
            return;
         }
      } else if (a == $np_uRjIbd[12]) {
         if (cb + cc < bS + a.h - $np_uRjIbd[14]) {
            cb -= $np_uRjIbd[15];
         } else {
            cb -= $np_uRjIbd[8];
         }

         if (cb + cc < bS) {
            a = $np_uRjIbd[10];
            ca = $np_uRjIbd[9];
            return;
         }
      } else if (a == $np_uRjIbd[10]) {
         if ((ca += $np_uRjIbd[13]) > $np_uRjIbd[6]) {
            a = $np_uRjIbd[16];
            ca = $np_uRjIbd[9];
            return;
         }
      } else if (a == $np_uRjIbd[16]) {
         if (k.size() > 0) {
            ce var0 = (ce)k.firstElement();
            k.removeElementAt($np_uRjIbd[9]);
            if (b != null && var0.u.equals(b.u)) {
               return;
            }

            b = var0;
            cc = var0.b.c(b.u);
            ca = $np_uRjIbd[9];
            a = $np_uRjIbd[9];
            cb = a.h;
            return;
         }

         b = null;
      }

   }

   // $FF: synthetic method
   private static void $init_LIiHBv() {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      $s_gJ1aJm = $d_elq4OIGy(new byte[]{-107, 101, 99, -71, 67, 52, -66, -77, -78, 38, -64, -21, 117, 68, 67, -72, 90, -87, -109, 66, 115, 52, -19, 12, 124, 84, -16, 59, 71, 10, -119, -24, 53, -59, -121, 114, -93, -108, 31, -36, 76, 70, 96, 75, 23, 58, 95, 24, -27, 21, -5, 34, -45, -60, -80, -20, -100, -74, -65, -101, 39, 106, 63, 72, -43, 37, 41, -46, 3, -12, -126, -68, -20, -26, 78, 43, -9, -102, 3, 115, -123, 117, 83, 82, 51, 36, -83, 53, 24, -29});
   }

   public static void C(String var0) {
      if ($op_hjAxWB != $op_hjAxWB) {
         int var10000 = $op_hjAxWB;
      }

      if (!ad.h(var0)) {
         if (!o(var0)) {
            if (a.h == $np_uRjIbd[17]) {
               bS = $np_uRjIbd[13];
            }

            if (k.size() > $np_uRjIbd[6]) {
               k.removeElementAt($np_uRjIbd[9]);
            }

            k.addElement(new ce(var0));
         }

      }
   }
}
