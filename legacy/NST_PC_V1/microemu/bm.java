import javax.microedition.midlet.MIDletStateChangeException;
import org.microemu.MIDletBridge;
import org.microemu.applet.Main;

public final class bm extends Thread {
   private final Main a;

   public bm(Main var1, String var2) {
      super(var2);
      this.a = var1;
   }

   public final void run() {
      try {
         MIDletBridge.getMIDletAccess(Main.b(this.a)).startApp();
      } catch (MIDletStateChangeException var2) {
         System.err.println(var2);
      }
   }
}
