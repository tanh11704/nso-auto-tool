import javax.microedition.midlet.MIDlet;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;

public final class F extends MIDletAccess {
   public F(MIDlet var1) {
      super(var1);
      MIDlet.access$002(var1, false);
   }

   public final void startApp() {
      MIDletBridge.setCurrentMIDlet(this.midlet);
      this.midlet.startApp();
   }

   public final void pauseApp() {
      this.midlet.pauseApp();
   }

   public final void destroyApp(boolean var1) {
      if (!MIDlet.access$000(this.midlet)) {
         this.midlet.destroyApp(var1);
      }

      DisplayAccess var2;
      if ((var2 = this.getDisplayAccess()) != null) {
         var2.clean();
         this.setDisplayAccess((DisplayAccess)null);
      }

      MIDletBridge.destroyMIDletContext(MIDletBridge.getMIDletContext(this.midlet));
   }
}
