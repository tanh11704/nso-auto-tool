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
   // $FF: synthetic field
   private static String $s_fgvi8U;
   // $FF: synthetic field
   private static String $s_8xCQ8Y;
   private Command n;
   public static int by;
   // $FF: synthetic field
   private static String $s_jZ7aWo;
   // $FF: synthetic field
   private static String $s_tDT4GT;
   // $FF: synthetic field
   private static String $s_mrMDdE;
   // $FF: synthetic field
   private static String $s_Vj2DKM;
   // $FF: synthetic field
   private static String $s_maBc5q;
   public static int bx;
   // $FF: synthetic field
   private static String $s_nqNxVX;
   // $FF: synthetic field
   private static String $s_qIFDT7;
   private ChoiceGroup l;
   // $FF: synthetic field
   private static String $s_sZLx7l;
   // $FF: synthetic field
   private static String $s_6RxBqE;
   // $FF: synthetic field
   private static String $s_hr4HBj;
   // $FF: synthetic field
   private static String $s_AzIBem;
   private static boolean aq;
   // $FF: synthetic field
   private static String $s_9orcSu;
   public static int bz;
   // $FF: synthetic field
   private static String $s_pGy0HG;
   // $FF: synthetic field
   private static int[] $np_kT3bh7;
   // $FF: synthetic field
   private static String $s_o1meo4;
   public static int bw;
   public static int bv;
   // $FF: synthetic field
   private static String $s_sAK4wF;
   private ChoiceGroup m;
   // $FF: synthetic field
   private static String $s_aHlhX7;
   // $FF: synthetic field
   private static String $s_ix9lqB;
   // $FF: synthetic field
   private static String $s_YVsS5E;
   private TextField n;
   private ChoiceGroup o;
   // $FF: synthetic field
   private static String $s_u8Lfs7;
   // $FF: synthetic field
   private static int $op_MNnxBZ;
   // $FF: synthetic field
   private static String $s_B5O3yU;
   // $FF: synthetic field
   private static String $s_b534pV;
   private ChoiceGroup n;
   public static boolean aV;
   private ChoiceGroup i;
   // $FF: synthetic field
   private static String $s_mCO9up;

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
   private static void $init_wTOP9A() {
      if ($op_MNnxBZ != $op_MNnxBZ) {
         int var10000 = $op_MNnxBZ;
      }

      $s_YVsS5E = $d_E88N8bfg(new byte[]{-82, -46, -43, 51, 88, -66, -119, 122, 52, 98, 124, 93, 88, -105, -115, 4, -101, -122, -24, 59, 33, -53, -98});
      $s_mrMDdE = $d_E88N8bfg(new byte[]{-73, -76, 7, 58, 88, -112, -33, -87, 75, -35, -26});
      $s_pGy0HG = $d_E88N8bfg(new byte[]{39, -7, 32, -17, 42, -89, 124, 107, -90, 24, 41, 112, 7, -112, 105, 95, 82, -71, 59, 127, -50, 56, -30, 94, 101, -101, 38, 48, 103, -118, 99, -9, -70, -9});
      $s_sAK4wF = $d_E88N8bfg(new byte[]{39, -7, 32, -17, 42, -89, 124, 124, 60, 12, -36, -77, -67, -72, -113, 71, 101});
      $s_maBc5q = $d_E88N8bfg(new byte[]{-88, -39, -45, 39, 43, -83, 124, 57, -89, 102});
      $s_ix9lqB = $d_E88N8bfg(new byte[]{-92, 86, 24, -7, 37, -1, -113, -117, 102, -34, -83, -68});
      $s_AzIBem = $d_E88N8bfg(new byte[]{39, -7, 70, -55, -57, -1, -113, -117, 102, -34, 78, -42});
      $s_6RxBqE = $d_E88N8bfg(new byte[]{-84, -47, -50, 108, 16, 62, -57, 93, -25, -96, -21, -22, -53, -111, -42, 122, -70, -122, -24, -63, 104, -64, -113, -39, 27, -36, -74});
      $s_u8Lfs7 = $d_E88N8bfg(new byte[]{39, -7, 70, -55, -57, -1, -113, -117, 102, -34, -84, 120, 12, -112, 105, 106, 89, -71, 49, 127, -50, 58, -40, 81, -17, -47});
      $s_hr4HBj = $d_E88N8bfg(new byte[]{-88, -39, -45, 39, 43, -83, 124, 56, -89, 103});
      $s_B5O3yU = $d_E88N8bfg(new byte[]{-89, 86, 24, 25, 23, -89, 124, 107, 63, -35, 3, -77, -67, -94, -124, -115, 60});
      $s_tDT4GT = $d_E88N8bfg(new byte[]{39, -7, 32, -17, 42, -89, 124, 99, 63, -87, -84, -77, -67, 70, -42, -86, 69, 8, 37, -11, 104, -61, 109, -64, 44, -27, 53, -46});
      $s_jZ7aWo = $d_E88N8bfg(new byte[]{-88, -39, -45, 39, 43, -83, 124, 59, -89, 104});
      $s_sZLx7l = $d_E88N8bfg(new byte[]{39, -7, 32, -17, 42, -89, 124, 122, -90, 24, -41, 36, 88, -126, 23, 112, -108, -18, 103});
      $s_9orcSu = $d_E88N8bfg(new byte[]{39, -7, 32, -17, 42, -89, 124, 122, 73, -45, 30, 57, 88, -23, -113, -87, 71, -23, 88, -62, -53});
      $s_8xCQ8Y = $d_E88N8bfg(new byte[]{-88, -39, -45, 39, 43, -83, 124, 58, -89, 105});
      $s_Vj2DKM = $d_E88N8bfg(new byte[]{-93, 86, 24, 17, 17, -1, -113, 97, 53, -86, -84, 60, -78, 85, 23, 113, -108, 11, 60, -60, 116});
      $s_fgvi8U = $d_E88N8bfg(new byte[]{-93, -40, 32, -20, 42, -1, -80, -124, 119, 12, 43, 62, 17, -59, -119, -90, 82, -71, 35, -12, -87, 9, -81, 15, 75, 33});
      $s_qIFDT7 = $d_E88N8bfg(new byte[]{-76, 86, 25, -53, 88, -93, -33, -79, 53, -85, -84, 56, 12, -126, -70, -34, 92, 1, 62, -68, 32, -10, 109, -64, -44, -19, 124, -27, -32, 92, 39, 32, -8, 123, -121, -65});
      $s_o1meo4 = $d_E88N8bfg(new byte[]{-81, -77, 23, 51, -119, 63});
      $s_b534pV = $d_E88N8bfg(new byte[]{-73, -47, -44, -63, -39, -109, 5, -69});
      $s_nqNxVX = $d_E88N8bfg(new byte[]{-76, -46, -45, 48, 17, -83, -69, 30, 16, -28, 43});
      $s_mCO9up = $d_E88N8bfg(new byte[]{-81, -77, 23, 51, 88, -96, -33, -82, 62, 98, -56, 3, -105, 91, 125, -86, 43, 21, 63, 17, -24, -3, -28, 94, 104, 63, 8, -18, -31, 27, -1});
      $s_aHlhX7 = $d_E88N8bfg(new byte[]{27, 73, 103, -113, -72, 31, 28, -56, -57, 66, -116, -112, 120, 37, 54, 58, -53, -103, -105, 81, -120, 79, 76, -79, -105, 114, 92, 73, -120, -11, 6, 107, -107, -97});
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
   private static String $d_E88N8bfg(byte[] var0) {
      if ($op_MNnxBZ != $op_MNnxBZ) {
         int var10000 = $op_MNnxBZ;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-2, -97, -30, -27, -10, 110, 48, 99, 78, -43, -37, -31, -121, 98, -18, 122};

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
