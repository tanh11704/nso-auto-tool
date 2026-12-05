import javax.microedition.rms.RecordStore;

public final class bF {
   // $FF: synthetic field
   private static String $s_3MXgsK;
   // $FF: synthetic field
   private static String $s_gLWiTY;
   // $FF: synthetic field
   private static String $s_6O3e9o;
   // $FF: synthetic field
   private static int $op_TARwKH;
   // $FF: synthetic field
   private static String $s_4wvEV3;
   // $FF: synthetic field
   private static String $s_iEZwRL;
   // $FF: synthetic field
   private static String $s_YbXgCB;
   // $FF: synthetic field
   private static String $s_Gg6RgK;
   // $FF: synthetic field
   private static String $s_gOjKhH;
   // $FF: synthetic field
   private static String $s_d2y7eZ;
   // $FF: synthetic field
   private static String $s_rN3Stq;
   // $FF: synthetic field
   private static String $s_G7Yd7W;
   // $FF: synthetic field
   private static String $s_7ZGjqu;
   // $FF: synthetic field
   private static int[] $np_YmseyV;
   // $FF: synthetic field
   private static String $s_JDQ76t;
   // $FF: synthetic field
   private static String $s_whTIjZ;
   // $FF: synthetic field
   private static String $s_fO3hyM;

   static {
      $init_5rSJZ9();
      $npi_JNlsqJ();
   }

   public static void e(String var0, String var1) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      try {
         a(var0, var1.getBytes($s_YbXgCB));
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static void b(String var0, int var1) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      try {
         byte[] var10001 = new byte[$np_YmseyV[0]];
         var10001[$np_YmseyV[1]] = (byte)var1;
         a(var0, var10001);
      } catch (Exception var2) {
      }
   }

   // $FF: synthetic method
   private static void $npi_JNlsqJ() {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      String var0 = $s_JDQ76t;
      int var1 = var0.length() / 4;
      $np_YmseyV = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_YmseyV[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static int e(String var0) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      byte[] var1;
      return (var1 = a(var0)) == null ? $np_YmseyV[2] : var1[$np_YmseyV[1]];
   }

   private static void H(String var0) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      try {
         RecordStore.deleteRecordStore("vj".concat(String.valueOf(var0)));
      } catch (Exception var1) {
      }
   }

   public static void b(String var0, byte[] var1) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      try {
         RecordStore var2;
         if ((var2 = RecordStore.openRecordStore("vj".concat(String.valueOf(var0)), (boolean)$np_YmseyV[0])).getNumRecords() > 0) {
            var2.setRecord($np_YmseyV[0], var1, $np_YmseyV[1], var1.length);
         } else {
            var2.addRecord(var1, $np_YmseyV[1], var1.length);
         }

         var2.closeRecordStore();
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public static String g(String var0) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      byte[] var1;
      if ((var1 = a(var0)) == null) {
         return null;
      } else {
         try {
            return new String(var1, $s_YbXgCB);
         } catch (Exception var2) {
            return new String(var1);
         }
      }
   }

   public static void a(String var0, byte[] var1) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      try {
         RecordStore var2;
         if ((var2 = RecordStore.openRecordStore("vj".concat(String.valueOf(var0)), (boolean)$np_YmseyV[0])).getNumRecords() > 0) {
            var2.setRecord($np_YmseyV[0], var1, $np_YmseyV[1], var1.length);
         } else {
            var2.addRecord(var1, $np_YmseyV[1], var1.length);
         }

         var2.closeRecordStore();
      } catch (Exception var3) {
      }
   }

   public static void cW() {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      H($s_Gg6RgK);
      H($s_gOjKhH);
      H($s_7ZGjqu);
      H($s_fO3hyM);
      H($s_6O3e9o);
      H($s_3MXgsK);
      H($s_rN3Stq);
      H($s_whTIjZ);
      H($s_d2y7eZ);
      H($s_iEZwRL);
      H($s_4wvEV3);
      H($s_G7Yd7W);
      H($s_gLWiTY);
   }

   public static byte[] a(String var0) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      try {
         RecordStore var1;
         byte[] var2 = (var1 = RecordStore.openRecordStore("vj".concat(String.valueOf(var0)), (boolean)$np_YmseyV[1])).getRecord($np_YmseyV[0]);
         var1.closeRecordStore();
         return var2;
      } catch (Exception var3) {
         return null;
      }
   }

   // $FF: synthetic method
   private static String $d_Qbrh5xCC(byte[] var0) {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{85, -84, 105, 101, 19, -118, 105, 106, -107, 12, 25, -52, -21, -15, 19, 111};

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
   private static void $init_5rSJZ9() {
      if ($op_TARwKH != $op_TARwKH) {
         int var10000 = $op_TARwKH;
      }

      $s_YbXgCB = $d_Qbrh5xCC(new byte[]{-49, 20, 25, 32, 16, 9, 114});
      $s_Gg6RgK = $d_Qbrh5xCC(new byte[]{-90, 2, 126, 116, -34, -44, 103, -87, -89, -58});
      $s_gOjKhH = $d_Qbrh5xCC(new byte[]{-90, 2, 126, 120, 34, -40, 113, -123, -83, -3, 116});
      $s_7ZGjqu = $d_Qbrh5xCC(new byte[]{-90, 2, 126, 124, -37, -61, 111, -121, -35, 24});
      $s_fO3hyM = $d_Qbrh5xCC(new byte[]{-90, 2, 126, 103, 47, -44, 98, 68, -106});
      $s_6O3e9o = $d_Qbrh5xCC(new byte[]{-90, 2, 126, 106, 37, -37, 106, -98, -2, 14});
      $s_3MXgsK = $d_Qbrh5xCC(new byte[]{-36, 25, 107, 116, -17, -86});
      $s_rN3Stq = $d_Qbrh5xCC(new byte[]{-36, 25, 107, 116, 50, -57, 100, -107, 90, 103, 9, -79, -50});
      $s_whTIjZ = $d_Qbrh5xCC(new byte[]{-89, 25, 111, -91, 92});
      $s_d2y7eZ = $d_Qbrh5xCC(new byte[]{-89, 25, 111, 9, 35, -44, 99, -101, -96, 102, -113, -36});
      $s_iEZwRL = $d_Qbrh5xCC(new byte[]{-83, 3, 100, 99, 36, -54, 81});
      $s_4wvEV3 = $d_Qbrh5xCC(new byte[]{-91, 1, 99, 99, 50, -57, 100, -107, 90, 103, 9, -109, -102});
      $s_G7Yd7W = $d_Qbrh5xCC(new byte[]{-37, 52, 120, 96, 123, 19});
      $s_gLWiTY = $d_Qbrh5xCC(new byte[]{-37, 52, 120, 96, 50, -57, 100, -107, 90, 103, 9, 46, 69});
      $s_JDQ76t = $d_Qbrh5xCC(new byte[]{48, -72, -33, -44, 72, -94, -42, 34, -4, -41, 82, 81, 88, 10, -22, 6, 125, -15});
   }
}
