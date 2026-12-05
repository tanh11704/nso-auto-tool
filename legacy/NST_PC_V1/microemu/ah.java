import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Common;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.JMRUMenu$MRUActionEvent;
import org.microemu.app.util.MidletURLReference;

public final class ah implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public ah(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      if (var1 instanceof JMRUMenu$MRUActionEvent) {
         Common.openMIDletUrlSafe(((MidletURLReference)((JMRUMenu$MRUActionEvent)var1).getSourceMRU()).getUrl());
         if (Main.c(this.a) != null) {
            Main.c(this.a).refresh();
         }
      }

   }
}
