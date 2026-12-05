import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.EventDispatcher$Event;

public final class bW extends EventDispatcher$Event {
   private Runnable b;

   public bW(EventDispatcher var1, Runnable var2) {
      super(var1);
      this.b = var2;
   }

   public final void run() {
      this.b.run();
   }
}
