import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

public final class aY implements ActionListener {
   private final SwingSelectDevicePanel a;

   public aY(SwingSelectDevicePanel var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      DeviceEntry var4 = (DeviceEntry)SwingSelectDevicePanel.c(this.a).getSelectedValue();

      DeviceEntry var3;
      for(Enumeration var2 = SwingSelectDevicePanel.b(this.a).elements(); var2.hasMoreElements(); Config.changeDeviceEntry(var3)) {
         if ((var3 = (DeviceEntry)var2.nextElement()) == var4) {
            var3.setDefaultDevice(true);
         } else {
            var3.setDefaultDevice(false);
         }
      }

      SwingSelectDevicePanel.c(this.a).repaint();
      SwingSelectDevicePanel.d(this.a).setEnabled(false);
   }
}
