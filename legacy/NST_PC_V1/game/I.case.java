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
   // $FF: synthetic field
   private static String $s_iZQOyb;
   // $FF: synthetic field
   private static String $s_32dPzr;
   // $FF: synthetic field
   private static String $s_dPiAsd;
   private static int bn;
   // $FF: synthetic field
   private static String $s_wCBIQW;
   public static boolean aQ;
   // $FF: synthetic field
   private static String $s_ezECCg;
   private static int bl;
   // $FF: synthetic field
   private static String $s_LQN9yH;
   private Command h;
   private static boolean aP;
   private TextField h;
   // $FF: synthetic field
   private static String $s_RD3bZs;
   // $FF: synthetic field
   private static String $s_0knBWj;
   private ChoiceGroup h;
   // $FF: synthetic field
   private static String $s_5sJUKC;
   // $FF: synthetic field
   private static String $s_UACiXE;
   // $FF: synthetic field
   private static int[] $np_IMhLnq;
   // $FF: synthetic field
   private static String $s_ryR4tn;
   private ChoiceGroup g;
   private static boolean aN;
   // $FF: synthetic field
   private static String $s_KFSxCE;
   // $FF: synthetic field
   private static int $op_ENv4c7;
   // $FF: synthetic field
   private static String $s_TYdP8y;
   private static boolean aO;
   private TextField g;
   private TextField i;
   private static int bm;
   // $FF: synthetic field
   private static String $s_kdtnA0;
   // $FF: synthetic field
   private static String $s_3gmFLP;
   // $FF: synthetic field
   private static String $s_Vs8WL1;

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

   // $FF: synthetic method
   private static void $init_UmRv17() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      $s_LQN9yH = $d_zF7h9vyR(new byte[]{-92, -27, 51, -92, 92, 85, 127, -25, 2, -4, -43, -84, 29, 54, 90, 46, 117});
      $s_UACiXE = $d_zF7h9vyR(new byte[]{-70, 3, -14, -102, -28, -96, 41, -3, 91, -26, -47, 84});
      $s_32dPzr = $d_zF7h9vyR(new byte[]{-79, 97, -1, -20, -16, 38, 98});
      $s_ezECCg = $d_zF7h9vyR(new byte[]{-93, 97, -1, -18, -16, -51, -78});
      $s_3gmFLP = $d_zF7h9vyR(new byte[]{-69, -33, -90, -29, -35, 87, -48, 35, 16, 83, 86, -100, -59, -21});
      $s_wCBIQW = $d_zF7h9vyR(new byte[]{-93, -40, -53, -23, -99, 5, 85, 38, 30, 109, 94});
      $s_kdtnA0 = $d_zF7h9vyR(new byte[]{-93, -39, 51, -111, 92, 111, 34, 24, -83, 74});
      $s_Vs8WL1 = $d_zF7h9vyR(new byte[]{-93, -40, -90, -30, -89, -96, 36, -4, 92, -26, 29, 57, 68});
      $s_iZQOyb = $d_zF7h9vyR(new byte[]{-65, -16, 97, -88, -15, 13, 81, 27, -59, -32, 29, 97, 8, -19, -87, -127, 85, 55, -111, -127, 17, -16, 117, -115, 20, -47, 14, -74, 15});
      $s_5sJUKC = $d_zF7h9vyR(new byte[]{-65, -16, 97, -91, -27, 82, 24, 80, 4, -26, 29, -53, -80, -87, 12, -79, -30, -15, -54, -128, 25, 58});
      $s_KFSxCE = $d_zF7h9vyR(new byte[]{-65, -16, 97, -91, -28, -17, 119, -39, -59, -8, 121, 92, 118, 116, 12, 12, -116, 112, -62, 42, -19, 11, -119, 115, 112});
      $s_ryR4tn = $d_zF7h9vyR(new byte[]{-94, -31, 59, -108, 53, -99});
      $s_dPiAsd = $d_zF7h9vyR(new byte[]{-78, -31, 51, -102, -31, 84, 26, -102});
      $s_0knBWj = $d_zF7h9vyR(new byte[]{-91, -45, 48, -91, -27, 107, 34, 17, 26, -3, 24, -125, 67, 105, 90, -52, -120});
      $s_RD3bZs = $d_zF7h9vyR(new byte[]{-69, 6, -15, -92, 92, 109, 127, -48, 28, -76, 121, -76, -5, -58, -91, -72, -121, 4, -39, 42, -20, 2, 72, 32, 82, 99, -71, 73, -127, 27, -1});
      $s_TYdP8y = $d_zF7h9vyR(new byte[]{119, 64, -127, 56, 124, -64, -80, -78, -91, -108, -75, 43, -40, -116, -20, 43, -89, -112, 113, -27, 76, -112, -32, -115, 1, -92, 101, -5, 33, 92, -36, 116, -21, -6, -54});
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

   // $FF: synthetic method
   private static String $d_zF7h9vyR(byte[] var0) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{67, 120, -29, 52, -98, 55, -74, 117, 42, 2, 53, -25, 49, 72, 109, -42};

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
}
