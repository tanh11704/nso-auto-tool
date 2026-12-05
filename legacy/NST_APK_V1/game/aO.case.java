public final class aO {
   public int a;
   public String w = "";
   public int bU;
   public String v = "";
   public int bR;
   public int ce;
   public int bT;
   public int bS;
   public String y = "";
   public String u = "";
   // $FF: synthetic field
   private static int[] $np_RvkxXY;
   public int cb;
   public int cc;
   public int ca;
   public aT[] g;
   public String x = "";
   // $FF: synthetic field
   private static int $op_ASPCTg;
   public int cf;
   // $FF: synthetic field
   private static String $s_8u3Qbb;

   public aO() {
      new cu();
   }

   static {
      $init_thVlXJ();
      $npi_ilkTHt();
   }

   // $FF: synthetic method
   private static void $npi_ilkTHt() {
      if ($op_ASPCTg != $op_ASPCTg) {
         int var10000 = $op_ASPCTg;
      }

      String var0 = $s_8u3Qbb;
      int var1 = var0.length() / 4;
      $np_RvkxXY = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_RvkxXY[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void E(String var1) {
      if ($op_ASPCTg != $op_ASPCTg) {
         int var10000 = $op_ASPCTg;
      }

      String[] var2 = cv.b(var1, "\n");
      this.x = "";

      try {
         for(int var3 = $np_RvkxXY[0]; var3 < var2.length; ++var3) {
            String var4;
            if (!(var4 = var2[var3].trim()).equals("")) {
               try {
                  String[] var5;
                  String var6 = (var5 = cv.b(var4, ","))[$np_RvkxXY[0]];
                  int var7;
                  if ((var7 = Integer.parseInt(var5[$np_RvkxXY[1]])) == 0) {
                     var6 = "c0".concat(String.valueOf(var6));
                     var6 = var6 + bM.ax[$np_RvkxXY[1]] + " " + cv.i(var5[$np_RvkxXY[2]]) + " " + bM.ax[$np_RvkxXY[0]] + " " + var5[$np_RvkxXY[3]];
                  } else if (var7 == $np_RvkxXY[1]) {
                     var6 = "c1".concat(String.valueOf(var6));
                     var6 = var6 + " " + bM.ax[$np_RvkxXY[2]] + " " + cv.i(var5[$np_RvkxXY[2]]) + " " + bM.ax[$np_RvkxXY[0]] + " " + var5[$np_RvkxXY[3]];
                  } else if (var7 == $np_RvkxXY[2]) {
                     var6 = "c2".concat(String.valueOf(var6));
                     var6 = var6 + " " + bM.ax[$np_RvkxXY[3]] + " " + cv.i(var5[$np_RvkxXY[2]]) + " " + bM.ax[$np_RvkxXY[0]] + " " + var5[$np_RvkxXY[3]];
                  } else if (var7 == $np_RvkxXY[3]) {
                     var6 = "c1".concat(String.valueOf(var6));
                     var6 = var6 + " " + bM.ax[$np_RvkxXY[4]] + " " + cv.i(var5[$np_RvkxXY[2]]) + " " + bM.ax[$np_RvkxXY[0]] + " " + var5[$np_RvkxXY[3]];
                  } else if (var7 == $np_RvkxXY[4]) {
                     var6 = "c1".concat(String.valueOf(var6));
                     var6 = var6 + bM.ax[$np_RvkxXY[5]] + " " + cv.i(var5[$np_RvkxXY[2]]) + " " + bM.ax[$np_RvkxXY[0]] + " " + var5[$np_RvkxXY[3]];
                  } else if (var7 == $np_RvkxXY[5]) {
                     var6 = "c2".concat(String.valueOf(var6));
                     var6 = var6 + " " + bM.ax[$np_RvkxXY[6]] + " " + cv.i(var5[$np_RvkxXY[2]]) + " " + bM.ax[$np_RvkxXY[0]] + " " + var5[$np_RvkxXY[3]];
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
   private static String $d_2hUGbp9e(byte[] var0) {
      if ($op_ASPCTg != $op_ASPCTg) {
         int var10000 = $op_ASPCTg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{32, 57, 27, -29, -65, -47, -93, 4, 66, -62, 55, -21, 70, -71, 81, -69};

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
   private static void $init_thVlXJ() {
      if ($op_ASPCTg != $op_ASPCTg) {
         int var10000 = $op_ASPCTg;
      }

      $s_8u3Qbb = $d_2hUGbp9e(new byte[]{-61, 3, 56, -122, 48, 51, 84, -31, -63, -84, 119, 66, -34, 65, 54, 59, 19, -45, -56, 82, 0, 99, 4, -99, -111, -100, -89, -114, -10, -107});
   }
}
