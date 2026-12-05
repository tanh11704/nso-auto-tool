import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Timer;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Rectangle;

public final class ad extends ComponentAdapter {
   Timer a;
   int b;
   // $FF: synthetic field
   final Main c;

   public ad(Main var1) {
      this.c = var1;
      this.b = 0;
   }

   public final void componentResized(ComponentEvent var1) {
      ++this.b;
      DeviceDisplayImpl var4;
      if ((var4 = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay()).isResizable()) {
         var4.setDisplayRectangle(new Rectangle(0, 0, Main.a(this.c).getWidth(), Main.a(this.c).getHeight()));
         ((SwingDisplayComponent)Main.a(this.c).getDisplayComponent()).init();
         MIDletAccess var2;
         if ((var2 = MIDletBridge.getMIDletAccess()) != null) {
            DisplayAccess var5;
            if ((var5 = var2.getDisplayAccess()) != null) {
               var5.sizeChanged();
               var4.repaint(0, 0, var4.getFullWidth(), var4.getFullHeight());
            }

            Main.a(this.c).revalidate();
            Main.x(this.c).statusBarChanged("New size: " + var4.getFullWidth() + "x" + var4.getFullHeight());
            synchronized(Main.x(this.c)) {
               if (this.a == null) {
                  this.a = new Timer();
               }

               this.a.schedule(new ae(this, this.b), 2000L);
            }
         }
      }
   }
}
