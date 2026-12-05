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

public class ab extends Form implements CommandListener {
   private TextField l;
   // $FF: synthetic field
   private static String $s_KQQwzt;
   // $FF: synthetic field
   private static String $s_dSm4Gs;
   // $FF: synthetic field
   private static String $s_G12ZGo;
   // $FF: synthetic field
   private static String $s_oLc2D2;
   public static long ai;
   private TextField i;
   private ChoiceGroup s;
   // $FF: synthetic field
   private static String $s_A0Eyre;
   public static int bM;
   private static int bQ;
   public static int g;
   private Command m;
   // $FF: synthetic field
   private static String $s_8rmrU3;
   // $FF: synthetic field
   private static String $s_YOAh9u;
   // $FF: synthetic field
   private static String $s_xV2nq6;
   // $FF: synthetic field
   private static int $op_Lx55kI;
   private TextField m;
   // $FF: synthetic field
   private static String $s_yzfuWC;
   // $FF: synthetic field
   private static String $s_Jv0t45;
   // $FF: synthetic field
   private static String $s_zolVnP;
   // $FF: synthetic field
   private static String $s_zLwY2J;
   private ChoiceGroup r;
   // $FF: synthetic field
   private static String $s_BidUjS;
   public static int bP;
   // $FF: synthetic field
   private static String $s_iVda5X;
   private TextField j;
   // $FF: synthetic field
   private static String $s_ZXYNuO;
   public static int bN;
   // $FF: synthetic field
   private static String $s_AHmPg5;
   // $FF: synthetic field
   private static String $s_snMsAj;
   // $FF: synthetic field
   private static int[] $np_P911rw;
   // $FF: synthetic field
   private static String $s_BI5kqp;
   // $FF: synthetic field
   private static String $s_BWsI8K;
   private TextField n;
   // $FF: synthetic field
   private static String $s_iJmChp;
   // $FF: synthetic field
   private static String $s_BjHDA5;
   // $FF: synthetic field
   private static String $s_3Uqeb2;
   public static int bO;
   private TextField k;
   // $FF: synthetic field
   private static String $s_fg7251;
   public static boolean aZ;
   // $FF: synthetic field
   private static String $s_wjTxeq;

   public ab() {
      super($s_wjTxeq);
      String var10004 = $s_G12ZGo;
      int var10005 = $np_P911rw[1];
      String[] var10006 = new String[$np_P911rw[3]];
      var10006[$np_P911rw[0]] = $s_BI5kqp;
      var10006[$np_P911rw[1]] = $s_AHmPg5;
      var10006[$np_P911rw[4]] = $s_A0Eyre;
      var10006[$np_P911rw[2]] = $s_BWsI8K;
      this.append(this.r = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_Jv0t45;
      var10005 = $np_P911rw[1];
      var10006 = new String[$np_P911rw[4]];
      var10006[$np_P911rw[0]] = $s_oLc2D2;
      var10006[$np_P911rw[1]] = $s_BWsI8K;
      this.append(this.s = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.i = new TextField($s_iJmChp, String.valueOf(bM), $np_P911rw[5], $np_P911rw[4]));
      this.append(this.j = new TextField($s_BjHDA5, String.valueOf(bN), $np_P911rw[5], $np_P911rw[4]));
      this.append(this.k = new TextField($s_iVda5X, String.valueOf(bO), $np_P911rw[5], $np_P911rw[4]));
      this.append(this.l = new TextField($s_8rmrU3, String.valueOf(g), $np_P911rw[5], $np_P911rw[4]));
      this.append(this.m = new TextField($s_xV2nq6, String.valueOf(bP), $np_P911rw[5], $np_P911rw[4]));
      this.append(this.n = new TextField($s_fg7251, String.valueOf(ai), $np_P911rw[5], $np_P911rw[4]));
      this.append($s_YOAh9u);
      this.addCommand(this.m = new Command($s_KQQwzt, $np_P911rw[3], $np_P911rw[0]));
      this.addCommand(new Command($s_yzfuWC, $np_P911rw[6], $np_P911rw[0]));
      this.setCommandListener(this);
      this.r.setSelectedIndex(bQ, (boolean)$np_P911rw[1]);
      this.s.setSelectedIndex(aZ ? $np_P911rw[0] : $np_P911rw[1], (boolean)$np_P911rw[1]);
   }

   static {
      $init_q2yALC();
      $npi_mIzSk8();
      bM = $np_P911rw[8];
      bN = $np_P911rw[9];
      bO = $np_P911rw[4];
      g = $np_P911rw[10];
      bP = $np_P911rw[11];
      ai = 80L;
      aZ = T();
      bQ = t();
   }

   private static boolean T() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      byte[] var0;
      return (boolean)((var0 = bF.a($s_ZXYNuO)) != null && var0[$np_P911rw[0]] != $np_P911rw[1] ? $np_P911rw[0] : $np_P911rw[1]);
   }

