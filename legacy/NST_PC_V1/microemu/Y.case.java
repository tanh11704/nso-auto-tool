import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import org.microemu.app.ui.swing.SwingDisplayComponent;

final class Y implements MouseListener {
   private MouseListener a;
   // $FF: synthetic field
   private int b;
   // $FF: synthetic field
   private V c;

   Y(V var1, int var2) {
      this.c = var1;
      this.b = var2;
      super();
      this.a = ((SwingDisplayComponent)this.c.a.emulatorContext.getDisplayComponent()).getMouseListener();
   }

   public final void mouseClicked(MouseEvent var1) {
      this.a.mouseClicked(V.a(this.c, var1, this.b));
   }

   public final void mousePressed(MouseEvent var1) {
      this.a.mousePressed(V.a(this.c, var1, this.b));
   }

   public final void mouseReleased(MouseEvent var1) {
      this.a.mouseReleased(V.a(this.c, var1, this.b));
   }

   public final void mouseEntered(MouseEvent var1) {
      this.a.mouseEntered(V.a(this.c, var1, this.b));
   }

   public final void mouseExited(MouseEvent var1) {
      this.a.mouseExited(V.a(this.c, var1, this.b));
   }
}
