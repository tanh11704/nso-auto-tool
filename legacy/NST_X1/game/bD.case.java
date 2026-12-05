import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

final class bD implements Runnable {
   // $FF: synthetic field
   private static int $op_KaoZU7;
   // $FF: synthetic field
   private static String $s_8vi8VY;
   // $FF: synthetic field
   private static String $s_x6xj8c;
   private final String K;
   private final bY e;
   private final bY d;
   private final String J;
   // $FF: synthetic field
   private static String $s_08Ic17;
   private final String I;

   bD(String var1, String var2, String var3, bY var4, bY var5) {
      this.I = var1;
      this.J = var2;
      this.K = var3;
      this.d = var4;
      this.e = var5;
   }

   static {
      $init_2Fi2dA();
   }

   // $FF: synthetic method
   private static String $d_m5YQNk26(byte[] var0) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-47, 4, -113, -9, -29, -112, -53, 70, 59, -102, -61, -17, 31, -118, -93, -84};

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

   public final void run() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      try {
         MessageConnection var1;
         TextMessage var2;
         (var2 = (TextMessage)(var1 = (MessageConnection)Connector.open(this.I)).newMessage($s_08Ic17)).setAddress(this.I);
         var2.setPayloadText(this.J);
         var1.send(var2);
         System.out.println($s_x6xj8c + this.J + $s_8vi8VY + this.K);
         this.d.hX();
      } catch (Exception var3) {
         this.e.hX();
      }
   }

   // $FF: synthetic method
   private static void $init_2Fi2dA() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      $s_08Ic17 = $d_m5YQNk26(new byte[]{-78, -89, 25, 119, 69, 45});
      $s_x6xj8c = $d_m5YQNk26(new byte[]{-45, -97, -4, 11, -33, 123, -5, 31, -14, 64, -71, 23});
      $s_8vi8VY = $d_m5YQNk26(new byte[]{10, -22, 29, 122, -123, 58, -114, 85});
   }
}