   // $FF: synthetic method
   private static String $d_07c2UyBL(byte[] var0) {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-126, 59, -76, 17, 108, -10, -99, 118, -101, -117, 1, 17, -2, -68, -35, -46};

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
   private static void $npi_mIzSk8() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      String var0 = $s_3Uqeb2;
      int var1 = var0.length() / 4;
      $np_P911rw = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_P911rw[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   static void bH() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      byte[] var0;
      if ((var0 = bF.a($s_zLwY2J)) != null) {
         ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
         DataInputStream var2 = new DataInputStream(var1);

         try {
            bM = var2.readInt();
            bN = var2.readInt();
            bO = var2.readInt();
            g = var2.readInt();
            bP = var2.readInt();
            ai = var2.readLong();
            var2.close();
            var1.close();
            return;
         } catch (Exception var3) {
         }
      }

   }

   private static int t() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      int var0;
      return (var0 = bF.e($s_zolVnP)) >= 0 && var0 <= $np_P911rw[2] ? var0 : $np_P911rw[2];
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      if (var1 == this.m) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);

         try {
            bM = Integer.parseInt(this.i.getString());
            bN = Integer.parseInt(this.j.getString());
            bO = Integer.parseInt(this.k.getString());
            g = Integer.parseInt(this.l.getString());
            bP = Integer.parseInt(this.m.getString());
            ai = Long.parseLong(this.n.getString());
            aZ = (boolean)(this.s.getSelectedIndex() == 0 ? $np_P911rw[1] : $np_P911rw[0]);
            bF.b($s_ZXYNuO, aZ ? $np_P911rw[1] : $np_P911rw[7]);
            var4.writeInt(bM);
            var4.writeInt(bN);
            var4.writeInt(bO);
            var4.writeInt(g);
            var4.writeInt(bP);
            var4.writeLong(ai);
            bF.a($s_zLwY2J, ((ByteArrayOutputStream)var3).toByteArray());
            var4.flush();
            ((OutputStream)var3).flush();
            bQ = this.r.getSelectedIndex();
            bF.b($s_zolVnP, bQ);
            switch (bQ) {
               case 0:
                  B.ao = (boolean)$np_P911rw[1];
                  bF.b($s_snMsAj, $np_P911rw[1]);
                  B.o($s_BidUjS);
                  break;
               case 1:
                  B.aE();
                  break;
               case 2:
                  B.aF();
                  break;
               default:
                  B.ao = (boolean)$np_P911rw[0];
                  bF.b($s_snMsAj, $np_P911rw[7]);
                  B.aG();
                  B.o($s_dSm4Gs);
            }
         } catch (Exception var5) {
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   // $FF: synthetic method
   private static void $init_q2yALC() {
      if ($op_Lx55kI != $op_Lx55kI) {
         int var10000 = $op_Lx55kI;
      }

      $s_ZXYNuO = $d_07c2UyBL(new byte[]{-6, -94, 38, -59, 61, -79, -73, 71});
      $s_zolVnP = $d_07c2UyBL(new byte[]{-61, -118, 52, -62, 95, -121, -7, -36, -111, 59, 108, 123, -116, 41});
      $s_wjTxeq = $d_07c2UyBL(new byte[]{-34, -84, 3, 58, 106, -70, -6, -95, 39, -20, 103, 60, -125, 81, 11, 7, 99, 117, -54, 21, 3, 91, -6, -70, 33, 65, -52});
      $s_G12ZGo = $d_07c2UyBL(new byte[]{-34, -84, 3, 58, 106, -70, -6, 24, 60});
      $s_BI5kqp = $d_07c2UyBL(new byte[]{-43, 16, 79, 2, 6, -54, 31, -10, -62, -113, -86, 115, -65, -25});
      $s_AHmPg5 = $d_07c2UyBL(new byte[]{-43, -90, 9, -115, 41, -126, -116, 6, 65, 106, 88, 81, 34, 86});
      $s_A0Eyre = $d_07c2UyBL(new byte[]{-43, -90, 9, -115, -42, 91, -110, 32, 112, 50, 40, 108, -93, 44, 125});
      $s_BWsI8K = $d_07c2UyBL(new byte[]{-57, 16, 79, 124, 6, -51, -78});
      $s_Jv0t45 = $d_07c2UyBL(new byte[]{-37, -88, -76, 112, 21, -72, 79, -35, 122, -113, -68, 114, -113, -88, 17, 6, 49, -121, -8, -19, 118, -26});
      $s_oLc2D2 = $d_07c2UyBL(new byte[]{-43, 16, 79, 2, 6, 38, 98});
      $s_iJmChp = $d_07c2UyBL(new byte[]{-36, -81, 8, -115, 41, -126, -116, 6, 65, 106, 120, 113, -12, 12, 59});
      $s_BjHDA5 = $d_07c2UyBL(new byte[]{-36, -81, 8, -115, -42, 91, -110, 32, 112, 50, 40, -116, -125, -88, 109, -78});
      $s_iVda5X = $d_07c2UyBL(new byte[]{-38, 115, -11, -62, 43, -70, 79, -15, -97, -119, -28});
      $s_8rmrU3 = $d_07c2UyBL(new byte[]{-57, 16, 78, 34, 43, -54, -109, 48, 5, -121, -109, 60, -68, 3, 76});
      $s_xV2nq6 = $d_07c2UyBL(new byte[]{-57, 16, 78, 34, 43, -54, -109, 48, 5, -121, -109, 60, -67, 3, 77});
      $s_fg7251 = $d_07c2UyBL(new byte[]{-43, -112, 2, -115, 60, -126, -12, 14, 60, -63, 40, 59, -12, 68, 5, -88, -17, -121, -11, 16, 6, 82});
      $s_YOAh9u = $d_07c2UyBL(new byte[]{-33, 13, 69, 58, 106, 101, -88, -121, -62, 45, 111, 60, -104, -23, -40, -66, 99, 115, -51, 30, 51, -102, -77, 16, 127, -23, -69, -20, -40, -23, -50, -32, -86, -9, -106, -82, 33, -31, -84, 1, 20, 85, 109, 22, 38, -73, 93, -94, 36, -101, -109, 117, -6, 64, 98, -79, -61, -6, 12, -2, -66, -88, 110, 64, 76, -46, -75, -128, 114, 67, -113, 47, -59, 68, -25, -56, -76, 24, 72, 33, 17});
      $s_KQQwzt = $d_07c2UyBL(new byte[]{-33, 13, 69, 58, -119, 63});
      $s_yzfuWC = $d_07c2UyBL(new byte[]{-57, -81, 2, 104, -21, -74, 5, -69});
      $s_zLwY2J = $d_07c2UyBL(new byte[]{-60, -84, 9, 57, 51, -72, -10, -15, -97, 45, 103, -111, -105});
      $s_snMsAj = $d_07c2UyBL(new byte[]{-61, -81, 2, -61, 53, -70, -6, -32, 113, -84, -73});
      $s_BidUjS = $d_07c2UyBL(new byte[]{-43, 16, 79, 2, 6, -54, -10, -24, 5, -121, -71, 60, -128, 70, -67, 117, -124, 7, 5, -19, 1, -102, -62, 95, 33, -110, 1});
      $s_dSm4Gs = $d_07c2UyBL(new byte[]{-57, 16, 79, 124, 6, -54, -10, -24, 5, -121, -71, 60, -128, 70, -67, 117, -124, 7, 5, -19, 1, -102, -62, 95, 33, 113, 81});
      $s_3Uqeb2 = $d_07c2UyBL(new byte[]{-109, 55, -107, -83, -118, 42, 111, 64, -30, 74, 8, 25, 20, -56, -99, -21, 67, -25, 101, 127, -70, 122, 63, 56, -78, 122, -40, -59, -37, -33, -48, -4, -12, 86, -10, -116, 106, -118, -49, 29, -126, 42, -88, -123, -76, 40, 125, -85, -29, 71, 5, -40, 114, 109, 60});
   }
}
