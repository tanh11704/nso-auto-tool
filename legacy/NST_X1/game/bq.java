import javax.microedition.lcdui.Image;

public final class bq {
   // $FF: synthetic field
   private static int $op_XzBANO;
   public Image[] f;
   public byte[] k;
   public aC[] b;
   public int cc;
   // $FF: synthetic field
   private static String $s_bSbVAc;
   public short a;
   public String E;
   // $FF: synthetic field
   private static int[] $np_Zdcy2W;
   public byte[][] c;
   public byte[] s;
   public byte o;
   public byte l;
   public byte[] a;
   public byte[][] b;
   public az[] b;
   public byte a;
   public byte n;

   public bq() {
      this.l = (byte)$np_Zdcy2W[0];
      this.c = new byte[$np_Zdcy2W[1]][];
      this.a = new byte[$np_Zdcy2W[1]];
   }

   static {
      $init_fcr80Q();
      $npi_cu14M3();
   }

   // $FF: synthetic method
   private static void $init_fcr80Q() {
      if ($op_XzBANO != $op_XzBANO) {
         int var10000 = $op_XzBANO;
      }

      $s_bSbVAc = $d_iQaschiO(new byte[]{123, -47, -45, -80, 64, 91, -57, 20, 0, 4});
   }

   // $FF: synthetic method
   private static String $d_iQaschiO(byte[] var0) {
      if ($op_XzBANO != $op_XzBANO) {
         int var10000 = $op_XzBANO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-114, 81, -104, -11, -113, 75, 81, -68, 98, -49, -115, 33, -10, -40, -69, -5};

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
   private static void $npi_cu14M3() {
      if ($op_XzBANO != $op_XzBANO) {
         int var10000 = $op_XzBANO;
      }

      String var0 = $s_bSbVAc;
      int var1 = var0.length() / 4;
      $np_Zdcy2W = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Zdcy2W[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
