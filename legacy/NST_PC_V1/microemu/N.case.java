import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.device.impl.Rectangle;

public final class N implements ActionListener {
   // $FF: synthetic field
   final Main a;

   public N(Main var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      if (Main.c(this.a) == null) {
         Main.a(this.a, new RecordStoreManagerDialog(this.a, this.a.common));
         Main.c(this.a).addWindowListener(new O(this));
         Main.c(this.a).pack();
         Rectangle var2 = Config.getWindow("recordStoreManager", new Rectangle(0, 0, 640, 320));
         Main.c(this.a).setBounds(var2.x, var2.y, var2.width, var2.height);
      }

      Main.c(this.a).setVisible(!Main.c(this.a).isVisible());
   }
}
