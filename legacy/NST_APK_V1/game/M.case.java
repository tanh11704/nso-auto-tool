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

public final class M implements CommandListener {
   // $FF: synthetic field
   private static String $s_ORTcq5;
   private ChoiceGroup i;
   private Command j;
   private Command i;
   private Image f;
   private Form b;
   // $FF: synthetic field
   private static String $s_6SGSAv;
   private Command m;
   // $FF: synthetic field
   private static String $s_ErYXvN;
   // $FF: synthetic field
   private static int[] $np_LEgh6C;
   private static M a;
   private Form a;
   // $FF: synthetic field
   private static String $s_c0EfDq;
   // $FF: synthetic field
   private static String $s_iZRUeq;
   // $FF: synthetic field
   private static int $op_PZXaed;
   private TextField j;
   // $FF: synthetic field
   private static String $s_hP1xzW;
   // $FF: synthetic field
   private static String $s_WPxdvc;
   private static Vector a;
   // $FF: synthetic field
   private static String $s_PC25mP;
   // $FF: synthetic field
   private static String $s_V9UjPr;
   // $FF: synthetic field
   private static String $s_CB7Ts6;
   private Command l;
   // $FF: synthetic field
   private static String $s_97Kwio;
   // $FF: synthetic field
   private static String $s_vbbZQ5;
   // $FF: synthetic field
   private static String $s_rX1wzu;
   private Command k;

   public M() {
      br();
      this.i = new Command($s_WPxdvc, $np_LEgh6C[0], $np_LEgh6C[1]);
      this.j = new Command($s_c0EfDq, $np_LEgh6C[1], $np_LEgh6C[1]);
      this.k = new Command($s_ORTcq5, $np_LEgh6C[1], $np_LEgh6C[2]);
      this.l = new Command("OK", $np_LEgh6C[3], $np_LEgh6C[1]);
      this.m = new Command($s_V9UjPr, $np_LEgh6C[0], $np_LEgh6C[1]);
   }

   static {
      $init_i0Y7EY();
      $npi_UoNIWR();
      a = new Vector();
      a = new M();
   }

   // $FF: synthetic method
   private static void $npi_UoNIWR() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      String var0 = $s_iZRUeq;
      int var1 = var0.length() / 4;
      $np_LEgh6C = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_LEgh6C[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static void a(int var0, String var1) {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      try {
         RecordStore var2;
         int var3;
         if ((var3 = (var2 = RecordStore.openRecordStore($s_97Kwio, (boolean)$np_LEgh6C[1])).getNumRecords()) <= 0) {
            byte[] var4 = new byte[$np_LEgh6C[4]];

            for(int var5 = $np_LEgh6C[4]; var5 < $np_LEgh6C[1] - var3; ++var5) {
               var2.addRecord(var4, $np_LEgh6C[4], $np_LEgh6C[4]);
            }
         }

         byte[] var7 = var1.getBytes($s_CB7Ts6);
         var2.setRecord($np_LEgh6C[1], var7, $np_LEgh6C[4], var7.length);
      } catch (Exception var6) {
      }
   }

   private static void br() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      String var0;
      if (!(var0 = a($np_LEgh6C[1], $s_PC25mP)).equals($s_PC25mP)) {
         String var1 = "-";
         Vector var2 = new Vector();
         String var3 = var1;
         if (!var0.endsWith(var1)) {
            var0 = var0 + var1;
         }

         int var4 = $np_LEgh6C[4];

         for(int var5 = var0.indexOf(var1); var5 != $np_LEgh6C[6]; var5 = var0.indexOf(var3, var4)) {
            var2.addElement(var0.substring(var4, var5));
            var4 = var5 + var3.length();
         }

         String[] var6 = new String[var2.size()];
         var2.copyInto(var6);

         for(int var7 = $np_LEgh6C[4]; var7 < var6.length; ++var7) {
            a.addElement(var6[var7]);
         }
      }

   }

   public final void commandAction(Command var1, Displayable var2) {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      if (var1 == this.i) {
         v($s_97Kwio);
         if (a.size() <= 0) {
            a($np_LEgh6C[1], "");
         } else {
            StringBuffer var5 = new StringBuffer();

            for(int var3 = $np_LEgh6C[4]; var3 < a.size(); ++var3) {
               String var4 = (String)a.elementAt(var3);
               var5.append(var4 + "-");
            }

            a($np_LEgh6C[1], var5.toString());
         }

         Display.getDisplay(GameMidlet.a).setCurrent(cj.a);
         B.m($s_hP1xzW);
      }

      if (var1 == this.j) {
         this.a = new Form($s_vbbZQ5);
         this.a.append(this.j = new TextField($s_ErYXvN, (String)null, $np_LEgh6C[5], $np_LEgh6C[4]));
         this.a.addCommand(this.l);
         this.a.addCommand(this.m);
         this.a.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.a);
      }

