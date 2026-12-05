import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import org.microemu.app.ui.swing.SwingDisplayComponent;

final class Z implements MouseMotionListener {
   private MouseMotionListener a;
   // $FF: synthetic field
   private int b;
   // $FF: synthetic field
   private V c;

   Z(V var1, int var2) {
      this.c = var1;
      this.b = var2;
      super();
      this.a = ((SwingDisplayComponent)this.c.a.emulatorContext.getDisplayComponent()).getMouseMotionListener();
   }

   public final void mouseDragged(MouseEvent var1) {
      this.a.mouseDragged(V.a(this.c, var1, this.b));
   }

   public final void mouseMoved(MouseEvent var1) {
      this.a.mouseMoved(V.a(this.c, var1, this.b));
   }
}
