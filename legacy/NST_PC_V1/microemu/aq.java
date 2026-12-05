import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;

public final class aq implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public aq(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      Main.i(this.a).setEnabled(false);
      synchronized(this.a) {
         Main.g(this.a).finish();
         Main.a(this.a, (AnimatedGifEncoder)null);
      }

      Main.h(this.a).setEnabled(true);
   }
}
