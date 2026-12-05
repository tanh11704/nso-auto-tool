import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public class U extends Form implements CommandListener {
   public static int bx;
   // $FF: synthetic field
   private static String $s_gTa1rj;
   private TextField l;
   public static boolean aW;
   // $FF: synthetic field
   private static String $s_snWmjg;
   // $FF: synthetic field
   private static String $s_1hXMJJ;
   // $FF: synthetic field
   private static String $s_5kXox0;
   private ChoiceGroup m;
   // $FF: synthetic field
   private static String $s_V2ZpKW;
   // $FF: synthetic field
   private static String $s_VVF9dS;
   private ChoiceGroup n;
   // $FF: synthetic field
   private static String $s_OptVE6;
   // $FF: synthetic field
   private static String $s_yhAJ8v;
   // $FF: synthetic field
   private static String $s_4LeX7e;
   // $FF: synthetic field
   private static String $s_C4EasI;
   // $FF: synthetic field
   private static String $s_bmNj33;
   private static boolean as;
   // $FF: synthetic field
   private static String $s_GV5paz;
   // $FF: synthetic field
   private static String $s_XjaAJC;
   // $FF: synthetic field
   private static int $op_DSd8L5;
   public static int bt;
   // $FF: synthetic field
   private static String $s_HX9yqN;
   private ChoiceGroup l;
   private Command m;
   public static int bv;
   // $FF: synthetic field
   private static String $s_krfGE1;
   public static int bw;
   // $FF: synthetic field
   private static int[] $np_qDFugT;
   public static int bu;
   // $FF: synthetic field
   private static String $s_Ln2FlM;
   // $FF: synthetic field
   private static String $s_dXBX8R;
   private ChoiceGroup i;
   // $FF: synthetic field
   private static String $s_Anvbu7;
   // $FF: synthetic field
   private static String $s_pU5Lta;
   // $FF: synthetic field
   private static String $s_CFXKO6;
   // $FF: synthetic field
   private static String $s_4hmgoo;
   private ChoiceGroup o;
   // $FF: synthetic field
   private static String $s_FLxGMp;
   // $FF: synthetic field
   private static String $s_JqH3Q0;
   // $FF: synthetic field
   private static String $s_srjA1z;

   public U() {
      super($s_VVF9dS);
      String var10004 = $s_Anvbu7;
      int var10005 = $np_qDFugT[0];
      String[] var10006 = new String[$np_qDFugT[1]];
      var10006[$np_qDFugT[2]] = $s_JqH3Q0;
      var10006[$np_qDFugT[0]] = $s_GV5paz;
      this.append(this.i = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_4LeX7e;
      var10005 = $np_qDFugT[0];
      var10006 = new String[$np_qDFugT[3]];
      var10006[$np_qDFugT[2]] = $s_gTa1rj;
      var10006[$np_qDFugT[0]] = $s_FLxGMp;
      var10006[$np_qDFugT[1]] = $s_XjaAJC;
      var10006[$np_qDFugT[4]] = $s_4hmgoo;
      this.append(this.l = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_1hXMJJ;
      var10005 = $np_qDFugT[0];
      var10006 = new String[$np_qDFugT[1]];
      var10006[$np_qDFugT[2]] = $s_HX9yqN;
      var10006[$np_qDFugT[0]] = $s_OptVE6;
      this.append(this.m = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_krfGE1;
      var10005 = $np_qDFugT[0];
      var10006 = new String[$np_qDFugT[1]];
      var10006[$np_qDFugT[2]] = $s_snWmjg;
      var10006[$np_qDFugT[0]] = $s_V2ZpKW;
      this.append(this.n = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_bmNj33;
      var10005 = $np_qDFugT[1];
      var10006 = new String[$np_qDFugT[1]];
      var10006[$np_qDFugT[2]] = $s_pU5Lta;
      var10006[$np_qDFugT[0]] = $s_C4EasI;
      this.append(this.o = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.l = new TextField($s_CFXKO6, String.valueOf(bx), $np_qDFugT[5], $np_qDFugT[1]));
      this.addCommand(this.m = new Command($s_Ln2FlM, $np_qDFugT[3], $np_qDFugT[2]));
      this.addCommand(new Command($s_yhAJ8v, $np_qDFugT[6], $np_qDFugT[2]));
      this.setCommandListener(this);
      this.l.setSelectedIndex(bt, (boolean)$np_qDFugT[0]);
      this.m.setSelectedIndex(bu, (boolean)$np_qDFugT[0]);
      this.n.setSelectedIndex(bv, (boolean)$np_qDFugT[0]);
      this.o.setSelectedIndex($np_qDFugT[2], as);
      this.o.setSelectedIndex($np_qDFugT[0], aW);
      this.i.setSelectedIndex(bw, (boolean)$np_qDFugT[0]);
   }

   static {
      $init_p9PuQS();
      $npi_uLuu3h();
      bx = $np_qDFugT[7];
      aW = (boolean)$np_qDFugT[2];
      as = (boolean)$np_qDFugT[2];
   }

   // $FF: synthetic method
   private static void $init_p9PuQS() {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      $s_VVF9dS = $d_0ynCL35D(new byte[]{-6, -71, -98, 4, -25, -44, 40, 1, -43, 33, 65, -111, -125, 93, -100, 75, -115, -19, 59, 12, -98, -53, -98});
      $s_Anvbu7 = $d_0ynCL35D(new byte[]{-15, -33, -20, 15, -25, -54, -10, 116, -54, -35, -26});
      $s_JqH3Q0 = $d_0ynCL35D(new byte[]{97, -116, 51, -48, -111, -33, -109, 50, 39, 79, 20, -70, -48, 98, 120, -82, -42, -84, 104, 64, 109, 82, 113, -123, -124, -54, -25, -38, -80, -8, 102, -90, -70, -9});
      $s_GV5paz = $d_0ynCL35D(new byte[]{97, -116, 51, -48, -111, -33, -109, 7, -35, 91, 33, 123, 102, 10, -126, 71, 101});
      $s_4LeX7e = $d_0ynCL35D(new byte[]{-4, -84, -128, 8, -112, -63, -109, -60, -89, 102});
      $s_gTa1rj = $d_0ynCL35D(new byte[]{-32, 61, -53, -54, -102, -105, 38, 82, -25, -11, -83, -68});
      $s_FLxGMp = $d_0ynCL35D(new byte[]{97, -116, 45, -70, 116, -105, 38, 82, -25, -11, 78, -42});
      $s_XjaAJC = $d_0ynCL35D(new byte[]{-8, -92, -107, 81, -81, 84, -18, 104, 102, -25, -46, 0, 20, 99, -37, 77, -18, -19, 59, 50, -41, -102, -90, 4, -102, -36, -74});
      $s_4hmgoo = $d_0ynCL35D(new byte[]{97, -116, 45, -70, 116, -105, 38, 82, -25, -11, -111, -78, -41, 98, 120, -67, -53, -84, 98, 64, 109, 80, 119, -68, -17, -47});
      $s_1hXMJJ = $d_0ynCL35D(new byte[]{-4, -84, -128, 8, -112, -63, -109, -61, -89, 103});
      $s_HX9yqN = $d_0ynCL35D(new byte[]{-31, 61, -53, -22, -92, -33, -109, 50, -34, -12, 122, 123, 102, 112, -123, -115, 60});
      $s_OptVE6 = $d_0ynCL35D(new byte[]{97, -116, 51, -48, -111, -33, -109, 10, -34, -8, -111, 123, 102, 12, -37, -3, -49, 115, 110, -58, -41, -101, -124, 43, 77, -52, 53, -46});
      $s_krfGE1 = $d_0ynCL35D(new byte[]{-4, -84, -128, 8, -112, -63, -109, -62, -89, 104});
      $s_snWmjg = $d_0ynCL35D(new byte[]{97, -116, 51, -48, -111, -33, -109, 1, 39, 79, 22, -50, -125, 80, 26, 71, -112, -18, 103});
      $s_V2ZpKW = $d_0ynCL35D(new byte[]{97, -116, 51, -48, -111, -33, -109, 1, -56, -14, 111, -3, -125, -69, -126, -4, -63, -100, 75, -62, -53});
      $s_bmNj33 = $d_0ynCL35D(new byte[]{-4, -84, -128, 8, -112, -63, -109, -63, -89, 105});
      $s_pU5Lta = $d_0ynCL35D(new byte[]{-27, 61, -53, -30, -82, -105, 38, 12, -44, -7, -111, -10, 109, 31, 26, 68, -112, 114, 103, -60, 116});
      $s_C4EasI = $d_0ynCL35D(new byte[]{-27, -93, 51, -47, -111, -105, 95, -81, 22, 91, 18, -12, -54, -113, -104, -23, -42, -84, 112, -39, 22, 93, 70, 118, 75, 33});
      $s_CFXKO6 = $d_0ynCL35D(new byte[]{-16, 61, -54, -68, -25, -37, -10, 92, -44, -6, -111, -14, -41, 80, -113, 33, -56, 116, 101, -127, -97, -116, -124, 43, 85, -60, 65, 41, 59, -122, 42, 23, -52, 2, -121, -65});
      $s_Ln2FlM = $d_0ynCL35D(new byte[]{-7, -38, -36, 4, -119, 63});
      $s_yhAJ8v = $d_0ynCL35D(new byte[]{-15, -92, -97, -78, 102, -53, 5, -69});
      $s_5kXox0 = $d_0ynCL35D(new byte[]{-16, -71, -128, 5, -82, -63, 90, 37, -79, -28, 43});
      $s_srjA1z = $d_0ynCL35D(new byte[]{-7, -38, -36, 4, -25, -38, -10, 117, -33, 33, 53, 43, 64, 41, 76, -3, 29, 120, 100, 98, 87, -111, 11, -123, -119, 118, -11, 36, 58, 27, -1});
      $s_dXBX8R = $d_0ynCL35D(new byte[]{-83, 28, 12, 112, 7, 119, -77, -109, 70, 1, -15, 90, -93, -17, 59, 13, 125, -52, -4, -94, 55, 39, -29, -100, 22, 49, 33, -115, 83, 63, 11, 90, -107, -97});
   }

   // $FF: synthetic method
   private static void $npi_uLuu3h() {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      String var0 = $s_dXBX8R;
      int var1 = var0.length() / 4;
      $np_qDFugT = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qDFugT[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      if (var1 == this.m) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);

         try {
            bt = this.l.getSelectedIndex();
            bu = this.m.getSelectedIndex();
            bv = this.n.getSelectedIndex();
            bx = Integer.parseInt(this.l.getString());
            as = this.o.isSelected($np_qDFugT[2]);
            aW = this.o.isSelected($np_qDFugT[0]);
            bw = this.i.getSelectedIndex();
            var4.writeInt(bt);
            var4.writeInt(bu);
            var4.writeInt(bv);
            var4.writeInt(bx);
            var4.writeBoolean(as);
            var4.writeBoolean(aW);
            var4.writeInt(bw);
            bF.a($s_5kXox0, ((ByteArrayOutputStream)var3).toByteArray());
            var4.flush();
            ((OutputStream)var3).flush();
            B.o($s_srjA1z);
         } catch (Exception var5) {
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   // $FF: synthetic method
   private static String $d_0ynCL35D(byte[] var0) {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-91, -88, -66, 8, 116, 101, 83, -70, 94, -54, -71, 112, -123, -82, -24, 71};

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

   static void bC() {
      if ($op_DSd8L5 != $op_DSd8L5) {
         int var10000 = $op_DSd8L5;
      }

      byte[] var0;
      if ((var0 = bF.a($s_5kXox0)) != null) {
         ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
         DataInputStream var2 = new DataInputStream(var1);

         try {
            bt = var2.readInt();
            bu = var2.readInt();
            bv = var2.readInt();
            bx = var2.readInt();
            as = var2.readBoolean();
            aW = var2.readBoolean();
            bw = var2.readInt();
            var2.close();
            var1.close();
            return;
         } catch (Exception var3) {
         }
      }

   }
}
