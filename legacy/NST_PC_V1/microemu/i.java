import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public class i extends Canvas {
   Calendar a = Calendar.getInstance();
   int b;
   int c;
   int d;
   private int e;

   public final void a(Date var1) {
      this.a.setTime(var1);
      this.d = this.a.get(1);
      this.b = this.a.get(2);
      this.c = this.a.get(5);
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

      String var6 = Integer.toString(this.b + 1);
      if (this.b + 1 < 10) {
         var6 = "0" + var6;
      }

      String var7 = Integer.toString(this.d);
      String var8 = "/";
      var3 = var3 - var4.getHeight() >>> 1;
      int var9 = var4.stringWidth(var5);
      int var10 = var4.stringWidth(var6);
      int var11 = var4.stringWidth(var7);
      int var12 = var4.stringWidth(var8);
      int var13 = var9 + var10 + var11 + (var12 << 1);
      int var14;
      int var15;
      int var16;
      int var22;
      var12 = (var15 = (var14 = (var22 = (var16 = var2 - var13 >>> 1) + var9) + var12) + var10) + var12;
      var1.setColor(0);
      var1.setFont(var4);
      var1.drawString(var8, var22, var3, 20);
      var1.drawString(var8, var15, var3, 20);
      int var18;
      if (this.e == 0) {
         var18 = 0;
         var13 = 16777215;
      } else {
         var18 = 16777215;
         var13 = 0;
      }

      var1.setColor(var18);
      var1.fillRect(var16, var3, var9, var4.getHeight());
      var1.setColor(var13);
      var1.drawString(var5, var16, var3, 20);
      if (this.e == 1) {
         var18 = 0;
         var13 = 16777215;
      } else {
         var18 = 16777215;
         var13 = 0;
      }

      var1.setColor(var18);
      var1.fillRect(var14, var3, var10, var4.getHeight());
      var1.setColor(var13);
      var1.drawString(var6, var14, var3, 20);
      if (this.e == 2) {
         var18 = 0;
         var13 = 16777215;
      } else {
         var18 = 16777215;
         var13 = 0;
      }

      var1.setColor(var18);
      var1.fillRect(var12, var3, var11, var4.getHeight());
      var1.setColor(var13);
      var1.drawString(var7, var12, var3, 20);
   }

   public synchronized void keyPressed(int var1) {
      if ((var1 = this.getGameAction(var1)) == 2 && this.e > 0) {
         --this.e;
      } else if (var1 == 5 && this.e < 2) {
         ++this.e;
      } else {
         if (var1 == 1) {
            Calendar var6 = Calendar.getInstance();
            switch (this.e) {
               case 0:
                  var6.set(1, this.d);
                  var6.set(2, this.b);
                  var6.set(5, this.c);
                  var6.set(11, 1);
                  var6.setTime(var6.getTime());
                  var6.add(5, 1);
                  if (var6.get(2) == this.b) {
                     ++this.c;
                  } else {
                     this.c = 1;
                  }
                  break;
               case 1:
                  if (this.b == 11) {
                     this.b = 0;
                  } else {
                     ++this.b;
                  }

                  var6.set(1, this.d);
                  var6.set(2, this.b);
                  var6.set(5, 28);
                  var6.set(11, 1);
                  var6.setTime(var6.getTime());
                  var6.add(5, 4);
                  int var7 = 28 + (4 - var6.get(5));
                  if (this.c > var7) {
                     this.c = var7;
                  }
                  break;
               case 2:
                  if (this.d < 5000) {
                     ++this.d;
                     if (this.c == 29 && this.b == 1) {
                        this.c = 28;
                     }
                  }
            }

            this.repaint();
            return;
         }

         if (var1 != 6) {
            return;
         }

         Calendar var3 = Calendar.getInstance();
         switch (this.e) {
            case 0:
               if (this.c > 1) {
                  --this.c;
               } else {
                  var3.set(1, this.d);
                  var3.set(2, this.b);
                  var3.set(5, 28);
                  var3.set(11, 1);
                  var3.setTime(var3.getTime());
                  var3.add(5, 4);
                  int var5 = 28 + (4 - var3.get(5));
                  this.c = var5;
               }
               break;
            case 1:
               if (this.b == 0) {
                  this.b = 11;
               } else {
                  --this.b;
               }

               var3.set(1, this.d);
               var3.set(2, this.b);
               var3.set(5, 28);
               var3.set(11, 1);
               var3.setTime(var3.getTime());
               var3.add(5, 1);
               int var4 = 28 + (4 - var3.get(5));
               if (this.c > var4) {
                  this.c = var4;
               }
               break;
            case 2:
               if (this.d > 1000) {
                  --this.d;
                  if (this.c == 29 && this.b == 1) {
                     this.c = 28;
                  }
               }
         }
      }

      this.repaint();
   }
}
