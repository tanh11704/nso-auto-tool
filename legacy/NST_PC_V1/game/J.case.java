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

public final class J implements CommandListener {
   // $FF: synthetic field
   private static String $s_v6rtE5;
   private ChoiceGroup i;
   // $FF: synthetic field
   private static String $s_FGOrvO;
   private static J a;
   private Command i;
   // $FF: synthetic field
   private static int $op_nML3hh;
   private Command k;
   // $FF: synthetic field
   private static String $s_3c4c6p;
   private TextField j;
   private Command l;
   private Form a;
   // $FF: synthetic field
   private static int[] $np_qGGxax;
   // $FF: synthetic field
   private static String $s_SsuCs7;
   // $FF: synthetic field
   private static String $s_7HaBrv;
   // $FF: synthetic field
   private static String $s_6hquB2;
   // $FF: synthetic field
   private static String $s_XuN9IF;
   private static Vector a;
   // $FF: synthetic field
   private static String $s_YTfMf5;
   private Command m;
   private Image f;
   // $FF: synthetic field
   private static String $s_TgiStw;
   // $FF: synthetic field
   private static String $s_uC5u74;
   // $FF: synthetic field
   private static String $s_LyDNqY;
   private Command j;
   private Form b;
   // $FF: synthetic field
   private static String $s_6537Xe;
   // $FF: synthetic field
   private static String $s_TpfJBL;
   // $FF: synthetic field
   private static String $s_p6flcR;

   public J() {
      br();
      this.i = new Command($s_3c4c6p, $np_qGGxax[0], $np_qGGxax[1]);
      this.j = new Command($s_TpfJBL, $np_qGGxax[1], $np_qGGxax[1]);
      this.k = new Command($s_SsuCs7, $np_qGGxax[1], $np_qGGxax[2]);
      this.l = new Command("OK", $np_qGGxax[3], $np_qGGxax[1]);
      this.m = new Command($s_7HaBrv, $np_qGGxax[0], $np_qGGxax[1]);
   }

   static {
      $init_hFmlO6();
      $npi_QvhAar();
      a = new Vector();
      a = new J();
   }

   public static J a() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      if (a == null) {
         a = new J();
      }

