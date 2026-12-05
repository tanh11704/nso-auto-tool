import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBoxMenuItem;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.Logger;

public final class aR implements ActionListener {
   private final JCheckBoxMenuItem a;

   public aR(SwingLogConsoleDialog var1, JCheckBoxMenuItem var2) {
      this.a = var2;
   }

   public final void actionPerformed(ActionEvent var1) {
      Logger.setLocationEnabled(this.a.getState());
      Config.setLogConsoleLocationEnabled(this.a.getState());
   }
}
