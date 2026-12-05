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

public class W extends Form implements CommandListener {
   private static boolean aq;
   // $FF: synthetic field
   private static String $s_6RxBqE;
   // $FF: synthetic field
   private static String $s_pGy0HG;
   // $FF: synthetic field
   private static String $s_u8Lfs7;
   // $FF: synthetic field
   private static String $s_nqNxVX;
   // $FF: synthetic field
   private static String $s_maBc5q;
   private ChoiceGroup i;
   // $FF: synthetic field
   private static String $s_jZ7aWo;
   // $FF: synthetic field
   private static int $op_MNnxBZ;
   // $FF: synthetic field
   private static String $s_hr4HBj;
   // $FF: synthetic field
   private static String $s_mrMDdE;
   // $FF: synthetic field
   private static String $s_sAK4wF;
   // $FF: synthetic field
   private static String $s_tDT4GT;
   private ChoiceGroup n;
   public static int bz;
   private Command n;
   // $FF: synthetic field
   private static String $s_AzIBem;
   public static int bv;
   // $FF: synthetic field
   private static String $s_b534pV;
   public static int by;
   // $FF: synthetic field
   private static int[] $np_kT3bh7;
   // $FF: synthetic field
   private static String $s_8xCQ8Y;
   // $FF: synthetic field
   private static String $s_mCO9up;
   // $FF: synthetic field
   private static String $s_YVsS5E;
   private ChoiceGroup o;
   // $FF: synthetic field
   private static String $s_fgvi8U;
   // $FF: synthetic field
   private static String $s_B5O3yU;
   // $FF: synthetic field
   private static String $s_aHlhX7;
   private TextField n;
   // $FF: synthetic field
   private static String $s_o1meo4;
   private ChoiceGroup m;
   // $FF: synthetic field
   private static String $s_9orcSu;
   public static boolean aV;
   // $FF: synthetic field
   private static String $s_qIFDT7;
   public static int bw;
   public static int bx;
   // $FF: synthetic field
   private static String $s_sZLx7l;
   // $FF: synthetic field
   private static String $s_ix9lqB;
   // $FF: synthetic field
   private static String $s_Vj2DKM;
   private ChoiceGroup l;

