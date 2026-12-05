import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;

public class v extends Item {
   public Image c;
   public w d;

   public v(String var1, Image var2, String var3) {
      super(var1);
      this.d = new w(var3);
      this.a(var2);
   }

   public void a(Image var1) {
      this.c = var1;
      if (this.c != null) {
         this.d.c(var1.getWidth() + 2);
      }

   }

   public final void a(String var1) {
      this.d.a(var1);
   }

   public int getHeight() {
      return this.c != null && this.c.getHeight() > this.d.b() ? this.c.getHeight() : this.d.b();
   }

   public final void b(boolean var1) {
      this.d.a(var1);
   }

   public int paint(Graphics var1) {
      if (this.d == null) {
         return 0;
      } else {
         if (this.c != null) {
            var1.drawImage(this.c, 0, 0, 20);
            var1.translate(this.c.getWidth() + 2, 0);
         }

         int var2 = this.d.a(var1);
         if (this.c != null) {
            var1.translate(-this.c.getWidth() - 2, 0);
         }

         return var2;
      }
   }
}
