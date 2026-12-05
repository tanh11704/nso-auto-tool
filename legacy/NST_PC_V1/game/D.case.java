import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemStateListener;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public final class D extends Form implements CommandListener, ItemStateListener {
   private static D a;
   // $FF: synthetic field
   private static String $s_dLEfle;
   private final ChoiceGroup e;
   private final ChoiceGroup d;
   // $FF: synthetic field
   private static String $s_b7Zg96;
   private TextField b;
   // $FF: synthetic field
   private static String $s_EjjZ03;
   // $FF: synthetic field
   private static int $op_BHzKJO;
   // $FF: synthetic field
   private static String $s_iYhPjK;
   // $FF: synthetic field
   private static String $s_0N4C4v;
   // $FF: synthetic field
   private static String $s_oCUVv2;
   // $FF: synthetic field
   private static String $s_79RRfR;
   // $FF: synthetic field
   private static String $s_O936h7;
   // $FF: synthetic field
   private static String $s_Q4WBRs;
   private TextField[] a;
   private final Command c;
   // $FF: synthetic field
   private static String $s_owD5t6;
   // $FF: synthetic field
   private static String $s_Z3SSX8;
   // $FF: synthetic field
   private static String $s_Y5c9LC;
   // $FF: synthetic field
   private static String $s_wAZAAW;
   private final Command d;
   // $FF: synthetic field
   private static String $s_Db0CsX;
   // $FF: synthetic field
   private static String $s_a3GNxJ;
   // $FF: synthetic field
   private static int[] $np_oKhOMe;

   private D() {
      super($s_EjjZ03);
      this.c = new Command($s_owD5t6, $np_oKhOMe[0], $np_oKhOMe[1]);
      this.d = new Command($s_Db0CsX, $np_oKhOMe[2], $np_oKhOMe[3]);
      String var10003 = $s_79RRfR;
      int var10004 = $np_oKhOMe[1];
      String[] var10005 = new String[$np_oKhOMe[3]];
      var10005[$np_oKhOMe[4]] = $s_Q4WBRs;
      var10005[$np_oKhOMe[1]] = $s_a3GNxJ;
      this.d = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.d.setSelectedIndex(B.ae ? $np_oKhOMe[4] : $np_oKhOMe[1], (boolean)$np_oKhOMe[1]);
      this.append(this.d);
      var10003 = $s_b7Zg96;
      var10004 = $np_oKhOMe[1];
      var10005 = new String[$np_oKhOMe[3]];
      var10005[$np_oKhOMe[4]] = $s_0N4C4v;
      var10005[$np_oKhOMe[1]] = $s_O936h7;
      this.e = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.e.setSelectedIndex(B.at == 0 ? $np_oKhOMe[4] : $np_oKhOMe[1], (boolean)$np_oKhOMe[1]);
      this.append(this.e);
      this.m(B.at);
      this.addCommand(this.c);
      this.addCommand(this.d);
      this.setCommandListener(this);
      this.setItemStateListener(this);
   }

   static {
      $init_2PHrir();
      $npi_Jd5Zax();
   }

   private void m(int var1) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      while(this.size() > $np_oKhOMe[3]) {
         this.delete(this.size() - $np_oKhOMe[1]);
      }

      this.a = null;
      this.b = null;
      if (var1 == 0) {
         this.a = new TextField[$np_oKhOMe[5]];

         for(int var4 = $np_oKhOMe[4]; var4 < $np_oKhOMe[5]; ++var4) {
            String var3 = var4 < B.g.size() ? (String)B.g.elementAt(var4) : "";
            this.a[var4] = new TextField($s_Y5c9LC + (var4 + $np_oKhOMe[1]) + ":", var3, $np_oKhOMe[6], $np_oKhOMe[4]);
            this.append(this.a[var4]);
         }

      } else {
         String var2 = B.i != null && B.at == $np_oKhOMe[1] ? B.i : "";
         this.b = new TextField($s_iYhPjK, var2, $np_oKhOMe[6], $np_oKhOMe[4]);
         this.append(this.b);
      }
   }

   // $FF: synthetic method
   private static void $npi_Jd5Zax() {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      String var0 = $s_dLEfle;
      int var1 = var0.length() / 4;
      $np_oKhOMe = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_oKhOMe[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void bj() {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      a = new D();
      Display.getDisplay(GameMidlet.a).setCurrent(a);
   }

   public void commandAction(Command var1, Displayable var2) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      if (var1 == this.c) {
         B.ae = (boolean)(this.d.getSelectedIndex() == 0 ? $np_oKhOMe[1] : $np_oKhOMe[4]);
         if ((B.at = this.e.getSelectedIndex()) == 0) {
            aM var3;
            if ((var3 = aM.f()) == null || var3.s == null) {
               B.m($s_Z3SSX8);
               return;
            }

            B.i = var3.s;
            B.g.removeAllElements();
            if (this.a != null) {
               for(int var4 = $np_oKhOMe[4]; var4 < this.a.length; ++var4) {
                  String var5;
                  if ((var5 = this.a[var4].getString().trim()).length() > 0) {
                     B.g.addElement(var5);
                  }
               }
            }
         } else {
            if (this.b == null || this.b.getString().trim().length() == 0) {
               B.m($s_oCUVv2);
               return;
            }

            B.i = this.b.getString().trim();
            B.g.removeAllElements();
         }

         B.bd();
         B.bf();
         B.m($s_wAZAAW);
      }

      a = null;
      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   // $FF: synthetic method
   private static void $init_2PHrir() {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      $s_EjjZ03 = $d_hwTfPPWm(new byte[]{-97, 0, 22, 107, -79, 99, -20, -103, 52, 97, -32, -110});
      $s_owD5t6 = $d_hwTfPPWm(new byte[]{-88, -77, 82, 109, -119, 63});
      $s_Db0CsX = $d_hwTfPPWm(new byte[]{-96, 29, 29, -33, 50, 125, 5, -69});
      $s_79RRfR = $d_hwTfPPWm(new byte[]{-96, 7, 99, -48, 50, 99, -17, 58, 123, 106, -90, -122, 22, 62, 85, 64});
      $s_Q4WBRs = $d_hwTfPPWm(new byte[]{-98, -108, 72, -91, -35, -47, -11, 87, 123, 99, 5, -13, 21, -89, -124, 75, -60, -16});
      $s_a3GNxJ = $d_hwTfPPWm(new byte[]{-96, -108, 72, -85, -35, -47, -11, 87, 123, 99, 5, -13, 21, -89, -124, 75, 107, -96});
      $s_b7Zg96 = $d_hwTfPPWm(new byte[]{-94, 20, 27, 58, -35, 127, 11, -88, -67, 22, -21});
      $s_0N4C4v = $d_hwTfPPWm(new byte[]{-85, -108, 73, -75, -22, -47, -34, -103, 7, 99, 5, -13, 21, -89, -124, 75, 100, 44});
      $s_O936h7 = $d_hwTfPPWm(new byte[]{-92, 28, 28, 58, -33, -114, 52, 109, -121, 96, 125, -92, -64, 113, 53, 34});
      $s_Y5c9LC = $d_hwTfPPWm(new byte[]{-96, 29, 65, -70, -25, 105, -76, 84, 78, 15, -65, -13, 109, 47, -95});
      $s_iYhPjK = $d_hwTfPPWm(new byte[]{-96, -74, 88, 100, -79, 125, -38, -124, 55, -19, -82, -128, 27, 75, 49, 72, 100, 102, -95, -75, -85, 56, 110});
      $s_Z3SSX8 = $d_hwTfPPWm(new byte[]{-94, -74, 34, 107, -79, 106, -11, 111, 74, -46, 113, -9, -77, -76, 114, -3, 41, -58, 82, -73, -39, 56, -28, 30, 121, 18, -96, -91, 95});
      $s_oCUVv2 = $d_hwTfPPWm(new byte[]{-111, 29, 68, -86, -14, -47, -26, 98, -58, 52, -72, -15, 109, 120, -108, -116, 26, -123, -26, -72, 63, -15, 37, -31, 80, 80, -110, -47, -21, -100, -92, -43, 107, -98, 104});
      $s_wAZAAW = $d_hwTfPPWm(new byte[]{16, -27, 65, -65, -79, 101, 14, -86, 122, -46, 36, -22, 1, 115, 49, 72, 100, 102, -95, -75, 123, -97});
      $s_dLEfle = $d_hwTfPPWm(new byte[]{92, 117, -126, 30, 81, -15, 84, -37, -25, -14, -27, 100, -115, -28, 81, 52, -116, -91, 114, -54, 97, -95, 4, -73, -73, -62, 53, -47, 70, 47});
   }

   public void itemStateChanged(Item var1) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      if (var1 == this.e) {
         this.m(this.e.getSelectedIndex());
      }

   }

   // $FF: synthetic method
   private static String $d_hwTfPPWm(byte[] var0) {
      if ($op_BHzKJO != $op_BHzKJO) {
         int var10000 = $op_BHzKJO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-43, 0, -104, -119, -19, -34, 110, 108, -76, 31, 120, 59, 125, 116, 57, -120};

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
}
