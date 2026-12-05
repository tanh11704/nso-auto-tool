import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Enumeration;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

public final class aX implements ActionListener {
   private final SwingSelectDevicePanel a;

   public aX(SwingSelectDevicePanel var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      DeviceEntry var5 = (DeviceEntry)SwingSelectDevicePanel.c(this.a).getSelectedValue();
      boolean var2 = true;
      Enumeration var3 = SwingSelectDevicePanel.b(this.a).elements();

      while(var3.hasMoreElements()) {
         DeviceEntry var4;
         if ((var4 = (DeviceEntry)var3.nextElement()) != var5 && var4.getFileName() != null && var4.getFileName().equals(var5.getFileName())) {
            var2 = false;
            break;
         }
      }

      if (var2) {
         (new File(Config.getConfigPath(), var5.getFileName())).delete();
      }

      if (var5.isDefaultDevice()) {
         var3 = SwingSelectDevicePanel.b(this.a).elements();

         while(var3.hasMoreElements()) {
            DeviceEntry var7;
            if (!(var7 = (DeviceEntry)var3.nextElement()).canRemove()) {
               var7.setDefaultDevice(true);
               break;
            }
         }
      }

      SwingSelectDevicePanel.b(this.a).removeElement(var5);
      Config.removeDeviceEntry(var5);
   }
}
