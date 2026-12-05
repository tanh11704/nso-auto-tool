import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Gauge;
import javax.microedition.lcdui.Item;

public final class r implements Runnable {
   // $FF: synthetic field
   private Display a;

   private r(Display var1) {
      this.a = var1;
      super();
   }

   public final void run() {
      if (Display.access$000(this.a) != null) {
         if (Display.access$000(this.a) instanceof Alert) {
            Gauge var4;
            if ((var4 = ((Alert)Display.access$000(this.a)).indicator) != null && var4.hasIndefiniteRange() && var4.getValue() == 2) {
               var4.updateIndefiniteFrame();
            }

            return;
         }

         if (Display.access$000(this.a) instanceof Form) {
            Item[] var1 = ((Form)Display.access$000(this.a)).items;

            for(int var2 = 0; var2 < var1.length; ++var2) {
               Item var3;
               if ((var3 = var1[var2]) != null && var3 instanceof Gauge && (var3 = var3).hasIndefiniteRange() && var3.getValue() == 2) {
                  var3.updateIndefiniteFrame();
               }
            }
         }
      }

   }

   // $FF: synthetic method
   public r(Display var1, byte var2) {
      this(var1);
   }
}
