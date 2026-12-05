public final class cc {
   public static int E;
   private static int ca;
   // $FF: synthetic field
   private static String $s_OnPEMQ;
   private static ce a;
   private static int cb;
   private static int bT;
   private static int cc;
   // $FF: synthetic field
   private static int[] $np_0xlyo1;
   private static cu o;
   // $FF: synthetic field
   private static int $op_XdFbrc;
   private static int bS;

   static {
      $init_8cStJH();
      $npi_DjVrTf();
      o = new cu();
      ca = $np_0xlyo1[6];
      bT = $np_0xlyo1[9];
      E = $np_0xlyo1[15];
   }

   public static void bM() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      o.removeAllElements();
      a = null;
      ca = $np_0xlyo1[6];
      cb = $np_0xlyo1[1];
   }

   // $FF: synthetic method
   private static String $d_4DW5frNw(byte[] var0) {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{37, -35, -128, 80, 83, -108, -11, 72, -119, 106, -121, 63, -53, 109, 114, -110};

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

   // $FF: synthetic method
   private static void $npi_DjVrTf() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      String var0 = $s_OnPEMQ;
      int var1 = var0.length() / 4;
      $np_0xlyo1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_0xlyo1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void a(String var0, int var1, aK var2) {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      if (!ad.h(var0)) {
         String var3 = var0;
         int var4;
         if (a != null && a.u != null && var0.equals(a.u)) {
            var4 = $np_0xlyo1[10];
         } else if (o.size() > 0 && var0.equals(((ce)o.lastElement()).u)) {
            var4 = $np_0xlyo1[10];
         } else {
            label105: {
               if (var0.length() >= $np_0xlyo1[5]) {
                  if (a != null && a.u != null && ca < $np_0xlyo1[8] && a.u.length() >= $np_0xlyo1[5]) {
                     String var5 = var0.substring($np_0xlyo1[1], $np_0xlyo1[5]);
                     String var6 = a.u.substring($np_0xlyo1[1], $np_0xlyo1[5]);
                     if (var5.equals(var6)) {
                        int var13;
                        for(var13 = $np_0xlyo1[13]; var13 < var3.length() && var13 < a.u.length() && var3.charAt(var13) == a.u.charAt(var13); ++var13) {
                        }

                        var6 = var3.substring(var13, var3.length());
                        ce var14;
                        (var14 = a).u = var14.u + ", " + var6;
                        ca = $np_0xlyo1[9];
                        cb = $np_0xlyo1[1];
                        var4 = $np_0xlyo1[10];
                        break label105;
                     }
                  }

                  String var10;
                  if (o.size() > 0 && (var10 = ((ce)o.lastElement()).u).length() >= $np_0xlyo1[5]) {
                     String var11 = var0.substring($np_0xlyo1[1], $np_0xlyo1[5]);
                     String var7 = var10.substring($np_0xlyo1[1], $np_0xlyo1[5]);
                     if (var11.equals(var7)) {
                        int var8;
                        for(var8 = $np_0xlyo1[13]; var8 < var3.length() && var8 < var10.length() && var3.charAt(var8) == var10.charAt(var8); ++var8) {
                        }

                        var3 = var3.substring(var8, var3.length());
                        (new StringBuffer(String.valueOf(var10))).append(", ").append(var3);
                        var4 = $np_0xlyo1[10];
                        break label105;
                     }
                  }
               }

               var4 = $np_0xlyo1[1];
            }
         }

         if (var4 == 0) {
            if (a.h == $np_0xlyo1[14]) {
               bT = $np_0xlyo1[10];
            }

            if (o.size() > $np_0xlyo1[4]) {
               o.removeElementAt($np_0xlyo1[1]);
            }

            o.addElement(new ce(var0, var2, var1));
         }

      }
   }

   // $FF: synthetic method
   private static void $init_8cStJH() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      $s_OnPEMQ = $d_4DW5frNw(new byte[]{117, 87, 71, -50, -11, 32, -42, 64, 27, -36, -94, 84, 90, -9, 23, 68, -91, -121, -73, 42, -59, 112, -122, 42, -114, -81, -65, 61, -17, 102, 96, -49, -43, -9, -25, 42, 21, -128, 118, -29, -66, -1, -49, 75, -65, 86, -80, 59, 5, 39, -41, 12, -59, -48, 38, -48, 104, 15, 31, -27, -106, 6, -64, 106, -9, -105, 7, -66, -75, -41, 5, -14});
   }

   public static void bN() {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      if (a.f) {
         E = $np_0xlyo1[7];
      }

      if (ca == 0) {
         if ((cc += (bT - cc) / $np_0xlyo1[8]) - bT < $np_0xlyo1[8]) {
            cc = bT + $np_0xlyo1[9];
            ca = $np_0xlyo1[9];
            cb = $np_0xlyo1[1];
            return;
         }
      } else if (ca == $np_0xlyo1[9]) {
         if ((cb += $np_0xlyo1[10]) > a.a) {
            ca = $np_0xlyo1[8];
            cb = $np_0xlyo1[1];
            return;
         }
      } else if (ca == $np_0xlyo1[8]) {
         if (cc + bS < bT + a.h - $np_0xlyo1[11]) {
            cc -= $np_0xlyo1[12];
         } else {
            cc -= $np_0xlyo1[9];
         }

         if (cc + bS < bT) {
            ca = $np_0xlyo1[3];
            cb = $np_0xlyo1[1];
            return;
         }
      } else if (ca == $np_0xlyo1[3]) {
         if ((cb += $np_0xlyo1[10]) > $np_0xlyo1[4]) {
            ca = $np_0xlyo1[6];
            cb = $np_0xlyo1[1];
            return;
         }
      } else if (ca == $np_0xlyo1[6]) {
         if (o.size() > 0) {
            ce var0 = (ce)o.firstElement();
            o.removeElementAt($np_0xlyo1[1]);
            if (a != null && var0.u.equals(a.u)) {
               return;
            }

            a = var0;
            bS = var0.b.c(a.u);
            cb = $np_0xlyo1[1];
            ca = $np_0xlyo1[1];
            cc = a.h;
            return;
         }

         a = null;
         if (a.f) {
            E = $np_0xlyo1[1];
         }
      }

   }

   public static void a(aL var0) {
      if ($op_XdFbrc != $op_XdFbrc) {
         int var10000 = $op_XdFbrc;
      }

      int var1 = a.t ? $np_0xlyo1[0] : $np_0xlyo1[1];
      int var2 = a.h;
      if (a != null) {
         var0.g($np_0xlyo1[1], $np_0xlyo1[1], a.h, a.i);
         if (!a.f) {
            aF.a($np_0xlyo1[2], var1 - $np_0xlyo1[3], var2 + $np_0xlyo1[4], E + $np_0xlyo1[5], var0);
         } else {
            var0.u($np_0xlyo1[1]);
            var0.f($np_0xlyo1[1], var1, var2, E);
         }

         var0.g($np_0xlyo1[1], var1, var2, E + $np_0xlyo1[6]);
         a.b.a(var0, a.u, cc, var1 + $np_0xlyo1[6], $np_0xlyo1[1]);
      }

   }
}
