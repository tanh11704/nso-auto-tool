import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import org.microemu.app.Common;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.InputMethodImpl;
import org.microemu.device.impl.Rectangle;

public final class aO implements MouseMotionListener {
   private final SwingDisplayComponent a;

   public aO(SwingDisplayComponent var1) {
      this.a = var1;
   }

   public final void mouseDragged(MouseEvent var1) {
      if (SwingDisplayComponent.c(this.a)) {
         StringBuffer var2 = new StringBuffer();
         int var3 = var1.getX() - SwingDisplayComponent.d(this.a).x;
         int var4 = var1.getY() - SwingDisplayComponent.d(this.a).y;
         Point var5 = SwingDisplayComponent.a(DeviceFactory.getDevice().getDeviceDisplay(), SwingDisplayComponent.d(this.a));
         var2.append(var5.x).append(",").append(var5.y).append(" ").append(var3).append("x").append(var4);
         Common.setStatusBar(var2.toString());
      }

      Device var6;
      InputMethodImpl var7 = (InputMethodImpl)(var6 = DeviceFactory.getDevice()).getInputMethod();
      boolean var8 = var6.getDeviceDisplay().isFullScreenMode();
      if (var6.hasPointerMotionEvents()) {
         Rectangle var9;
         if (!var8 && SwingDisplayComponent.b(this.a) != null && (var9 = SwingDisplayComponent.b(this.a).getPaintable()) != null) {
            if (var9.contains(var1.getX(), var1.getY())) {
               if (!SwingDisplayComponent.b(this.a).isPressed()) {
                  SwingDisplayComponent.b(this.a).setPressed(true);
                  this.a.repaintRequest(var9.x, var9.y, var9.width, var9.height);
               }
            } else if (SwingDisplayComponent.b(this.a).isPressed()) {
               SwingDisplayComponent.b(this.a).setPressed(false);
               this.a.repaintRequest(var9.x, var9.y, var9.width, var9.height);
            }
         }

         Point var10 = SwingDisplayComponent.a(var6.getDeviceDisplay(), var1.getPoint());
         var7.pointerDragged(var10.x, var10.y);
      }

   }

   public final void mouseMoved(MouseEvent var1) {
      if (SwingDisplayComponent.c(this.a)) {
         StringBuffer var2 = new StringBuffer();
         Point var3 = SwingDisplayComponent.a(DeviceFactory.getDevice().getDeviceDisplay(), var1.getPoint());
         var2.append(var3.x).append(",").append(var3.y);
         Common.setStatusBar(var2.toString());
      }

   }
}
