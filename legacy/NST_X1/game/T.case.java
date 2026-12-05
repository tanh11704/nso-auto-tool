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

public class T extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_SMHRgN;
   private final Command n;
   // $FF: synthetic field
   private static String $s_CZnJCo;
   // $FF: synthetic field
   private static String $s_eqf526;
   // $FF: synthetic field
   private static int[] $np_nV5Hha;
   // $FF: synthetic field
   private static String $s_L9kP5q;
   // $FF: synthetic field
   private static String $s_JvphXH;
   // $FF: synthetic field
   private static String $s_B426cl;
   // $FF: synthetic field
   private static String $s_gdVd4A;
   private final String[] g;
   public static int[] H;
   // $FF: synthetic field
   private static String $s_V1rJy9;
   private final TextField[] b;
   // $FF: synthetic field
   private static String $s_TASPvg;
   // $FF: synthetic field
   private static String $s_bi4b3G;
   // $FF: synthetic field
   private static String $s_ZyDukV;
   // $FF: synthetic field
   private static String $s_N0l5Z8;
   public static boolean aV;
   // $FF: synthetic field
   private static int $op_4mtckY;
   // $FF: synthetic field
   private static String $s_nqAUrc;
   private final ChoiceGroup k;
   // $FF: synthetic field
   private static String $s_kselfc;
   // $FF: synthetic field
   private static String $s_MLNEPF;
   private static T a;
   // $FF: synthetic field
   private static String $s_waNbJU;
   private final Command o;
   // $FF: synthetic field
   private static String $s_6KfKNy;

   private T() {
      super($s_kselfc);
      this.b = new TextField[$np_nV5Hha[0]];
      String[] var10001 = new String[$np_nV5Hha[0]];
      var10001[$np_nV5Hha[1]] = $s_JvphXH;
      var10001[$np_nV5Hha[2]] = $s_CZnJCo;
      var10001[$np_nV5Hha[3]] = $s_waNbJU;
      var10001[$np_nV5Hha[4]] = $s_SMHRgN;
      var10001[$np_nV5Hha[5]] = $s_eqf526;
      this.g = var10001;
      this.n = new Command($s_V1rJy9, $np_nV5Hha[5], $np_nV5Hha[2]);
      this.o = new Command($s_ZyDukV, $np_nV5Hha[4], $np_nV5Hha[3]);
      String var10003 = $s_bi4b3G;
      int var10004 = $np_nV5Hha[2];
      String[] var10005 = new String[$np_nV5Hha[3]];
      var10005[$np_nV5Hha[1]] = $s_6KfKNy;
      var10005[$np_nV5Hha[2]] = $s_MLNEPF;
      this.k = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.append(this.k);

      for(int var1 = $np_nV5Hha[1]; var1 < $np_nV5Hha[0]; ++var1) {
         this.b[var1] = new TextField(this.g[var1] + $s_nqAUrc, String.valueOf(H[var1]), $np_nV5Hha[6], $np_nV5Hha[1]);
         this.append(this.b[var1]);
      }

      this.addCommand(this.n);
      this.addCommand(this.o);
      this.setCommandListener(this);
   }

   static {
      $init_DaF9Lq();
      $npi_YgB9U1();
      int[] var10000 = new int[$np_nV5Hha[0]];
      var10000[$np_nV5Hha[1]] = $np_nV5Hha[8];
      var10000[$np_nV5Hha[2]] = $np_nV5Hha[8];
      var10000[$np_nV5Hha[3]] = $np_nV5Hha[8];
      var10000[$np_nV5Hha[4]] = $np_nV5Hha[8];
      var10000[$np_nV5Hha[5]] = $np_nV5Hha[8];
      H = var10000;
      aV = (boolean)$np_nV5Hha[1];
   }

   // $FF: synthetic method
   private static void $init_DaF9Lq() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      $s_kselfc = $d_u2LlFwaX(new byte[]{48, -28, 49, 110, -119, 126, 75, -92, 99, -44, 87, 119, -59, -122, 116, 126, 11, -48, 11});
      $s_JvphXH = $d_u2LlFwaX(new byte[]{32, 60, 6, 17, 61, -38, -21, -37, -51, -128, 99, -48, 99, -5, 117, -69, -113, 22});
      $s_CZnJCo = $d_u2LlFwaX(new byte[]{32, 60, 6, 17, 61, -38, -24, 22, 3});
      $s_waNbJU = $d_u2LlFwaX(new byte[]{32, 60, 6, 17, 61, -38, -23, 22, 4});
      $s_SMHRgN = $d_u2LlFwaX(new byte[]{32, 60, 6, 17, 61, -38, -18, 22, 5});
      $s_eqf526 = $d_u2LlFwaX(new byte[]{32, 60, 6, 17, 61, -38, -17, 22, 6});
      $s_V1rJy9 = $d_u2LlFwaX(new byte[]{59, -39, -63, 26, -119, 63});
      $s_ZyDukV = $d_u2LlFwaX(new byte[]{63, -58, -44, 44, 46, -74, 116});
      $s_bi4b3G = $d_u2LlFwaX(new byte[]{49, -58, -41, -46, 37, -38, 59, 48, -71, -116, 43, -128, -35, -124, 113, 126, 61, 30});
      $s_6KfKNy = $d_u2LlFwaX(new byte[]{49, -58, -41, -46, 37, 38, 98});
      $s_MLNEPF = $d_u2LlFwaX(new byte[]{35, -58, -41, -44, 37, -51, -78});
      $s_nqAUrc = $d_u2LlFwaX(new byte[]{23, 127, 102, 73, 125, -38, -9, -12, -26, -124, 98, 54, 109, 58, 61, 96, 12, -6, -26, 24, -49, 120, -93, -115, -68, 76});
      $s_TASPvg = $d_u2LlFwaX(new byte[]{-64, 58, 13, 25, 62, 40, 61, 22, -80, -118, 95, -117, 61, -31});
      $s_N0l5Z8 = $d_u2LlFwaX(new byte[]{59, -58, -44, 60, 62, -38, 54, 42, -118, -127, 43, -128, -35, -124, 113, 126, -57, -28, -118, -55, 21, 117, 100, 82, -77, 77, 11, -43});
      $s_L9kP5q = $d_u2LlFwaX(new byte[]{59, -39, -63, 26, -119, 31, -103, 91, -78, 125, -121, -26, 87, 55, -54, 102, -57, -28, -12, -66, 13, 118, -86, 71, -35, 16, 123, 85, 40, -99, 78, -123, 35, -111, -40, 108, 46});
      $s_B426cl = $d_u2LlFwaX(new byte[]{59, -58, -44, 60, 62, -38, 54, -127, 117, -106, 43, -128, -35, -124, 113, 126, -22, -72});
      $s_gdVd4A = $d_u2LlFwaX(new byte[]{119, -89, -111, -118, -87, -70, -38, -69, 37, 29, -53, 22, -80, 109, 29, -108, -89, 119, 97, 88, -103, -22, -118, -73, 117, 45, 27, -67, 64, -67, 45, -41, 16, 64, 124, 36, 52, -37, 57, -38, 69, 125, -68, 39, 26, -65});
   }

   private void bB() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      try {
         aV = (boolean)(this.k.getSelectedIndex() == 0 ? $np_nV5Hha[2] : $np_nV5Hha[1]);

         for(int var1 = $np_nV5Hha[1]; var1 < $np_nV5Hha[0]; ++var1) {
            try {
               H[var1] = Integer.parseInt(this.b[var1].getString().trim());
            } catch (Exception var4) {
               H[var1] = $np_nV5Hha[8];
            }
         }

         ByteArrayOutputStream var6 = new ByteArrayOutputStream();
         DataOutputStream var2;
         (var2 = new DataOutputStream(var6)).writeByte(aV ? $np_nV5Hha[2] : $np_nV5Hha[1]);

         for(int var3 = $np_nV5Hha[1]; var3 < $np_nV5Hha[0]; ++var3) {
            var2.writeInt(H[var3]);
         }

         var2.flush();
         bF.a($s_TASPvg, var6.toByteArray());
         B.o($s_L9kP5q);
      } catch (Exception var5) {
         B.o($s_B426cl);
      }
   }

   // $FF: synthetic method
   private static String $d_u2LlFwaX(byte[] var0) {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{34, -36, 87, 85, 95, 59, -64, -65, -9, 63, 118, -70, -109, 84, -112, -62};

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

   public static void bA() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      d((boolean)$np_nV5Hha[1]);
   }

   public static void d(boolean var0) {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      if (aV) {
         aL var1;
         if ((var1 = aL.f()) != null && var1.y != null) {
            for(int var2 = $np_nV5Hha[1]; var2 < H.length; ++var2) {
               int var3;
               bi var4;
               if ((var3 = H[var2]) != $np_nV5Hha[8] && (var4 = var1.a(var3)) != null) {
                  bi var5;
                  int var6;
                  if ((var6 = (var5 = bO.b(var2)) != null && var5.a.B == var3 ? $np_nV5Hha[1] : $np_nV5Hha[2]) != 0) {
                     Object[] var7;
                     (var7 = new Object[$np_nV5Hha[3]])[$np_nV5Hha[1]] = var4;
                     var7[$np_nV5Hha[2]] = String.valueOf(var2);
                     bO.a().b($np_nV5Hha[9], (Object)var7);
                  }

                  int var8 = var0 || var1.b != null && var1.b.a.B == var3 && c.a != null && c.a.a.B == var3 ? $np_nV5Hha[1] : $np_nV5Hha[2];
                  if (var2 == 0 && (var6 != 0 || var8 != 0)) {
                     var1.b = var4;
                     var1.c = var4;
                     c.a = var4;
                  }
               }
            }

         }
      }
   }

   // $FF: synthetic method
   private static void $npi_YgB9U1() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      String var0 = $s_gdVd4A;
      int var1 = var0.length() / 4;
      $np_nV5Hha = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_nV5Hha[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      if (var1 == this.n) {
         this.bB();
      }

      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   public static T a() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      if (a == null) {
         a = new T();
      }

      a.bz();
      return a;
   }

   public static void by() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      try {
         byte[] var0;
         if ((var0 = bF.a($s_TASPvg)) != null) {
            DataInputStream var1 = new DataInputStream(new ByteArrayInputStream(var0));
            if (var0.length >= $np_nV5Hha[7]) {
               aV = (boolean)(var1.readByte() == $np_nV5Hha[2] ? $np_nV5Hha[2] : $np_nV5Hha[1]);
            }

            for(int var2 = $np_nV5Hha[1]; var2 < $np_nV5Hha[0]; ++var2) {
               H[var2] = var1.readInt();
            }

            if (a != null) {
               a.bz();
            }

         }
      } catch (Exception var3) {
         B.o($s_N0l5Z8 + var3.getMessage());
      }
   }

   private void bz() {
      if ($op_4mtckY != $op_4mtckY) {
         int var10000 = $op_4mtckY;
      }

      this.k.setSelectedIndex(aV ? $np_nV5Hha[1] : $np_nV5Hha[2], (boolean)$np_nV5Hha[2]);

      for(int var1 = $np_nV5Hha[1]; var1 < $np_nV5Hha[0]; ++var1) {
         this.b[var1].setString(String.valueOf(H[var1]));
      }

   }
}
