import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import nso.GameMidlet;

public final class C extends Form implements CommandListener {
   // $FF: synthetic field
   private static String $s_LVO4vu;
   // $FF: synthetic field
   private static String $s_GCe9Pz;
   private final ChoiceGroup a;
   private final ChoiceGroup c;
   private final TextField a;
   // $FF: synthetic field
   private static String $s_If40p7;
   // $FF: synthetic field
   private static String $s_FVW2k0;
   // $FF: synthetic field
   private static String $s_EoTTqZ;
   // $FF: synthetic field
   private static String $s_2ynAca;
   // $FF: synthetic field
   private static String $s_HJjmde;
   // $FF: synthetic field
   private static String $s_iCu4SF;
   // $FF: synthetic field
   private static String $s_r77LCQ;
   // $FF: synthetic field
   private static String $s_FHd5hc;
   private final Command b;
   // $FF: synthetic field
   private static String $s_RPaQcn;
   // $FF: synthetic field
   private static int[] $np_SdniLu;
   // $FF: synthetic field
   private static String $s_JMmroQ;
   private static C a;
   private final Command a;
   private final ChoiceGroup b;
   // $FF: synthetic field
   private static String $s_KRAby2;
   // $FF: synthetic field
   private static int $op_LitLDO;
   // $FF: synthetic field
   private static String $s_dmRoei;
   // $FF: synthetic field
   private static String $s_IkJKsp;
   // $FF: synthetic field
   private static String $s_wCYlcD;

   private C() {
      super($s_LVO4vu);
      this.a = new Command($s_2ynAca, $np_SdniLu[0], $np_SdniLu[1]);
      this.b = new Command($s_HJjmde, $np_SdniLu[2], $np_SdniLu[3]);
      String var10003 = $s_r77LCQ;
      int var10004 = $np_SdniLu[1];
      String[] var10005 = new String[$np_SdniLu[3]];
      var10005[$np_SdniLu[4]] = $s_wCYlcD;
      var10005[$np_SdniLu[1]] = $s_KRAby2;
      this.a = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.a.setSelectedIndex(B.as ? $np_SdniLu[4] : $np_SdniLu[1], (boolean)$np_SdniLu[1]);
      this.append(this.a);
      var10003 = $s_FHd5hc;
      var10004 = $np_SdniLu[3];
      var10005 = new String[$np_SdniLu[3]];
      var10005[$np_SdniLu[4]] = $s_JMmroQ;
      var10005[$np_SdniLu[1]] = $s_If40p7;
      this.b = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.b.setSelectedIndex($np_SdniLu[4], B.at);
      this.b.setSelectedIndex($np_SdniLu[1], B.au);
      this.append(this.b);
      var10003 = $s_dmRoei;
      var10004 = $np_SdniLu[1];
      var10005 = new String[$np_SdniLu[3]];
      var10005[$np_SdniLu[4]] = $s_GCe9Pz;
      var10005[$np_SdniLu[1]] = $s_EoTTqZ;
      this.c = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.c.setSelectedIndex(B.aL == $np_SdniLu[1] ? $np_SdniLu[1] : $np_SdniLu[4], (boolean)$np_SdniLu[1]);
      this.append(this.c);
      this.a = new TextField($s_iCu4SF, B.l == null ? "" : B.l, $np_SdniLu[5], $np_SdniLu[4]);
      this.append(this.a);
      this.addCommand(this.a);
      this.addCommand(this.b);
      this.setCommandListener(this);
   }

   static {
      $init_683zys();
      $npi_1ingU6();
   }

   // $FF: synthetic method
   private static String $d_HKzCDIPp(byte[] var0) {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{3, 124, 64, 25, 22, -86, -109, 0, -114, 127, 46, -81, 4, 32, 34, 5};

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
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      if (var1 == this.a) {
         int var3 = this.a.getSelectedIndex() == 0 ? $np_SdniLu[1] : $np_SdniLu[4];
         int var4 = this.c.getSelectedIndex();
         String var5 = this.a.getString().trim();
         int var6 = this.b.isSelected($np_SdniLu[4]);
         boolean var7 = this.b.isSelected($np_SdniLu[1]);
         if (var3 != 0 && var6 == 0 && !var7) {
            var6 = $np_SdniLu[1];
            B.m($s_IkJKsp);
         }

         if (var3 != 0 && var4 == $np_SdniLu[1] && var5.length() == 0) {
            var4 = $np_SdniLu[4];
            B.m($s_FVW2k0);
         }

         B.as = (boolean)var3;
         B.aL = var4;
         B.l = var5;
         B.at = (boolean)var6;
         B.au = var7;
         B.aQ();
         if (var3 != 0) {
            B.aH();
         } else {
            B.aI();
         }
      }

      a = null;
      Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
   }

