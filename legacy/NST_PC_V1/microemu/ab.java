import java.awt.Dimension;
import java.awt.FontMetrics;
import org.microemu.app.Main;
import org.microemu.app.ui.StatusBarListener;

public final class ab implements StatusBarListener {
   // $FF: synthetic field
   private Main a;

   public ab(Main var1) {
      this.a = var1;
      super();
   }

   public final void statusBarChanged(String var1) {
      FontMetrics var2 = Main.s(this.a).getFontMetrics(Main.s(this.a).getFont());
      Main.s(this.a).setPreferredSize(new Dimension(var2.stringWidth(var1), var2.getHeight()));
      Main.s(this.a).setText(var1);
   }
}
