import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import org.microemu.app.Common;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;

public final class aJ implements MouseMotionListener {
   private final SwingDeviceComponent a;

   public aJ(SwingDeviceComponent var1) {
      this.a = var1;
   }

   public final void mouseDragged(MouseEvent var1) {
      this.mouseMoved(var1);
   }

   public final void mouseMoved(MouseEvent var1) {
      if (SwingDeviceComponent.a(this.a)) {
         StringBuffer var2 = new StringBuffer();
         if (SwingDeviceComponent.b(this.a)) {
            int var3 = var1.getX() - SwingDeviceComponent.c(this.a);
            int var4 = var1.getY() - SwingDeviceComponent.d(this.a);
            var2.append(SwingDeviceComponent.c(this.a)).append(",").append(SwingDeviceComponent.d(this.a)).append(" ").append(var3).append("x").append(var4);
         } else {
            var2.append(var1.getX()).append(",").append(var1.getY());
         }

         Common.setStatusBar(var2.toString());
      }

      if (!SwingDeviceComponent.b(this.a) || this.a.c != null) {
         this.a.a = this.a.b;
         this.a.b = J2SEDeviceButtonsHelper.getSkinButton(var1);
         if (this.a.b != this.a.a) {
            if (this.a.a != null) {
               aK.b();
               this.a.c = null;
               SwingDeviceComponent.a(this.a, this.a.a.getShape().getBounds());
            }

            if (this.a.b != null) {
               SwingDeviceComponent.a(this.a, this.a.b.getShape().getBounds());
               return;
            }
         } else if (this.a.b == null) {
            aK.b();
            this.a.c = null;
            if (this.a.a != null) {
               SwingDeviceComponent.a(this.a, this.a.a.getShape().getBounds());
            }
         }

      }
   }
}
