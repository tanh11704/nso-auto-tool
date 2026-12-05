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

public class V extends Form implements CommandListener {
   private final Command p;
   // $FF: synthetic field
   private static String $s_f9Rldy;
   // $FF: synthetic field
   private static int $op_4XFARa;
   // $FF: synthetic field
   private static String $s_lMdCxY;
   // $FF: synthetic field
   private static String $s_xGXPAD;
   public static int[] C;
   // $FF: synthetic field
   private static int[] $np_Emzi2O;
   private final String[] f;
   // $FF: synthetic field
   private static String $s_Q3DAeL;
   public static boolean aU;
   // $FF: synthetic field
   private static String $s_cKqeXY;
   // $FF: synthetic field
   private static String $s_5JyIWX;
   // $FF: synthetic field
   private static String $s_sRZdH0;
   // $FF: synthetic field
   private static String $s_4nqkOr;
   // $FF: synthetic field
   private static String $s_BXQQyV;
   // $FF: synthetic field
   private static String $s_79mXwb;
   // $FF: synthetic field
   private static String $s_Yp4f4u;
   // $FF: synthetic field
   private static String $s_XFOwTa;
   // $FF: synthetic field
   private static String $s_0jbK8f;
   private static V a;
   // $FF: synthetic field
   private static String $s_R4vQet;
   // $FF: synthetic field
   private static String $s_WX4umS;
   // $FF: synthetic field
   private static String $s_zBeu5C;
   private final Command o;
   private final ChoiceGroup k;
   private final TextField[] b;
   // $FF: synthetic field
   private static String $s_rprFKo;

   private V() {
      super($s_lMdCxY);
      this.b = new TextField[$np_Emzi2O[0]];
      String[] var10001 = new String[$np_Emzi2O[0]];
      var10001[$np_Emzi2O[1]] = $s_Yp4f4u;
      var10001[$np_Emzi2O[2]] = $s_rprFKo;
      var10001[$np_Emzi2O[3]] = $s_0jbK8f;
      var10001[$np_Emzi2O[4]] = $s_R4vQet;
      var10001[$np_Emzi2O[5]] = $s_zBeu5C;
      this.f = var10001;
      this.o = new Command($s_XFOwTa, $np_Emzi2O[5], $np_Emzi2O[2]);
      this.p = new Command($s_cKqeXY, $np_Emzi2O[4], $np_Emzi2O[3]);
      String var10003 = $s_4nqkOr;
      int var10004 = $np_Emzi2O[2];
      String[] var10005 = new String[$np_Emzi2O[3]];
      var10005[$np_Emzi2O[1]] = $s_79mXwb;
      var10005[$np_Emzi2O[2]] = $s_f9Rldy;
      this.k = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.append(this.k);

      for(int var1 = $np_Emzi2O[1]; var1 < $np_Emzi2O[0]; ++var1) {
         this.b[var1] = new TextField(this.f[var1] + $s_xGXPAD, String.valueOf(C[var1]), $np_Emzi2O[6], $np_Emzi2O[1]);
         this.append(this.b[var1]);
      }

      this.addCommand(this.o);
      this.addCommand(this.p);
      this.setCommandListener(this);
   }

   static {
      $init_jxH9Z1();
      $npi_N455jq();
      int[] var10000 = new int[$np_Emzi2O[0]];
      var10000[$np_Emzi2O[1]] = $np_Emzi2O[8];
      var10000[$np_Emzi2O[2]] = $np_Emzi2O[8];
      var10000[$np_Emzi2O[3]] = $np_Emzi2O[8];
      var10000[$np_Emzi2O[4]] = $np_Emzi2O[8];
      var10000[$np_Emzi2O[5]] = $np_Emzi2O[8];
      C = var10000;
      aU = (boolean)$np_Emzi2O[1];
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      if (var1 == this.o) {
         this.bC();
      }

      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   // $FF: synthetic method
   private static void $init_jxH9Z1() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      $s_lMdCxY = $d_3OiOA4an(new byte[]{21, 114, -30, -44, 77, -2, -23, -73, 98, 103, 125, -97, 18, 88, -124, -72, 44, -48, 11});
      $s_Yp4f4u = $d_3OiOA4an(new byte[]{5, -86, 53, -21, -103, -94, 9, -10, -48, 51, 105, 34, -8, 85, -123, 5, -113, 22});
      $s_rprFKo = $d_3OiOA4an(new byte[]{5, -86, 53, -21, -103, -94, 10, 22, 3});
      $s_0jbK8f = $d_3OiOA4an(new byte[]{5, -86, 53, -21, -103, -94, 11, 22, 4});
      $s_R4vQet = $d_3OiOA4an(new byte[]{5, -86, 53, -21, -103, -94, 20, 22, 5});
      $s_zBeu5C = $d_3OiOA4an(new byte[]{5, -86, 53, -21, -103, -94, 21, 22, 6});
      $s_XFOwTa = $d_3OiOA4an(new byte[]{28, 117, -14, -32, -119, 63});
      $s_cKqeXY = $d_3OiOA4an(new byte[]{16, 16, -57, 22, -22, -74, 116});
      $s_4nqkOr = $d_3OiOA4an(new byte[]{42, 16, -60, 40, -31, -94, 57, 35, 36, 47, -95, -14, 58, 94, -103, -72, 61, 30});
      $s_79mXwb = $d_3OiOA4an(new byte[]{42, 16, -60, 40, -31, 38, 98});
      $s_f9Rldy = $d_3OiOA4an(new byte[]{4, 16, -60, 46, -31, -51, -78});
      $s_xGXPAD = $d_3OiOA4an(new byte[]{72, -41, 85, -77, 89, -94, 13, -25, -17, 55, 106, 92, -22, -108, -51, -66, 33, 116, -11, -30, -21, 64, 81, -104, -68, 76});
      $s_Q3DAeL = $d_3OiOA4an(new byte[]{-27, -108, 14, -29, -102, 16, -57, 1, 29, 53, 117, -53, 61, -31});
      $s_5JyIWX = $d_3OiOA4an(new byte[]{28, 16, -57, 6, -102, -94, -52, 37, 11, 48, -95, -14, 58, 94, -103, -72, -104, 114, -55, 51, -47, 69, -98, 77, -78, -52, 11, -43});
      $s_sRZdH0 = $d_3OiOA4an(new byte[]{28, 117, -14, -32, 77, 31, -101, 118, 19, -4, -51, -20, -124, -23, 82, -80, -104, 114, -57, 4, -87, 70, 40, 82, 64, -93, -15, 25, -49, -41, -66, -77, 4, 13, -101, 108, 46});
      $s_WX4umS = $d_3OiOA4an(new byte[]{28, 16, -57, 6, -102, -94, -52, -100, 88, 33, -95, -14, 58, 94, -103, -72, -22, -72});
      $s_BXQQyV = $d_3OiOA4an(new byte[]{104, 63, -126, 112, 109, -126, 88, -42, -88, -36, -127, 124, -89, 39, -19, 34, -72, -17, 114, -94, 93, -46, 8, -94, -8, -20, 81, -79, 87, -9, -35, 65, 53, -34, 127, -34, -48, 99, 59, 53, -56, -68, 20, 111, 26, -65});
   }

