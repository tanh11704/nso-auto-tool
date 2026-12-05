import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public class H extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_SAWQy9;
   private TextField g;
   // $FF: synthetic field
   private static int[] $np_6clDBY;
   private TextField f;
   private Command g;
   // $FF: synthetic field
   private static String $s_6LVvtv;
   // $FF: synthetic field
   private static String $s_aIyDeB;
   // $FF: synthetic field
   private static int $op_J7LzB6;
   // $FF: synthetic field
   private static String $s_B9qytx;
   private static boolean aP;
   // $FF: synthetic field
   private static String $s_CTaWJv;
   // $FF: synthetic field
   private static String $s_6YZEAZ;
   // $FF: synthetic field
   private static String $s_1Tc5Qh;
   private static boolean aQ;
   // $FF: synthetic field
   private static String $s_lhvo3F;
   private ChoiceGroup h;
   // $FF: synthetic field
   private static String $s_0f4Nkh;
   // $FF: synthetic field
   private static String $s_bnbtlz;
   private static int bj;
   // $FF: synthetic field
   private static String $s_Wn49ya;
   private static int bl;
   // $FF: synthetic field
   private static String $s_868BnM;
   private static boolean aO;
   // $FF: synthetic field
   private static String $s_akLEXc;
   // $FF: synthetic field
   private static String $s_I8lNXo;
   // $FF: synthetic field
   private static String $s_vxIs5H;
   private ChoiceGroup g;
   private TextField e;
   public static boolean aR;
   // $FF: synthetic field
   private static String $s_SceCM2;
   private static int bk;

   public H() {
      super($s_B9qytx);
      String var10004 = $s_bnbtlz;
      int var10005 = $np_6clDBY[0];
      String[] var10006 = new String[$np_6clDBY[1]];
      var10006[$np_6clDBY[2]] = $s_aIyDeB;
      var10006[$np_6clDBY[0]] = $s_I8lNXo;
      this.append(this.h = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_868BnM;
      var10005 = $np_6clDBY[1];
      var10006 = new String[$np_6clDBY[3]];
      var10006[$np_6clDBY[2]] = $s_0f4Nkh;
      var10006[$np_6clDBY[0]] = $s_vxIs5H;
      var10006[$np_6clDBY[1]] = $s_6YZEAZ;
      this.append(this.g = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.e = new TextField($s_1Tc5Qh, String.valueOf(bj), $np_6clDBY[3], $np_6clDBY[1]));
      this.append(this.f = new TextField($s_SceCM2, String.valueOf(bk), $np_6clDBY[3], $np_6clDBY[1]));
      this.append(this.g = new TextField($s_Wn49ya, String.valueOf(bl), $np_6clDBY[3], $np_6clDBY[1]));
      this.addCommand(this.g = new Command($s_SAWQy9, $np_6clDBY[4], $np_6clDBY[5]));
      this.addCommand(new Command($s_akLEXc, $np_6clDBY[6], $np_6clDBY[5]));
      this.setCommandListener(this);
      ChoiceGroup var1 = this.h;
      int var2;
      if (aR) {
         var2 = $np_6clDBY[2];
      } else {
         var2 = $np_6clDBY[0];
      }

      var1.setSelectedIndex(var2, (boolean)$np_6clDBY[0]);
      this.g.setSelectedIndex($np_6clDBY[2], aO);
      this.g.setSelectedIndex($np_6clDBY[0], aP);
      this.g.setSelectedIndex($np_6clDBY[1], aQ);
   }

   static {
      $init_Ha3kiN();
      $npi_CXcRFn();
      aO = (boolean)$np_6clDBY[0];
      aP = (boolean)$np_6clDBY[0];
      aQ = (boolean)$np_6clDBY[0];
      aR = (boolean)$np_6clDBY[2];
      bj = $np_6clDBY[7];
      bk = $np_6clDBY[7];
      bl = $np_6clDBY[7];
   }

   public static boolean a(cB var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      if (var0 != null && aR) {
         if (var0.T == 0 && aO && (double)var0.dU <= (double)var0.hX * ((double)bj / (double)100.0F)) {
            return (boolean)$np_6clDBY[0];
         }

         if (var0.T == $np_6clDBY[0] && aP && (double)var0.dU <= (double)var0.hX * ((double)bk / (double)100.0F)) {
            return (boolean)$np_6clDBY[0];
         }

         if (var0.T == $np_6clDBY[1] && aQ && (double)var0.dU <= (double)var0.hX * ((double)bl / (double)100.0F)) {
            return (boolean)$np_6clDBY[0];
         }
      }

      return (boolean)$np_6clDBY[2];
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      if (var1 == this.g) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);

         try {
            aR = (boolean)(this.h.getSelectedIndex() == 0 ? $np_6clDBY[0] : $np_6clDBY[2]);
            aO = this.g.isSelected($np_6clDBY[2]);
            aP = this.g.isSelected($np_6clDBY[0]);
            aQ = this.g.isSelected($np_6clDBY[1]);
            bj = Integer.parseInt(this.e.getString());
            bk = Integer.parseInt(this.f.getString());
            bl = Integer.parseInt(this.g.getString());
            var4.writeBoolean(aR);
            var4.writeBoolean(aO);
            var4.writeBoolean(aP);
            var4.writeBoolean(aQ);
            var4.writeInt(bj);
            var4.writeInt(bk);
            var4.writeInt(bl);
            bF.a($s_6LVvtv, var3.toByteArray());
            var4.flush();
            var3.flush();
            B.o($s_CTaWJv);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   // $FF: synthetic method
   private static void $npi_CXcRFn() {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      String var0 = $s_lhvo3F;
      int var1 = var0.length() / 4;
      $np_6clDBY = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_6clDBY[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   static void bq() {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      byte[] var0;
      if ((var0 = bF.a($s_6LVvtv)) != null) {
         ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
         DataInputStream var2 = new DataInputStream(var1);

         try {
            aR = var2.readBoolean();
            aO = var2.readBoolean();
            aP = var2.readBoolean();
            aQ = var2.readBoolean();
            bj = var2.readInt();
            bk = var2.readInt();
            bl = var2.readInt();
            var2.close();
            var1.close();
            return;
         } catch (Exception var3) {
         }
      }

   }

   // $FF: synthetic method
   private static String $d_M5B8YBX9(byte[] var0) {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{66, 28, 4, -67, -54, -98, 108, 124, 121, 29, 55, -70, 111, 44, 53, 46};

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
   private static void $init_Ha3kiN() {
      if ($op_J7LzB6 != $op_J7LzB6) {
         int var10000 = $op_J7LzB6;
      }

      $s_B9qytx = $d_M5B8YBX9(new byte[]{50, -69, 116, 108, -16, 36, 77, -72, 14, -12, -56, -2, -46, 74, -117, 46, 117});
      $s_bnbtlz = $d_M5B8YBX9(new byte[]{48, -27, -73, 126, 40, -109, -121, -82, -15, -6, -47, 84});
      $s_aIyDeB = $d_M5B8YBX9(new byte[]{57, -57, -72, 52, 36, 38, 98});
      $s_I8lNXo = $d_M5B8YBX9(new byte[]{43, -57, -72, 50, 36, -51, -78});
      $s_868BnM = $d_M5B8YBX9(new byte[]{51, -79, -29, 41, 113, 42, -18, 124, 60, -111, 71, -18, -59, -21});
      $s_0f4Nkh = $d_M5B8YBX9(new byte[]{43, -66, -52, 51, -79, 116, 107, 123, 50, 109, 94});
      $s_vxIs5H = $d_M5B8YBX9(new byte[]{43, -65, 116, 123, -16, -46, -72, 117, -83, 74});
      $s_6YZEAZ = $d_M5B8YBX9(new byte[]{43, -66, -29, 38, 107, -109, -70, -47, -16, -6, 0, 57, 68});
      $s_1Tc5Qh = $d_M5B8YBX9(new byte[]{55, 86, 34, 112, 37, 76, 111, 116, 75, -32, 0, 77, -1, -111, -40, 103, -35, 105, -46, 107, -59, -61, -21, -34, -104, -45, 47, -74, 15});
      $s_SceCM2 = $d_M5B8YBX9(new byte[]{55, 86, 34, 111, 41, 33, -74, 13, 8, -6, 0, 23, 119, -51, 125, 55, 104, 87, -113, 104, 25, 58});
      $s_Wn49ya = $d_M5B8YBX9(new byte[]{55, 86, 34, 111, 40, 82, 69, -78, 75, -8, 100, -82, 61, 8, 125, -6, 10, -42, -121, 14, 65, 110, -89, 115, 112});
      $s_SAWQy9 = $d_M5B8YBX9(new byte[]{40, 71, 124, 124, 53, -99});
      $s_akLEXc = $d_M5B8YBX9(new byte[]{56, 71, 116, 126, 53, 39, 26, -102});
      $s_6LVvtv = $d_M5B8YBX9(new byte[]{45, -75, 117, 111, 41, 46, -72, 74, 54, -9, 5, -17, 8, 13, -117, -52, -120});
      $s_CTaWJv = $d_M5B8YBX9(new byte[]{51, -40, -78, 108, -16, 44, 77, -115, 48, 76, 100, -122, -80, 122, -60, 14, 15, 122, -102, 14, 64, 113, -26, 125, 94, -95, -92, 53, -58, 27, -1});
      $s_lhvo3F = $d_M5B8YBX9(new byte[]{-1, 38, 2, -32, -48, -77, 14, -17, -85, 108, -88, 119, -113, -80, 29, -99, 47, -10, -14, 79, -32, -29, 94, -34, -81, 92, 120, -89, 102, 96, 45, -46, 99, -6, -54});
   }
}
