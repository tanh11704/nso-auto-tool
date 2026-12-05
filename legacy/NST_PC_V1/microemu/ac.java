import org.microemu.app.Main;
import org.microemu.app.ui.ResponseInterfaceListener;

public final class ac implements ResponseInterfaceListener {
   // $FF: synthetic field
   private Main a;

   public ac(Main var1) {
      this.a = var1;
      super();
   }

   public final void stateChanged(boolean var1) {
      Main.t(this.a).setEnabled(var1);
      Main.u(this.a).setEnabled(var1);
      Main.v(this.a).setEnabled(var1);
      if (this.a.common.jad.getJarURL() != null) {
         Main.w(this.a).setEnabled(var1);
      } else {
         Main.w(this.a).setEnabled(false);
      }
   }
}
