import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

public final class cj extends Canvas {
   // $FF: synthetic field
   private static int $op_j0wVtD;
   // $FF: synthetic field
   private static String $s_BLFfb1;
   private int ca;
   public bY a;
   public static cj a;
   private int cb;
   // $FF: synthetic field
   private static int[] $np_BDP1zA;
   private int a;

   public cj() {
      this.a = $np_BDP1zA[0];
      this.setFullScreenMode((boolean)$np_BDP1zA[0]);
      aL.bR = $np_BDP1zA[0];
   }

   static {
      $init_aLxtar();
      $npi_7QRhdM();
   }

   public final int S() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      return this.a == $np_BDP1zA[0] ? this.getHeight() : this.cb;
   }

   // $FF: synthetic method
   private static String $d_yQ8LkXtc(byte[] var0) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{71, -120, 110, -125, -77, -106, -29, -104, -98, 61, 23, 34, -123, 5, -79, 11};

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

   protected final void paint(Graphics var1) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      this.a.a(var1);
   }

   // $FF: synthetic method
   private static void $npi_7QRhdM() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      String var0 = $s_BLFfb1;
      int var1 = var0.length() / 4;
      $np_BDP1zA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_BDP1zA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   protected final void pointerReleased(int var1, int var2) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      var1 /= this.a;
      var2 /= this.a;
      this.a.c(var1, var2);
   }

   // $FF: synthetic method
   private static void $init_aLxtar() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      $s_BLFfb1 = $d_yQ8LkXtc(new byte[]{-60, -110, -4, 61, 0, 1});
   }

   protected final void pointerDragged(int var1, int var2) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      var1 /= this.a;
      var2 /= this.a;
      this.a.a(var1, var2);
   }

   protected final void keyReleased(int var1) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      this.a.d(var1);
   }

   protected final void pointerPressed(int var1, int var2) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      var1 /= this.a;
      var2 /= this.a;
      this.a.b(var1, var2);
   }

   public final int T() {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      return this.a == $np_BDP1zA[0] ? this.getWidth() : this.ca;
   }

   public final void a(bY var1) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      this.a = var1;
   }

   protected final void keyPressed(int var1) {
      if ($op_j0wVtD != $op_j0wVtD) {
         int var10000 = $op_j0wVtD;
      }

      this.a.c(var1);
   }
}
