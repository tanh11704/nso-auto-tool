import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;

public final class U implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public U(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      if (SwingDialogWindow.show(this.a, "Select device...", this.a.selectDevicePanel, true)) {
         if (this.a.selectDevicePanel.getSelectedDeviceEntry().equals(Main.q(this.a))) {
            return;
         }

         int var4 = 1;
         if (MIDletBridge.getCurrentMIDlet() != this.a.common.getLauncher()) {
            var4 = JOptionPane.showConfirmDialog(this.a, "Changing device may trigger MIDlet to the unpredictable state and restart of MIDlet is recommended. \nDo you want to restart the MIDlet? All MIDlet data will be lost.", "Question?", 0, 3);
         }

         if (!this.a.setDevice(this.a.selectDevicePanel.getSelectedDeviceEntry())) {
            return;
         }

         if (var4 == 0) {
            try {
               this.a.common.initMIDlet(true);
               return;
            } catch (Exception var3) {
               System.err.println(var3);
               return;
            }
         }

         DeviceDisplay var5 = DeviceFactory.getDevice().getDeviceDisplay();
         DisplayAccess var2;
         if ((var2 = MIDletBridge.getMIDletAccess().getDisplayAccess()) != null) {
            var2.sizeChanged();
            var5.repaint(0, 0, var5.getFullWidth(), var5.getFullHeight());
         }
      }

   }
}
