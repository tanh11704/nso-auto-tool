import java.awt.Component;
import java.util.Timer;
import java.util.TimerTask;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEInputMethod;

public final class aK extends TimerTask {
   private Timer a;
   private J2SEButton b;
   private J2SEInputMethod c;
   private static aK d;

   private aK() {
   }

   static void a(Component var0, J2SEButton var1, J2SEInputMethod var2) {
      if (d != null) {
         d.cancel();
      }

      (d = new aK()).b = var1;
      d.c = var2;
      d.a = new Timer();
      d.a.scheduleAtFixedRate(d, 500L, 100L);
   }

   static void a() {
      if (d != null) {
         d.c = null;
         if (d.a != null) {
            d.a.cancel();
         }

         d.cancel();
         d = null;
      }

   }

   public static void b() {
      if (d != null && d.c != null) {
         d.c.buttonReleased(d.b, '\u0000');
         a();
      }

   }

   public final void run() {
      if (this.c != null) {
         this.c.buttonPressed(this.b, '\u0000');
      }

   }
}
