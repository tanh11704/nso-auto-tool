import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;

public final class ai implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public ai(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      Main.a(this.a).switchShowMouseCoordinates();
   }
}
