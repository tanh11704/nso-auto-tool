import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

public final class ci extends Canvas {
   private int cb;
   // $FF: synthetic field
   private static String $s_ZcaFc5;
   // $FF: synthetic field
   private static int $op_4b4zt1;
   public bX a;
   private int a;
   private int ca;
   // $FF: synthetic field
   private static int[] $np_RfbKSP;
   public static ci a;

   public ci() {
      this.a = $np_RfbKSP[0];
      this.setFullScreenMode((boolean)$np_RfbKSP[0]);
      aK.bR = $np_RfbKSP[0];
   }

   static {
      $init_5RKWKS();
      $npi_BSOu7N();
   }

   protected final void pointerDragged(int var1, int var2) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      var1 /= this.a;
      var2 /= this.a;
      this.a.a(var1, var2);
   }

   public final int X() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      return this.a == $np_RfbKSP[0] ? this.getWidth() : this.ca;
   }

   protected final void keyPressed(int var1) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      this.a.c(var1);
   }

   protected final void pointerReleased(int var1, int var2) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      var1 /= this.a;
      var2 /= this.a;
      this.a.c(var1, var2);
   }

   protected final void keyReleased(int var1) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      this.a.d(var1);
   }

   protected final void paint(Graphics var1) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      this.a.a(var1);
   }

   protected final void pointerPressed(int var1, int var2) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      var1 /= this.a;
      var2 /= this.a;
      this.a.b(var1, var2);
   }

   // $FF: synthetic method
   private static void $init_5RKWKS() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      $s_ZcaFc5 = $d_YHsZhEQY(new byte[]{104, -32, -67, -17, 0, 1});
   }

   // $FF: synthetic method
   private static void $npi_BSOu7N() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      String var0 = $s_ZcaFc5;
      int var1 = var0.length() / 4;
      $np_RfbKSP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_RfbKSP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(bX var1) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      this.a = var1;
   }

   public final int W() {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      return this.a == $np_RfbKSP[0] ? this.getHeight() : this.cb;
   }

   // $FF: synthetic method
   private static String $d_YHsZhEQY(byte[] var0) {
      if ($op_4b4zt1 != $op_4b4zt1) {
         int var10000 = $op_4b4zt1;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{89, 97, -58, 49, -27, -72, 94, 9, -6, -4, -116, -39, -110, 50, 100, -46};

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
}
