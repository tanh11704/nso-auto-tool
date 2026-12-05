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
   private static Vector a;
   private Command l;
   // $FF: synthetic field
   private static String $s_3atoeJ;
   private Image f;
   // $FF: synthetic field
   private static int[] $np_qGGxax;
   // $FF: synthetic field
   private static int $op_nML3hh;
   // $FF: synthetic field
   private static String $s_p6flcR;
   private static J a;
   private ChoiceGroup i;
   private Command j;
   // $FF: synthetic field
   private static String $s_TgiStw;
   // $FF: synthetic field
   private static String $s_6537Xe;
   // $FF: synthetic field
   private static String $s_7HaBrv;
   private Command k;
   private Form a;
   private TextField h;
   // $FF: synthetic field
   private static String $s_mKbUyJ;
   private Form b;
   // $FF: synthetic field
   private static String $s_prUxKv;
   // $FF: synthetic field
   private static String $s_FGOrvO;
   // $FF: synthetic field
   private static String $s_3c4c6p;
   private Command i;
   // $FF: synthetic field
   private static String $s_TpfJBL;
   // $FF: synthetic field
   private static String $s_uC5u74;
   // $FF: synthetic field
   private static String $s_v3HjHf;
   // $FF: synthetic field
   private static String $s_SsuCs7;
   // $FF: synthetic field
   private static String $s_YTfMf5;
   private Command h;

   public J() {
      bs();
      this.h = new Command($s_3c4c6p, $np_qGGxax[0], $np_qGGxax[1]);
      this.i = new Command($s_TpfJBL, $np_qGGxax[1], $np_qGGxax[1]);
      this.j = new Command($s_SsuCs7, $np_qGGxax[1], $np_qGGxax[2]);
      this.k = new Command("OK", $np_qGGxax[3], $np_qGGxax[1]);
      this.l = new Command($s_7HaBrv, $np_qGGxax[0], $np_qGGxax[1]);
   }

   static {
      $init_hFmlO6();
      $npi_QvhAar();
      a = new Vector();
      a = new J();
   }

   public static boolean g(String var0) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      return a.contains(bG.h(var0));
   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      if (var1 == this.h) {
         w($s_mKbUyJ);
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

         Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
         B.o($s_TgiStw);
      }

      if (var1 == this.i) {
         this.a = new Form($s_3atoeJ);
         this.a.append(this.h = new TextField($s_FGOrvO, (String)null, $np_qGGxax[5], $np_qGGxax[4]));
         this.a.addCommand(this.k);
         this.a.addCommand(this.l);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.j) {
         if (var1 == this.l) {
            this.bt();
         }

         if (var1 == this.k) {
            String var9;
            if (!(var9 = this.h.getString()).equals("")) {
               a.addElement(var9);
            }

            this.bt();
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
   private static void $init_hFmlO6() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      $s_3c4c6p = $d_8g3HiZvj(new byte[]{-83, 112, 61, -98, -81, 16});
      $s_TpfJBL = $d_8g3HiZvj(new byte[]{-95, 123, 106, 65, -126, -19, -14});
      $s_SsuCs7 = $d_8g3HiZvj(new byte[]{-83, 28, 122, -104, -14, -71});
      $s_7HaBrv = $d_8g3HiZvj(new byte[]{-35, -30, 98, 94, -74, -74, 116});
      $s_prUxKv = $d_8g3HiZvj(new byte[]{-47, 98, 61, -97, 79, 11, -60, 122, -50, 114, -74, -65, 86, 100, -54, 86, 108, -52, -127, 85, 92, -118});
      $s_v3HjHf = $d_8g3HiZvj(new byte[]{-35, -30, 98, -92, 79, 27, -60, 76, -125, 70, -2, -96, 45, 114, -54, 86, -28, -44, -32, 7, -117, 78, -108, 6, -25, -118, 43, 112, -35, -116, 49, -46, 39, -37, -54, -86, 98, 114, 3, 19, -84, 35, 22, -66, 63, 112, -5, 34, -63, -110, -14, 18, 24, -18, 83, -49, -84, -124, 86, -48, -67, -30, -97, 114, -49, -94, 34, 18, -58, 102, -91, -6, -27, -5, -72, -67, -75});
      $s_6537Xe = $d_8g3HiZvj(new byte[]{-58, 75, -8, -58, -128, 10, 81, -117, -15, 117, 16, -21});
      $s_mKbUyJ = $d_8g3HiZvj(new byte[]{-66, 77, -45, -128, -72, 10, -60, 41});
      $s_TgiStw = $d_8g3HiZvj(new byte[]{81, 83, 106, 90, 79, 18, -7, 75, -8, -70, -30, 25, 37, 95, 4, 90, 37, -84, -102, -101, -115, 79, -14, -23, 124});
      $s_3atoeJ = $d_8g3HiZvj(new byte[]{-95, 123, 106, 65, -126, -90, 26, -119, -54, 123, -5, 28, -58, 53, 90, 85, 37, -97, -64, -86, -15, 64, -75, 66});
      $s_FGOrvO = $d_8g3HiZvj(new byte[]{-95, 28, 113, -123, 113, -26, 103});
      $s_p6flcR = $d_8g3HiZvj(new byte[]{-121, 78, 51, -125, -59, -121});
      $s_uC5u74 = $d_8g3HiZvj(new byte[]{-96, 111, -43, -60, 119, 9, 114});
      $s_YTfMf5 = $d_8g3HiZvj(new byte[]{21, -61, -81, 62, 47, -122, -125, 26, 99, -38, 86, -125, -26, -1, -22, -26, -59, 19, 95, -25, 31, -42, -28, 45, -69, 41, -7, 18, -39, -30, -101, 119, -10, 111, -5});
   }

   private static void w(String var0) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   private static void bs() {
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

   public static J a() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      if (a == null) {
         a = new J();
      }

      return a;
   }

   private static String a(int var0, String var1) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_mKbUyJ, (boolean)$np_qGGxax[1]).getRecord($np_qGGxax[1]);
         return new String(var2, $s_uC5u74);
      } catch (Exception var3) {
         return var1;
      }
   }

   // $FF: synthetic method
   private static String $d_8g3HiZvj(byte[] var0) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{114, 46, -101, 103, 50, 29, -38, 114, 119, 52, -32, 124, 8, 23, 65, 41};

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

   private static void a(int var0, String var1) {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_mKbUyJ, (boolean)$np_qGGxax[1])).getNumRecords()) <= 0) {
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

   public final void bt() {
      if ($op_nML3hh != $op_nML3hh) {
         int var10000 = $op_nML3hh;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_prUxKv);
         this.b.append($s_v3HjHf);
         this.b.addCommand(this.h);
         this.b.addCommand(this.i);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_6537Xe);
         } catch (Exception var3) {
         }

         this.b = new Form($s_prUxKv);
         this.i = new ChoiceGroup((String)null, $np_qGGxax[1]);

         for(int var1 = $np_qGGxax[4]; var1 < a.size(); ++var1) {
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
}
