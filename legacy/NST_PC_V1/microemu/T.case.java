import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.microedition.lcdui.Displayable;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.device.impl.Rectangle;

public final class T implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public T(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      synchronized(this.a) {
         if (Main.g(this.a) != null) {
            Main.g(this.a).finish();
            Main.a(this.a, (AnimatedGifEncoder)null);
         }
      }

      if (Main.m(this.a) != null) {
         Config.setWindow("logConsole", new Rectangle(Main.m(this.a).getX(), Main.m(this.a).getY(), Main.m(this.a).getWidth(), Main.m(this.a).getHeight()), Main.m(this.a).isVisible());
      }

      if (Main.c(this.a) != null) {
         Config.setWindow("recordStoreManager", new Rectangle(Main.c(this.a).getX(), Main.c(this.a).getY(), Main.c(this.a).getWidth(), Main.c(this.a).getHeight()), Main.c(this.a).isVisible());
      }

      if (Main.p(this.a) != null) {
         Config.setWindow("scaledDisplay", new Rectangle(Main.p(this.a).getX(), Main.p(this.a).getY(), 0, 0), false);
      }

      Config.setWindow("main", new Rectangle(this.a.getX(), this.a.getY(), this.a.getWidth(), this.a.getHeight()), true);
      Config.setAutoSleepEnabled(Displayable.enableAutoSleep);
      System.exit(0);
   }
}
