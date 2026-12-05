import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import org.microemu.device.DeviceFactory;

public class w {
   public String a;
   private int[] b;
   private boolean c;
   private int d;
   private int e;
   private int f;

   public w() {
      this((String)null);
   }

   public w(String var1) {
      this.b = new int[4];
      this.c = false;
      synchronized(this) {
         this.e = -1;
         this.f = 0;
         this.a(var1);
      }
   }

   public static int a() {
      return Font.getDefaultFont().getHeight();
   }

   public final int a(int var1) {
      synchronized(this) {
         if (this.d == -1) {
            this.c();
         }

         int var4 = 0;
         Font var5 = Font.getDefaultFont();

         for(int var3 = 0; var3 < this.d && var1 >= this.b[var3]; ++var3) {
            var4 = this.b[var3];
         }

         return var5.substringWidth(this.a, var4, var1 - var4);
      }
   }

   public final int b(int var1) {
      int var2 = 0;
      synchronized(this) {
         if (this.d == -1) {
            this.c();
         }

         Font var4 = Font.getDefaultFont();

         for(int var5 = 0; var5 < this.d && var1 >= this.b[var5]; ++var5) {
            var2 += var4.getHeight();
         }

         return var2;
      }
   }

   public final int b() {
      synchronized(this) {
         if (this.d == -1) {
            this.c();
         }

         Font var3 = Font.getDefaultFont();
         if (this.a == null) {
            return 0;
         } else if (this.d == 0) {
            return var3.getHeight();
         } else {
            int var1 = this.d * var3.getHeight();
            if (this.b[this.d - 1] != this.a.length() - 1 || this.a.charAt(this.a.length() - 1) != '\n') {
               var1 += var3.getHeight();
            }

            return var1;
         }
      }
   }

   public final void a(boolean var1) {
      synchronized(this) {
         this.c = var1;
      }
   }

   public final int a(Graphics var1) {
      if (this.a == null) {
         return 0;
      } else {
         synchronized(this) {
            if (this.d == -1) {
               this.c();
            }

            Font var6 = Font.getDefaultFont();
            int var2 = 0;
            int var5 = 0;

            for(int var4 = 0; var4 < this.d; ++var4) {
               if (this.c) {
                  var1.setGrayScale(0);
               } else {
                  var1.setGrayScale(255);
               }

               var1.fillRect(0, var2, this.e, var6.getHeight());
               if (this.c) {
                  var1.setGrayScale(255);
               } else {
                  var1.setGrayScale(0);
               }

               var1.drawSubstring(this.a, var5, this.b[var4] - var5, 0, var2, 0);
               var5 = this.b[var4];
               var2 += var6.getHeight();
            }

            if (var5 != this.a.length() || this.a.length() == 0) {
               if (this.c) {
                  var1.setGrayScale(0);
               } else {
                  var1.setGrayScale(255);
               }

               var1.fillRect(0, var2, this.e, var6.getHeight());
               if (this.c) {
                  var1.setGrayScale(255);
               } else {
                  var1.setGrayScale(0);
               }

               String var10003 = this.a;
               var1.drawSubstring(var10003, var5, var10003.length() - var5, 0, var2, 0);
               var2 += var6.getHeight();
            }

            return var2;
         }
      }
   }

   public final void a(String var1) {
      synchronized(this) {
         this.a = var1;
         this.d = -1;
      }
   }

   public final void c(int var1) {
      synchronized(this) {
         this.f = var1;
         this.d = -1;
      }
   }

   private void d(int var1) {
      int var2;
      for(var2 = 0; var2 < this.d && var1 >= this.b[var2]; ++var2) {
      }

      if (this.d + 1 == this.b.length) {
         int[] var3 = new int[this.b.length + 4];
         System.arraycopy(this.b, 0, var3, 0, this.d);
         this.b = var3;
      }

      int[] var10002 = this.b;
      System.arraycopy(var10002, var2, var10002, var2 + 1, this.d - var2);
      this.b[var2] = var1;
      ++this.d;
   }

   private void c() {
      if (this.a != null) {
         this.e = DeviceFactory.getDevice().getDeviceDisplay().getWidth() - this.f;
         int var1 = 0;
         int var2 = 0;
         this.d = 0;
         Font var3 = Font.getDefaultFont();

         for(int var4 = 0; var4 < this.a.length(); ++var4) {
            if (this.a.charAt(var4) == ' ') {
               var2 = var4 + 1;
            }

            if (this.a.charAt(var4) == '\n') {
               this.d(var4);
               var2 = 0;
               var1 = var4 + 1;
            } else if (var3.substringWidth(this.a, var1, var4 - var1 + 1) > this.e) {
               if (var2 != 0) {
                  this.d(var2);
                  var4 = var2;
                  var1 = var2;
               } else {
                  this.d(var4);
                  var1 = var4 + 1;
               }

               var2 = 0;
            }
         }

      }
   }
}
