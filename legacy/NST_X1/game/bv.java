import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

final class bv implements Runnable {
   private bC a;
   // $FF: synthetic field
   private static int[] $np_kGAAXw;
   private final String H;
   // $FF: synthetic field
   private static int $op_mTYzaY;
   // $FF: synthetic field
   private static String $s_dniLjT;
   // $FF: synthetic field
   private static String $s_KvI48T;

   bv(bC var1, String var2) {
      this.a = var1;
      this.H = var2;
   }

   static {
      $init_nTuRIV();
      $npi_TgBdfn();
   }

   final boolean aB() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      if (bC.cz) {
         return (boolean)$np_kGAAXw[2];
      } else {
         this.a.cT();
         if (this.a.a != null) {
            this.a.a.cX();
         }

         return (boolean)$np_kGAAXw[0];
      }
   }

   public final void run() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      bC.cS();
      (this.a.f = new Thread(new bw())).start();
      this.a.f = (boolean)$np_kGAAXw[0];
      this.a.e = (boolean)$np_kGAAXw[0];

      try {
         String var1 = this.H;
         this.a.a = (SocketConnection)Connector.open(var1);
         bC.a(this.a, this.a.a.openDataOutputStream());
         this.a.c = this.a.a.openDataInputStream();
         (this.a.g = new Thread(bC.a(this.a))).start();
         this.a.e = new Thread(new by(this.a));
         this.a.e.start();
         this.a.aJ = System.currentTimeMillis();
         bC.a(this.a, new bx((byte)$np_kGAAXw[1]));
         this.a.f = (boolean)$np_kGAAXw[2];
         bG var4 = this.a.a;
         System.out.println($s_dniLjT);
      } catch (Exception var3) {
         try {
            Thread.sleep(500L);
         } catch (InterruptedException var2) {
         }

         this.aB();
      }
   }

   // $FF: synthetic method
   private static String $d_R78SydHc(byte[] var0) {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{83, -76, -120, 97, 121, -125, -60, 54, -70, -58, -83, 48, -122, 8, 100, -89};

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
   private static void $npi_TgBdfn() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      String var0 = $s_KvI48T;
      int var1 = var0.length() / 4;
      $np_kGAAXw = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_kGAAXw[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_nTuRIV() {
      if ($op_mTYzaY != $op_mTYzaY) {
         int var10000 = $op_mTYzaY;
      }

      $s_dniLjT = $d_R78SydHc(new byte[]{-9, -125, 88, 82, 77, 99, 126, 116, 113, -52, 72, -14});
      $s_KvI48T = $d_R78SydHc(new byte[]{50, 20, 38, -1, -81, -57, -63, -41, 37, 120, 52, 9, 44, -59, 81, -30, -30, -41});
   }
}
