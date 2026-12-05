import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.device.impl.Rectangle;

public final class P implements ActionListener {
   // $FF: synthetic field
   final Main a;

   public P(Main var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      if (Main.m(this.a) == null) {
         Main.a(this.a, new SwingLogConsoleDialog(this.a, Main.n(this.a)));
         Main.m(this.a).addWindowListener(new Q(this));
         Main.m(this.a).pack();
         Main.m(this.a).setFocusableWindowState(false);
         Rectangle var2 = Config.getWindow("logConsole", new Rectangle(0, 0, 640, 320));
         Main.m(this.a).setBounds(var2.x, var2.y, var2.width, var2.height);
      }

      Main.m(this.a).setVisible(!Main.m(this.a).isVisible());
   }
}
