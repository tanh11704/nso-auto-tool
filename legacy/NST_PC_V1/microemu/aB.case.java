import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import org.microemu.app.ui.swing.JMRUMenu;
import org.microemu.app.ui.swing.JMRUMenu$MRUActionEvent;

public final class aB extends AbstractAction {
   private Object a;
   private final Object b;
   private final JMRUMenu c;

   public aB(JMRUMenu var1, String var2, Object var3) {
      super(var2);
      this.c = var1;
      this.b = var3;
      this.a = this.b;
   }

   public final void actionPerformed(ActionEvent var1) {
      this.c.fireActionPerformed(new JMRUMenu$MRUActionEvent(this.a, var1));
   }
}
