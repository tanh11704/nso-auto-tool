import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;

final class W implements DisplayRepaintListener {
   // $FF: synthetic field
   private int a;
   // $FF: synthetic field
   private V b;

   W(V var1, int var2) {
      this.b = var1;
      this.a = var2;
      super();
   }

   public final void repaintInvoked(MutableImage var1) {
      V.a(this.b, this.a, Main.p(this.b.a));
      Main.p(this.b.a).validate();
   }
}
