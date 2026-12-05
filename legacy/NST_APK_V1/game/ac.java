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
   // $FF: synthetic field
   private static String $s_1fOS7q;
   // $FF: synthetic field
   private static String $s_xJg2CR;
   private Command n;
   // $FF: synthetic field
   private static String $s_fi9ewP;
   public static int g;
   public static int bN;
   // $FF: synthetic field
   private static String $s_aVsil5;
   public static int bP;
   // $FF: synthetic field
   private static int $op_oW4ndf;
   // $FF: synthetic field
   private static String $s_2h1DGR;
   // $FF: synthetic field
   private static String $s_agWgkN;
   // $FF: synthetic field
   private static String $s_x5JUcH;
   private TextField n;
   public static boolean aX;
   private TextField p;
   // $FF: synthetic field
   private static String $s_E8lHOK;
   // $FF: synthetic field
   private static String $s_ccDURE;
   private TextField o;
   // $FF: synthetic field
   private static String $s_G82mh3;
   // $FF: synthetic field
   private static String $s_ODpTBd;
   // $FF: synthetic field
   private static String $s_Zcikjt;
   // $FF: synthetic field
   private static String $s_4VNHIB;
   // $FF: synthetic field
   private static String $s_5pRvkg;
   private static int bQ;
   // $FF: synthetic field
   private static String $s_zf8fzE;
   // $FF: synthetic field
   private static String $s_2RJ1cQ;
   // $FF: synthetic field
   private static String $s_IbUxbe;
   // $FF: synthetic field
   private static String $s_Rpc7PF;
   private TextField k;
   // $FF: synthetic field
   private static String $s_Mg2Tou;
   public static int bO;
   // $FF: synthetic field
   private static String $s_5bfIIF;
   private ChoiceGroup s;
   private ChoiceGroup r;
   private TextField l;
   // $FF: synthetic field
   private static int[] $np_nAOxP4;
   private TextField m;
   // $FF: synthetic field
   private static String $s_wRM9qh;
   public static int bM;
   // $FF: synthetic field
   private static String $s_dVvn2g;
   // $FF: synthetic field
   private static String $s_i3Vh1J;
   public static long ah;
   // $FF: synthetic field
   private static String $s_N7h6Jn;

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

   private static boolean S() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      byte[] var0;
      return (boolean)((var0 = bG.a($s_2h1DGR)) != null && var0[$np_nAOxP4[0]] != $np_nAOxP4[1] ? $np_nAOxP4[0] : $np_nAOxP4[1]);
   }

   // $FF: synthetic method
   private static String $d_iumws5DY(byte[] var0) {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{43, 53, 57, 76, 126, 28, -35, 110, -108, 117, -88, 84, -39, 59, 8, -11};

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

   private static int p() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      int var0;
      return (var0 = bG.f($s_ODpTBd)) >= 0 && var0 <= $np_nAOxP4[2] ? var0 : $np_nAOxP4[2];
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

   // $FF: synthetic method
   private static void $init_Zp6bvY() {
      if ($op_oW4ndf != $op_oW4ndf) {
         int var10000 = $op_oW4ndf;
      }

      $s_2h1DGR = $d_iumws5DY(new byte[]{-40, 13, -93, 7, 44, 15, -73, 71});
      $s_ODpTBd = $d_iumws5DY(new byte[]{55, 37, -75, 10, 10, 29, 62, -58, -35, -88, -5, 29, -116, 41});
      $s_ccDURE = $d_iumws5DY(new byte[]{52, 63, -120, 114, 95, 16, 61, -85, 107, 91, -30, -48, -74, 5, -36, 71, -41, -42, 127, -41, 22, 49, -67, -96, 109, 65, -52});
      $s_G82mh3 = $d_iumws5DY(new byte[]{52, 63, -120, 114, 95, 16, 61, 24, 60});
      $s_N7h6Jn = $d_iumws5DY(new byte[]{33, -77, -36, 74, 51, -96, 88, -100, -120, 116, -67, 101, -65, -25});
      $s_dVvn2g = $d_iumws5DY(new byte[]{33, 1, -126, -33, 32, 24, -53, 12, 13, -39, 15, 59, 34, 86});
      $s_zf8fzE = $d_iumws5DY(new byte[]{33, 1, -126, -33, -125, 49, -43, 42, 62, -111, 63, 0, -42, 44, 125});
      $s_Mg2Tou = $d_iumws5DY(new byte[]{51, -77, -36, 72, 51, -51, -78});
      $s_fi9ewP = $d_iumws5DY(new byte[]{63, 59, 53, -76, -60, 22, -120, -57, -64, 116, -85, 102, -78, -6, -42, 68, 5, 32, 113, -33, 118, -26});
      $s_agWgkN = $d_iumws5DY(new byte[]{33, -77, -36, 74, 51, 38, 98});
      $s_i3Vh1J = $d_iumws5DY(new byte[]{58, 56, -127, -33, 32, 24, -53, 12, 13, -39, -17, 27, 11, 12, 59});
      $s_x5JUcH = $d_iumws5DY(new byte[]{58, 56, -127, -33, -125, 49, -43, 42, 62, -111, 63, 96, -74, -6, 109, -78});
      $s_aVsil5 = $d_iumws5DY(new byte[]{56, -36, 118, 10, 30, 16, -120, -101, -29, -119, -28});
      $s_wRM9qh = $d_iumws5DY(new byte[]{51, -77, -37, 106, 30, -96, -44, -38, 73, 124, -74, -48, -61, 3, 76});
      $s_Rpc7PF = $d_iumws5DY(new byte[]{51, -77, -37, 106, 30, -96, -44, -38, 73, 124, -74, -48, -64, 3, 77});
      $s_Zcikjt = $d_iumws5DY(new byte[]{33, 51, -121, -33, 45, 24, 51, 20, 2, -90, 63, -35, 11, 14, -38, -94, 75, 32, 118, -44, 6, 82});
      $s_2RJ1cQ = $d_iumws5DY(new byte[]{59, 94, -58, 114, 95, 67, -17, -115, -120, -102, -6, -48, -65, -67, 105, -68, -41, -36, 126, -50, 6, -16, 116, 26, 35, 126, 46, 0, -97, -67, 115, -6, 40, 80, 19, 126, 24, -1, -21, 11, 90, -14, 60, -6, 21, -29, 98, -40, -46, 52, 24, -73, -49, -2, 37, -69, -113, 73, -101, 18, -3, -6, -45, 90, -54, 125, 54, 68, 103, -39, 72, 53, -119, -93, -30, 44, 75, 74, -103, 33, 17});
      $s_5bfIIF = $d_iumws5DY(new byte[]{59, 94, -58, 114, -119, 63});
      $s_E8lHOK = $d_iumws5DY(new byte[]{51, 56, -121, -68, -34, 12, 5, -69});
      $s_xJg2CR = $d_iumws5DY(new byte[]{50, 63, -126, 115, 38, 22, 49, -101, -29, -102, -30, -111, -105});
      $s_1fOS7q = $d_iumws5DY(new byte[]{55, 56, -121, 9, 36, 16, 61, -22, 61, -84, -73});
      $s_4VNHIB = $d_iumws5DY(new byte[]{33, -77, -36, 74, 51, -96, 49, -14, 73, 124, -96, -48, -73, 16, -126, 113, 114, -96, -122, -33, 24, -16, -123, 69, 109, -110, 1});
      $s_5pRvkg = $d_iumws5DY(new byte[]{51, -77, -36, 72, 51, -96, 49, -14, 73, 124, -96, -48, -73, 16, -126, 113, 114, -96, -122, -33, 24, -16, -123, 69, 109, 113, 81});
      $s_IbUxbe = $d_iumws5DY(new byte[]{103, -112, 22, -1, -65, -128, -88, 74, -88, 57, 95, -13, 43, -102, -94, -29, -73, 64, -26, 45, -113, -48, -8, 34, -8, 9, -113, 47, -98, -117, 81, -2, 2, -15, 115, 88, 95, 32, 8, 7, -56, 89, -1, 111, -117, 122, 66, -29, 23, -32, -122, 12, 71, 109, 60});
   }
}
