import java.awt.event.KeyEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import org.microemu.app.ui.swing.SwingDisplayComponent;

public final class aP implements MouseWheelListener {
   private final SwingDisplayComponent a;

   public aP(SwingDisplayComponent var1) {
      this.a = var1;
   }

   public final void mouseWheelMoved(MouseWheelEvent var1) {
      if (var1.getWheelRotation() > 0) {
         KeyEvent var3 = new KeyEvent(SwingDisplayComponent.a(this.a), 0, System.currentTimeMillis(), 0, 40, '\uffff');
         SwingDisplayComponent.a(this.a).keyPressed(var3);
         SwingDisplayComponent.a(this.a).keyReleased(var3);
      } else {
         KeyEvent var2 = new KeyEvent(SwingDisplayComponent.a(this.a), 0, System.currentTimeMillis(), 0, 38, '\uffff');
         SwingDisplayComponent.a(this.a).keyPressed(var2);
         SwingDisplayComponent.a(this.a).keyReleased(var2);
      }
   }
}