   public W() {
      super($s_YVsS5E);
      String var10004 = $s_mrMDdE;
      int var10005 = $np_kT3bh7[0];
      String[] var10006 = new String[$np_kT3bh7[1]];
      var10006[$np_kT3bh7[2]] = $s_pGy0HG;
      var10006[$np_kT3bh7[0]] = $s_sAK4wF;
      this.append(this.i = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_maBc5q;
      var10005 = $np_kT3bh7[0];
      var10006 = new String[$np_kT3bh7[3]];
      var10006[$np_kT3bh7[2]] = $s_ix9lqB;
      var10006[$np_kT3bh7[0]] = $s_AzIBem;
      var10006[$np_kT3bh7[1]] = $s_6RxBqE;
      var10006[$np_kT3bh7[4]] = $s_u8Lfs7;
      this.append(this.l = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_hr4HBj;
      var10005 = $np_kT3bh7[0];
      var10006 = new String[$np_kT3bh7[1]];
      var10006[$np_kT3bh7[2]] = $s_B5O3yU;
      var10006[$np_kT3bh7[0]] = $s_tDT4GT;
      this.append(this.m = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_jZ7aWo;
      var10005 = $np_kT3bh7[0];
      var10006 = new String[$np_kT3bh7[1]];
      var10006[$np_kT3bh7[2]] = $s_sZLx7l;
      var10006[$np_kT3bh7[0]] = $s_9orcSu;
      this.append(this.n = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      var10004 = $s_8xCQ8Y;
      var10005 = $np_kT3bh7[1];
      var10006 = new String[$np_kT3bh7[1]];
      var10006[$np_kT3bh7[2]] = $s_Vj2DKM;
      var10006[$np_kT3bh7[0]] = $s_fgvi8U;
      this.append(this.o = new ChoiceGroup(var10004, var10005, var10006, (Image[])null));
      this.append(this.n = new TextField($s_qIFDT7, String.valueOf(bz), $np_kT3bh7[5], $np_kT3bh7[1]));
      this.addCommand(this.n = new Command($s_o1meo4, $np_kT3bh7[3], $np_kT3bh7[2]));
      this.addCommand(new Command($s_b534pV, $np_kT3bh7[6], $np_kT3bh7[2]));
      this.setCommandListener(this);
      this.l.setSelectedIndex(bv, (boolean)$np_kT3bh7[0]);
      this.m.setSelectedIndex(bw, (boolean)$np_kT3bh7[0]);
      this.n.setSelectedIndex(bx, (boolean)$np_kT3bh7[0]);
      this.o.setSelectedIndex($np_kT3bh7[2], aq);
      this.o.setSelectedIndex($np_kT3bh7[0], aV);
      this.i.setSelectedIndex(by, (boolean)$np_kT3bh7[0]);
   }

   static {
      $init_wTOP9A();
      $npi_DbedDS();
      bz = $np_kT3bh7[7];
      aV = (boolean)$np_kT3bh7[2];
      aq = (boolean)$np_kT3bh7[2];
   }

   // $FF: synthetic method
   private static String $d_E88N8bfg(byte[] var0) {
      if ($op_MNnxBZ != $op_MNnxBZ) {
         int var10000 = $op_MNnxBZ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-106, 85, -36, 45, 56, -122, 99, 67, -64, 4, -116, 71, 71, -99, 25, 112};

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
   private static void $npi_DbedDS() {
      if ($op_MNnxBZ != $op_MNnxBZ) {
         int var10000 = $op_MNnxBZ;
      }

      String var0 = $s_aHlhX7;
      int var1 = var0.length() / 4;
      $np_kT3bh7 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_kT3bh7[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_wTOP9A() {
      if ($op_MNnxBZ != $op_MNnxBZ) {
         int var10000 = $op_MNnxBZ;
      }

      $s_YVsS5E = $d_E88N8bfg(new byte[]{-50, 59, 5, 69, 28, -59, 11, -44, 0, -115, 90, -117, -72, -69, -80, -78, -69, 103, 40, -3, -43, -53, -98});
      $s_mrMDdE = $d_E88N8bfg(new byte[]{-57, -103, 51, 124, 28, -37, -11, -121, 27, -35, -26});
      $s_pGy0HG = $d_E88N8bfg(new byte[]{119, 100, -48, 41, -30, -52, 80, -59, -114, 23, -87, 126, 103, -94, -20, -107, 2, 36, -9, 57, -122, 67, 82, 112, 81, -14, 4, 62, 7, 56, -74, 13, -70, -9});
      $s_sAK4wF = $d_E88N8bfg(new byte[]{119, 100, -48, 41, -30, -52, 80, -46, 8, 99, -70, 49, -35, -118, -78, 71, 101});
      $s_maBc5q = $d_E88N8bfg(new byte[]{-56, 68, 31, 113, -29, -42, 80, 23, -89, 102});
      $s_ix9lqB = $d_E88N8bfg(new byte[]{-12, -73, -40, 63, -23, -124, 5, 101, 78, -47, -83, -68});
      $s_AzIBem = $d_E88N8bfg(new byte[]{119, 100, -14, 15, -113, -124, 5, 101, 78, -47, 78, -42});
      $s_6RxBqE = $d_E88N8bfg(new byte[]{-52, 60, 10, -86, -28, 69, -51, -77, -49, -49, -21, 24, 43, -95, 9, -80, -38, 103, 40, -9, 44, -117, -91, -9, 75, -36, -74});
      $s_u8Lfs7 = $d_E88N8bfg(new byte[]{119, 100, -14, 15, -113, -124, 5, 101, 78, -47, 42, 118, 108, -94, -20, -96, -7, 36, -127, 57, -122, 65, 84, 127, -17, -47});
      $s_hr4HBj = $d_E88N8bfg(new byte[]{-56, 68, 31, 113, -29, -42, 80, 22, -89, 103});
      $s_B5O3yU = $d_E88N8bfg(new byte[]{-9, -73, -40, 95, -33, -52, 80, -59, 7, -48, -125, 49, -35, -112, -73, -115, 60});
      $s_tDT4GT = $d_E88N8bfg(new byte[]{119, 100, -48, 41, -30, -52, 80, -51, 7, -60, 42, 49, -35, -116, 9, 96, -11, -107, -11, -93, 44, -120, -57, -18, 24, -24, 53, -46});
      $s_jZ7aWo = $d_E88N8bfg(new byte[]{-56, 68, 31, 113, -29, -42, 80, 21, -89, 104});
      $s_sZLx7l = $d_E88N8bfg(new byte[]{119, 100, -48, 41, -30, -52, 80, -44, -114, 23, -73, -94, -72, -80, -54, -82, -60, -18, 103});
      $s_9orcSu = $d_E88N8bfg(new byte[]{119, 100, -48, 41, -30, -52, 80, -44, 29, -38, 124, -73, -72, 89, -78, 103, -9, -12, -104, -62, -53});
      $s_8xCQ8Y = $d_E88N8bfg(new byte[]{-56, 68, 31, 113, -29, -42, 80, 20, -89, 105});
      $s_Vj2DKM = $d_E88N8bfg(new byte[]{-13, -73, -40, 39, -27, -124, 5, -49, 1, -59, 42, -86, -46, -3, -54, -81, -60, -110, -4, -60, 116});
      $s_fgvi8U = $d_E88N8bfg(new byte[]{-13, 69, -48, 42, -30, -124, 28, 106, 95, 99, -85, -84, 113, 13, 76, 92, 2, 36, -17, -94, 109, 50, -123, -95, 75, 33});
      $s_qIFDT7 = $d_E88N8bfg(new byte[]{-60, -73, -39, 13, 28, -56, -11, -97, 1, -62, 42, -74, 108, -80, -67, 20, -4, -20, -6, 122, -44, -99, -57, -18, 0, -32, -6, 99, -128, 102, -6, -2, -40, -30, -121, -65});
      $s_o1meo4 = $d_E88N8bfg(new byte[]{-49, -102, -61, 69, -119, 63});
      $s_b534pV = $d_E88N8bfg(new byte[]{-57, 60, 4, 23, -99, -40, 5, -69});
      $s_nqNxVX = $d_E88N8bfg(new byte[]{-60, 59, 31, 70, -27, -42, 25, -16, 36, -28, 43});
      $s_mCO9up = $d_E88N8bfg(new byte[]{-49, -102, -61, 69, 28, -53, -11, -128, 6, -115, -42, -63, -9, -25, -32, 96, 75, -104, -5, -57, -84, -122, 72, 112, 92, 94, 22, 124, -127, 27, -1});
      $s_aHlhX7 = $d_E88N8bfg(new byte[]{-69, -44, -109, -55, 124, -92, -80, 38, -17, -83, 10, 94, -104, 45, 41, -16, 107, 4, 99, 7, 76, -12, -32, 95, -65, -99, -38, -121, 104, -3, 25, -95, -107, -97});
   }

   static void bD() {
      if ($op_MNnxBZ != $op_MNnxBZ) {
         int var10000 = $op_MNnxBZ;
      }

      byte[] var0;
      if ((var0 = bG.a($s_nqNxVX)) != null) {
         ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
         DataInputStream var2 = new DataInputStream(var1);

         try {
            bv = var2.readInt();
            bw = var2.readInt();
            bx = var2.readInt();
            bz = var2.readInt();
            aq = var2.readBoolean();
            aV = var2.readBoolean();
            by = var2.readInt();
            var2.close();
            var1.close();
            return;
         } catch (Exception var3) {
         }
      }

   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_MNnxBZ != $op_MNnxBZ) {
         int var10000 = $op_MNnxBZ;
      }

      if (var1 == this.n) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);

         try {
            bv = this.l.getSelectedIndex();
            bw = this.m.getSelectedIndex();
            bx = this.n.getSelectedIndex();
            bz = Integer.parseInt(this.n.getString());
            aq = this.o.isSelected($np_kT3bh7[2]);
            aV = this.o.isSelected($np_kT3bh7[0]);
            by = this.i.getSelectedIndex();
            var4.writeInt(bv);
            var4.writeInt(bw);
            var4.writeInt(bx);
            var4.writeInt(bz);
            var4.writeBoolean(aq);
            var4.writeBoolean(aV);
            var4.writeInt(by);
            bG.a($s_nqNxVX, ((ByteArrayOutputStream)var3).toByteArray());
            var4.flush();
            ((OutputStream)var3).flush();
            B.m($s_mCO9up);
         } catch (Exception var5) {
         }
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }
}
