import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.Main;

final class O extends WindowAdapter {
   // $FF: synthetic field
   private N a;

   O(N var1) {
      this.a = var1;
      super();
   }

   public final void windowClosing(WindowEvent var1) {
      Main.l(this.a.a).setState(false);
   }
}
