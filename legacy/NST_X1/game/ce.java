public final class ce {
   private static int a;
   private static int cb;
   private static ct j;
   private static int bS;
   // $FF: synthetic field
   private static String $s_EMtZwB;
   private static int bT;
   private static int cc;
   private static cd b;
   // $FF: synthetic field
   private static int $op_GA3fTC;
   private static int ca;
   // $FF: synthetic field
   private static int[] $np_2Mz9se;

   static {
      $init_z0TkKV();
      $npi_FVJ3WB();
      j = new ct();
      a = $np_2Mz9se[16];
      bS = $np_2Mz9se[8];
      bT = $np_2Mz9se[14];
   }

   private static boolean p(String var0) {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      if (b != null && b.u != null && var0.equals(b.u)) {
         return (boolean)$np_2Mz9se[13];
      } else if (j.size() > 0 && var0.equals(((cd)j.lastElement()).u)) {
         return (boolean)$np_2Mz9se[13];
      } else if (var0.length() < $np_2Mz9se[11]) {
         return (boolean)$np_2Mz9se[9];
      } else {
         if (b != null && b.u != null && a < $np_2Mz9se[12] && b.u.length() >= $np_2Mz9se[11]) {
            String var1 = var0.substring($np_2Mz9se[9], $np_2Mz9se[11]);
            String var2 = b.u.substring($np_2Mz9se[9], $np_2Mz9se[11]);
            if (var1.equals(var2)) {
               int var9;
               for(var9 = $np_2Mz9se[18]; var9 < var0.length() && var9 < b.u.length() && (var0.charAt(var9) < $np_2Mz9se[19] || var0.charAt(var9) > $np_2Mz9se[20]) && var0.charAt(var9) == b.u.charAt(var9); ++var9) {
               }

               var2 = var0.substring(var9, var0.length());
               cd var10;
               (var10 = b).u = var10.u + ", " + var2;
               a = $np_2Mz9se[8];
               ca = $np_2Mz9se[9];
               return (boolean)$np_2Mz9se[13];
            }
         }

         String var6;
         if (j.size() > 0 && (var6 = ((cd)j.lastElement()).u).length() >= $np_2Mz9se[11]) {
            String var7 = var0.substring($np_2Mz9se[9], $np_2Mz9se[11]);
            String var3 = var6.substring($np_2Mz9se[9], $np_2Mz9se[11]);
            if (var7.equals(var3)) {
               int var4;
               for(var4 = $np_2Mz9se[18]; var4 < var0.length() && var4 < var6.length() && (var0.charAt(var4) < $np_2Mz9se[19] || var0.charAt(var4) > $np_2Mz9se[20]) && var0.charAt(var4) == var6.charAt(var4); ++var4) {
               }

               var0 = var0.substring(var4, var0.length());
               (new StringBuffer(String.valueOf(var6))).append(", ").append(var0);
               return (boolean)$np_2Mz9se[13];
            }
         }

         return (boolean)$np_2Mz9se[9];
      }
   }

   public static void a(aK var0) {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      int var1 = bS;
      int var2 = a.i - $np_2Mz9se[0];
      int var3 = a.h;
      if (a.f) {
         if (a.h >= $np_2Mz9se[1]) {
            var1 = $np_2Mz9se[2];
            var3 = a.h - $np_2Mz9se[3];
         } else {
            var1 = $np_2Mz9se[4];
            var3 = a.h - $np_2Mz9se[5] - $np_2Mz9se[6];
         }

         var2 = a.i - $np_2Mz9se[7];
         bS = var1 + $np_2Mz9se[8];
      }

      if (b != null && (a.a == null || a.a.b == null)) {
         var0.g($np_2Mz9se[9], $np_2Mz9se[9], a.h, a.i);
         if (a.f) {
            aE.a(var1, var2 - $np_2Mz9se[10], var3 + $np_2Mz9se[6], bT + $np_2Mz9se[11], var0);
         } else {
            var0.v($np_2Mz9se[9]);
            var0.f(var1 - $np_2Mz9se[8], var2, var3 + $np_2Mz9se[8], bT);
         }

         var0.g(var1, var2, var3, bT);
         b.b.a(var0, b.u, cb, var2 + $np_2Mz9se[12], $np_2Mz9se[9]);
      }

   }

   // $FF: synthetic method
   private static void $npi_FVJ3WB() {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      String var0 = $s_EMtZwB;
      int var1 = var0.length() / 4;
      $np_2Mz9se = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_2Mz9se[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_z0TkKV() {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      $s_EMtZwB = $d_iR1j62ic(new byte[]{-74, 60, 104, 80, -118, -115, -11, 124, 109, -21, 95, -34, 80, 120, -111, -107, 103, -24, -104, -105, -70, -115, -90, 65, -65, -123, 111, 14, -18, 42, -73, -59, 22, -100, 20, -89, 106, 45, 84, -111, -113, -117, -1, 126, -66, 26, 109, 53, -58, 76, -16, -9, 26, 125, 11, -95, 95, 123, 46, -82, -114, 74, 109, 101, -10, 124, 46, 7, -54, 77, 57, -15, 47, 43, -39, 30, 94, -70, -47, 92, -90, 44, 88, 39, -6, -99, -26, -6, 24, -29});
   }

   // $FF: synthetic method
   private static String $d_iR1j62ic(byte[] var0) {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{22, 3, 113, -96, -113, 9, -59, -27, -64, -17, 50, 71, 103, 125, 46, 49};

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
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      if (a == 0) {
         if ((cb += (bS - cb) / $np_2Mz9se[12]) - bS < $np_2Mz9se[12]) {
            cb = bS + $np_2Mz9se[8];
            a = $np_2Mz9se[8];
            ca = $np_2Mz9se[9];
            return;
         }
      } else if (a == $np_2Mz9se[8]) {
         if ((ca += $np_2Mz9se[13]) > b.a) {
            a = $np_2Mz9se[12];
            ca = $np_2Mz9se[9];
            return;
         }
      } else if (a == $np_2Mz9se[12]) {
         if (cb + cc < bS + a.h - $np_2Mz9se[14]) {
            cb -= $np_2Mz9se[15];
         } else {
            cb -= $np_2Mz9se[8];
         }

         if (cb + cc < bS) {
            a = $np_2Mz9se[10];
            ca = $np_2Mz9se[9];
            return;
         }
      } else if (a == $np_2Mz9se[10]) {
         if ((ca += $np_2Mz9se[13]) > $np_2Mz9se[6]) {
            a = $np_2Mz9se[16];
            ca = $np_2Mz9se[9];
            return;
         }
      } else if (a == $np_2Mz9se[16]) {
         if (j.size() > 0) {
            cd var0 = (cd)j.firstElement();
            j.removeElementAt($np_2Mz9se[9]);
            if (b != null && var0.u.equals(b.u)) {
               return;
            }

            b = var0;
            cc = var0.b.b(b.u);
            ca = $np_2Mz9se[9];
            a = $np_2Mz9se[9];
            cb = a.h;
            return;
         }

         b = null;
      }

   }

   public static void a(String var0, int var1, aJ var2) {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      if (!ac.h(var0)) {
         if (!p(var0)) {
            if (a.h == $np_2Mz9se[17]) {
               bS = $np_2Mz9se[13];
            }

            if (j.size() > $np_2Mz9se[6]) {
               j.removeElementAt($np_2Mz9se[9]);
            }

            j.addElement(new cd(var0, var2, var1));
         }

      }
   }

   public static void C(String var0) {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      if (!ac.h(var0)) {
         if (!p(var0)) {
            if (a.h == $np_2Mz9se[17]) {
               bS = $np_2Mz9se[13];
            }

            if (j.size() > $np_2Mz9se[6]) {
               j.removeElementAt($np_2Mz9se[9]);
            }

            j.addElement(new cd(var0));
         }

      }
   }

   public static boolean aS() {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      return (boolean)(a == $np_2Mz9se[16] && j.size() == 0 ? $np_2Mz9se[13] : $np_2Mz9se[9]);
   }

   public static void bL() {
      if ($op_GA3fTC != $op_GA3fTC) {
         int var10000 = $op_GA3fTC;
      }

      j.removeAllElements();
      b = null;
      a = $np_2Mz9se[16];
      ca = $np_2Mz9se[9];
   }
}
