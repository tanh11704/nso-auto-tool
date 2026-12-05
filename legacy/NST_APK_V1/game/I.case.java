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

public class I extends Form implements CommandListener {
   private static int bm;
   // $FF: synthetic field
   private static int $op_ENv4c7;
   private static int bn;
   private TextField h;
   // $FF: synthetic field
   private static String $s_Vs8WL1;
   // $FF: synthetic field
   private static String $s_KFSxCE;
   private TextField i;
   // $FF: synthetic field
   private static String $s_5sJUKC;
   // $FF: synthetic field
   private static String $s_UACiXE;
   // $FF: synthetic field
   private static String $s_3gmFLP;
   // $FF: synthetic field
   private static String $s_RD3bZs;
   private static boolean aO;
   // $FF: synthetic field
   private static String $s_ryR4tn;
   // $FF: synthetic field
   private static String $s_dPiAsd;
   private ChoiceGroup g;
   public static boolean aQ;
   // $FF: synthetic field
   private static int[] $np_IMhLnq;
   // $FF: synthetic field
   private static String $s_32dPzr;
   private static boolean aN;
   // $FF: synthetic field
   private static String $s_iZQOyb;
   // $FF: synthetic field
   private static String $s_wCBIQW;
   // $FF: synthetic field
   private static String $s_LQN9yH;
   private static boolean aP;
   // $FF: synthetic field
   private static String $s_TYdP8y;
   // $FF: synthetic field
   private static String $s_0knBWj;
   private static int bl;
   private ChoiceGroup h;
   private Command h;
   // $FF: synthetic field
   private static String $s_ezECCg;
   // $FF: synthetic field
   private static String $s_kdtnA0;
   private TextField g;

   public I() {
      super($s_LQN9yH);
      String var10004 = $s_UACiXE;
      int var10005 = $np_IMhLnq[0];
      String[] var10006 = new String[$np_IMhLnq[1]];
      var10006[$np_IMhLnq[2]] = $s_32dPzr;
      var10006[$np_IMhLnq[0]] = $s_ezECCg;
      this.append(this.h = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_3gmFLP;
      var10005 = $np_IMhLnq[1];
      var10006 = new String[$np_IMhLnq[3]];
      var10006[$np_IMhLnq[2]] = $s_wCBIQW;
      var10006[$np_IMhLnq[0]] = $s_kdtnA0;
      var10006[$np_IMhLnq[1]] = $s_Vs8WL1;
      this.append(this.g = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.g = new TextField($s_iZQOyb, String.valueOf(bl), $np_IMhLnq[3], $np_IMhLnq[1]));
      this.append(this.h = new TextField($s_5sJUKC, String.valueOf(bm), $np_IMhLnq[3], $np_IMhLnq[1]));
      this.append(this.i = new TextField($s_KFSxCE, String.valueOf(bn), $np_IMhLnq[3], $np_IMhLnq[1]));
      this.addCommand(this.h = new Command($s_ryR4tn, $np_IMhLnq[4], $np_IMhLnq[5]));
      this.addCommand(new Command($s_dPiAsd, $np_IMhLnq[6], $np_IMhLnq[5]));
      this.setCommandListener(this);
      ChoiceGroup var1 = this.h;
      int var2;
      if (aQ) {
         var2 = $np_IMhLnq[2];
      } else {
         var2 = $np_IMhLnq[0];
      }

      var1.setSelectedIndex(var2, (boolean)$np_IMhLnq[0]);
      this.g.setSelectedIndex($np_IMhLnq[2], aN);
      this.g.setSelectedIndex($np_IMhLnq[0], aO);
      this.g.setSelectedIndex($np_IMhLnq[1], aP);
   }

   static {
      $init_UmRv17();
      $npi_4qPb2b();
      aN = (boolean)$np_IMhLnq[0];
      aO = (boolean)$np_IMhLnq[0];
      aP = (boolean)$np_IMhLnq[0];
      aQ = (boolean)$np_IMhLnq[2];
      bl = $np_IMhLnq[7];
      bm = $np_IMhLnq[7];
      bn = $np_IMhLnq[7];
   }

   // $FF: synthetic method
   private static void $init_UmRv17() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      $s_LQN9yH = $d_zF7h9vyR(new byte[]{85, -61, -103, -58, -116, 106, 27, 68, 20, 49, -86, 119, -105, -50, -5, 46, 117});
      $s_UACiXE = $d_zF7h9vyR(new byte[]{83, 101, 94, -44, -60, -89, -83, 106, -81, 59, -47, 84});
      $s_32dPzr = $d_zF7h9vyR(new byte[]{72, 71, 77, -98, -40, 38, 98});
      $s_ezECCg = $d_zF7h9vyR(new byte[]{90, 71, 77, -128, -40, -51, -78});
      $s_3gmFLP = $d_zF7h9vyR(new byte[]{82, -39, 106, -117, 11, 104, -10, -72, 98, 78, 43, 103, -59, -21});
      $s_wCBIQW = $d_zF7h9vyR(new byte[]{90, -64, 65, -127, 75, 58, 113, -123, 16, 109, 94});
      $s_kdtnA0 = $d_zF7h9vyR(new byte[]{90, -33, -103, -39, -116, 96, -96, -113, -83, 74});
      $s_Vs8WL1 = $d_zF7h9vyR(new byte[]{90, -64, 106, -116, 5, -89, -94, 107, -82, 59, -30, 57, 68});
      $s_iZQOyb = $d_zF7h9vyR(new byte[]{78, -8, 43, -62, -41, -62, 117, -128, -39, 61, -30, -60, -94, -9, -82, 90, -92, 17, -37, -55, -73, -9, -15, 26, 6, 12, 115, -74, 15});
      $s_5sJUKC = $d_zF7h9vyR(new byte[]{78, -8, 43, -59, -61, 117, -66, -41, 22, 59, -30, -82, 58, 75, 53, 106, 27, 87, 102, -54, 25, 58});
      $s_KFSxCE = $d_zF7h9vyR(new byte[]{78, -8, 43, -59, -60, -32, 19, 78, -39, 53, 14, 39, -4, -116, 53, -95, 125, -40, 110, -92, 59, 44, -83, 115, 112});
      $s_ryR4tn = $d_zF7h9vyR(new byte[]{91, -57, -111, -42, 53, -99});
      $s_dPiAsd = $d_zF7h9vyR(new byte[]{75, -57, -103, -44, -57, 107, 26, -102});
      $s_0knBWj = $d_zF7h9vyR(new byte[]{84, -43, -104, -59, -61, 108, -96, -106, 108, 48, -19, 102, -23, -117, -5, -52, -120});
      $s_RD3bZs = $d_zF7h9vyR(new byte[]{82, 98, 91, -58, -116, 98, 27, 87, 110, -23, 14, 31, 113, -34, -94, 109, 118, 4, 19, -92, 60, 37, -18, -89, 68, 126, -18, -84, 11, 27, -1});
      $s_TYdP8y = $d_zF7h9vyR(new byte[]{-122, 40, 11, 50, -84, -121, -42, 41, -7, -119, 74, -114, 82, 20, 85, -4, 86, -8, -5, -27, -100, -41, -122, 26, -11, -71, -102, 94, -85, -60, 101, -87, -30, -6, -54});
   }

