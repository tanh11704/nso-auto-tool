import javax.microedition.lcdui.Display;

final class o implements Runnable {
   // $FF: synthetic field
   private int a;
   // $FF: synthetic field
   private int b;
   // $FF: synthetic field
   private n c;

   o(n var1, int var2, int var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
      super();
   }

   public final void run() {
      Display.access$000(this.c.a).pointerPressed(this.a, this.b);
   }
}
