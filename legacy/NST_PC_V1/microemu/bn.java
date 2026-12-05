import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.applet.Main;

public final class bn implements ActionListener {
   private final Main a;

   public bn(Main var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      Main.a(this.a).requestFocus();
   }
}
