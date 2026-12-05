import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Rectangle;

public final class aj implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public aj(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      if (Main.z(this.a) == null) {
         Main.a(this.a, new ResizeDeviceDisplayDialog());
      }

      DeviceDisplayImpl var3 = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay();
      Main.z(this.a).setDeviceDisplaySize(var3.getFullWidth(), var3.getFullHeight());
      if (SwingDialogWindow.show(this.a, "Enter new size...", Main.z(this.a), true)) {
         var3.setDisplayRectangle(new Rectangle(0, 0, Main.z(this.a).getDeviceDisplayWidth(), Main.z(this.a).getDeviceDisplayHeight()));
         ((SwingDisplayComponent)Main.a(this.a).getDisplayComponent()).init();
         MIDletAccess var2;
         if ((var2 = MIDletBridge.getMIDletAccess()) == null) {
            return;
         }

         DisplayAccess var4;
         if ((var4 = var2.getDisplayAccess()) != null) {
            var4.sizeChanged();
            var3.repaint(0, 0, var3.getFullWidth(), var3.getFullHeight());
         }

         this.a.pack();
      }

   }
}
