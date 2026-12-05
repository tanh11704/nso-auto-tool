public final class aN {
   public String x = "";
   public aS[] g;
   public int bR;
   public int bU;
   public String v = "";
   public int bT;
   public int ca;
   public int cf;
   public int cc;
   // $FF: synthetic field
   private static int[] $np_PhHTXP;
   public String w = "";
   public String y = "";
   // $FF: synthetic field
   private static int $op_zm7GSA;
   public String u = "";
   public int bS;
   public int a;
   public int ce;
   public int cb;
   // $FF: synthetic field
   private static String $s_hT5zV6;

   public aN() {
      new ct();
   }

   static {
      $init_T74TCl();
      $npi_Dp0sQf();
   }

   public final void E(String var1) {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      String[] var2 = cu.b(var1, "\n");
      this.x = "";

      try {
         for(int var3 = $np_PhHTXP[0]; var3 < var2.length; ++var3) {
            String var4;
            if (!(var4 = var2[var3].trim()).equals("")) {
               try {
                  String[] var5;
                  String var6 = (var5 = cu.b(var4, ","))[$np_PhHTXP[0]];
                  int var7;
                  if ((var7 = Integer.parseInt(var5[$np_PhHTXP[1]])) == 0) {
                     var6 = "c0".concat(String.valueOf(var6));
                     var6 = var6 + bL.ay[$np_PhHTXP[1]] + " " + cu.j(var5[$np_PhHTXP[2]]) + " " + bL.ay[$np_PhHTXP[0]] + " " + var5[$np_PhHTXP[3]];
                  } else if (var7 == $np_PhHTXP[1]) {
                     var6 = "c1".concat(String.valueOf(var6));
                     var6 = var6 + " " + bL.ay[$np_PhHTXP[2]] + " " + cu.j(var5[$np_PhHTXP[2]]) + " " + bL.ay[$np_PhHTXP[0]] + " " + var5[$np_PhHTXP[3]];
                  } else if (var7 == $np_PhHTXP[2]) {
                     var6 = "c2".concat(String.valueOf(var6));
                     var6 = var6 + " " + bL.ay[$np_PhHTXP[3]] + " " + cu.j(var5[$np_PhHTXP[2]]) + " " + bL.ay[$np_PhHTXP[0]] + " " + var5[$np_PhHTXP[3]];
                  } else if (var7 == $np_PhHTXP[3]) {
                     var6 = "c1".concat(String.valueOf(var6));
                     var6 = var6 + " " + bL.ay[$np_PhHTXP[4]] + " " + cu.j(var5[$np_PhHTXP[2]]) + " " + bL.ay[$np_PhHTXP[0]] + " " + var5[$np_PhHTXP[3]];
                  } else if (var7 == $np_PhHTXP[4]) {
                     var6 = "c1".concat(String.valueOf(var6));
                     var6 = var6 + bL.ay[$np_PhHTXP[5]] + " " + cu.j(var5[$np_PhHTXP[2]]) + " " + bL.ay[$np_PhHTXP[0]] + " " + var5[$np_PhHTXP[3]];
                  } else if (var7 == $np_PhHTXP[5]) {
                     var6 = "c2".concat(String.valueOf(var6));
                     var6 = var6 + " " + bL.ay[$np_PhHTXP[6]] + " " + cu.j(var5[$np_PhHTXP[2]]) + " " + bL.ay[$np_PhHTXP[0]] + " " + var5[$np_PhHTXP[3]];
                  }

                  this.x = this.x + var6 + "\n";
               } catch (Exception var8) {
               }
            }
         }

      } catch (Exception var9) {
      }
   }

   // $FF: synthetic method
   private static String $d_gMNSCrn7(byte[] var0) {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{48, 1, 34, 67, -125, 30, -103, 102, -124, -128, -90, 114, 60, 20, -127, 110};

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
   private static void $npi_Dp0sQf() {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      String var0 = $s_hT5zV6;
      int var1 = var0.length() / 4;
      $np_PhHTXP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_PhHTXP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_T74TCl() {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      $s_hT5zV6 = $d_gMNSCrn7(new byte[]{115, -86, 57, -32, -39, -58, -61, -65, -98, -41, -92, -53, -58, 60, 41, -114, -93, 122, -55, 52, -23, -106, -109, -61, -50, -25, 116, 23, -10, -107});
   }
}
