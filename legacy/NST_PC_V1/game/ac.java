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

public class ac extends Form implements CommandListener {
   private Command n;
   // $FF: synthetic field
   private static String $s_E8lHOK;
   // $FF: synthetic field
   private static String $s_5bfIIF;
   public static int bM;
   public static int bN;
   // $FF: synthetic field
   private static String $s_1fOS7q;
   // $FF: synthetic field
   private static String $s_i3Vh1J;
   private TextField m;
   private ChoiceGroup s;
   public static boolean aX;
   // $FF: synthetic field
   private static String $s_2h1DGR;
   // $FF: synthetic field
   private static int[] $np_nAOxP4;
   public static int g;
   // $FF: synthetic field
   private static String $s_zf8fzE;
   private TextField k;
   // $FF: synthetic field
   private static String $s_xJg2CR;
   private ChoiceGroup r;
   // $FF: synthetic field
   private static String $s_dVvn2g;
   // $FF: synthetic field
   private static int $op_oW4ndf;
   // $FF: synthetic field
   private static String $s_N7h6Jn;
   // $FF: synthetic field
   private static String $s_IbUxbe;
   // $FF: synthetic field
   private static String $s_aVsil5;
   // $FF: synthetic field
   private static String $s_Rpc7PF;
   // $FF: synthetic field
   private static String $s_agWgkN;
   // $FF: synthetic field
   private static String $s_2RJ1cQ;
   // $FF: synthetic field
   private static String $s_x5JUcH;
   // $FF: synthetic field
   private static String $s_fi9ewP;
   // $FF: synthetic field
   private static String $s_G82mh3;
   public static int bP;
   private TextField p;
   // $FF: synthetic field
   private static String $s_ccDURE;
   // $FF: synthetic field
   private static String $s_ODpTBd;
   public static long ah;
   // $FF: synthetic field
   private static String $s_5pRvkg;
   private static int bQ;
   private TextField o;
   // $FF: synthetic field
   private static String $s_4VNHIB;
   // $FF: synthetic field
   private static String $s_Mg2Tou;
   // $FF: synthetic field
   private static String $s_Zcikjt;
   private TextField l;
   private TextField n;
   public static int bO;
   // $FF: synthetic field
   private static String $s_wRM9qh;