      if (var1 != this.k) {
         if (var1 == this.m) {
            this.bu();
         }

         if (var1 == this.l) {
            String var9;
            if (!(var9 = this.j.getString()).equals("")) {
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

         for(int var6 = $np_LEgh6C[4]; var6 < a.size(); ++var6) {
            String var10 = (String)a.elementAt(var6);
            if (var8.equals(var10)) {
               a.removeElementAt(var6);
               this.bu();
               return;
            }
         }
      }

   }

   private static String a(int var0, String var1) {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      try {
         byte[] var2 = RecordStore.openRecordStore($s_97Kwio, (boolean)$np_LEgh6C[1]).getRecord($np_LEgh6C[1]);
         return new String(var2, $s_CB7Ts6);
      } catch (Exception var3) {
         return var1;
      }
   }

   public final void bu() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      if (a.size() <= 0) {
         this.b = new Form($s_rX1wzu);
         this.b.addCommand(this.i);
         this.b.addCommand(this.j);
         this.b.setCommandListener(this);
         Display.getDisplay(GameMidlet.a).setCurrent(this.b);
      } else {
         try {
            this.f = Image.createImage($s_6SGSAv);
         } catch (Exception var3) {
         }

         this.b = new Form($s_rX1wzu);
         this.i = new ChoiceGroup((String)null, $np_LEgh6C[1]);

         for(int var1 = $np_LEgh6C[4]; var1 < a.size(); ++var1) {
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
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      return a.contains(bH.g(var0));
   }

   private static void v(String var0) {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Exception var1) {
      }
   }

   // $FF: synthetic method
   private static String $d_jzQFoL1T(byte[] var0) {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-20, 80, 38, -119, -108, 124, 9, -53, 114, -110, -97, 25, 6, 88, 19, 127};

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
   private static void $init_i0Y7EY() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      $s_WPxdvc = $d_jzQFoL1T(new byte[]{-51, 45, -34, -91, -81, 16});
      $s_c0EfDq = $d_jzQFoL1T(new byte[]{-55, 42, -93, 102, 74, -19, -14});
      $s_ORTcq5 = $d_jzQFoL1T(new byte[]{-51, -127, -109, -65, -14, -71});
      $s_V9UjPr = $d_jzQFoL1T(new byte[]{-67, -93, -85, 101, 70, -74, 116});
      $s_rX1wzu = $d_jzQFoL1T(new byte[]{-71, 35, -34, -92, -1, -89, -38, -93, -92, -87, -81, 10, 6, 109, 46});
      $s_6SGSAv = $d_jzQFoL1T(new byte[]{-110, 90, 29, -19, -76, -72, 33, -12, -111, -86, 16, -21});
      $s_97Kwio = $d_jzQFoL1T(new byte[]{-43, 41, 56, -89, 76, -72, -67, 57});
      $s_hP1xzW = $d_jzQFoL1T(new byte[]{57, 114, -93, 121, -1, -96, -39, -76, -106, -31, 3, -30, -98, 66, 75, 34, 85, -15, 83, -72, 121, -5, 108, -23, 124});
      $s_vbbZQ5 = $d_jzQFoL1T(new byte[]{-55, 42, -93, 102, 74, -44, 100, -10, -88, -96, 28, 29, 113, 0, 62, -4, -44, -4, -4, 115, 114, 69, -126, -29, -63, -47, 47, -41, 13, -23});
      $s_ErYXvN = $d_jzQFoL1T(new byte[]{-55, -127, -102, -94, -123, -26, 103});
      $s_PC25mP = $d_jzQFoL1T(new byte[]{-45, 87, -40, -96, -59, -121});
      $s_CB7Ts6 = $d_jzQFoL1T(new byte[]{-56, 54, 38, -29, -121, 9, 114});
      $s_iZRUeq = $d_jzQFoL1T(new byte[]{101, -62, 108, -59, -33, 52, 31, 3, 3, -63, -113, 120, 81, -30, -39, 70, -75, 18, -100, 12, -17, 100, 90, 50, -37, 54, -98, 111, 98, 113, 40, -41, -126, 111, -5});
   }

   public static M a() {
      if ($op_PZXaed != $op_PZXaed) {
         int var10000 = $op_PZXaed;
      }

      if (a == null) {
         a = new M();
      }

      return a;
   }
}
