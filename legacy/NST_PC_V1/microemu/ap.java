import java.awt.image.BufferedImage;
import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;
import org.microemu.device.j2se.J2SEMutableImage;

final class ap implements DisplayRepaintListener {
   private long a;
   // $FF: synthetic field
   private ao b;

   ap(ao var1) {
      this.b = var1;
      super();
      this.a = 0L;
   }

   public final void repaintInvoked(MutableImage var1) {
      synchronized(this.b.a) {
         if (Main.g(this.b.a) != null) {
            if (this.a == 0L) {
               this.a = System.currentTimeMillis();
            } else {
               long var3 = System.currentTimeMillis();
               Main.g(this.b.a).setDelay((int)(var3 - this.a));
               this.a = var3;
            }

            Main.g(this.b.a).addFrame((BufferedImage)((J2SEMutableImage)var1).getImage());
         }

      }
   }
}
