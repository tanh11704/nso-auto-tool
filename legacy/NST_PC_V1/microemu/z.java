import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public class z extends Canvas {
   Calendar a = Calendar.getInstance();
   int b;
   int c;
   private int d;

   public final void a(Date var1) {
      this.a.setTime(var1);
      this.c = this.a.get(11);
      this.b = this.a.get(12);
      this.repaint();
   }

   public void paint(Graphics var1) {
      int var2 = this.getWidth();
      int var3 = this.getHeight();
      var1.setColor(16777215);
      var1.fillRect(0, 0, var2, var3);
      Font var4 = Font.getFont(32, 1, 0);
      String var5 = Integer.toString(this.c);
      if (this.c < 10) {
         var5 = "0" + var5;
      }

      String var6 = Integer.toString(this.b);
      if (this.b < 10) {
         var6 = "0" + var6;
      }

      String var7 = " : ";
      var3 = var3 - var4.getHeight() >>> 1;
      int var8 = var4.stringWidth(var5);
      int var9 = var4.stringWidth(var6);
      int var10 = var4.stringWidth(var7);
      int var11 = var8 + var9 + var10;
      int var12;
      var11 = var12 = var2 - var11 >>> 1;
      var10 = (var2 = var12 + var8) + var10;
      var1.setColor(0);
      var1.setFont(var4);
      var1.drawString(var7, var2, var3, 20);
      int var17;
      if (this.d == 0) {
         var2 = 0;
         var17 = 16777215;
      } else {
         var2 = 16777215;
         var17 = 0;
      }

      var1.setColor(var2);
      var1.fillRect(var11, var3, var8, var4.getHeight());
      var1.setColor(var17);
      var1.drawString(var5, var11, var3, 20);
      if (this.d == 1) {
         var2 = 0;
         var17 = 16777215;
      } else {
         var2 = 16777215;
         var17 = 0;
      }

      var1.setColor(var2);
      var1.fillRect(var10, var3, var9, var4.getHeight());
      var1.setColor(var17);
      var1.drawString(var6, var10, var3, 20);
   }

   public synchronized void keyPressed(int var1) {
      if ((var1 = this.getGameAction(var1)) == 2 && this.d > 0) {
         --this.d;
      } else if (var1 == 5 && this.d <= 0) {
         ++this.d;
      } else {
         if (var1 == 1) {
            switch (this.d) {
               case 0:
                  ++this.c;
                  if (this.c > 23) {
                     this.c = 0;
                  }
                  break;
               case 1:
                  ++this.b;
                  if (this.b > 59) {
                     this.b = 0;
                  }
            }

            this.repaint();
            return;
         }

         if (var1 != 6) {
            return;
         }

         switch (this.d) {
            case 0:
               --this.c;
               if (this.c < 0) {
                  this.c = 23;
               }
               break;
            case 1:
               --this.b;
               if (this.b < 0) {
                  this.b = 59;
               }
         }
      }

      this.repaint();
   }
}
