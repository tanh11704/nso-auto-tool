import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import org.microemu.app.ui.swing.SwingDisplayComponent;

final class aa implements MouseWheelListener {
   private MouseWheelListener a;
   // $FF: synthetic field
   private int b;
   // $FF: synthetic field
   private V c;

   aa(V var1, int var2) {
      this.c = var1;
      this.b = var2;
      super();
      this.a = ((SwingDisplayComponent)this.c.a.emulatorContext.getDisplayComponent()).getMouseWheelListener();
   }

   public final void mouseWheelMoved(MouseWheelEvent var1) {
      var1 = V.a(this.c, var1, this.b);
      this.a.mouseWheelMoved(var1);
   }
}