   public ac() {
      super($s_ccDURE);
      String var10004 = $s_G82mh3;
      int var10005 = $np_nAOxP4[1];
      String[] var10006 = new String[$np_nAOxP4[3]];
      var10006[$np_nAOxP4[0]] = $s_N7h6Jn;
      var10006[$np_nAOxP4[1]] = $s_dVvn2g;
      var10006[$np_nAOxP4[4]] = $s_zf8fzE;
      var10006[$np_nAOxP4[2]] = $s_Mg2Tou;
      this.append(this.r = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_fi9ewP;
      var10005 = $np_nAOxP4[1];
      var10006 = new String[$np_nAOxP4[4]];
      var10006[$np_nAOxP4[0]] = $s_agWgkN;
      var10006[$np_nAOxP4[1]] = $s_Mg2Tou;
      this.append(this.s = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.k = new TextField($s_i3Vh1J, String.valueOf(bM), $np_nAOxP4[5], $np_nAOxP4[4]));
      this.append(this.l = new TextField($s_x5JUcH, String.valueOf(bN), $np_nAOxP4[5], $np_nAOxP4[4]));
      this.append(this.m = new TextField($s_aVsil5, String.valueOf(bO), $np_nAOxP4[5], $np_nAOxP4[4]));
      this.append(this.n = new TextField($s_wRM9qh, String.valueOf(g), $np_nAOxP4[5], $np_nAOxP4[4]));
      this.append(this.o = new TextField($s_Rpc7PF, String.valueOf(bP), $np_nAOxP4[5], $np_nAOxP4[4]));
      this.append(this.p = new TextField($s_Zcikjt, String.valueOf(ah), $np_nAOxP4[5], $np_nAOxP4[4]));
      this.append($s_2RJ1cQ);
      this.addCommand(this.n = new Command($s_5bfIIF, $np_nAOxP4[3], $np_nAOxP4[0]));
      this.addCommand(new Command($s_E8lHOK, $np_nAOxP4[6], $np_nAOxP4[0]));
      this.setCommandListener(this);
      this.r.setSelectedIndex(bQ, (boolean)$np_nAOxP4[1]);
      this.s.setSelectedIndex(aX ? $np_nAOxP4[0] : $np_nAOxP4[1], (boolean)$np_nAOxP4[1]);
   }

   static {
      $init_Zp6bvY();
      $npi_bIL1vJ();
      bM = $np_nAOxP4[8];
      bN = $np_nAOxP4[9];
      bO = $np_nAOxP4[4];
      g = $np_nAOxP4[10];
      bP = $np_nAOxP4[11];
      ah = 80L;
      aX = S();
      bQ = p();
   }

   // $FF: synthetic method
   private static void $init_Zp6bvY() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      $s_2h1DGR = $d_iumws5DY(new byte[]{-113, -10, -116, -50, 67, 70, -73, 71});
      $s_ODpTBd = $d_iumws5DY(new byte[]{-90, -50, -70, -61, 33, 84, -111, 3, 127, 105, 30, 55, -116, 41});
      $s_ccDURE = $d_iumws5DY(new byte[]{-85, -28, -73, -37, -4, 73, -100, -88, -15, 36, 23, 108, -1, 87, -68, -90, -122, 35, 64, 30, 117, -120, 28, 97, 15, 65, -52});
      $s_G82mh3 = $d_iumws5DY(new byte[]{-85, -28, -73, -37, -4, 73, -100, 24, 60});
      $s_N7h6Jn = $d_iumws5DY(new byte[]{-76, 96, 99, -125, 72, 25, -9, -43, -116, 5, 92, 63, -65, -25});
      $s_dVvn2g = $d_iumws5DY(new byte[]{-76, -14, -83, 54, 63, 81, 102, 69, 15, -70, 50, 17, 34, 86});
      $s_zf8fzE = $d_iumws5DY(new byte[]{-76, -14, -83, 54, -104, 104, 68, 47, 94, 98, -62, 28, -33, 44, 125});
      $s_Mg2Tou = $d_iumws5DY(new byte[]{-94, 96, 99, -123, 72, -51, -78});
      $s_fi9ewP = $d_iumws5DY(new byte[]{-82, -24, 58, -111, 91, 79, 39, -4, 84, 5, -82, 62, -13, 28, -90, -89, 88, -15, 94, 22, 118, -26});
      $s_agWgkN = $d_iumws5DY(new byte[]{-76, 96, 99, -125, 72, 38, 98});
      $s_i3Vh1J = $d_iumws5DY(new byte[]{-83, -23, -82, 54, 63, 81, 102, 69, 15, -70, 18, 49, -118, 12, 59});
      $s_x5JUcH = $d_iumws5DY(new byte[]{-83, -23, -82, 54, -104, 104, 68, 47, 94, 98, -62, 60, -1, 28, 109, -78});
      $s_aVsil5 = $d_iumws5DY(new byte[]{-81, -59, -7, -61, 61, 73, 39, -40, 121, -119, -28});
      $s_wRM9qh = $d_iumws5DY(new byte[]{-94, 96, 100, -93, 61, 25, 123, 31, -45, 29, 75, 108, -62, 3, 76});
      $s_Rpc7PF = $d_iumws5DY(new byte[]{-94, 96, 100, -93, 61, 25, 123, 31, -45, 29, 75, 108, -63, 3, 77});
      $s_Zcikjt = $d_iumws5DY(new byte[]{-76, -32, -88, 54, 66, 81, -98, 77, 26, 87, -62, 119, -118, -96, -70, -51, 26, -15, 89, 17, 6, 82});
      $s_2RJ1cQ = $d_iumws5DY(new byte[]{-86, 75, 105, -37, -4, -70, 66, -58, -116, 123, 31, 108, -26, -33, 105, -33, -122, 37, 65, 39, 101, 73, -37, 31, -71, 127, -45, -68, -90, 95, 3, -123, 127, -127, 28, -105, 119, 54, 70, 8, 66, 3, 29, 82, 92, -75, 18, 3, 69, -35, 39, 126, 108, -73, -76, -72, -19, 42, 30, 74, -60, 92, -93, 37, -99, -90, -71, -127, 4, -112, -25, 46, 19, -36, 23, 120, -54, -20, -7, 33, 17});
      $s_5bfIIF = $d_iumws5DY(new byte[]{-86, 75, 105, -37, -119, 63});
      $s_E8lHOK = $d_iumws5DY(new byte[]{-94, -23, -88, 105, 125, 69, 5, -69});
      $s_xJg2CR = $d_iumws5DY(new byte[]{-91, -28, -83, -38, 69, 79, -104, -40, 121, 123, 23, -111, -105});
      $s_1fOS7q = $d_iumws5DY(new byte[]{-90, -23, -88, -60, 59, 73, -100, -17, 95, -84, -73});
      $s_4VNHIB = $d_iumws5DY(new byte[]{-76, 96, 99, -125, 72, 25, -104, -9, -45, 29, 81, 108, -2, -94, -14, -104, -27, 113, 9, 22, 119, 73, 20, 94, 15, -110, 1});
      $s_5pRvkg = $d_iumws5DY(new byte[]{-94, 96, 99, -123, 72, 25, -104, -9, -45, 29, 81, 108, -2, -94, -14, -104, -27, 113, 9, 22, 119, 73, 20, 94, 15, 113, 81});
      $s_IbUxbe = $d_iumws5DY(new byte[]{118, 1, -39, 86, -36, -7, 7, -113, -84, -38, -30, 73, 106, 60, -46, 10, -90, -47, 41, -8, -20, -87, 87, -25, -4, -22, 50, -123, -89, 45, 33, -127, -107, -30, -68, 117, 60, 89, -89, 60, -52, -70, 66, -59, -54, -36, 50, 10, 6, 113, 73, -39, -28, 109, 60});
   }

