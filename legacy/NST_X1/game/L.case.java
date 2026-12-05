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
   private static Vector a;
   private Command i;
   // $FF: synthetic field
   private static String $s_fe5Fl8;
   private TextField h;
   // $FF: synthetic field
   private static String $s_YuJDhE;
   private Command l;
   // $FF: synthetic field
   private static String $s_SKuDJc;
   private ChoiceGroup i;
   // $FF: synthetic field
   private static String $s_uUyte0;
   // $FF: synthetic field
   private static String $s_ETPB6g;
   // $FF: synthetic field
   private static String $s_ou8qND;
   private Command j;
   // $FF: synthetic field
   private static String $s_02etXX;
   private Form a;
   // $FF: synthetic field
   private static int[] $np_y6cIQT;
   // $FF: synthetic field
   private static String $s_qrSAN0;
   // $FF: synthetic field
   private static String $s_sg0qld;
   // $FF: synthetic field
   private static String $s_0zBndK;
   // $FF: synthetic field
   private static String $s_p2nJBL;
   // $FF: synthetic field
   private static String $s_2ULQIT;
   // $FF: synthetic field
   private static int $op_7sApec;
   private Image f;
   private Command k;
   private Command h;
   // $FF: synthetic field
   private static String $s_EEwL2e;
   private Form b;
   private static L a;

   public L() {
      bs();
      this.h = new Command($s_EEwL2e, $np_y6cIQT[0], $np_y6cIQT[1]);
      this.i = new Command($s_ou8qND, $np_y6cIQT[1], $np_y6cIQT[1]);
      this.j = new Command($s_02etXX, $np_y6cIQT[1], $np_y6cIQT[2]);
      this.k = new Command("OK", $np_y6cIQT[3], $np_y6cIQT[1]);
      this.l = new Command($s_uUyte0, $np_y6cIQT[0], $np_y6cIQT[1]);
   }

   static {
      $init_NfY9Bp();
      $npi_uOc5PI();
      a = new Vector();
      a = new L();
   }

   private static String a(int var0, String var1) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_YuJDhE, (boolean)$np_y6cIQT[1]).getRecord($np_y6cIQT[1]);
         return new String(var2, $s_p2nJBL);
      } catch (Exception var3) {
         return var1;
      }
   }

   // $FF: synthetic method
   private static void $init_NfY9Bp() {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      $s_EEwL2e = $d_FlwuRAvy(new byte[]{46, 108, -66, -23, -81, 16});
      $s_ou8qND = $d_FlwuRAvy(new byte[]{42, 107, -29, 44, -31, -19, -14});
      $s_02etXX = $d_FlwuRAvy(new byte[]{46, 0, -13, -29, -14, -71});
      $s_uUyte0 = $d_FlwuRAvy(new byte[]{30, -30, -21, 41, -35, -74, 116});
      $s_qrSAN0 = $d_FlwuRAvy(new byte[]{26, 98, -66, -22, -76, -41, -23, 92, 56, 26, -99, -15, 115, 109, 46});
      $s_SKuDJc = $d_FlwuRAvy(new byte[]{1, 123, 125, -79, -29, -40, 2, 13, 39, 27, 16, -21});
      $s_YuJDhE = $d_FlwuRAvy(new byte[]{70, 104, 88, -21, -37, -40, -67, 57});
      $s_fe5Fl8 = $d_FlwuRAvy(new byte[]{-102, 83, -29, 37, -76, -48, -22, 77, 46, 82, -15, -103, -53, -62, 68, 105, 38, -80, 19, -26, -42, -101, 95, -23, 124});
      $s_0zBndK = $d_FlwuRAvy(new byte[]{42, 107, -29, 44, -31, 4, 71, 3, 60, 17, -56, -28, -88, 4, -37, -41, -89, -67, -4, 63, -23, 21, -63, 28, 119, 98, 125, 46, 13, -23});
      $s_sg0qld = $d_FlwuRAvy(new byte[]{42, 0, -6, -16, -110, -26, 103});
      $s_2ULQIT = $d_FlwuRAvy(new byte[]{64, 118, -72, -18, -59, -121});
      $s_p2nJBL = $d_FlwuRAvy(new byte[]{43, -105, 102, -81, -100, 9, 114});
      $s_ETPB6g = $d_FlwuRAvy(new byte[]{-42, -61, 44, -119, 84, 100, 44, -4, -107, 114, 125, 7, -120, -94, -6, 13, 6, 19, -36, 82, 100, 52, 105, -49, 77, -121, -18, -106, 63, 55, -123, -98, 49, 111, -5});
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

   private static void w(String var0) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   private static void a(int var0, String var1) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_YuJDhE, (boolean)$np_y6cIQT[1])).getNumRecords()) <= 0) {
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

      if (var1 == this.h) {
         w($s_YuJDhE);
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

         Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
         B.o($s_fe5Fl8);
      }

      if (var1 == this.i) {
         this.a = new Form($s_0zBndK);
         this.a.append(this.h = new TextField($s_sg0qld, (String)null, $np_y6cIQT[5], $np_y6cIQT[4]));
         this.a.addCommand(this.k);
         this.a.addCommand(this.l);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.j) {
         if (var1 == this.l) {
            this.bv();
         }

         if (var1 == this.k) {
            String var9;
            if (!(var9 = this.h.getString()).equals("")) {
               a.addElement(var9);
            }

            this.bv();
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
               this.bv();
               return;
            }
         }
      }

   }

   public static boolean g(String var0) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      return a.contains(bG.h(var0));
   }

   private static void bs() {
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

   public final void bv() {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_qrSAN0);
         this.b.addCommand(this.h);
         this.b.addCommand(this.i);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_SKuDJc);
         } catch (Exception var3) {
         }

         this.b = new Form($s_qrSAN0);
         this.i = new ChoiceGroup((String)null, $np_y6cIQT[1]);

         for(int var1 = $np_y6cIQT[4]; var1 < a.size(); ++var1) {
            String var2 = (String)a.elementAt(var1);
            this.i.append(var2, this.f);
         }

         this.b.append(this.i);
         this.b.addCommand(this.h);
         this.b.addCommand(this.i);
         this.b.addCommand(this.j);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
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

   // $FF: synthetic method
   private static String $d_FlwuRAvy(byte[] var0) {
      if ($op_7sApec != $op_7sApec) {
         int var10000 = $op_7sApec;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{84, -96, -106, -126, 110, 36, 1, -56, 39, -111, 110, -38, -36, 99, 104, 14};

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
