import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JCheckBoxMenuItem;

final class X extends WindowAdapter {
   // $FF: synthetic field
   private JCheckBoxMenuItem a;

   X(V var1, JCheckBoxMenuItem var2) {
      this.a = var2;
      super();
   }

   public final void windowClosing(WindowEvent var1) {
      this.a.setSelected(false);
   }
}
