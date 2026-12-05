import java.util.TimerTask;
import javax.microedition.lcdui.Display;

public final class t extends TimerTask {
   private final Runnable a;
   // $FF: synthetic field
   private Display b;

   public t(Display var1, Runnable var2) {
      this.b = var1;
      super();
      this.a = var2;
   }

   public final void run() {
      Display.access$100(this.b).put(this.a);
   }
}
