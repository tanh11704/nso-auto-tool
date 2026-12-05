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
   private static String $s_IkJKsp;
   // $FF: synthetic field
   private static String $s_wCYlcD;
   // $FF: synthetic field
   private static String $s_LVO4vu;
   // $FF: synthetic field
   private static String $s_r77LCQ;
   // $FF: synthetic field
   private static int[] $np_SdniLu;
   // $FF: synthetic field
   private static String $s_JMmroQ;
   private final ChoiceGroup b;
   // $FF: synthetic field
   private static String $s_iCu4SF;
   private final TextField a;
   // $FF: synthetic field
   private static String $s_EoTTqZ;
   // $FF: synthetic field
   private static String $s_dmRoei;
   // $FF: synthetic field
   private static String $s_HJjmde;
   // $FF: synthetic field
   private static String $s_GCe9Pz;
   // $FF: synthetic field
   private static String $s_2ynAca;
   private final Command b;
   private final ChoiceGroup a;
   // $FF: synthetic field
   private static String $s_If40p7;
   private final ChoiceGroup c;
   // $FF: synthetic field
   private static String $s_FHd5hc;
   // $FF: synthetic field
   private static String $s_FVW2k0;
   private final Command a;
   // $FF: synthetic field
   private static String $s_RPaQcn;
   // $FF: synthetic field
   private static int $op_LitLDO;
   private static C a;
   // $FF: synthetic field
   private static String $s_KRAby2;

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
      byte[] var7 = new byte[]{-47, 36, 46, -43, 121, 83, 52, 62, 4, -116, -90, 36, 91, -20, -47, 7};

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
   private static void $init_683zys() {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      $s_LVO4vu = $d_HKzCDIPp(new byte[]{-57, 50, -100, 103, -86, -64, 11, -122, 38, -72, 4});
      $s_2ynAca = $d_HKzCDIPp(new byte[]{-56, 65, -32, 105, -119, 63});
      $s_HJjmde = $d_HKzCDIPp(new byte[]{-16, 39, -93, -69, 41, -78, 5, -69});
      $s_r77LCQ = $d_HKzCDIPp(new byte[]{-16, 61, 49, -84, 41, -76, 57, 124, 52, -81, 103, -101, 102, 94, 85, 64});
      $s_wCYlcD = $d_HKzCDIPp(new byte[]{-58, -82, -42, -95, -34, 6, 55, -111, 52, -96, -56, -40, 114, 42, -46, -49, -26});
      $s_KRAby2 = $d_HKzCDIPp(new byte[]{-16, -82, -42, -89, -34, 6, 55, -111, 52, -96, -56, -40, 114, 42, -46, -109, 54});
      $s_FHd5hc = $d_HKzCDIPp(new byte[]{-16, 76, -39, 109, -86, -61, 62, 61, -13, 66, 26, 0, -14, 73});
      $s_JMmroQ = $d_HKzCDIPp(new byte[]{-58, 50, -86, 24, -60, 115});
      $s_If40p7 = $d_HKzCDIPp(new byte[]{-52, -82, -41, 75, -47, 6, 5, -123, 62, -81, -43, -72});
      $s_dmRoei = $d_HKzCDIPp(new byte[]{-53, -82, -41, 89, -17, 6, 10, -123, -117, 109, 21, 0, -59, -68});
      $s_GCe9Pz = $d_HKzCDIPp(new byte[]{-16, 61, -54, -90, 105, 123, 113, -114, 39, -9, 26, -46, -68, -25, -37, -109, 25});
      $s_EoTTqZ = $d_HKzCDIPp(new byte[]{-16, 39, -83, 103, -86, -78, 85, -54, 62, -112, -75});
      $s_iCu4SF = $d_HKzCDIPp(new byte[]{-16, 76, -26, 96, -86, -76, 62, 35, -22, -95, -56, -60, -98, -34, -101, -29, -12, -22, -63, 99, 29, -109, -90, -32, 113, 36, -114, 23, 41, -68, -23, -89, 79, 79, 15, -2, -119, -37, -61, 46, 8, -37, -96, 119, -56, -108, 64, -14, -34, 73, -7, -100, -54, -2});
      $s_IkJKsp = $d_HKzCDIPp(new byte[]{-63, 39, -54, -90, -23, 6, 53, -124, -87, 28, 61, -52, -39, 32, -91, 112, -114, -66, 89, 6, 88, -10, 58, 12, 122, 6, -66, 95, -99, -92, -58, -76, 66, -127, 103, 5});
      $s_FVW2k0 = $d_HKzCDIPp(new byte[]{-63, 39, -54, -90, -23, 6, 0, -124, -87, 29, 93, -54, -39, 24, 113, 41, 58, 63, -34, -90, 14, 86, 101, -12, 101, 110, 89, 81, -116, -14, 36, -78, 71, -103, 11, 54, 30, 16, -8, 108, -55, 124, -21, 108, -64, -108, 58, 87, 49, 12, 53, -34, -105});
      $s_RPaQcn = $d_HKzCDIPp(new byte[]{4, -113, 16, -6, 74, 38, -106, 29, 72, -41, -88, 121, -7, -108, 52, -111, -44, 95, -32, 38, 122, 118, -58, 12, -91, -86});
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
}
