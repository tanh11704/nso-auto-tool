import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.cldc.http.Connection;

public final class ar implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public ar(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      Connection.setAllowNetworkConnection(Main.j(this.a).getState());
   }
}
