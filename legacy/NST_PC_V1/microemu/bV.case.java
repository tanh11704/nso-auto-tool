import java.util.TimerTask;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.j2se.J2SEInputMethod;

public final class bV extends TimerTask {
   private int a;
   private final J2SEInputMethod b;

   public bV(J2SEInputMethod var1, int var2) {
      this.b = var1;
      this.a = var2;
   }

   public final void run() {
      if (this.a != Integer.MIN_VALUE) {
         MIDletAccess var1;
         if ((var1 = MIDletBridge.getMIDletAccess()) == null) {
            return;
         }

         DisplayAccess var2;
         if ((var2 = var1.getDisplayAccess()) == null) {
            return;
         }

         var2.keyReleased(this.a);
         J2SEInputMethod.a(this.b, false);
         this.a = Integer.MIN_VALUE;
      }

   }
}
