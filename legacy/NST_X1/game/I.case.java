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

public final class I implements CommandListener {
   private static I a;
   // $FF: synthetic field
   private static String $s_R7UMYz;
   private Command l;
   // $FF: synthetic field
   private static String $s_1kg2LF;
   // $FF: synthetic field
   private static String $s_jW8WX1;
   // $FF: synthetic field
   private static String $s_dql0QC;
   private ChoiceGroup i;
   private Image f;
   // $FF: synthetic field
   private static String $s_EbSMky;
   private Command h;
   // $FF: synthetic field
   private static String $s_cbaLmK;
   private Command i;
   private static Vector a;
   // $FF: synthetic field
   private static String $s_jHlhX4;
   // $FF: synthetic field
   private static String $s_bITMmc;
   // $FF: synthetic field
   private static String $s_Eu4RM4;
   // $FF: synthetic field
   private static String $s_4oOgVw;
   // $FF: synthetic field
   private static int[] $np_IMhLnq;
   // $FF: synthetic field
   private static String $s_k5xLq7;
   // $FF: synthetic field
   private static String $s_2TwHBA;
   // $FF: synthetic field
   private static String $s_UyAqwl;
   // $FF: synthetic field
   private static int $op_ENv4c7;
   // $FF: synthetic field
   private static String $s_sRT2Ma;
   private Form a;
   private Command j;
   private Command k;
   private Form b;
   private TextField h;

   public I() {
      bs();
      this.h = new Command($s_sRT2Ma, $np_IMhLnq[0], $np_IMhLnq[1]);
      this.i = new Command($s_Eu4RM4, $np_IMhLnq[1], $np_IMhLnq[1]);
      this.j = new Command($s_jHlhX4, $np_IMhLnq[1], $np_IMhLnq[2]);
      this.k = new Command("OK", $np_IMhLnq[3], $np_IMhLnq[1]);
      this.l = new Command($s_2TwHBA, $np_IMhLnq[0], $np_IMhLnq[1]);
   }

   static {
      $init_UmRv17();
      $npi_4qPb2b();
      a = new Vector();
      a = new I();
   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      if (var1 == this.h) {
         w($s_dql0QC);
         if (a.size() <= 0) {
            a($np_IMhLnq[1], "");
         } else {
            StringBuffer var5 = new StringBuffer();

            for(int var3 = $np_IMhLnq[4]; var3 < a.size(); ++var3) {
               String var4 = (String)a.elementAt(var3);
               var5.append(var4 + "-");
            }

            a($np_IMhLnq[1], var5.toString());
         }

         Display.getDisplay(GameMidlet.a).setCurrent(ci.a);
         B.o($s_bITMmc);
      }

      if (var1 == this.i) {
         this.a = new Form($s_jW8WX1);
         this.a.append(this.h = new TextField($s_1kg2LF, (String)null, $np_IMhLnq[5], $np_IMhLnq[4]));
         this.a.addCommand(this.k);
         this.a.addCommand(this.l);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.j) {
         if (var1 == this.l) {
            this.br();
         }

         if (var1 == this.k) {
            String var9;
            if (!(var9 = this.h.getString()).equals("")) {
               a.addElement(var9);
            }

            this.br();
            return;
         }
      } else {
         int var7 = this.i.getSelectedIndex();
         String var8 = this.i.getString(var7);
         this.i.delete(var7);

         for(int var6 = $np_IMhLnq[4]; var6 < a.size(); ++var6) {
            String var10 = (String)a.elementAt(var6);
            if (var8.equals(var10)) {
               a.removeElementAt(var6);
               return;
            }
         }
      }

   }

   public static I a() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      if (a == null) {
         a = new I();
      }