      return a;
   }

   // $FF: synthetic method
   private static void $npi_QvhAar() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      String var0 = $s_YTfMf5;
      int var1 = var0.length() / 4;
      $np_qGGxax = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qGGxax[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static String $d_8g3HiZvj(byte[] var0) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{48, 121, -28, 114, -10, 77, 101, 36, -60, -24, -125, 38, -38, 123, 24, 63};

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

   public final void bq() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_6hquB2);
         this.b.append($s_LyDNqY);
         this.b.addCommand(this.i);
         this.b.addCommand(this.j);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_6537Xe);
         } catch (Exception var3) {
         }

         this.b = new Form($s_6hquB2);
         this.i = new ChoiceGroup((String)null, $np_qGGxax[1]);

         for(int var1 = $np_qGGxax[4]; var1 < a.size(); ++var1) {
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

   private static void br() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      String var0;
      if (!(var0 = a($np_qGGxax[1], $s_p6flcR)).equals($s_p6flcR)) {
         String var1 = "-";
         Vector var2 = new Vector();
         String var3 = var1;
         if (!var0.endsWith(var1)) {
            var0 = var0 + var1;
         }

         int var4 = $np_qGGxax[4];

         for(int var5 = var0.indexOf(var1); var5 != $np_qGGxax[6]; var5 = var0.indexOf(var3, var4)) {
            var2.addElement(var0.substring(var4, var5));
            var4 = var5 + var3.length();
         }

         String[] var6 = new String[var2.size()];
         var2.copyInto(var6);

         for(int var7 = $np_qGGxax[4]; var7 < var6.length; ++var7) {
            a.addElement(var6[var7]);
         }
      }

   }

   public static boolean g(String var0) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      return a.contains(bH.g(var0));
   }

   private static void a(int var0, String var1) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_v6rtE5, (boolean)$np_qGGxax[1])).getNumRecords()) <= 0) {
            byte[] var4 = new byte[$np_qGGxax[4]];

            for(int var5 = $np_qGGxax[4]; var5 < $np_qGGxax[1] - var3; ++var5) {
               var2.addRecord(var4, $np_qGGxax[4], $np_qGGxax[4]);
            }
         }

         byte[] var7 = var1.getBytes($s_uC5u74);
         var2.setRecord($np_qGGxax[1], var7, $np_qGGxax[4], var7.length);
      } catch (Exception var6) {
      }
   }

   // $FF: synthetic method
   private static void $init_hFmlO6() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      $s_3c4c6p = $d_8g3HiZvj(new byte[]{-6, 102, 49, 58, -81, 16});
      $s_TpfJBL = $d_8g3HiZvj(new byte[]{-10, 111, -60, -1, 104, -19, -14});
      $s_SsuCs7 = $d_8g3HiZvj(new byte[]{-6, -78, -12, 48, -14, -71});
      $s_7HaBrv = $d_8g3HiZvj(new byte[]{10, -44, -4, -6, 100, -74, 116});
      $s_6hquB2 = $d_8g3HiZvj(new byte[]{6, 84, 49, 57, 29, -28, 29, 104, 105, -63, -55, 54, -6, -19, 41, -17, 60, -57, -61, 96, -118, -98, -85, -103, 47, 104, -124, -84, 11, -8, 77});
      $s_LyDNqY = $d_8g3HiZvj(new byte[]{10, -44, -4, 28, 29, -28, 115, 115, -49, -103, -124, 49, 37, -98, 125, -65, -14, -77, 86, 30, 68, 25, -68, 81, -103, 52, 21, 41, 15, 61, 24, -107, 75, -73, -111, -39, 82, -124, 71, 93, -54, -95, 46, -128, -30, -77, -102, 25, -99, 103, -69, 0, 42, 12, 13, -79, 26, -83, 14, 35, -94, 93, -72, 11, -95, 87, 121, -16, -6, 12, 59, 41, -88, -104, 23, 56, -80, -4, -121});
      $s_6537Xe = $d_8g3HiZvj(new byte[]{45, 127, 118, 66, 106, -27, -90, 57, 124, -34, 16, -21});
      $s_v6rtE5 = $d_8g3HiZvj(new byte[]{-32, 107, 48, 54, 106, -67, -5, 58, 118, -38, -53});
      $s_TgiStw = $d_8g3HiZvj(new byte[]{-122, -121, -60, -10, 29, -99, 30, 121, 119, -103, -99, 49, 37, -86, 125, -66, -14, -126, 52, 21, 95, -64, -29, -23, 124});
      $s_XuN9IF = $d_8g3HiZvj(new byte[]{-10, 111, -60, -1, 104, 73, -5, 63, 101, -40, -102, 52, 66, 108, 2, -32, 115, -71, -105, -26, 101, 90, 122, 6, 44, 16, 8});
      $s_FGOrvO = $d_8g3HiZvj(new byte[]{-10, -78, -19, 3, 59, -26, 103});
      $s_p6flcR = $d_8g3HiZvj(new byte[]{-20, 96, 51, 61, -59, -121});
      $s_uC5u74 = $d_8g3HiZvj(new byte[]{-9, 67, 73, 124, 37, 9, 114});
      $s_YTfMf5 = $d_8g3HiZvj(new byte[]{66, -9, -121, -102, -3, 105, 80, -120, -118, 121, -23, -105, 98, -54, -29, 90, -110, 39, 119, 65, -51, 57, 29, 59, 82, 10, -8, -122, -47, 95, 28, 75, 61, 111, -5});
   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      if (var1 == this.i) {
         v($s_v6rtE5);
         if (a.size() <= 0) {
            a($np_qGGxax[1], "");
         } else {
            StringBuffer var5 = new StringBuffer();

            for(int var3 = $np_qGGxax[4]; var3 < a.size(); ++var3) {
               String var4 = (String)a.elementAt(var3);
               var5.append(var4 + "-");
            }

            a($np_qGGxax[1], var5.toString());
         }

         Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
         B.m($s_TgiStw);
      }

      if (var1 == this.j) {
         this.a = new Form($s_XuN9IF);
         this.a.append(this.j = new TextField($s_FGOrvO, (String)null, $np_qGGxax[5], $np_qGGxax[4]));
         this.a.addCommand(this.l);
         this.a.addCommand(this.m);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.k) {
         if (var1 == this.m) {
            this.bq();
         }

         if (var1 == this.l) {
            String var9;
            if (!(var9 = this.j.getString()).equals("")) {
               a.addElement(var9);
            }

            this.bq();
            return;
         }
      } else {
         int var7 = this.i.getSelectedIndex();
         String var8 = this.i.getString(var7);
         this.i.delete(var7);

         for(int var6 = $np_qGGxax[4]; var6 < a.size(); ++var6) {
            String var10 = (String)a.elementAt(var6);
            if (var8.equals(var10)) {
               a.removeElementAt(var6);
               return;
            }
         }
      }

   }

   private static void v(String var0) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   private static String a(int var0, String var1) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_v6rtE5, (boolean)$np_qGGxax[1]).getRecord($np_qGGxax[1]);
         return new String(var2, $s_uC5u74);
      } catch (Exception var3) {
         return var1;
      }
   }
}
