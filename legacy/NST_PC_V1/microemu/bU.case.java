import java.awt.Image;
import java.awt.image.ImageObserver;
import org.microemu.device.j2se.J2SEImmutableImage;

public final class bU implements ImageObserver {
   private final J2SEImmutableImage a;

   public bU(J2SEImmutableImage var1) {
      this.a = var1;
   }

   public final boolean imageUpdate(Image var1, int var2, int var3, int var4, int var5, int var6) {
      if ((var2 & 2) != 0) {
         J2SEImmutableImage.b(this.a, var6);
      }

      if ((var2 & 1) != 0) {
         synchronized(this) {
            J2SEImmutableImage.a(this.a, var5);
            this.notify();
            return false;
         }
      } else {
         return true;
      }
   }
}