   // $FF: synthetic method
   private static void $npi_bIL1vJ() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      String var0 = $s_IbUxbe;
      int var1 = var0.length() / 4;
      $np_nAOxP4 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_nAOxP4[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_iumws5DY(byte[] var0) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{72, -62, 1, 62, -40, 100, -36, 11, 79, -82, -50, -117, -3, -107, 0, 48};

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

   private static boolean S() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      byte[] var0;
      return (boolean)((var0 = bG.a($s_2h1DGR)) != null && var0[$np_nAOxP4[0]] != $np_nAOxP4[1] ? $np_nAOxP4[0] : $np_nAOxP4[1]);
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      if (var1 == this.n) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);

         try {
            bM = Integer.parseInt(this.k.getString());
            bN = Integer.parseInt(this.l.getString());
            bO = Integer.parseInt(this.m.getString());
            g = Integer.parseInt(this.n.getString());
            bP = Integer.parseInt(this.o.getString());
            ah = Long.parseLong(this.p.getString());
            aX = (boolean)(this.s.getSelectedIndex() == 0 ? $np_nAOxP4[1] : $np_nAOxP4[0]);
            bG.c($s_2h1DGR, aX ? $np_nAOxP4[1] : $np_nAOxP4[7]);
            var4.writeInt(bM);
            var4.writeInt(bN);
            var4.writeInt(bO);
            var4.writeInt(g);
            var4.writeInt(bP);
            var4.writeLong(ah);
            bG.a($s_xJg2CR, ((ByteArrayOutputStream)var3).toByteArray());
            var4.flush();
            ((OutputStream)var3).flush();
            bQ = this.r.getSelectedIndex();
            bG.c($s_ODpTBd, bQ);
            switch (bQ) {
               case 0:
                  B.am = (boolean)$np_nAOxP4[1];
                  bG.c($s_1fOS7q, $np_nAOxP4[1]);
                  B.m($s_4VNHIB);
                  break;
               case 1:
                  B.aD();
                  break;
               case 2:
                  B.aE();
                  break;
               default:
                  B.am = (boolean)$np_nAOxP4[0];
                  bG.c($s_1fOS7q, $np_nAOxP4[7]);
                  B.aF();
                  B.m($s_5pRvkg);
            }
         } catch (Exception var5) {
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   static void bI() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      byte[] var0;
      if ((var0 = bG.a($s_xJg2CR)) != null) {
         ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
         DataInputStream var2 = new DataInputStream(var1);

         try {
            bM = var2.readInt();
            bN = var2.readInt();
            bO = var2.readInt();
            g = var2.readInt();
            bP = var2.readInt();
            ah = var2.readLong();
            var2.close();
            var1.close();
            return;
         } catch (Exception var3) {
         }
      }

   }

   private static int p() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      int var0;
      return (var0 = bG.f($s_ODpTBd)) >= 0 && var0 <= $np_nAOxP4[2] ? var0 : $np_nAOxP4[2];
   }
}
