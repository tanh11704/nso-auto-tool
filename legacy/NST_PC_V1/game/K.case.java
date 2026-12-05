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
   private ChoiceGroup i;
   // $FF: synthetic field
   private static String $s_apVNLd;
   // $FF: synthetic field
   private static String $s_TdLbDc;
   private Form a;
   private static K a;
   private Command l;
   // $FF: synthetic field
   private static String $s_KiZDwo;
   // $FF: synthetic field
   private static String $s_c6wEmz;
   // $FF: synthetic field
   private static String $s_HVzXRL;
   // $FF: synthetic field
   private static String $s_Wdm9YU;
   // $FF: synthetic field
   private static String $s_tRe33w;
   private Command k;
   private Command m;
   // $FF: synthetic field
   private static String $s_rpdCxQ;
   // $FF: synthetic field
   private static String $s_DCS47m;
   // $FF: synthetic field
   private static String $s_St3h4v;
   // $FF: synthetic field
   private static String $s_rFH5c7;
   private Image f;
   // $FF: synthetic field
   private static String $s_L5sqnt;
   private TextField j;
   private static Vector a;
   private Command i;
   private Form b;
   // $FF: synthetic field
   private static String $s_CAI0J7;
   // $FF: synthetic field
   private static int $op_vOOFf3;
   // $FF: synthetic field
   private static int[] $np_2AyRU7;
   private Command j;
   // $FF: synthetic field
   private static String $s_kV8bpz;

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

   public static boolean g(String var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      return a.contains(bH.g(var0));
   }

   // $FF: synthetic method
   private static String $d_poajTbUx(byte[] var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-84, 126, -57, -35, 87, 105, -63, 90, -69, -11, 64, 89, 14, -113, 57, -122};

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
   private static void $init_hqwIQb() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      $s_St3h4v = $d_poajTbUx(new byte[]{-39, -96, 81, -40, -81, 16});
      $s_Wdm9YU = $d_poajTbUx(new byte[]{-35, -85, -18, 27, 118, -19, -14});
      $s_DCS47m = $d_poajTbUx(new byte[]{-39, 12, 30, -94, -14, -71});
      $s_tRe33w = $d_poajTbUx(new byte[]{41, 18, -26, 24, 98, -74, 116});
      $s_c6wEmz = $d_poajTbUx(new byte[]{45, -110, 81, -39, -59, 92, 69, -9, 47, -17, 23, 60, 120, -108, -122, 55, 24, -36, -27, 7, 92, -118});
      $s_rpdCxQ = $d_poajTbUx(new byte[]{41, 18, -26, -10, -59, 76, 69, 1, -22, -37, -33, 25, 15, -126, -122, 55, -128, -92, -60, -79, 73, 1, 21, 123, -122, -105, 10, -55, -1, 108, 77, 59, 103, 11, 78, -20, -106, -75, -128, 110, 77, -68, -73, 67, 17, -128, -105, -53, -67, 98, 118, 68, -104, -95, -48, -126, -51, -103, -9, 105, -97, 18, -45, -101, -65, 82, -90, -92, 50, -55, 34, -9, -124, -28, -103, -67, -75});
      $s_KiZDwo = $d_poajTbUx(new byte[]{6, -69, -100, -112, 112, 93, 46, -58, 24, -18, 16, -21});
      $s_L5sqnt = $d_poajTbUx(new byte[]{-50, -67, 119, -38, 120, 93, -60, 41});
      $s_HVzXRL = $d_poajTbUx(new byte[]{-83, 67, -18, 28, -59, 85, 70, 6, 1, -89, -61, -30, 23, -65, 120, 35, -63, 124, 30, -35, 71, 0, 115, -23, 124});
      $s_TdLbDc = $d_poajTbUx(new byte[]{-35, -85, -18, 27, 118, 9, -21, -60, 19, -28, -38, -99, -24, -59, 54, 54, -63, 111, -92, -20, -125, 7, -75, 66});
      $s_rFH5c7 = $d_poajTbUx(new byte[]{-35, 12, 21, -41, 35, -26, 103});
      $s_kV8bpz = $d_poajTbUx(new byte[]{-57, -66, 87, -43, -59, -121});
      $s_CAI0J7 = $d_poajTbUx(new byte[]{-36, -97, 105, -106, 61, 9, 114});
      $s_apVNLd = $d_poajTbUx(new byte[]{113, 51, -93, 120, -27, -23, 0, 87, -118, 71, 55, 120, -56, 31, -26, 71, -95, -29, 83, -111, -43, -71, 69, 96, 34, 58, 88, -17, -5, 18, 23, -44, 22, 111, -5});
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
}