   public static void bj() {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      a = new C();
      Display.getDisplay(GameMidlet.a).setCurrent(a);
   }

   // $FF: synthetic method
   private static void $npi_1ingU6() {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      String var0 = $s_RPaQcn;
      int var1 = var0.length() / 4;
      $np_SdniLu = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_SdniLu[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_683zys() {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      $s_LVO4vu = $d_HKzCDIPp(new byte[]{93, -46, -46, 33, 7, -34, 102, 43, 51, -72, 4});
      $s_2ynAca = $d_HKzCDIPp(new byte[]{86, 97, -106, 39, -119, 63});
      $s_HJjmde = $d_HKzCDIPp(new byte[]{78, -57, -55, 117, -122, -52, 5, -69});
      $s_r77LCQ = $d_HKzCDIPp(new byte[]{78, -51, 71, 122, -122, -54, -108, 109, -59, -46, 12, -36, -15, -47, 85, 64});
      $s_wCYlcD = $d_HKzCDIPp(new byte[]{92, 126, -100, 111, -69, 24, -102, 56, -59, -37, -77, -99, -27, 13, -108, -49, -26});
      $s_KRAby2 = $d_HKzCDIPp(new byte[]{78, 126, -100, 97, -69, 24, -102, 56, -59, -37, -77, -99, -27, 13, -108, -109, 54});
      $s_FHd5hc = $d_HKzCDIPp(new byte[]{78, 28, -97, 59, 7, -33, -107, -84, -114, 57, 97, 101, -14, 73});
      $s_JMmroQ = $d_HKzCDIPp(new byte[]{92, -46, -64, -42, -60, 115});
      $s_If40p7 = $d_HKzCDIPp(new byte[]{82, 126, -99, 5, 78, 24, 104, 36, 59, -46, -43, -72});
      $s_dmRoei = $d_HKzCDIPp(new byte[]{73, 126, -99, 23, 72, 24, 105, 36, -106, 28, 94, 101, -59, -68});
      $s_GCe9Pz = $d_HKzCDIPp(new byte[]{78, -51, 96, 96, -58, -73, 92, 35, 50, -86, 97, -101, 91, 88, -109, -109, 25});
      $s_EoTTqZ = $d_HKzCDIPp(new byte[]{78, -57, -61, 33, 7, -52, 56, -25, 59, -112, -75});
      $s_iCu4SF = $d_HKzCDIPp(new byte[]{78, 28, -116, 46, 7, -54, -107, -114, -9, -40, -77, -87, 121, 81, -45, -66, -22, 26, -73, -83, -70, -113, -115, 73, 96, 71, -11, 120, 72, 19, -95, -6, -43, 31, 101, -56, 38, 23, -18, -125, 9, -122, -53, 56, 79, 43, 106, -81, -60, -71, -97, 74, -54, -2});
      $s_IkJKsp = $d_HKzCDIPp(new byte[]{95, -57, 96, 96, 70, 24, -104, 37, -88, 15, 70, -111, -72, 7, -115, 33, 116, -18, 63, 64, -7, -88, 25, 29, 103, 101, -59, 0, 20, 27, 72, -19, -48, 97, 103, 5});
      $s_FVW2k0 = $d_HKzCDIPp(new byte[]{95, -57, 96, 96, 70, 24, 111, 37, -88, 12, 38, -109, -72, 31, -7, 104, -72, 111, -76, -32, -85, 72, -56, 85, -108, -3, 34, 54, -21, -43, 110, -17, -35, 105, 97, 112, -69, 110, -105, 93, -56, 111, -112, 49, 87, 43, 108, 10, -81, 124, 91, -34, -105});
      $s_RPaQcn = $d_HKzCDIPp(new byte[]{26, 95, 38, -76, 39, 120, -3, 76, 73, 74, -45, 62, -104, -85, 62, -64, -54, -113, -42, 96, 23, 40, -83, 29, -91, -86});
   }
}
