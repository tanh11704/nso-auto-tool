import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;

final class co implements CommandListener {
   // $FF: synthetic field
   private static int[] $np_WgP9i2;
   private final TextBox a;
   private cn a;
   // $FF: synthetic field
   private static int $op_u1IE3m;
   // $FF: synthetic field
   private static String $s_lo08Oq;

   co(cn var1, TextBox var2) {
      this.a = var1;
      this.a = var2;
   }

   static {
      $init_oB1ltI();
      $npi_m7cY30();
   }

   // $FF: synthetic method
   private static String $d_t1BNbwZX(byte[] var0) {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-60, -71, -10, 90, 115, -27, -126, 59, -123, -70, -117, 17, 27, -117, 69, 34};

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
   private static void $init_oB1ltI() {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      $s_lo08Oq = $d_t1BNbwZX(new byte[]{-98, 63, 85, -7, 0, 1});
   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      if (var1.getLabel().equals(bM.aS)) {
         this.a.ah(this.a.getString());
      }

      Display.getDisplay(cn.b).setCurrent(cn.b);
      cn.b.setFullScreenMode((boolean)$np_WgP9i2[0]);
      this.a.dD = (boolean)$np_WgP9i2[0];
   }

   // $FF: synthetic method
   private static void $npi_m7cY30() {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      String var0 = $s_lo08Oq;
      int var1 = var0.length() / 4;
      $np_WgP9i2 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_WgP9i2[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
