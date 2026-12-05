import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.microedition.lcdui.Command;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;
import org.microemu.device.j2se.J2SEInputMethod;

public final class aI extends MouseAdapter {
   private final SwingDeviceComponent a;

   public aI(SwingDeviceComponent var1) {
      this.a = var1;
   }

   public final void mousePressed(MouseEvent var1) {
      this.a.requestFocus();
      SwingDeviceComponent.a(this.a, true);
      SwingDeviceComponent.a(this.a, var1.getX());
      SwingDeviceComponent.b(this.a, var1.getY());
      aK.a();
      if (MIDletBridge.getCurrentMIDlet() != null) {
         Device var2;
         J2SEInputMethod var3 = (J2SEInputMethod)(var2 = DeviceFactory.getDevice()).getInputMethod();
         boolean var5 = var2.getDeviceDisplay().isFullScreenMode();
         this.a.c = J2SEDeviceButtonsHelper.getSkinButton(var1);
         if (this.a.c != null) {
            if (this.a.c instanceof SoftButton && !var5) {
               Command var4;
               if ((var4 = ((SoftButton)this.a.c).getCommand()) != null) {
                  MIDletAccess var6;
                  if ((var6 = MIDletBridge.getMIDletAccess()) == null) {
                     return;
                  }

                  DisplayAccess var7;
                  if ((var7 = var6.getDisplayAccess()) == null) {
                     return;
                  }

                  if (var4.equals(CommandManager.CMD_MENU)) {
                     CommandManager.getInstance().commandAction(var4);
                  } else {
                     var7.commandAction(var4, var7.getCurrent());
                  }
               }
            } else {
               var3.buttonPressed(this.a.c, '\u0000');
               aK.a(this.a, this.a.c, var3);
            }

            SwingDeviceComponent.a(this.a, this.a.c.getShape().getBounds());
         }

      }
   }

   public final void mouseReleased(MouseEvent var1) {
      SwingDeviceComponent.a(this.a, false);
      aK.a();
      if (this.a.c != null) {
         if (MIDletBridge.getCurrentMIDlet() != null) {
            J2SEInputMethod var2 = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod();
            J2SEButton var3;
            if ((var3 = J2SEDeviceButtonsHelper.getSkinButton(var1)) != null) {
               var2.buttonReleased(var3, '\u0000');
            }

            this.a.c = null;
            if (var3 != null) {
               SwingDeviceComponent.a(this.a, var3.getShape().getBounds());
            } else {
               this.a.repaint();
            }
         }
      }
   }
}
