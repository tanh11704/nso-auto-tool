import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

public final class aZ implements ListSelectionListener {
   private final SwingSelectDevicePanel a;

   public aZ(SwingSelectDevicePanel var1) {
      this.a = var1;
   }

   public final void valueChanged(ListSelectionEvent var1) {
      DeviceEntry var2;
      if ((var2 = (DeviceEntry)SwingSelectDevicePanel.c(this.a).getSelectedValue()) != null) {
         if (var2.isDefaultDevice()) {
            SwingSelectDevicePanel.d(this.a).setEnabled(false);
         } else {
            SwingSelectDevicePanel.d(this.a).setEnabled(true);
         }

         if (var2.canRemove()) {
            SwingSelectDevicePanel.e(this.a).setEnabled(true);
         } else {
            SwingSelectDevicePanel.e(this.a).setEnabled(false);
         }

         this.a.btOk.setEnabled(true);
      } else {
         SwingSelectDevicePanel.d(this.a).setEnabled(false);
         SwingSelectDevicePanel.e(this.a).setEnabled(false);
         this.a.btOk.setEnabled(false);
      }
   }
}
