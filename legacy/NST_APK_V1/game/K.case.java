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

public final class K implements CommandListener {
   // $FF: synthetic field
   private static String $s_TdLbDc;
   private Image f;
   // $FF: synthetic field
   private static String $s_c6wEmz;
   private Form a;
   private Command k;
   // $FF: synthetic field
   private static String $s_St3h4v;
   private Command m;
   // $FF: synthetic field
   private static String $s_DCS47m;
   private Command l;
   // $FF: synthetic field
   private static String $s_rFH5c7;
   // $FF: synthetic field
   private static int[] $np_2AyRU7;
   private static K a;
   // $FF: synthetic field
   private static String $s_HVzXRL;
   // $FF: synthetic field
   private static int $op_vOOFf3;
   // $FF: synthetic field
   private static String $s_tRe33w;
   private Command i;
   // $FF: synthetic field
   private static String $s_KiZDwo;
   private static Vector a;
   // $FF: synthetic field
   private static String $s_kV8bpz;
   private TextField j;
   // $FF: synthetic field
   private static String $s_apVNLd;
   // $FF: synthetic field
   private static String $s_L5sqnt;
   private Command j;
   // $FF: synthetic field
   private static String $s_Wdm9YU;
   private ChoiceGroup i;
   private Form b;
   // $FF: synthetic field
   private static String $s_CAI0J7;
   // $FF: synthetic field
   private static String $s_rpdCxQ;

   public K() {
      br();
      this.i = new Command($s_St3h4v, $np_2AyRU7[0], $np_2AyRU7[1]);
      this.j = new Command($s_Wdm9YU, $np_2AyRU7[1], $np_2AyRU7[1]);
      this.k = new Command($s_DCS47m, $np_2AyRU7[1], $np_2AyRU7[2]);
      this.l = new Command("OK", $np_2AyRU7[3], $np_2AyRU7[1]);
      this.m = new Command($s_tRe33w, $np_2AyRU7[0], $np_2AyRU7[1]);
   }

   static {
      $init_hqwIQb();
      $npi_CAr4gu();
      a = new Vector();
      a = new K();
   }

