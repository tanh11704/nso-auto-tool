import javax.microedition.rms.RecordStore;

public final class bG {
   // $FF: synthetic field
   private static String $s_YfdBKX;
   // $FF: synthetic field
   private static String $s_KjKShs;
   // $FF: synthetic field
   private static String $s_piWcv8;
   // $FF: synthetic field
   private static String $s_aeWaJi;
   // $FF: synthetic field
   private static String $s_vAsaHe;
   // $FF: synthetic field
   private static String $s_MZCZLn;
   // $FF: synthetic field
   private static String $s_iu7lOm;
   // $FF: synthetic field
   private static String $s_EcDyHp;
   // $FF: synthetic field
   private static String $s_wp7Mf7;
   // $FF: synthetic field
   private static String $s_jflbQO;
   // $FF: synthetic field
   private static String $s_UW5ZWx;
   // $FF: synthetic field
   private static String $s_B71Qub;
   // $FF: synthetic field
   private static String $s_LwK86G;
   // $FF: synthetic field
   private static String $s_UfAKSp;
   // $FF: synthetic field
   private static String $s_x0t5Ni;
   // $FF: synthetic field
   private static int $op_PkGgaV;
   // $FF: synthetic field
   private static int[] $np_62G4OX;

   static {
      $init_GFun9J();
      $npi_8Qy1Fm();
   }

   public static int f(String var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      byte[] var1;
      return (var1 = a(var0)) == null ? $np_62G4OX[2] : var1[$np_62G4OX[1]];
   }

   // $FF: synthetic method
   private static void $init_GFun9J() {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      $s_vAsaHe = $d_94WCycwF(new byte[]{50, -71, -39, 127, -104, 9, 114});
      $s_piWcv8 = $d_94WCycwF(new byte[]{27, -45, -14, 43, -34, -16, 15, -17, -89, -58});
      $s_wp7Mf7 = $d_94WCycwF(new byte[]{27, -45, -14, 55, -54, -20, 21, -109, -105, -3, 116});
      $s_aeWaJi = $d_94WCycwF(new byte[]{27, -45, -14, 51, -59, -31, 23, -99, -35, 24});
      $s_UfAKSp = $d_94WCycwF(new byte[]{27, -45, -14, 58, -15, -16, 4, 68, -106});
      $s_jflbQO = $d_94WCycwF(new byte[]{27, -45, -14, 57, -57, -23, 12, -102, -2, 14});
      $s_B71Qub = $d_94WCycwF(new byte[]{1, -84, -121, 43, -17, -86});
      $s_KjKShs = $d_94WCycwF(new byte[]{1, -84, -121, 43, -6, -19, 10, -29, -120, 92, 1, -79, -50});
      $s_iu7lOm = $d_94WCycwF(new byte[]{26, -84, -125, -91, 92});
      $s_x0t5Ni = $d_94WCycwF(new byte[]{26, -84, -125, 36, -51, -16, 11, -103, -110, 95, -113, -36});
      $s_LwK86G = $d_94WCycwF(new byte[]{16, -46, -4, 62, -60, -54, 81});
      $s_YfdBKX = $d_94WCycwF(new byte[]{24, -44, -1, 62, -6, -19, 10, -29, -120, 92, 1, -109, -102});
      $s_EcDyHp = $d_94WCycwF(new byte[]{30, -39, -8, 63, 123, 19});
      $s_MZCZLn = $d_94WCycwF(new byte[]{30, -39, -8, 63, -6, -19, 10, -29, -120, 92, 1, 46, 69});
      $s_UW5ZWx = $d_94WCycwF(new byte[]{101, 77, 19, -117, 80, 6, 120, 118, 38, -20, 84, 15, 88, 100, 10, -50, 125, -15});
   }

   public static void e(String var0, String var1) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      try {
         a(var0, var1.getBytes($s_vAsaHe));
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static void a(String var0, byte[] var1) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      try {
         RecordStore var2;
         if ((var2 = RecordStore.openRecordStore("vj".concat(String.valueOf(var0)), (boolean)$np_62G4OX[0])).getNumRecords() > 0) {
            var2.setRecord($np_62G4OX[0], var1, $np_62G4OX[1], var1.length);
         } else {
            var2.addRecord(var1, $np_62G4OX[1], var1.length);
         }

         var2.closeRecordStore();
      } catch (Exception var3) {
      }
   }

   // $FF: synthetic method
   private static String $d_94WCycwF(byte[] var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-119, 90, 83, -20, -2, 67, 4, -45, 65, 11, 26, 74, 84, 50, 60, -102};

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

   public static void cX() {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      H($s_piWcv8);
      H($s_wp7Mf7);
      H($s_aeWaJi);
      H($s_UfAKSp);
      H($s_jflbQO);
      H($s_B71Qub);
      H($s_KjKShs);
      H($s_iu7lOm);
      H($s_x0t5Ni);
      H($s_LwK86G);
      H($s_YfdBKX);
      H($s_EcDyHp);
      H($s_MZCZLn);
   }

   private static void H(String var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      try {
         RecordStore.deleteRecordStore("vj".concat(String.valueOf(var0)));
      } catch (Exception var1) {
      }
   }

   // $FF: synthetic method
   private static void $npi_8Qy1Fm() {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      String var0 = $s_UW5ZWx;
      int var1 = var0.length() / 4;
      $np_62G4OX = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_62G4OX[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void c(String var0, int var1) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      try {
         byte[] var10001 = new byte[$np_62G4OX[0]];
         var10001[$np_62G4OX[1]] = (byte)var1;
         a(var0, var10001);
      } catch (Exception var2) {
      }
   }

   public static byte[] a(String var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      try {
         RecordStore var1;
         byte[] var2 = (var1 = RecordStore.openRecordStore("vj".concat(String.valueOf(var0)), (boolean)$np_62G4OX[1])).getRecord($np_62G4OX[0]);
         var1.closeRecordStore();
         return var2;
      } catch (Exception var3) {
         return null;
      }
   }

   public static String f(String var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      byte[] var1;
      if ((var1 = a(var0)) == null) {
         return null;
      } else {
         try {
            return new String(var1, $s_vAsaHe);
         } catch (Exception var2) {
            return new String(var1);
         }
      }
   }

   public static void b(String var0, byte[] var1) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      try {
         RecordStore var2;
         if ((var2 = RecordStore.openRecordStore("vj".concat(String.valueOf(var0)), (boolean)$np_62G4OX[0])).getNumRecords() > 0) {
            var2.setRecord($np_62G4OX[0], var1, $np_62G4OX[1], var1.length);
         } else {
            var2.addRecord(var1, $np_62G4OX[1], var1.length);
         }

         var2.closeRecordStore();
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}
