import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.EventDispatcher$Event;
import org.microemu.device.ui.EventDispatcher$HideNotifyEvent;

public final class k implements Runnable {
   // $FF: synthetic field
   private Displayable b;
   // $FF: synthetic field
   final Display a;

   public k(Display var1, Displayable var2) {
      this.a = var1;
      this.b = var2;
      super();
   }

   public final void run() {
      if (Display.access$000(this.a) != null) {
         EventDispatcher var10000 = Display.access$100(this.a);
         EventDispatcher var10003 = Display.access$100(this.a);
         var10003.getClass();
         var10000.put((EventDispatcher$Event)(new EventDispatcher$HideNotifyEvent(var10003, new l(this))));
      }

      if (this.b instanceof Alert) {
         this.a.setCurrent((Alert)this.b, Display.access$000(this.a));
      } else {
         this.b.showNotify(this.a);
         Display.access$002(this.a, this.b);
         this.a.setScrollUp(false);
         this.a.setScrollDown(false);
         this.b.repaint();
      }
   }
}
