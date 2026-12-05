import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;

final class cn implements CommandListener {
   // $FF: synthetic field
   private static int $op_DwPR8w;
   private cm a;
   private final TextBox a;
   // $FF: synthetic field
   private static String $s_zT4uPf;
   // $FF: synthetic field
   private static int[] $np_h7Oa1o;

   cn(cm var1, TextBox var2) {
      this.a = var1;
      this.a = var2;
   }

   static {
      $init_xDWPSN();
      $npi_xbudSU();
   }

   // $FF: synthetic method
   private static void $npi_xbudSU() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      String var0 = $s_zT4uPf;
      int var1 = var0.length() / 4;
      $np_h7Oa1o = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_h7Oa1o[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_xDWPSN() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      $s_zT4uPf = $d_HFBkAKf6(new byte[]{29, 105, -121, 29, 0, 1});
   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      if (var1.getLabel().equals(bL.aS)) {
         this.a.ah(this.a.getString());
      }

      Display.getDisplay(cm.b).setCurrent(cm.b);
      cm.b.setFullScreenMode((boolean)$np_h7Oa1o[0]);
      this.a.dF = (boolean)$np_h7Oa1o[0];
   }

   // $FF: synthetic method
   private static String $d_HFBkAKf6(byte[] var0) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{33, 82, -49, 60, -79, -74, -36, -21, 7, -1, 54, -63, -33, -29, 1, -66};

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
