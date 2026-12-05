import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class g extends v {
   public boolean a;
   public Font b;
   private Image e;
   private final ChoiceGroup f;

   public g(ChoiceGroup var1, String var2, Image var3, String var4) {
      super((String)null, var3, var4);
      this.f = var1;
      this.a(false);
      this.b = Font.getDefaultFont();
   }

   public final void a(Image var1) {
      this.c = var1;
      int var2 = 0;
      if (this.e != null) {
         var2 = 0 + this.e.getWidth();
      }

      if (this.c != null) {
         var2 += var1.getWidth();
      }

      if (var2 > 0) {
         var2 += 2;
      }

      this.d.c(var2);
   }

   public int getHeight() {
      int var1 = 0;
      if (this.e != null) {
         var1 = this.e.getHeight();
      }

      if (this.c != null && this.c.getHeight() > var1) {
         var1 = this.c.getHeight();
      }

      if (this.d.b() > var1) {
         var1 = this.d.b();
      }

      return var1;
   }

   public int paint(Graphics var1) {
      if (this.d == null) {
         return 0;
      } else {
         int var2 = 0;
         if (this.e != null) {
            var1.drawImage(this.e, 0, 0, 20);
            if (this.c != null) {
               var2 = this.e.getWidth();
               var1.translate(this.e.getWidth(), 0);
            } else {
               var2 = this.e.getWidth() + 2;
               var1.translate(this.e.getWidth() + 2, 0);
            }
         }

         if (this.c != null) {
            var2 += this.c.getWidth() + 2;
            var1.drawImage(this.c, 0, 0, 20);
            var1.translate(this.c.getWidth() + 2, 0);
         }

         int var3 = this.d.a(var1);
         if (var2 != 0) {
            var1.translate(-var2, 0);
         }

         return var3;
      }
   }

   public final void a(boolean var1) {
      this.a = var1;
      if (this.f.choiceType != 3 && this.f.choiceType != 4) {
         this.e = 1 == this.f.choiceType ? (var1 ? ChoiceGroup.access$000() : ChoiceGroup.access$100()) : (var1 ? ChoiceGroup.access$200() : ChoiceGroup.access$300());
      }

   }
}
