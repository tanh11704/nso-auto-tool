import java.util.Vector;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;
import nso.GameMidlet;

public final class L implements CommandListener {
   private Image f;
   // $FF: synthetic field
   private static String $s_02etXX;
   private Command m;
   // $FF: synthetic field
   private static String $s_bCbLl1;
   // $FF: synthetic field
   private static String $s_ETPB6g;
   private Command k;
   // $FF: synthetic field
   private static int $op_7sApec;
   // $FF: synthetic field
   private static String $s_2ULQIT;
   // $FF: synthetic field
   private static String $s_sg0qld;
   // $FF: synthetic field
   private static String $s_fe5Fl8;
   // $FF: synthetic field
   private static String $s_ii3lWe;
   private static L a;
   // $FF: synthetic field
   private static int[] $np_y6cIQT;
   private Form b;
   private Command j;
   private Command l;
   // $FF: synthetic field
   private static String $s_EEwL2e;
   // $FF: synthetic field
   private static String $s_fea6UC;
   // $FF: synthetic field
   private static String $s_p2nJBL;
   private ChoiceGroup i;
   private TextField j;
   private Form a;
   private Command i;
   // $FF: synthetic field
   private static String $s_SKuDJc;
   // $FF: synthetic field
   private static String $s_ou8qND;
   // $FF: synthetic field
   private static String $s_uUyte0;
   private static Vector a;

   public L() {
      br();
      this.i = new Command($s_EEwL2e, $np_y6cIQT[0], $np_y6cIQT[1]);
      this.j = new Command($s_ou8qND, $np_y6cIQT[1], $np_y6cIQT[1]);
      this.k = new Command($s_02etXX, $np_y6cIQT[1], $np_y6cIQT[2]);
      this.l = new Command("OK", $np_y6cIQT[3], $np_y6cIQT[1]);
      this.m = new Command($s_uUyte0, $np_y6cIQT[0], $np_y6cIQT[1]);
   }

   static {
      $init_NfY9Bp();
      $npi_uOc5PI();
      a = new Vector();
      a = new L();
   }

   // $FF: synthetic method
   private static void $npi_uOc5PI() {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      String var0 = $s_ETPB6g;
      int var1 = var0.length() / 4;
      $np_y6cIQT = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_y6cIQT[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_FlwuRAvy(byte[] var0) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-119, 52, -76, -62, -102, 53, 45, 41, 20, 68, 59, 76, -57, 109, 113, -100};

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

   public static boolean g(String var0) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      return a.contains(bH.g(var0));
   }

