import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

final class bE implements Runnable {
   private final String K;
   private final String J;
   // $FF: synthetic field
   private static String $s_1SBE8l;
   // $FF: synthetic field
   private static int $op_tHUxdg;
   private final String I;
   // $FF: synthetic field
   private static String $s_aoFaBq;
   private final bZ e;
   // $FF: synthetic field
   private static String $s_pjtWBy;
   private final bZ d;

   bE(String var1, String var2, String var3, bZ var4, bZ var5) {
      this.I = var1;
      this.J = var2;
      this.K = var3;
      this.d = var4;
      this.e = var5;
   }

   static {
      $init_3bva7g();
   }

   public final void run() {
      if ($op_tHUxdg != $op_tHUxdg) {
         int var10000 = $op_tHUxdg;
      }

      try {
         MessageConnection var1;
         TextMessage var2;
         (var2 = (TextMessage)(var1 = (MessageConnection)Connector.open(this.I)).newMessage($s_1SBE8l)).setAddress(this.I);
         var2.setPayloadText(this.J);
         var1.send(var2);
         System.out.println($s_aoFaBq + this.J + $s_pjtWBy + this.K);
         this.d.hY();
      } catch (Exception var3) {
         this.e.hY();
      }
   }

   // $FF: synthetic method
   private static String $d_Fc9ikirL(byte[] var0) {
      if ($op_tHUxdg != $op_tHUxdg) {
         int var10000 = $op_tHUxdg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{106, -11, 12, 69, -53, -15, 63, -51, -92, 74, 107, -19, 48, -68, -5, -30};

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
   private static void $init_3bva7g() {
      if ($op_tHUxdg != $op_tHUxdg) {
         int var10000 = $op_tHUxdg;
      }

      $s_1SBE8l = $d_Fc9ikirL(new byte[]{-101, 60, 107, 58, 69, 45});
      $s_aoFaBq = $d_Fc9ikirL(new byte[]{-8, 36, -80, -26, -7, 44, 65, -66, 91, 19, -71, 23});
      $s_pjtWBy = $d_Fc9ikirL(new byte[]{-45, 115, 111, 55, -45, 111, -114, 85});
   }
}
