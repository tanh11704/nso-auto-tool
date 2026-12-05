import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public final class F extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_oDb36n;
   // $FF: synthetic field
   private static String $s_Wwyzl1;
   // $FF: synthetic field
   private static int[] $np_cZKglZ;
   // $FF: synthetic field
   private static String $s_Tv8j2H;
   private final TextField f;
   // $FF: synthetic field
   private static String $s_amCV20;
   private final TextField e;
   // $FF: synthetic field
   private static String $s_Jk1ngr;
   // $FF: synthetic field
   private static int $op_cjaUl3;
   // $FF: synthetic field
   private static String $s_4dzzYS;
   // $FF: synthetic field
   private static String $s_MJe07k;
   private final Command g;
   // $FF: synthetic field
   private static String $s_BukLeQ;
   // $FF: synthetic field
   private static String $s_dCFkNg;

   public F() {
      super($s_Jk1ngr);
      this.append(this.e = new TextField($s_Tv8j2H, String.valueOf(B.aY), $np_cZKglZ[0], $np_cZKglZ[1]));
      this.append(this.f = new TextField($s_BukLeQ, String.valueOf(B.aZ), $np_cZKglZ[0], $np_cZKglZ[1]));
      this.addCommand(this.g = new Command($s_Wwyzl1, $np_cZKglZ[2], $np_cZKglZ[3]));
      this.addCommand(new Command($s_dCFkNg, $np_cZKglZ[4], $np_cZKglZ[3]));
      this.setCommandListener(this);
   }

   static {
      $init_KrBNIs();
      $npi_vhfxqX();
   }

   // $FF: synthetic method
   private static void $init_KrBNIs() {
      if ($op_cjaUl3 != $op_cjaUl3) {
         int var10000 = $op_cjaUl3;
      }

      $s_Jk1ngr = $d_WTnErCKg(new byte[]{127, 72, 2, -92, -28, -81, -99, 10, 46, 88, -93, 9, 18, 75, -40, -19, -12, 46, -127, 3, 115});
      $s_Tv8j2H = $d_WTnErCKg(new byte[]{4, -122, -126, -88, 61, -39, 102, -49});
      $s_BukLeQ = $d_WTnErCKg(new byte[]{4, -122, -126, -88, 37, -81, 101, -31});
      $s_Wwyzl1 = $d_WTnErCKg(new byte[]{15, -22, 120, -96, 53, -99});
      $s_dCFkNg = $d_WTnErCKg(new byte[]{127, -22, 112, -66, 33, -37, 26, -102});
      $s_4dzzYS = $d_WTnErCKg(new byte[]{112, 87, 50, -48, -28, -60, -49, -118, 75, -21, -128, 50, -60, -123, 67, -17, -116, 85, -119, -83, -30, -97, 21, -91, -46, 119, -20, -48, -11, -95, -96, 11, -65, -24, -106, 75, -61, 86, 26});
      $s_MJe07k = $d_WTnErCKg(new byte[]{112, 106, 63, -14, 61, 18, 120});
      $s_amCV20 = $d_WTnErCKg(new byte[]{127, 72, 55, 125, 56, 70, -41, -125, 75, -21, 76, -30, 31, -68, -127, 91, -2, 58, 64, -83, -20, 52, -65, -47, -46, 115, -17, -122, 117, -93, 41, -31, 125, 82, 34, 94, -89, 39, 9, -86, 78, 56, 3, -87, -78, -85, 57, 115, 58});
      $s_oDb36n = $d_WTnErCKg(new byte[]{-68, 13, -30, 71, -124, 39, 16, 40, -30, -53, -60, -65, -27, -33, -8, 123, 108, -35, 18, -110, 117, 23});
   }

   public final void bk() {
      if ($op_cjaUl3 != $op_cjaUl3) {
         int var10000 = $op_cjaUl3;
      }

      Display.getDisplay(GameMidlet.a).setCurrent(this);
   }

   // $FF: synthetic method
   private static void $npi_vhfxqX() {
      if ($op_cjaUl3 != $op_cjaUl3) {
         int var10000 = $op_cjaUl3;
      }

      String var0 = $s_oDb36n;
      int var1 = var0.length() / 4;
      $np_cZKglZ = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_cZKglZ[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_cjaUl3 != $op_cjaUl3) {
         int var10000 = $op_cjaUl3;
      }

      if (var1 == this.g) {
         try {
            B.aY = Integer.parseInt(this.e.getString());
            B.aZ = Integer.parseInt(this.f.getString());
            B.m($s_4dzzYS);
         } catch (Exception var3) {
            Display.getDisplay(GameMidlet.a).setCurrent(new Alert($s_MJe07k, $s_amCV20, (Image)null, AlertType.ERROR));
            return;
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   // $FF: synthetic method
   private static String $d_WTnErCKg(byte[] var0) {
      if ($op_cjaUl3 != $op_cjaUl3) {
         int var10000 = $op_cjaUl3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{112, 75, -77, -52, 40, 72, 46, 89, -74, 13, 75, 60, 32, 112, 6, -104};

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
