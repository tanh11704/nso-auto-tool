import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;

public final class am implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public am(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      this.a.common.startLauncher(MIDletBridge.getMIDletContext());
   }
}
