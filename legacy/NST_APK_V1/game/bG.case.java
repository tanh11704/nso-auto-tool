import javax.microedition.rms.RecordStore;

public final class bG {
   // $FF: synthetic field
   private static int $op_PkGgaV;
   // $FF: synthetic field
   private static String $s_aeWaJi;
   // $FF: synthetic field
   private static String $s_MZCZLn;
   // $FF: synthetic field
   private static String $s_vAsaHe;
   // $FF: synthetic field
   private static int[] $np_62G4OX;
   // $FF: synthetic field
   private static String $s_EcDyHp;
   // $FF: synthetic field
   private static String $s_piWcv8;
   // $FF: synthetic field
   private static String $s_KjKShs;
   // $FF: synthetic field
   private static String $s_wp7Mf7;
   // $FF: synthetic field
   private static String $s_jflbQO;
   // $FF: synthetic field
   private static String $s_B71Qub;
   // $FF: synthetic field
   private static String $s_LwK86G;
   // $FF: synthetic field
   private static String $s_YfdBKX;
   // $FF: synthetic field
   private static String $s_x0t5Ni;
   // $FF: synthetic field
   private static String $s_UW5ZWx;
   // $FF: synthetic field
   private static String $s_UfAKSp;
   // $FF: synthetic field
   private static String $s_iu7lOm;

   static {
      $init_GFun9J();
      $npi_8Qy1Fm();
   }

   // $FF: synthetic method
   private static String $d_94WCycwF(byte[] var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{3, -123, 1, 127, -49, -31, 62, -101, -7, 54, 120, 14, -125, -76, 17, -21};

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
   private static void $init_GFun9J() {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      $s_vAsaHe = $d_94WCycwF(new byte[]{39, -84, -40, 114, -40, 9, 114});
      $s_piWcv8 = $d_94WCycwF(new byte[]{14, -102, -1, 62, -98, 44, 87, -122, -89, -58});
      $s_wp7Mf7 = $d_94WCycwF(new byte[]{14, -102, -1, 58, -22, 56, 89, 106, 11, -3, 116});
      $s_aeWaJi = $d_94WCycwF(new byte[]{14, -102, -1, 54, -29, 61, 95, -108, -35, 24});
      $s_UfAKSp = $d_94WCycwF(new byte[]{14, -102, -1, 49, -17, 44, 72, 68, -106});
      $s_jflbQO = $d_94WCycwF(new byte[]{14, -102, -1, 44, -27, 53, 80, -109, -2, 14});
      $s_B71Qub = $d_94WCycwF(new byte[]{24, -109, -22, 62, -17, -86});
      $s_KjKShs = $d_94WCycwF(new byte[]{24, -109, -22, 62, -6, 57, 74, -102, 4, -47, 82, -79, -50});
      $s_iu7lOm = $d_94WCycwF(new byte[]{15, -109, -18, -91, 92});
      $s_x0t5Ni = $d_94WCycwF(new byte[]{15, -109, -18, 11, -21, 44, 75, -112, 14, -48, -113, -36});
      $s_LwK86G = $d_94WCycwF(new byte[]{9, -123, -11, 53, -28, -54, 81});
      $s_YfdBKX = $d_94WCycwF(new byte[]{17, -101, -14, 53, -6, 57, 74, -102, 4, -47, 82, -109, -102});
      $s_EcDyHp = $d_94WCycwF(new byte[]{19, -116, -7, 50, 123, 19});
      $s_MZCZLn = $d_94WCycwF(new byte[]{19, -116, -7, 50, -6, 57, 74, -102, 4, -47, 82, 46, 69});
      $s_UW5ZWx = $d_94WCycwF(new byte[]{124, -16, -98, 94, 16, -98, -60, 15, -38, -127, -113, 65, 65, -53, -125, -22, 125, -15});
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

   private static void H(String var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      try {
         RecordStore.deleteRecordStore("vj".concat(String.valueOf(var0)));
      } catch (Exception var1) {
      }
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

   public static int f(String var0) {
      if ($op_PkGgaV != $op_PkGgaV) {
         int var10000 = $op_PkGgaV;
      }

      byte[] var1;
      return (var1 = a(var0)) == null ? $np_62G4OX[2] : var1[$np_62G4OX[1]];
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
}
