public final class O {
   // $FF: synthetic field
   private static String $s_g1rKRL;
   // $FF: synthetic field
   private static int $op_EszQf3;
   // $FF: synthetic field
   private static int[] $np_WnPUqR;
   // $FF: synthetic field
   private static String $s_cYGbSy;
   // $FF: synthetic field
   private static String $s_hWuEk6;
   // $FF: synthetic field
   private static String $s_d80FPU;
   // $FF: synthetic field
   private static String $s_CVnFNs;
   // $FF: synthetic field
   private static String $s_EjYwYF;

   static {
      $init_mp1fQR();
      $npi_PlNhDx();
   }

   // $FF: synthetic method
   private static String $d_peyWwcnK(byte[] var0) {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-7, 81, -4, -113, -37, 70, 7, -111, 65, -124, -63, -108, -112, -121, 32, -99};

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

   public static int a(aK var0, int var1, int var2) {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      int var3 = $np_WnPUqR[0];
      int var4 = $np_WnPUqR[0];
      int var5 = $np_WnPUqR[0];
      ct var6 = bO.T;
      if (var0 != null && var6 != null) {
         for(int var7 = $np_WnPUqR[0]; var7 < var6.size(); ++var7) {
            cB var8;
            if ((var8 = a(var6, var7)) != null && var8.dU > 0 && var8.id != 0 && var8.id != $np_WnPUqR[1]) {
               if (var8.T == 0) {
                  ++var3;
               } else if (var8.T == $np_WnPUqR[1]) {
                  ++var4;
               } else if (var8.T == $np_WnPUqR[2]) {
                  ++var5;
               }
            }
         }

         StringBuffer var17;
         (var17 = new StringBuffer($s_cYGbSy)).append(var3).append($s_d80FPU);
         var17.append(var4).append($s_d80FPU);
         var17.append(var5);
         var2 += 12;
         aJ.j.a(var0, var17.toString(), var1, var2, $np_WnPUqR[0], aJ.k);
         aL var18;
         aL var21 = (var18 = aL.f()) == null ? null : var18.e;
         aL var9 = var21;
         if (var21 != null) {
            int var10 = $np_WnPUqR[0];
            if (var18.b != null) {
               for(int var11 = $np_WnPUqR[0]; var11 < var18.b.length; ++var11) {
                  aS var12;
                  if ((var12 = var18.b[var11]) != null && var12.a != null && var12.a.L == $np_WnPUqR[3]) {
                     var10 += var12.eR;
                  }
               }
            }

            int var19 = $np_WnPUqR[0];
            int var20 = (int)(System.currentTimeMillis() / 1000L);
            if (var9.z != null) {
               for(int var13 = $np_WnPUqR[0]; var13 < var9.z.size(); ++var13) {
                  am var14;
                  if ((var14 = (am)var9.z.elementAt(var13)) != null && var14.a != null && var14.a.n == 0) {
                     if (var14.bR < $np_WnPUqR[4]) {
                        var14.bR = var20 - var14.bR;
                     }

                     if ((var19 = var14.a - (var20 - var14.bR)) < 0) {
                        var19 = $np_WnPUqR[0];
                     }
                     break;
                  }
               }
            }

            int var15 = var2 + 12;
            aJ.j.a(var0, $s_CVnFNs.concat(String.valueOf(var10)), var1, var15, $np_WnPUqR[0], aJ.k);
            int var16 = var15 + 12;
            aJ.j.a(var0, $s_hWuEk6 + var9.cz + "/" + var9.cB, var1, var16, $np_WnPUqR[0], aJ.k);
            var2 = var16 + 12;
            aJ.j.a(var0, $s_g1rKRL + cu.g(var19), var1, var2, $np_WnPUqR[0], aJ.k);
         }
      }

      return var2;
   }

   // $FF: synthetic method
   private static void $init_mp1fQR() {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      $s_cYGbSy = $d_peyWwcnK(new byte[]{-59, 10, -12, 86, -19, 51, -110, 82, -116, 81, 11, -72, -67, -53, 24});
      $s_d80FPU = $d_peyWwcnK(new byte[]{-106, 76, 87, 125, -15});
      $s_CVnFNs = $d_peyWwcnK(new byte[]{-58, 105, 3, -81, 82, -85, -18});
      $s_hWuEk6 = $d_peyWwcnK(new byte[]{-50, 109, 87, -71, -122, -58, -18, -20, 66});
      $s_g1rKRL = $d_peyWwcnK(new byte[]{-62, 94, 87, -71, -122, -58, -18, 1, -3});
      $s_EjYwYF = $d_peyWwcnK(new byte[]{118, -99, -73, -23, 114, 0, -50, 18, -67, 13, -57, -32, -99, 14, -46, -19, 107, 15, 45, -28, -4, 80, 119, 40});
   }

   // $FF: synthetic method
   private static void $npi_PlNhDx() {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      String var0 = $s_EjYwYF;
      int var1 = var0.length() / 4;
      $np_WnPUqR = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_WnPUqR[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static cB a(ct var0, int var1) {
      if ($op_EszQf3 != $op_EszQf3) {
         int var10000 = $op_EszQf3;
      }

      try {
         return (cB)var0.elementAt(var1);
      } catch (RuntimeException var2) {
         return null;
      }
   }
}