   private static void v(String var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   private static void a(int var0, String var1) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_L5sqnt, (boolean)$np_2AyRU7[1])).getNumRecords()) <= 0) {
            byte[] var4 = new byte[$np_2AyRU7[4]];

            for(int var5 = $np_2AyRU7[4]; var5 < $np_2AyRU7[1] - var3; ++var5) {
               var2.addRecord(var4, $np_2AyRU7[4], $np_2AyRU7[4]);
            }
         }

         byte[] var7 = var1.getBytes($s_CAI0J7);
         var2.setRecord($np_2AyRU7[1], var7, $np_2AyRU7[4], var7.length);
      } catch (Exception var6) {
      }
   }

   private static String a(int var0, String var1) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_L5sqnt, (boolean)$np_2AyRU7[1]).getRecord($np_2AyRU7[1]);
         return new String(var2, $s_CAI0J7);
      } catch (Exception var3) {
         return var1;
      }
   }

   private static void br() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      String var0;
      if (!(var0 = a($np_2AyRU7[1], $s_kV8bpz)).equals($s_kV8bpz)) {
         String var1 = "-";
         Vector var2 = new Vector();
         String var3 = var1;
         if (!var0.endsWith(var1)) {
            var0 = var0 + var1;
         }

         int var4 = $np_2AyRU7[4];

         for(int var5 = var0.indexOf(var1); var5 != $np_2AyRU7[6]; var5 = var0.indexOf(var3, var4)) {
            var2.addElement(var0.substring(var4, var5));
            var4 = var5 + var3.length();
         }

         String[] var6 = new String[var2.size()];
         var2.copyInto(var6);

         for(int var7 = $np_2AyRU7[4]; var7 < var6.length; ++var7) {
            a.addElement(var6[var7]);
         }
      }

   }

   // $FF: synthetic method
   private static void $init_hqwIQb() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      $s_St3h4v = $d_poajTbUx(new byte[]{-82, -108, -93, -65, -81, 16});
      $s_Wdm9YU = $d_poajTbUx(new byte[]{-94, -109, 20, 2, -29, -19, -14});
      $s_DCS47m = $d_poajTbUx(new byte[]{-82, 56, 100, -75, -14, -71});
      $s_tRe33w = $d_poajTbUx(new byte[]{-66, 26, 28, 127, -9, -74, 116});
      $s_c6wEmz = $d_poajTbUx(new byte[]{-78, -102, -93, -68, 16, -60, 82, -39, 81, -87, 59, -40, -95, -55, -24, 93, 15, -24, -97, -106, 92, -118});
      $s_rpdCxQ = $d_poajTbUx(new byte[]{-66, 26, 28, 97, 16, -44, 82, -85, 28, -99, -13, -67, -84, -73, -24, 93, -121, 16, -66, 36, -52, -125, 2, -35, 88, -63, 30, 109, 92, 65, 97, 121, 120, 51, -76, -21, 3, -81, 17, 64, 63, -10, -101, -105, -6, 53, -73, -119, -94, 106, -116, -45, 125, 35, 65, 20, -33, -37, -5, -51, 60, 39, -69, -39, -128, 90, 92, 51, -89, -37, 51, 89, 70, -82, -119, -67, -75});
      $s_KiZDwo = $d_poajTbUx(new byte[]{-103, -125, -26, -121, -27, -57, -57, -24, 74, -88, 16, -21});
      $s_L5sqnt = $d_poajTbUx(new byte[]{-47, -119, -115, -67, -3, -57, -60, 41});
      $s_HVzXRL = $d_poajTbUx(new byte[]{50, -21, 20, 123, 16, -49, 111, -88, 67, -15, -57, 54, -76, -110, 86, 81, 70, 72, -28, -40, -46, -128, -32, -23, 124});
      $s_TdLbDc = $d_poajTbUx(new byte[]{-94, -109, 20, 2, -29, 27, 8, -18, 85, -82, -50, 57, 17, 120, -104, 66, 70, 95, 94, -53, -106, -103, -75, 66});
      $s_rFH5c7 = $d_poajTbUx(new byte[]{-94, 56, 111, 70, 54, -26, 103});
      $s_kV8bpz = $d_poajTbUx(new byte[]{-40, -114, -83, 64, -59, -121});
      $s_CAI0J7 = $d_poajTbUx(new byte[]{-93, -81, -117, -127, 56, 9, 114});
      $s_apVNLd = $d_poajTbUx(new byte[]{118, 123, -47, -33, 112, 123, -111, 121, -4, 17, 91, -100, -15, 50, -56, -51, -90, -85, 33, 4, 64, 43, -14, -54, 36, 124, 72, 11, 64, -89, -73, -36, -87, 111, -5});
   }

   public static boolean g(String var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      return a.contains(bH.g(var0));
   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      if (var1 == this.i) {
         v($s_L5sqnt);
         if (a.size() <= 0) {
            a($np_2AyRU7[1], "");
         } else {
            StringBuffer var5 = new StringBuffer();

            for(int var3 = $np_2AyRU7[4]; var3 < a.size(); ++var3) {
               String var4 = (String)a.elementAt(var3);
               var5.append(var4 + "-");
            }

            a($np_2AyRU7[1], var5.toString());
         }

         Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
         B.m($s_HVzXRL);
      }

      if (var1 == this.j) {
         this.a = new Form($s_TdLbDc);
         this.a.append(this.j = new TextField($s_rFH5c7, (String)null, $np_2AyRU7[5], $np_2AyRU7[4]));
         this.a.addCommand(this.l);
         this.a.addCommand(this.m);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.k) {
         if (var1 == this.m) {
            this.bs();
         }

         if (var1 == this.l) {
            String var9;
            if (!(var9 = this.j.getString()).equals("")) {
               a.addElement(var9);
            }

            this.bs();
            return;
         }
      } else {
         int var7 = this.i.getSelectedIndex();
         String var8 = this.i.getString(var7);
         this.i.delete(var7);

         for(int var6 = $np_2AyRU7[4]; var6 < a.size(); ++var6) {
            String var10 = (String)a.elementAt(var6);
            if (var8.equals(var10)) {
               a.removeElementAt(var6);
               return;
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_poajTbUx(byte[] var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{96, 64, -117, 22, -65, -90, -100, -100, -27, -17, 54, 113, -15, 67, -40, -5};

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

   public final void bs() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_c6wEmz);
         this.b.append($s_rpdCxQ);
         this.b.addCommand(this.i);
         this.b.addCommand(this.j);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_KiZDwo);
         } catch (Exception var3) {
         }

         this.b = new Form($s_c6wEmz);
         this.i = new ChoiceGroup((String)null, $np_2AyRU7[1]);

         for(int var1 = $np_2AyRU7[4]; var1 < a.size(); ++var1) {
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

   public static K a() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      if (a == null) {
         a = new K();
      }

      return a;
   }

   // $FF: synthetic method
   private static void $npi_CAr4gu() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      String var0 = $s_apVNLd;
      int var1 = var0.length() / 4;
      $np_2AyRU7 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_2AyRU7[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