   private static void a(int var0, String var1) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_fea6UC, (boolean)$np_y6cIQT[1])).getNumRecords()) <= 0) {
            byte[] var4 = new byte[$np_y6cIQT[4]];

            for(int var5 = $np_y6cIQT[4]; var5 < $np_y6cIQT[1] - var3; ++var5) {
               var2.addRecord(var4, $np_y6cIQT[4], $np_y6cIQT[4]);
            }
         }

         byte[] var7 = var1.getBytes($s_p2nJBL);
         var2.setRecord($np_y6cIQT[1], var7, $np_y6cIQT[4], var7.length);
      } catch (Exception var6) {
      }
   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      if (var1 == this.i) {
         v($s_fea6UC);
         if (a.size() <= 0) {
            a($np_y6cIQT[1], "");
         } else {
            StringBuffer var5 = new StringBuffer();

            for(int var3 = $np_y6cIQT[4]; var3 < a.size(); ++var3) {
               String var4 = (String)a.elementAt(var3);
               var5.append(var4 + "-");
            }

            a($np_y6cIQT[1], var5.toString());
         }

         Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
         B.m($s_fe5Fl8);
      }

      if (var1 == this.j) {
         this.a = new Form($s_bCbLl1);
         this.a.append(this.j = new TextField($s_sg0qld, (String)null, $np_y6cIQT[5], $np_y6cIQT[4]));
         this.a.addCommand(this.l);
         this.a.addCommand(this.m);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.k) {
         if (var1 == this.m) {
            this.bt();
         }

         if (var1 == this.l) {
            String var9;
            if (!(var9 = this.j.getString()).equals("")) {
               a.addElement(var9);
            }

            this.bt();
            return;
         }
      } else {
         int var7;
         if ((var7 = this.i.getSelectedIndex()) < 0) {
            return;
         }

         String var8 = this.i.getString(var7);

         for(int var6 = $np_y6cIQT[4]; var6 < a.size(); ++var6) {
            String var10 = (String)a.elementAt(var6);
            if (var8.equals(var10)) {
               a.removeElementAt(var6);
               this.bt();
               return;
            }
         }
      }

   }

   private static void br() {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      String var0;
      if (!(var0 = a($np_y6cIQT[1], $s_2ULQIT)).equals($s_2ULQIT)) {
         String var1 = "-";
         Vector var2 = new Vector();
         String var3 = var1;
         if (!var0.endsWith(var1)) {
            var0 = var0 + var1;
         }

         int var4 = $np_y6cIQT[4];

         for(int var5 = var0.indexOf(var1); var5 != $np_y6cIQT[6]; var5 = var0.indexOf(var3, var4)) {
            var2.addElement(var0.substring(var4, var5));
            var4 = var5 + var3.length();
         }

         String[] var6 = new String[var2.size()];
         var2.copyInto(var6);

         for(int var7 = $np_y6cIQT[4]; var7 < var6.length; ++var7) {
            a.addElement(var6[var7]);
         }
      }

   }

   // $FF: synthetic method
   private static void $init_NfY9Bp() {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      $s_EEwL2e = $d_FlwuRAvy(new byte[]{35, -107, 12, 26, -81, 16});
      $s_ou8qND = $d_FlwuRAvy(new byte[]{31, -86, 89, 95, -81, -19, -14});
      $s_02etXX = $d_FlwuRAvy(new byte[]{35, -63, 73, 16, -14, -71});
      $s_uUyte0 = $d_FlwuRAvy(new byte[]{19, 35, 65, 90, -69, -74, 116});
      $s_ii3lWe = $d_FlwuRAvy(new byte[]{15, -93, 12, 25, 18, -60, -45, 11, 83, 109, -99, -79, -102, -24, -90, 14, -30, -78, -38, -18, -83, -127});
      $s_SKuDJc = $d_FlwuRAvy(new byte[]{122, -102, -53, -62, -83, -59, 120, 88, -90, 106, 16, -21});
      $s_fea6UC = $d_FlwuRAvy(new byte[]{48, -97, 46, 24, -91, -59, -69, -22});
      $s_fe5Fl8 = $d_FlwuRAvy(new byte[]{-113, -14, 89, 86, 18, -51, -48, 24, -83, -91, 105, -78, 63, -43, 92, 0, -69, 113, -87, -107, -112, -96, 61, -23, 124});
      $s_bCbLl1 = $d_FlwuRAvy(new byte[]{31, -86, 89, 95, -81, 57, -75, 86, 95, 100, 110, -73, 82, 23, -47, 82, 56, 68, 10, -50, -102, -60, -110, 38, 15, -107, -66, 23, -19, 32, -79, 94, -53, 18, 113, -50, 118});
      $s_sg0qld = $d_FlwuRAvy(new byte[]{31, -63, 112, 3, 124, -26, 103});
      $s_2ULQIT = $d_FlwuRAvy(new byte[]{53, -97, 14, 29, -59, -121});
      $s_p2nJBL = $d_FlwuRAvy(new byte[]{28, -66, -44, -36, 122, 9, 114});
      $s_ETPB6g = $d_FlwuRAvy(new byte[]{75, 2, -102, -6, 50, 89, 14, -21, 48, -123, -3, 72, 114, -75, -14, -92, -101, -46, 106, 33, 2, 9, 51, 90, -24, -10, -20, -39, -61, 56, -125, 11, 42, 111, -5});
   }

   private static void v(String var0) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   public static L a() {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      if (a == null) {
         a = new L();
      }

      return a;
   }

   private static String a(int var0, String var1) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_fea6UC, (boolean)$np_y6cIQT[1]).getRecord($np_y6cIQT[1]);
         return new String(var2, $s_p2nJBL);
      } catch (Exception var3) {
         return var1;
      }
   }

   public final void bt() {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_ii3lWe);
         this.b.addCommand(this.i);
         this.b.addCommand(this.j);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_SKuDJc);
         } catch (Exception var3) {
         }

         this.b = new Form($s_ii3lWe);
         this.i = new ChoiceGroup((String)null, $np_y6cIQT[1]);

         for(int var1 = $np_y6cIQT[4]; var1 < a.size(); ++var1) {
            String var2 = (String)a.elementAt(var1);
            this.i.append(var2, this.f);
         }

         this.b.append(this.i);
         this.b.addCommand(this.i);
         this.b.addCommand(this.j);
         this.b.addCommand(this.k);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      }
   }
}