   static void bp() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      byte[] var0;
      if ((var0 = bG.a($s_0knBWj)) != null) {
         ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
         DataInputStream var2 = new DataInputStream(var1);

         try {
            aQ = var2.readBoolean();
            aN = var2.readBoolean();
            aO = var2.readBoolean();
            aP = var2.readBoolean();
            bl = var2.readInt();
            bm = var2.readInt();
            bn = var2.readInt();
            var2.close();
            var1.close();
            return;
         } catch (Exception var3) {
         }
      }

   }

   public static boolean a(cC var0) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      if (var0 != null && aQ) {
         if (var0.T == 0 && aN && (double)var0.dU <= (double)var0.hX * ((double)bl / (double)100.0F)) {
            return (boolean)$np_IMhLnq[0];
         }

         if (var0.T == $np_IMhLnq[0] && aO && (double)var0.dU <= (double)var0.hX * ((double)bm / (double)100.0F)) {
            return (boolean)$np_IMhLnq[0];
         }

         if (var0.T == $np_IMhLnq[1] && aP && (double)var0.dU <= (double)var0.hX * ((double)bn / (double)100.0F)) {
            return (boolean)$np_IMhLnq[0];
         }
      }

      return (boolean)$np_IMhLnq[2];
   }

   // $FF: synthetic method
   private static String $d_zF7h9vyR(byte[] var0) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-57, -57, -42, 65, -125, 67, -123, -17, 87, 42, -30, -58, 33, 29, -96, 27};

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
   private static void $npi_4qPb2b() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      String var0 = $s_TYdP8y;
      int var1 = var0.length() / 4;
      $np_IMhLnq = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_IMhLnq[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      if (var1 == this.h) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);

         try {
            aQ = (boolean)(this.h.getSelectedIndex() == 0 ? $np_IMhLnq[0] : $np_IMhLnq[2]);
            aN = this.g.isSelected($np_IMhLnq[2]);
            aO = this.g.isSelected($np_IMhLnq[0]);
            aP = this.g.isSelected($np_IMhLnq[1]);
            bl = Integer.parseInt(this.g.getString());
            bm = Integer.parseInt(this.h.getString());
            bn = Integer.parseInt(this.i.getString());
            var4.writeBoolean(aQ);
            var4.writeBoolean(aN);
            var4.writeBoolean(aO);
            var4.writeBoolean(aP);
            var4.writeInt(bl);
            var4.writeInt(bm);
            var4.writeInt(bn);
            bG.a($s_0knBWj, var3.toByteArray());
            var4.flush();
            var3.flush();
            B.m($s_RD3bZs);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }
}
