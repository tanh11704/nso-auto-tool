import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.Main;

final class Q extends WindowAdapter {
   // $FF: synthetic field
   private P a;

   Q(P var1) {
      this.a = var1;
      super();
   }

   public final void windowClosing(WindowEvent var1) {
      Main.o(this.a.a).setState(false);
   }
}
