import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

final class bE implements Runnable {
   private final String I;
   // $FF: synthetic field
   private static int $op_tHUxdg;
   private final String J;
   private final bZ e;
   private final bZ d;
   // $FF: synthetic field
   private static String $s_aoFaBq;
   // $FF: synthetic field
   private static String $s_1SBE8l;
   private final String K;
   // $FF: synthetic field
   private static String $s_pjtWBy;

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

   // $FF: synthetic method
   private static void $init_3bva7g() {
      if ($op_tHUxdg != $op_tHUxdg) {
         int var10000 = $op_tHUxdg;
      }

      $s_1SBE8l = $d_Fc9ikirL(new byte[]{-1, -66, 97, 25, 69, 45});
      $s_aoFaBq = $d_Fc9ikirL(new byte[]{-34, -106, 68, -83, -117, 25, 13, 63, -77, -115, -71, 23});
      $s_pjtWBy = $d_Fc9ikirL(new byte[]{-73, 99, 101, -30, -67, 88, -114, 85});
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
      byte[] var7 = new byte[]{-5, -52, 63, -112, -107, -26, 31, -112, 58, -89, -126, -81, 20, -48, 110, 70};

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
