import javax.microedition.lcdui.Display;

final class p implements Runnable {
   // $FF: synthetic field
   private int a;
   // $FF: synthetic field
   private int b;
   // $FF: synthetic field
   private n c;

   p(n var1, int var2, int var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
      super();
   }

   public final void run() {
      Display.access$000(this.c.a).pointerReleased(this.a, this.b);
   }
}
