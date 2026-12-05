import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBoxMenuItem;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.StdOutAppender;

public final class aS implements ActionListener {
   private final JCheckBoxMenuItem a;

   public aS(SwingLogConsoleDialog var1, JCheckBoxMenuItem var2) {
      this.a = var2;
   }

   public final void actionPerformed(ActionEvent var1) {
      StdOutAppender.enabled = this.a.getState();
   }
}
