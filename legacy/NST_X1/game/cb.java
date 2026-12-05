public final class cb {
   private static int bT;
   private static cd a;
   private static int ca;
   private static int cc;
   private static int cb;
   // $FF: synthetic field
   private static int[] $np_rRblB8;
   private static int bS;
   // $FF: synthetic field
   private static int $op_fhRwID;
   private static ct n;
   // $FF: synthetic field
   private static String $s_ySfdef;
   public static int E;

   static {
      $init_tb6rwH();
      $npi_b3aVB8();
      n = new ct();
      ca = $np_rRblB8[6];
      bT = $np_rRblB8[9];
      E = $np_rRblB8[15];
   }

   public static void a(aK var0) {
      if ($op_fhRwID != $op_fhRwID) {
         int var10000 = $op_fhRwID;
      }

      int var1 = a.t ? $np_rRblB8[0] : $np_rRblB8[1];
      int var2 = a.h;
      if (a != null) {
         var0.g($np_rRblB8[1], $np_rRblB8[1], a.h, a.i);
         if (!a.f) {
            aE.a($np_rRblB8[2], var1 - $np_rRblB8[3], var2 + $np_rRblB8[4], E + $np_rRblB8[5], var0);
         } else {
            var0.v($np_rRblB8[1]);
            var0.f($np_rRblB8[1], var1, var2, E);
         }

         var0.g($np_rRblB8[1], var1, var2, E + $np_rRblB8[6]);
         a.b.a(var0, a.u, cc, var1 + $np_rRblB8[6], $np_rRblB8[1]);
      }

   }

   public static void a(String var0, int var1, aJ var2) {
      if ($op_fhRwID != $op_fhRwID) {
         int var10000 = $op_fhRwID;
      }

      if (!ac.h(var0)) {
         String var3 = var0;
         int var4;
         if (a != null && a.u != null && var0.equals(a.u)) {
            var4 = $np_rRblB8[10];
         } else if (n.size() > 0 && var0.equals(((cd)n.lastElement()).u)) {
            var4 = $np_rRblB8[10];
         } else {
            label105: {
               if (var0.length() >= $np_rRblB8[5]) {
                  if (a != null && a.u != null && ca < $np_rRblB8[8] && a.u.length() >= $np_rRblB8[5]) {
                     String var5 = var0.substring($np_rRblB8[1], $np_rRblB8[5]);
                     String var6 = a.u.substring($np_rRblB8[1], $np_rRblB8[5]);
                     if (var5.equals(var6)) {
                        int var13;
                        for(var13 = $np_rRblB8[13]; var13 < var3.length() && var13 < a.u.length() && var3.charAt(var13) == a.u.charAt(var13); ++var13) {
                        }

                        var6 = var3.substring(var13, var3.length());
                        cd var14;
                        (var14 = a).u = var14.u + ", " + var6;
                        ca = $np_rRblB8[9];
                        cb = $np_rRblB8[1];
                        var4 = $np_rRblB8[10];
                        break label105;
                     }
                  }

                  String var10;
                  if (n.size() > 0 && (var10 = ((cd)n.lastElement()).u).length() >= $np_rRblB8[5]) {
                     String var11 = var0.substring($np_rRblB8[1], $np_rRblB8[5]);
                     String var7 = var10.substring($np_rRblB8[1], $np_rRblB8[5]);
                     if (var11.equals(var7)) {
                        int var8;
                        for(var8 = $np_rRblB8[13]; var8 < var3.length() && var8 < var10.length() && var3.charAt(var8) == var10.charAt(var8); ++var8) {
                        }

                        var3 = var3.substring(var8, var3.length());
                        (new StringBuffer(String.valueOf(var10))).append(", ").append(var3);
                        var4 = $np_rRblB8[10];
                        break label105;
                     }
                  }
               }

               var4 = $np_rRblB8[1];
            }
         }

         if (var4 == 0) {
            if (a.h == $np_rRblB8[14]) {
               bT = $np_rRblB8[10];
            }

            if (n.size() > $np_rRblB8[4]) {
               n.removeElementAt($np_rRblB8[1]);
            }

            n.addElement(new cd(var0, var2, var1));
         }

      }
   }

   // $FF: synthetic method
   private static void $npi_b3aVB8() {
      if ($op_fhRwID != $op_fhRwID) {
         int var10000 = $op_fhRwID;
      }

      String var0 = $s_ySfdef;
      int var1 = var0.length() / 4;
      $np_rRblB8 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_rRblB8[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void bL() {
      if ($op_fhRwID != $op_fhRwID) {
         int var10000 = $op_fhRwID;
      }

      n.removeAllElements();
      a = null;
      ca = $np_rRblB8[6];
      cb = $np_rRblB8[1];
   }

   // $FF: synthetic method
   private static String $d_tAcFZWbd(byte[] var0) {
      if ($op_fhRwID != $op_fhRwID) {
         int var10000 = $op_fhRwID;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-103, -45, -71, -99, 126, -39, -47, 18, -65, -84, 86, 94, -125, -122, -62, 57};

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
   private static void $init_tb6rwH() {
      if ($op_fhRwID != $op_fhRwID) {
         int var10000 = $op_fhRwID;
      }

      $s_ySfdef = $d_tAcFZWbd(new byte[]{4, -120, 112, 53, 115, 73, 25, 55, -76, -89, 55, 11, -56, 46, -22, -77, -44, 88, -128, -23, 67, 25, 73, 73, -39, 80, -88, -96, -3, 61, -99, 46, -92, 40, -48, -55, -109, -23, -71, -112, -23, 0, -40, -42, -83, 13, 77, -38, 116, -8, -32, 119, -125, -71, -23, -89, 67, -16, 8, 56, -108, 93, 61, -119, -122, 72, 48, 69, 51, -72, 5, -14});
   }

   public static void bM() {
      if ($op_fhRwID != $op_fhRwID) {
         int var10000 = $op_fhRwID;
      }

      if (a.f) {
         E = $np_rRblB8[7];
      }

      if (ca == 0) {
         if ((cc += (bT - cc) / $np_rRblB8[8]) - bT < $np_rRblB8[8]) {
            cc = bT + $np_rRblB8[9];
            ca = $np_rRblB8[9];
            cb = $np_rRblB8[1];
            return;
         }
      } else if (ca == $np_rRblB8[9]) {
         if ((cb += $np_rRblB8[10]) > a.a) {
            ca = $np_rRblB8[8];
            cb = $np_rRblB8[1];
            return;
         }
      } else if (ca == $np_rRblB8[8]) {
         if (cc + bS < bT + a.h - $np_rRblB8[11]) {
            cc -= $np_rRblB8[12];
         } else {
            cc -= $np_rRblB8[9];
         }

         if (cc + bS < bT) {
            ca = $np_rRblB8[3];
            cb = $np_rRblB8[1];
            return;
         }
      } else if (ca == $np_rRblB8[3]) {
         if ((cb += $np_rRblB8[10]) > $np_rRblB8[4]) {
            ca = $np_rRblB8[6];
            cb = $np_rRblB8[1];
            return;
         }
      } else if (ca == $np_rRblB8[6]) {
         if (n.size() > 0) {
            cd var0 = (cd)n.firstElement();
            n.removeElementAt($np_rRblB8[1]);
            if (a != null && var0.u.equals(a.u)) {
               return;
            }

            a = var0;
            bS = var0.b.b(a.u);
            cb = $np_rRblB8[1];
            ca = $np_rRblB8[1];
            cc = a.h;
            return;
         }

         a = null;
         if (a.f) {
            E = $np_rRblB8[1];
         }
      }

   }
}
