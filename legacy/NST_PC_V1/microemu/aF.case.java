import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;

public final class aF implements ActionListener {
   private final ResizeDeviceDisplayDialog a;

   public aF(ResizeDeviceDisplayDialog var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      String var2 = ResizeDeviceDisplayDialog.a(this.a).getText();
      ResizeDeviceDisplayDialog.a(this.a).setText(ResizeDeviceDisplayDialog.b(this.a).getText());
      ResizeDeviceDisplayDialog.b(this.a).setText(var2);
   }
}
