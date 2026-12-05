import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;

final class l implements Runnable {
   private Displayable a;
   // $FF: synthetic field
   private k b;

   l(k var1) {
      this.b = var1;
      super();
      this.a = Display.access$000(this.b.a);
   }

   public final void run() {
      this.a.hideNotify(this.b.a);
   }
}
