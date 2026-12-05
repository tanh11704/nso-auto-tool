import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;

public final class as implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public as(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      if (!(Displayable.enableAutoSleep = Main.k(this.a).getState())) {
         Displayable var2;
         if ((var2 = Display.getDisplay(MIDletBridge.getCurrentMIDlet()).getCurrent()) instanceof a) {
            ((a)var2).keyPressed(92);
         }

      } else {
         Displayable.timeClick = System.currentTimeMillis();
      }
   }
}
