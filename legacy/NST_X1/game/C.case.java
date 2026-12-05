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
   private static String $s_2ynAca;
   // $FF: synthetic field
   private static String $s_LVO4vu;
   // $FF: synthetic field
   private static String $s_IkJKsp;
   // $FF: synthetic field
   private static String $s_r77LCQ;
   // $FF: synthetic field
   private static String $s_FVW2k0;
   // $FF: synthetic field
   private static String $s_HJjmde;
   private final Command b;
   // $FF: synthetic field
   private static int $op_LitLDO;
   // $FF: synthetic field
   private static String $s_GCe9Pz;
   // $FF: synthetic field
   private static String $s_If40p7;
   // $FF: synthetic field
   private static String $s_EoTTqZ;
   // $FF: synthetic field
   private static String $s_KRAby2;
   // $FF: synthetic field
   private static String $s_JMmroQ;
   // $FF: synthetic field
   private static String $s_FHd5hc;
   private final ChoiceGroup c;
   // $FF: synthetic field
   private static String $s_wCYlcD;
   // $FF: synthetic field
   private static String $s_dmRoei;
   private final ChoiceGroup b;
   // $FF: synthetic field
   private static String $s_RPaQcn;
   private final ChoiceGroup a;
   private final TextField a;
   // $FF: synthetic field
   private static String $s_iCu4SF;
   private static C a;
   // $FF: synthetic field
   private static int[] $np_SdniLu;
   private final Command a;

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
      this.a.setSelectedIndex(B.au ? $np_SdniLu[4] : $np_SdniLu[1], (boolean)$np_SdniLu[1]);
      this.append(this.a);
      var10003 = $s_FHd5hc;
      var10004 = $np_SdniLu[3];
      var10005 = new String[$np_SdniLu[3]];
      var10005[$np_SdniLu[4]] = $s_JMmroQ;
      var10005[$np_SdniLu[1]] = $s_If40p7;
      this.b = new ChoiceGroup(var10003, var10004, var10005, (Image[])null);
      this.b.setSelectedIndex($np_SdniLu[4], B.av);
      this.b.setSelectedIndex($np_SdniLu[1], B.aw);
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
            B.o($s_IkJKsp);
         }

         if (var3 != 0 && var4 == $np_SdniLu[1] && var5.length() == 0) {
            var4 = $np_SdniLu[4];
            B.o($s_FVW2k0);
         }

         B.au = (boolean)var3;
         B.aL = var4;
         B.l = var5;
         B.av = (boolean)var6;
         B.aw = var7;
         B.aS();
         if (var3 != 0) {
            B.aI();
         } else {
            B.aJ();
         }
      }

      a = null;
      Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
   }

   // $FF: synthetic method
   private static void $init_683zys() {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      $s_LVO4vu = $d_HKzCDIPp(new byte[]{104, 96, -49, 29, -97, 68, 28, -67, -114, -72, 4});
      $s_2ynAca = $d_HKzCDIPp(new byte[]{87, -47, 19, 27, -119, 63});
      $s_HJjmde = $d_HKzCDIPp(new byte[]{95, 115, -48, 73, 30, 118, 5, -69});
      $s_r77LCQ = $d_HKzCDIPp(new byte[]{95, 101, 34, 80, 30, 112, -30, 119, -128, -117, 110, 30, -30, -96, 85, 64});
      $s_wCYlcD = $d_HKzCDIPp(new byte[]{105, -12, 5, 99, -13, -126, -24, -126, -128, -116, -117, -33, -10, -108, 105, -49, -26});
      $s_KRAby2 = $d_HKzCDIPp(new byte[]{95, -12, 5, 93, -13, -126, -24, -126, -128, -116, -117, -33, -10, -108, 105, -109, 54});
      $s_FHd5hc = $d_HKzCDIPp(new byte[]{95, -42, 10, 23, -97, 69, -29, 54, -39, -18, -59, -73, -14, 73});
      $s_JMmroQ = $d_HKzCDIPp(new byte[]{105, 96, -39, 36, -60, 115});
      $s_If40p7 = $d_HKzCDIPp(new byte[]{83, -12, 4, 121, -26, -126, 30, -66, -122, -117, -43, -72});
      $s_dmRoei = $d_HKzCDIPp(new byte[]{84, -12, 4, 107, -32, -126, 31, -66, -47, -55, 60, -73, -59, -68});
      $s_GCe9Pz = $d_HKzCDIPp(new byte[]{95, 101, 57, 94, 94, 61, 42, -123, -115, 115, -59, -39, 8, 41, 112, -109, 25});
      $s_EoTTqZ = $d_HKzCDIPp(new byte[]{95, 115, -34, 29, -97, 118, 78, -7, -122, -112, -75});
      $s_iCu4SF = $d_HKzCDIPp(new byte[]{95, -42, 21, 28, -97, 112, -29, -48, -78, -115, -117, -53, 106, 32, -80, -119, -37, -72, -46, -127, 18, 21, -5, -13, -37, -32, -47, 26, 93, -126, 70, -19, 16, -101, 124, -58, -66, -99, -92, 37, 84, -57, 99, 122, 92, -70, -97, 120, -127, 25, 10, 96, -54, -2});
      $s_IkJKsp = $d_HKzCDIPp(new byte[]{110, 115, 57, 94, -34, -126, -18, -65, -13, -40, 36, -61, -83, -18, 114, 54, 49, 100, 42, 62, 81, 50, 111, 7, 34, 2, -95, -46, 9, -118, 125, -38, -19, -47, 103, 5});
      $s_FVW2k0 = $d_HKzCDIPp(new byte[]{110, 115, 57, 94, -34, -126, -27, -65, -13, -39, 4, -63, -83, -26, -50, -1, 101, -21, -83, -34, 35, -46, -66, -49, -49, -86, -104, -28, 56, 60, 19, -40, -24, -55, 120, 14, 51, -44, -19, 103, -109, -72, -86, 99, 68, -70, -111, 29, -98, -42, 70, -34, -105});
      $s_RPaQcn = $d_HKzCDIPp(new byte[]{43, 27, 67, -118, 127, -30, -117, 22, 20, 19, -85, 124, 77, 122, 3, 23, -5, -53, -77, 94, 79, -78, -37, 7, -91, -86});
   }

   public static void bl() {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      a = new C();
      Display.getDisplay(GameMidlet.a).setCurrent(a);
   }

   // $FF: synthetic method
   private static String $d_HKzCDIPp(byte[] var0) {
      if ($op_LitLDO != $op_LitLDO) {
         int var10000 = $op_LitLDO;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-103, -121, -34, -78, -2, 50, -111, -78, 27, -72, -111, 103, 99, 84, -121, -75};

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
