package nso;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class GameMidlet extends MIDlet {
   public static byte a = 1;
   public static int a = 14444;
   public static String a = "";
   public static GameMidlet a;
   public static byte b = 0;
   public static String[] a;
   public static String[] b;
   public static short[] a;
   public static byte[] a;
   public static int[] a;

   public GameMidlet() {
      .y.ao();
      .cj.a = new .cj();
      .bD.a().a(.bH.a());
      a = this;
      (new .a()).c();
      .bX.hM = 0;
      .a.a = new .bX();
   }

   protected void destroyApp(boolean var1) {
   }

   protected void pauseApp() {
   }

   protected void startApp() {
      if (.cr.dV) {
         .cr.io();
      }

      .cr.ip();
      .B.aL();
      Display.getDisplay(this).setCurrent(.cj.a);
   }

   public static void a(String var0) {
      if (!var0.equals("")) {
         try {
            a.platformRequest(var0);
            a.notifyDestroyed();
            return;
         } catch (Exception var1) {
            var1.printStackTrace();
         }
      }

   }

   public static String a(String var0) {
      InputStream var1 = "".getClass().getResourceAsStream("/".concat(String.valueOf(var0)));

      String var2;
      try {
         byte[] var3 = new byte[var1.available()];
         var1.read(var3);
         var2 = new String(var3, "UTF-8");
      } catch (Exception var4) {
         var2 = "";
      }

      return var2;
   }

   public static void a() {
      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeByte(a.length);

         for(int var2 = 0; var2 < a.length; ++var2) {
            var1.writeUTF(a[var2]);
            var1.writeUTF(b[var2]);
            var1.writeShort(a[var2]);
            var1.writeByte(a[var2]);
            var1.writeInt(a[var2]);
         }

         .bG.a("NJlink", var0.toByteArray());
         var1.close();
         .bW.hW();
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}
