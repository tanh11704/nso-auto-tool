public final class P {
   // $FF: synthetic field
   private static String $s_WF4JMJ;
   // $FF: synthetic field
   private static String $s_ENbCH1;
   // $FF: synthetic field
   private static String $s_s014JM;
   // $FF: synthetic field
   private static int $op_naThZc;
   // $FF: synthetic field
   private static int[] $np_meC6qC;
   // $FF: synthetic field
   private static String $s_Azsa3E;
   // $FF: synthetic field
   private static String $s_3morcn;
   // $FF: synthetic field
   private static String $s_2ibZBt;

   static {
      $init_Ml5MKX();
      $npi_b6HQiY();
   }

   // $FF: synthetic method
   private static void $init_Ml5MKX() {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      $s_Azsa3E = $d_NvPeUp0r(new byte[]{-123, 87, -18, -119, 78, 88, -83, -19, -59, 75, -30, -82, 28, -53, 24});
      $s_2ibZBt = $d_NvPeUp0r(new byte[]{84, 17, 73, 125, -15});
      $s_ENbCH1 = $d_NvPeUp0r(new byte[]{-124, 52, 101, 18, 55, -85, -18});
      $s_3morcn = $d_NvPeUp0r(new byte[]{-68, 48, 73, 56, 123, 85, 121, -20, 66});
      $s_s014JM = $d_NvPeUp0r(new byte[]{-128, 3, 73, 56, 123, 85, 121, 1, -3});
      $s_WF4JMJ = $d_NvPeUp0r(new byte[]{116, -64, -87, 104, -41, -113, 25, -83, 52, 31, -106, -26, -4, -101, 35, -102, 127, 82, -57, 123, -111, -33, 119, 40});
   }

   private static cC a(cu var0, int var1) {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      try {
         return (cC)var0.elementAt(var1);
      } catch (RuntimeException var2) {
         return null;
      }
   }

   // $FF: synthetic method
   private static String $d_NvPeUp0r(byte[] var0) {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-48, -47, 98, -92, 126, -12, 58, -121, -21, 8, 28, -73, -25, 109, 95, -99};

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

   public static int a(aL var0, int var1, int var2) {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      int var3 = $np_meC6qC[0];
      int var4 = $np_meC6qC[0];
      int var5 = $np_meC6qC[0];
      cu var6 = bP.U;
      if (var0 != null && var6 != null) {
         for(int var7 = $np_meC6qC[0]; var7 < var6.size(); ++var7) {
            cC var8;
            if ((var8 = a(var6, var7)) != null && var8.dU > 0 && var8.id != 0 && var8.id != $np_meC6qC[1]) {
               if (var8.T == 0) {
                  ++var3;
               } else if (var8.T == $np_meC6qC[1]) {
                  ++var4;
               } else if (var8.T == $np_meC6qC[2]) {
                  ++var5;
               }
            }
         }

         StringBuffer var17;
         (var17 = new StringBuffer($s_Azsa3E)).append(var3).append($s_2ibZBt);
         var17.append(var4).append($s_2ibZBt);
         var17.append(var5);
         var2 += 12;
         aK.j.a(var0, var17.toString(), var1, var2, $np_meC6qC[0], aK.k);
         aM var18;
         aM var21 = (var18 = aM.f()) == null ? null : var18.e;
         aM var9 = var21;
         if (var21 != null) {
            int var10 = $np_meC6qC[0];
            if (var18.b != null) {
               for(int var11 = $np_meC6qC[0]; var11 < var18.b.length; ++var11) {
                  aT var12;
                  if ((var12 = var18.b[var11]) != null && var12.a != null && var12.a.L == $np_meC6qC[3]) {
                     var10 += var12.eR;
                  }
               }
            }

            int var19 = $np_meC6qC[0];
            int var20 = (int)(System.currentTimeMillis() / 1000L);
            if (var9.A != null) {
               for(int var13 = $np_meC6qC[0]; var13 < var9.A.size(); ++var13) {
                  an var14;
                  if ((var14 = (an)var9.A.elementAt(var13)) != null && var14.a != null && var14.a.n == 0) {
                     if (var14.bR < $np_meC6qC[4]) {
                        var14.bR = var20 - var14.bR;
                     }

                     if ((var19 = var14.a - (var20 - var14.bR)) < 0) {
                        var19 = $np_meC6qC[0];
                     }
                     break;
                  }
               }
            }

            int var15 = var2 + 12;
            aK.j.a(var0, $s_ENbCH1.concat(String.valueOf(var10)), var1, var15, $np_meC6qC[0], aK.k);
            int var16 = var15 + 12;
            aK.j.a(var0, $s_3morcn + var9.cz + "/" + var9.cB, var1, var16, $np_meC6qC[0], aK.k);
            var2 = var16 + 12;
            aK.j.a(var0, $s_s014JM + cv.g(var19), var1, var2, $np_meC6qC[0], aK.k);
         }
      }

      return var2;
   }

   // $FF: synthetic method
   private static void $npi_b6HQiY() {
      if ($op_naThZc != $op_naThZc) {
         int var10000 = $op_naThZc;
      }

      String var0 = $s_WF4JMJ;
      int var1 = var0.length() / 4;
      $np_meC6qC = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_meC6qC[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
