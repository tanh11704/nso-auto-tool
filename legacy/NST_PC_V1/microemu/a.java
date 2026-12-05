import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;

public final class a extends Canvas {
   private final Displayable a;

   public a(Displayable var1) {
      this.a = var1;
      this.setFullScreenMode(true);
   }

   public final void paint(Graphics var1) {
      int var2 = this.getWidth();
      int var3 = this.getHeight();
      var1.setColor(0);
      var1.fillRect(0, 0, var2, var3);
      var1.setColor(16777215);
      var1.drawString(Main.int2str(new int[]{33, 0}), var2 / 2, var3 / 2, 65);
   }

   public final void a() {
      Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this);
   }

   public final void keyPressed(int var1) {
      Displayable.timeClick = System.currentTimeMillis();
      Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this.a);
   }

   public final void pointerPressed(int var1, int var2) {
      Displayable.timeClick = System.currentTimeMillis();
      Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this.a);
   }
}