      return a;
   }

   public final void br() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_R7UMYz);
         this.b.append($s_cbaLmK);
         this.b.addCommand(this.h);
         this.b.addCommand(this.i);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_UyAqwl);
         } catch (Exception var3) {
         }

         this.b = new Form($s_R7UMYz);
         this.i = new ChoiceGroup((String)null, $np_IMhLnq[1]);

         for(int var1 = $np_IMhLnq[4]; var1 < a.size(); ++var1) {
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

   // $FF: synthetic method
   private static void $npi_4qPb2b() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      String var0 = $s_k5xLq7;
      int var1 = var0.length() / 4;
      $np_IMhLnq = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_IMhLnq[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_UmRv17() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      $s_sRT2Ma = $d_zF7h9vyR(new byte[]{-116, -72, 15, 84, -81, 16});
      $s_Eu4RM4 = $d_zF7h9vyR(new byte[]{-120, -79, -38, -105, -62, -19, -14});
      $s_jHlhX4 = $d_zF7h9vyR(new byte[]{-116, 20, -54, 94, -14, -71});
      $s_2TwHBA = $d_zF7h9vyR(new byte[]{-100, 54, -46, -108, -2, -74, 116});
      $s_R7UMYz = $d_zF7h9vyR(new byte[]{-104, -74, 15, 85, -105, 56, -56, -65, 67, -33, 23, -94, 49, -66, 91, -57, -78, 25, -3, 14, 12, 94, 126, 64, 5, 118, -86, 56, -64, -8, 77});
      $s_cbaLmK = $d_zF7h9vyR(new byte[]{-100, 54, -46, 114, -105, 56, -90, -106, 37, -121, -86, -89, -34, 109, 15, -73, 100, 117, 72, 112, -34, -37, 75, 8, 115, 34, 59, -65, -60, 110, 104, -67, -33, 105, -81, -75, -44, -40, -78, -124, -26, -65, 112, 20, -39, -40, -22, 17, 21, -71, -107, 110, -84, -32, -40, -24, 54, -85, -16, -79, 121, 14, -56, 3, 57, -119, 87, -98, 124, -64, -18, -16, -128, -122, 57, -84, 107, -4, -121});
      $s_UyAqwl = $d_zF7h9vyR(new byte[]{-91, -95, 72, 44, -52, 39, 85, 96, 84, -36, 16, -21});
      $s_dql0QC = $d_zF7h9vyR(new byte[]{118, -67, 14, 88, -52, -33, 46, 109, 82, -38, -53});
      $s_bITMmc = $d_zF7h9vyR(new byte[]{24, 89, -38, -104, -105, 63, -51, -96, 109, -121, -93, -89, -34, 65, 15, -74, 100, 100, 42, 121, -15, 100, 54, -23, 124});
      $s_jW8WX1 = $d_zF7h9vyR(new byte[]{-120, -79, -38, -105, -62, -117, 46, 98, 95, -58, -92, -96, 121, 63, -78, -56, -25, 107, -119, -120, -1, 26, -111, -39, 4, 16, 8});
      $s_1kg2LF = $d_zF7h9vyR(new byte[]{-120, 20, -61, 83, -67, -26, 103});
      $s_EbSMky = $d_zF7h9vyR(new byte[]{98, -94, 13, 81, -59, -121});
      $s_4oOgVw = $d_zF7h9vyR(new byte[]{-117, -123, 39, 18, -65, 9, 114});
      $s_k5xLq7 = $d_zF7h9vyR(new byte[]{-44, 41, -103, -12, 119, -85, -121, -33, -26, 103, 55, 13, -103, -95, -99, 18, 4, -7, 105, 45, 71, -5, 40, -18, 46, 8, -90, 18, 42, 76, 108, -125, -75, 111, -5});
   }

   // $FF: synthetic method
   private static String $d_zF7h9vyR(byte[] var0) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-91, 127, -4, 113, 108, 28, -10, -25, -85, -18, 91, 37, -30, 63, 55, 47};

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
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      return a.contains(bG.h(var0));
   }

   private static String a(int var0, String var1) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_dql0QC, (boolean)$np_IMhLnq[1]).getRecord($np_IMhLnq[1]);
         return new String(var2, $s_4oOgVw);
      } catch (Exception var3) {
         return var1;
      }
   }

   private static void bs() {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      String var0;
      if (!(var0 = a($np_IMhLnq[1], $s_EbSMky)).equals($s_EbSMky)) {
         String var1 = "-";
         Vector var2 = new Vector();
         String var3 = var1;
         if (!var0.endsWith(var1)) {
            var0 = var0 + var1;
         }

         int var4 = $np_IMhLnq[4];

         for(int var5 = var0.indexOf(var1); var5 != $np_IMhLnq[6]; var5 = var0.indexOf(var3, var4)) {
            var2.addElement(var0.substring(var4, var5));
            var4 = var5 + var3.length();
         }

         String[] var6 = new String[var2.size()];
         var2.copyInto(var6);

         for(int var7 = $np_IMhLnq[4]; var7 < var6.length; ++var7) {
            a.addElement(var6[var7]);
         }
      }

   }

   private static void w(String var0) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   private static void a(int var0, String var1) {
      if ($op_ENv4c7 != $op_ENv4c7) {
         int var10000 = $op_ENv4c7;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_dql0QC, (boolean)$np_IMhLnq[1])).getNumRecords()) <= 0) {
            byte[] var4 = new byte[$np_IMhLnq[4]];

            for(int var5 = $np_IMhLnq[4]; var5 < $np_IMhLnq[1] - var3; ++var5) {
               var2.addRecord(var4, $np_IMhLnq[4], $np_IMhLnq[4]);
            }
         }

         byte[] var7 = var1.getBytes($s_4oOgVw);
         var2.setRecord($np_IMhLnq[1], var7, $np_IMhLnq[4], var7.length);
      } catch (Exception var6) {
      }
   }
}
