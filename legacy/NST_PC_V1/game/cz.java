public final class cz {
   // $FF: synthetic field
   private static int $op_CgO9qm;
   // $FF: synthetic field
   private static int[] $np_neMJqP;
   // $FF: synthetic field
   private static String $s_ozCTUh;
   public int cb;
   public int bR;
   public int E;
   public int a;
   public static cC e;
   public byte l;

   public cz(int var1, int var2) {
      this.a = $np_neMJqP[0];
      this.l = (byte)$np_neMJqP[0];
      this.E = var1;
      this.bR = var2;

      for(int var3 = $np_neMJqP[0]; var3 < bP.U.size(); ++var3) {
         cC var4;
         if ((var4 = (cC)bP.U.elementAt(var3)).b == $np_neMJqP[4]) {
            e = var4;
         }
      }

   }

   static {
      $init_MQm8ba();
      $npi_vRFLge();
   }

   // $FF: synthetic method
   private static void $init_MQm8ba() {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      $s_ozCTUh = $d_wPWgAWHH(new byte[]{-42, 63, 19, -13, -24, 118, -71, 50, 95, -89, 107, -78, -89, -57, 24, 84, 6, -17, -29, -18, 86, 26, 96});
   }

   // $FF: synthetic method
   private static String $d_wPWgAWHH(byte[] var0) {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-29, -24, -31, 53, -125, 117, 66, -52, -31, 51, -38, -42, -9, -75, -37, 95};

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
   private static void $npi_vRFLge() {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      String var0 = $s_ozCTUh;
      int var1 = var0.length() / 4;
      $np_neMJqP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_neMJqP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final boolean aU() {
      if ($op_CgO9qm != $op_CgO9qm) {
         int var10000 = $op_CgO9qm;
      }

      if (this.E < bP.bY) {
         return (boolean)$np_neMJqP[0];
      } else if (this.E > bP.bY + bP.bU) {
         return (boolean)$np_neMJqP[0];
      } else if (this.bR < bP.fw) {
         return (boolean)$np_neMJqP[0];
      } else if (this.bR > bP.fw + bP.bZ + $np_neMJqP[1]) {
         return (boolean)$np_neMJqP[0];
      } else {
         return (boolean)(e != null && e.id == $np_neMJqP[2] ? $np_neMJqP[0] : $np_neMJqP[3]);
      }
   }
}
