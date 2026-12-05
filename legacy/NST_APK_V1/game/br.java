import javax.microedition.lcdui.Image;

public final class br {
   public int cc;
   // $FF: synthetic field
   private static int[] $np_0v8o2W;
   // $FF: synthetic field
   private static int $op_3c2lVs;
   public byte[][] c;
   public byte n;
   public String E;
   public short a;
   public byte o;
   public Image[] f;
   public byte[] a;
   public aD[] b;
   public byte a;
   public byte l;
   public aA[] b;
   public byte[][] b;
   // $FF: synthetic field
   private static String $s_dAfMNZ;
   public byte[] k;
   public byte[] s;

   public br() {
      this.l = (byte)$np_0v8o2W[0];
      this.c = new byte[$np_0v8o2W[1]][];
      this.a = new byte[$np_0v8o2W[1]];
   }

   static {
      $init_dmLNvX();
      $npi_A9Oa09();
   }

   // $FF: synthetic method
   private static String $d_Rkna05Xv(byte[] var0) {
      if ($op_3c2lVs != $op_3c2lVs) {
         int var10000 = $op_3c2lVs;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{98, 118, -87, 40, 34, -107, 28, -119, 94, 124, 75, -23, -114, 34, 54, 12};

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
   private static void $npi_A9Oa09() {
      if ($op_3c2lVs != $op_3c2lVs) {
         int var10000 = $op_3c2lVs;
      }

      String var0 = $s_dAfMNZ;
      int var1 = var0.length() / 4;
      $np_0v8o2W = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_0v8o2W[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_dmLNvX() {
      if ($op_3c2lVs != $op_3c2lVs) {
         int var10000 = $op_3c2lVs;
      }

      $s_dAfMNZ = $d_Rkna05Xv(new byte[]{74, 48, -59, 81, 26, -56, 112, -12, 0, 4});
   }
}
