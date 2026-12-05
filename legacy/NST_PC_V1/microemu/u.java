import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Ticker;

public final class u implements Runnable {
   // $FF: synthetic field
   private Display a;

   private u(Display var1) {
      this.a = var1;
      super();
   }

   public final void run() {
      Ticker var1;
      if (Display.access$000(this.a) != null && (var1 = Display.access$000(this.a).getTicker()) != null) {
         synchronized(var1) {
            if (var1.resetTextPosTo != -1) {
               var1.textPos = var1.resetTextPosTo;
               var1.resetTextPosTo = -1;
            }

            var1.textPos -= Ticker.PAINT_MOVE;
         }

         this.a.repaint(Display.access$000(this.a), 0, 0, Display.access$000(this.a).getWidth(), Display.access$000(this.a).getHeight());
      }

   }

   // $FF: synthetic method
   public u(Display var1, byte var2) {
      this(var1);
   }
}
