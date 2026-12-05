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
   private static String $s_Wwyzl1;
   // $FF: synthetic field
   private static int $op_cjaUl3;
   // $FF: synthetic field
   private static String $s_dCFkNg;
   // $FF: synthetic field
   private static String $s_MJe07k;
   // $FF: synthetic field
   private static String $s_oDb36n;
   private final TextField f;
   // $FF: synthetic field
   private static String $s_Tv8j2H;
   private final TextField e;
   // $FF: synthetic field
   private static String $s_amCV20;
   // $FF: synthetic field
   private static String $s_BukLeQ;
   private final Command g;
   // $FF: synthetic field
   private static String $s_4dzzYS;
   // $FF: synthetic field
   private static String $s_Jk1ngr;
   // $FF: synthetic field
   private static int[] $np_cZKglZ;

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

   public final void bk() {
      if ($op_cjaUl3 != $op_cjaUl3) {
         int var10000 = $op_cjaUl3;
      }

      Display.getDisplay(GameMidlet.a).setCurrent(this);
   }

   // $FF: synthetic method
   private static void $init_KrBNIs() {
      if ($op_cjaUl3 != $op_cjaUl3) {
         int var10000 = $op_cjaUl3;
      }

      $s_Jk1ngr = $d_WTnErCKg(new byte[]{-23, -109, -117, 72, 55, 119, -74, 83, 95, -51, -50, -114, -18, 109, 63, -71, -10, 41, -74, 3, 115});
      $s_Tv8j2H = $d_WTnErCKg(new byte[]{6, -31, 11, 84, -114, 125, 102, -49});
      $s_BukLeQ = $d_WTnErCKg(new byte[]{6, -31, 11, 84, -10, 119, 101, -31});
      $s_Wwyzl1 = $d_WTnErCKg(new byte[]{-7, -11, -67, 76, 53, -99});
      $s_dCFkNg = $d_WTnErCKg(new byte[]{-23, -11, 69, 66, -118, 99, 26, -102});
      $s_4dzzYS = $d_WTnErCKg(new byte[]{-14, -112, -5, 92, 55, 106, 100, -45, -14, 82, -85, -89, -40, 55, 84, -65, 30, 62, 78, -47, -55, 71, -66, -10, -21, -34, -89, 65, 119, -69, -41, -125, -87, 51, 95, -73, 104, 86, 26});
      $s_MJe07k = $d_WTnErCKg(new byte[]{-14, 117, -16, -66, -114, 18, 120});
      $s_amCV20 = $d_WTnErCKg(new byte[]{-23, -109, -8, 1, -125, -24, 124, -52, -14, 82, 103, -9, -31, 94, -106, -45, -56, 37, -11, -47, -33, -38, 20, -38, -21, -38, -102, -85, -9, -75, 78, 37, -17, 93, -85, -94, -76, 15, 34, -13, 63, -83, 110, 46, 78, -115, -34, 115, 58});
      $s_oDb36n = $d_WTnErCKg(new byte[]{-82, 86, 43, 43, 23, -49, 57, 49, -101, 114, -17, -48, 39, -7, 31, 51, 126, -122, -37, -2, 117, 23});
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
      byte[] var7 = new byte[]{42, -95, -112, -124, 92, 99, -19, 52, -126, -105, -6, 113, -113, -102, -54, 127};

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
