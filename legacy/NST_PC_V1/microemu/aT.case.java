import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.Logger;

public final class aT implements ActionListener {
   public aT(SwingLogConsoleDialog var1) {
   }

   public final void actionPerformed(ActionEvent var1) {
      Logger.threadDumpToConsole();
   }
}
