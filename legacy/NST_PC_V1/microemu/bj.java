import java.util.Map;
import org.microemu.app.util.MIDletThread;

public final class bj extends Thread {
   private final Map a;

   public bj(String var1, Map var2) {
      super(var1);
      this.a = var2;
   }

   public final void run() {
      MIDletThread.a(this.a);
   }
}
