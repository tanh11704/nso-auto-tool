import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.device.impl.Rectangle;

final class ae extends at {
   // $FF: synthetic field
   private ad b;

   ae(ad var1, int var2) {
      this.b = var1;
      super(var1.c, var2);
   }

   public final void run() {
      if (this.a == this.b.b) {
         Config.setDeviceEntryDisplaySize(Main.q(this.b.c), new Rectangle(0, 0, Main.a(this.b.c).getWidth(), Main.a(this.b.c).getHeight()));
         Main.x(this.b.c).statusBarChanged("");
         this.b.a.cancel();
         this.b.a = null;
      }

   }
}
