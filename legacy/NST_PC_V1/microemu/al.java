import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Common;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.MIDletUrlPanel;
import org.microemu.app.ui.swing.SwingDialogWindow;

public final class al implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public al(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      if (Main.d(this.a) == null) {
         Main.a(this.a, new MIDletUrlPanel());
      }

      if (SwingDialogWindow.show(this.a, "Enter MIDlet URL:", Main.d(this.a), true)) {
         Common.openMIDletUrlSafe(Main.d(this.a).getText());
         if (Main.c(this.a) != null) {
            Main.c(this.a).refresh();
         }
      }

   }
}
