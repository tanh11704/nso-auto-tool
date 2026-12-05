import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.microedition.midlet.MIDletStateChangeException;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;

public final class ag extends WindowAdapter {
   // $FF: synthetic field
   private Main a;

   public ag(Main var1) {
      this.a = var1;
      super();
   }

   public final void windowClosing(WindowEvent var1) {
      Main.y(this.a).actionPerformed((ActionEvent)null);
   }

   public final void windowIconified(WindowEvent var1) {
      MIDletBridge.getMIDletAccess(MIDletBridge.getCurrentMIDlet()).pauseApp();
   }

   public final void windowDeiconified(WindowEvent var1) {
      try {
         MIDletBridge.getMIDletAccess(MIDletBridge.getCurrentMIDlet()).startApp();
      } catch (MIDletStateChangeException var2) {
         System.err.println(var2);
      }
   }
}
