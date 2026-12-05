import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Screen;
import javax.swing.SwingUtilities;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEInputMethod;

public final class aN extends MouseAdapter {
   private final SwingDisplayComponent a;

   public aN(SwingDisplayComponent var1) {
      this.a = var1;
   }

   public final void mousePressed(MouseEvent var1) {
      SwingDisplayComponent.a(this.a).requestFocus();
      SwingDisplayComponent.a(this.a, var1.getPoint());
      if (MIDletBridge.getCurrentMIDlet() != null) {
         if (SwingUtilities.isMiddleMouseButton(var1)) {
            KeyEvent var7 = new KeyEvent(SwingDisplayComponent.a(this.a), 0, System.currentTimeMillis(), 0, 10, '\uffff');
            SwingDisplayComponent.a(this.a).keyPressed(var7);
            SwingDisplayComponent.a(this.a).keyReleased(var7);
         } else {
            Device var2;
            J2SEInputMethod var3 = (J2SEInputMethod)(var2 = DeviceFactory.getDevice()).getInputMethod();
            boolean var4 = var2.getDeviceDisplay().isFullScreenMode();
            if (var2.hasPointerEvents()) {
               if (!var4) {
                  Iterator var8 = var2.getSoftButtons().iterator();

                  while(var8.hasNext()) {
                     SoftButton var5;
                     Rectangle var6;
                     if ((var5 = (SoftButton)var8.next()).isVisible() && (var6 = var5.getPaintable()) != null && var6.contains(var1.getX(), var1.getY())) {
                        SwingDisplayComponent.a(this.a, var5);
                        var5.setPressed(true);
                        this.a.repaintRequest(var6.x, var6.y, var6.width, var6.height);
                        break;
                     }
                  }
               }

               Point var9 = SwingDisplayComponent.a(var2.getDeviceDisplay(), var1.getPoint());
               var3.pointerPressed(var9.x, var9.y);
            }

         }
      }
   }

   public final void mouseReleased(MouseEvent var1) {
      if (MIDletBridge.getCurrentMIDlet() != null) {
         Device var2;
         J2SEInputMethod var3 = (J2SEInputMethod)(var2 = DeviceFactory.getDevice()).getInputMethod();
         boolean var4 = var2.getDeviceDisplay().isFullScreenMode();
         if (var2.hasPointerEvents()) {
            if (!var4) {
               if (SwingDisplayComponent.b(this.a) != null && SwingDisplayComponent.b(this.a).isPressed()) {
                  SwingDisplayComponent.b(this.a).setPressed(false);
                  Rectangle var7;
                  if ((var7 = SwingDisplayComponent.b(this.a).getPaintable()) != null) {
                     this.a.repaintRequest(var7.x, var7.y, var7.width, var7.height);
                     if (var7.contains(var1.getX(), var1.getY())) {
                        MIDletAccess var8;
                        if ((var8 = MIDletBridge.getMIDletAccess()) == null) {
                           return;
                        }

                        DisplayAccess var9;
                        if ((var9 = var8.getDisplayAccess()) == null) {
                           return;
                        }

                        Displayable var5 = var9.getCurrent();
                        Command var6;
                        if ((var6 = SwingDisplayComponent.b(this.a).getCommand()) != null) {
                           if (var6.equals(CommandManager.CMD_MENU)) {
                              CommandManager.getInstance().commandAction(var6);
                           } else {
                              var9.commandAction(var6, var5);
                           }
                        } else if (var5 != null && var5 instanceof Screen) {
                           if (SwingDisplayComponent.b(this.a).getName().equals("up")) {
                              var9.keyPressed(SwingDisplayComponent.a(this.a, ButtonName.UP).getKeyCode());
                           } else if (SwingDisplayComponent.b(this.a).getName().equals("down")) {
                              var9.keyPressed(SwingDisplayComponent.a(this.a, ButtonName.DOWN).getKeyCode());
                           }
                        }
                     }
                  }
               }

               SwingDisplayComponent.a((SwingDisplayComponent)this.a, (SoftButton)null);
            }

            Point var10 = SwingDisplayComponent.a(var2.getDeviceDisplay(), var1.getPoint());
            var3.pointerReleased(var10.x, var10.y);
         }

      }
   }
}
