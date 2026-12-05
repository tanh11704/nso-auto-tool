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
   private static String $s_tRe33w;
   private Command k;
   // $FF: synthetic field
   private static String $s_8SVgi9;
   private Command i;
   private TextField h;
   private Command l;
   private static K a;
   // $FF: synthetic field
   private static String $s_QenVbA;
   // $FF: synthetic field
   private static String $s_Wdm9YU;
   private Form a;
   // $FF: synthetic field
   private static String $s_DCS47m;
   // $FF: synthetic field
   private static String $s_0fjiUW;
   private Form b;
   // $FF: synthetic field
   private static String $s_10R3ZA;
   private Image f;
   // $FF: synthetic field
   private static String $s_3uH553;
   private ChoiceGroup i;
   // $FF: synthetic field
   private static int $op_vOOFf3;
   // $FF: synthetic field
   private static String $s_SkxdEd;
   // $FF: synthetic field
   private static String $s_kovotn;
   // $FF: synthetic field
   private static int[] $np_2AyRU7;
   // $FF: synthetic field
   private static String $s_St3h4v;
   private static Vector a;
   // $FF: synthetic field
   private static String $s_sDkftj;
   // $FF: synthetic field
   private static String $s_97qhEh;
   private Command h;
   private Command j;

   public K() {
      bs();
      this.h = new Command($s_St3h4v, $np_2AyRU7[0], $np_2AyRU7[1]);
      this.i = new Command($s_Wdm9YU, $np_2AyRU7[1], $np_2AyRU7[1]);
      this.j = new Command($s_DCS47m, $np_2AyRU7[1], $np_2AyRU7[2]);
      this.k = new Command("OK", $np_2AyRU7[3], $np_2AyRU7[1]);
      this.l = new Command($s_tRe33w, $np_2AyRU7[0], $np_2AyRU7[1]);
   }

   static {
      $init_hqwIQb();
      $npi_CAr4gu();
      a = new Vector();
      a = new K();
   }

   public static boolean g(String var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      return a.contains(bG.h(var0));
   }

   // $FF: synthetic method
   private static void $npi_CAr4gu() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      String var0 = $s_10R3ZA;
      int var1 = var0.length() / 4;
      $np_2AyRU7 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_2AyRU7[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_hqwIQb() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      $s_St3h4v = $d_poajTbUx(new byte[]{50, -49, -43, -87, -81, 16});
      $s_Wdm9YU = $d_poajTbUx(new byte[]{54, -42, 56, 100, 96, -19, -14});
      $s_DCS47m = $d_poajTbUx(new byte[]{50, 123, 8, -45, -14, -71});
      $s_tRe33w = $d_poajTbUx(new byte[]{2, 93, 0, 105, 116, -74, 116});
      $s_8SVgi9 = $d_poajTbUx(new byte[]{6, -35, -43, -86, -109, -32, -7, 93, 104, 56, -107, -126, -102, 0, -98, -109, -11, 78, 91, 21, -83, -127});
      $s_3uH553 = $d_poajTbUx(new byte[]{29, -58, -118, -31, 102, -17, 68, 108, 127, 57, 16, -21});
      $s_sDkftj = $d_poajTbUx(new byte[]{35, -55, -73, -85, 126, -17, -69, -22});
      $s_0fjiUW = $d_poajTbUx(new byte[]{-122, 46, 56, 109, -109, -25, -4, 44, 6, -16, 97, -115, -3, -33, 84, -107, -70, 11, -56, -82, 81, 76, 7, -23, 124});
      $s_kovotn = $d_poajTbUx(new byte[]{54, -42, 56, 100, 96, 83, -97, 98, 116, 51, 88, -120, 82, -31, -53, 71, 59, 0, 107, 117, 91, -32, -102, 18, 36, -64, -120, 104, -29, -24, -117, -61, -54, 78, 16, -50, 118});
      $s_QenVbA = $d_poajTbUx(new byte[]{54, 123, 17, -96, -75, -26, 103});
      $s_97qhEh = $d_poajTbUx(new byte[]{-36, -55, -41, -90, -59, -121});
      $s_SkxdEd = $d_poajTbUx(new byte[]{55, -22, -67, -25, -69, 9, 114});
      $s_10R3ZA = $d_poajTbUx(new byte[]{74, -66, 123, 9, -13, 115, 54, -3, -115, -48, -11, 43, 50, 127, 42, 9, -102, 110, -117, -30, -61, 35, 121, 78, 69, -83, -26, 58, 1, -48, -43, 30, 45, 111, -5});
   }

   public final void bu() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_8SVgi9);
         this.b.addCommand(this.h);
         this.b.addCommand(this.i);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_3uH553);
         } catch (Exception var3) {
         }

         this.b = new Form($s_8SVgi9);
         this.i = new ChoiceGroup((String)null, $np_2AyRU7[1]);

         for(int var1 = $np_2AyRU7[4]; var1 < a.size(); ++var1) {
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

   private static void w(String var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   private static void bs() {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      String var0;
      if (!(var0 = a($np_2AyRU7[1], $s_97qhEh)).equals($s_97qhEh)) {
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
   private static String $d_poajTbUx(byte[] var0) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{20, -127, -32, 94, 63, -108, -90, -104, 75, 69, 50, -82, 54, -34, 8, -8};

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

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      if (var1 == this.h) {
         w($s_sDkftj);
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

         Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
         B.o($s_0fjiUW);
      }

      if (var1 == this.i) {
         this.a = new Form($s_kovotn);
         this.a.append(this.h = new TextField($s_QenVbA, (String)null, $np_2AyRU7[5], $np_2AyRU7[4]));
         this.a.addCommand(this.k);
         this.a.addCommand(this.l);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.j) {
         if (var1 == this.l) {
            this.bu();
         }

         if (var1 == this.k) {
            String var9;
            if (!(var9 = this.h.getString()).equals("")) {
               a.addElement(var9);
            }

            this.bu();
            return;
         }
      } else {
         int var7;
         if ((var7 = this.i.getSelectedIndex()) < 0) {
            return;
         }

         String var8 = this.i.getString(var7);

         for(int var6 = $np_2AyRU7[4]; var6 < a.size(); ++var6) {
            String var10 = (String)a.elementAt(var6);
            if (var8.equals(var10)) {
               a.removeElementAt(var6);
               this.bu();
               return;
            }
         }
      }

   }

   private static void a(int var0, String var1) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_sDkftj, (boolean)$np_2AyRU7[1])).getNumRecords()) <= 0) {
            byte[] var4 = new byte[$np_2AyRU7[4]];

            for(int var5 = $np_2AyRU7[4]; var5 < $np_2AyRU7[1] - var3; ++var5) {
               var2.addRecord(var4, $np_2AyRU7[4], $np_2AyRU7[4]);
            }
         }

         byte[] var7 = var1.getBytes($s_SkxdEd);
         var2.setRecord($np_2AyRU7[1], var7, $np_2AyRU7[4], var7.length);
      } catch (Exception var6) {
      }
   }

   private static String a(int var0, String var1) {
      if ($op_vOOFf3 != $op_vOOFf3) {
         int var10000 = $op_vOOFf3;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_sDkftj, (boolean)$np_2AyRU7[1]).getRecord($np_2AyRU7[1]);
         return new String(var2, $s_SkxdEd);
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
}
