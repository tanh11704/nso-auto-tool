import javax.microedition.lcdui.Display;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.EventDispatcher$Event;

public final class s extends EventDispatcher$Event {
   private short b;
   private int c;
   // $FF: synthetic field
   private Display d;

   s(Display var1, short var2, int var3) {
      this.d = var1;
      EventDispatcher var10001 = Display.access$100(var1);
      var10001.getClass();
      super(var10001);
      this.b = var2;
      this.c = var3;
   }

   public final void run() {
      switch (this.b) {
         case 0:
            if (Display.access$000(this.d) != null) {
               Display.access$000(this.d).keyPressed(this.c);
               return;
            }
            break;
         case 1:
            if (Display.access$000(this.d) != null) {
               Display.access$000(this.d).keyReleased(this.c);
               return;
            }
            break;
         case 2:
            if (Display.access$000(this.d) != null) {
               Display.access$000(this.d).keyRepeated(this.c);
            }
      }

   }
}
