import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.ui.swing.SwingDialogPanel;

public final class aM extends WindowAdapter {
   private final SwingDialogPanel a;

   public aM(SwingDialogPanel var1) {
      this.a = var1;
   }

   public final void windowClosing(WindowEvent var1) {
      this.a.a = false;
      this.a.hideNotify();
   }
}
