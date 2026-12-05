import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

final class bw implements Runnable {
   // $FF: synthetic field
   private static int $op_5o1mF4;
   private final String H;
   // $FF: synthetic field
   private static int[] $np_NhiOZ5;
   // $FF: synthetic field
   private static String $s_ufkeYe;
   // $FF: synthetic field
   private static String $s_nnWXzB;
   private bD a;

   bw(bD var1, String var2) {
      this.a = var1;
      this.H = var2;
   }

   static {
      $init_9avfBS();
      $npi_tCgOWW();
   }

   final boolean aA() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      if (bD.cx) {
         return (boolean)$np_NhiOZ5[2];
      } else {
         this.a.cU();
         if (this.a.a != null) {
            this.a.a.cY();
         }

         return (boolean)$np_NhiOZ5[0];
      }
   }

   // $FF: synthetic method
   private static void $npi_tCgOWW() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      String var0 = $s_nnWXzB;
      int var1 = var0.length() / 4;
      $np_NhiOZ5 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_NhiOZ5[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_9avfBS() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      $s_ufkeYe = $d_ZdVwI8No(new byte[]{-80, -119, 29, 97, -97, -22, -30, -96, -92, 81, 72, -14});
      $s_nnWXzB = $d_ZdVwI8No(new byte[]{117, 24, -21, -14, 121, 54, 83, 7, 80, -123, 20, -114, 113, -127, -16, 53, -30, -41});
   }

   public final void run() {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      bD.cT();
      (this.a.f = new Thread(new bx())).start();
      this.a.f = (boolean)$np_NhiOZ5[0];
      this.a.e = (boolean)$np_NhiOZ5[0];

      try {
         String var1 = this.H;
         this.a.a = (SocketConnection)Connector.open(var1);
         bD.a(this.a, this.a.a.openDataOutputStream());
         this.a.c = this.a.a.openDataInputStream();
         (this.a.g = new Thread(bD.a(this.a))).start();
         this.a.e = new Thread(new bz(this.a));
         this.a.e.start();
         this.a.aI = System.currentTimeMillis();
         bD.a(this.a, new by((byte)$np_NhiOZ5[1]));
         this.a.f = (boolean)$np_NhiOZ5[2];
         bH var4 = this.a.a;
         System.out.println($s_ufkeYe);
      } catch (Exception var3) {
         try {
            Thread.sleep(500L);
         } catch (InterruptedException var2) {
         }

         this.aA();
      }
   }

   // $FF: synthetic method
   private static String $d_ZdVwI8No(byte[] var0) {
      if ($op_5o1mF4 != $op_5o1mF4) {
         int var10000 = $op_5o1mF4;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{67, -75, 68, 54, 103, 125, 75, 124, -30, -11, -96, -99, -111, 19, 59, 103};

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