   // $FF: synthetic method
   private static void $npi_N455jq() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      String var0 = $s_BXQQyV;
      int var1 = var0.length() / 4;
      $np_Emzi2O = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_Emzi2O[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void bz() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      try {
         byte[] var0;
         if ((var0 = bG.a($s_Q3DAeL)) != null) {
            DataInputStream var1 = new DataInputStream(new ByteArrayInputStream(var0));
            if (var0.length >= $np_Emzi2O[7]) {
               aU = (boolean)(var1.readByte() == $np_Emzi2O[2] ? $np_Emzi2O[2] : $np_Emzi2O[1]);
            }

            for(int var2 = $np_Emzi2O[1]; var2 < $np_Emzi2O[0]; ++var2) {
               C[var2] = var1.readInt();
            }

            if (a != null) {
               a.bA();
            }

         }
      } catch (Exception var3) {
         B.m($s_5JyIWX + var3.getMessage());
      }
   }

   public static void d(boolean var0) {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      if (aU) {
         aM var1;
         if ((var1 = aM.f()) != null && var1.z != null) {
            for(int var2 = $np_Emzi2O[1]; var2 < C.length; ++var2) {
               int var3;
               bj var4;
               if ((var3 = C[var2]) != $np_Emzi2O[8] && (var4 = var1.a(var3)) != null) {
                  bj var5;
                  int var6;
                  if ((var6 = (var5 = bP.b(var2)) != null && var5.a.B == var3 ? $np_Emzi2O[1] : $np_Emzi2O[2]) != 0) {
                     Object[] var7;
                     (var7 = new Object[$np_Emzi2O[3]])[$np_Emzi2O[1]] = var4;
                     var7[$np_Emzi2O[2]] = String.valueOf(var2);
                     bP.a().b($np_Emzi2O[9], (Object)var7);
                  }

                  int var8 = var0 || var1.b != null && var1.b.a.B == var3 && c.a != null && c.a.a.B == var3 ? $np_Emzi2O[1] : $np_Emzi2O[2];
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

   public static V a() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      if (a == null) {
         a = new V();
      }

      a.bA();
      return a;
   }

   // $FF: synthetic method
   private static String $d_3OiOA4an(byte[] var0) {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-99, -9, 111, -11, 79, -33, 28, -62, -83, -58, -59, 109, -7, 10, -124, 22};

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

   public static void bB() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      d((boolean)$np_Emzi2O[1]);
   }

   private void bC() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      try {
         aU = (boolean)(this.k.getSelectedIndex() == 0 ? $np_Emzi2O[2] : $np_Emzi2O[1]);

         for(int var1 = $np_Emzi2O[1]; var1 < $np_Emzi2O[0]; ++var1) {
            try {
               C[var1] = Integer.parseInt(this.b[var1].getString().trim());
            } catch (Exception var4) {
               C[var1] = $np_Emzi2O[8];
            }
         }

         ByteArrayOutputStream var6 = new ByteArrayOutputStream();
         DataOutputStream var2;
         (var2 = new DataOutputStream(var6)).writeByte(aU ? $np_Emzi2O[2] : $np_Emzi2O[1]);

         for(int var3 = $np_Emzi2O[1]; var3 < $np_Emzi2O[0]; ++var3) {
            var2.writeInt(C[var3]);
         }

         var2.flush();
         bG.a($s_Q3DAeL, var6.toByteArray());
         B.m($s_sRZdH0);
      } catch (Exception var5) {
         B.m($s_WX4umS);
      }
   }

   private void bA() {
      if ($op_4XFARa != $op_4XFARa) {
         int var10000 = $op_4XFARa;
      }

      this.k.setSelectedIndex(aU ? $np_Emzi2O[1] : $np_Emzi2O[2], (boolean)$np_Emzi2O[2]);

      for(int var1 = $np_Emzi2O[1]; var1 < $np_Emzi2O[0]; ++var1) {
         this.b[var1].setString(String.valueOf(C[var1]));
      }

   }
}
