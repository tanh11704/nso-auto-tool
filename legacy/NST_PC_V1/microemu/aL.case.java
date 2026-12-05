import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import org.microemu.app.ui.swing.SwingDialogPanel;

public final class aL implements ActionListener {
   private final SwingDialogPanel a;
   private final JButton b;
   private final JDialog c;

   public aL(SwingDialogPanel var1, JButton var2, JDialog var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public final void actionPerformed(ActionEvent var1) {
      Object var2 = var1.getSource();
      this.a.b = false;
      if (var2 != this.a.btOk && var2 != this.b) {
         this.a.a = false;
         this.c.setVisible(false);
         this.a.hideNotify();
      } else if (this.a.check(true)) {
         if (var2 == this.b) {
            this.a.b = true;
         }

         this.a.a = true;
         this.c.setVisible(false);
         this.a.hideNotify();
         return;
      }

   }
}
