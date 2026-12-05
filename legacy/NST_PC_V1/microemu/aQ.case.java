import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;

public final class aQ implements ActionListener {
   private final SwingLogConsoleDialog a;

   public aQ(SwingLogConsoleDialog var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      SwingLogConsoleDialog.b(this.a).setText("");
   }
}
