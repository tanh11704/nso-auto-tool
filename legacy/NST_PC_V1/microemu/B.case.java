import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.GameCanvasKeyAccess;

public final class B implements GameCanvasKeyAccess {
   private final GameCanvas a;

   private B(GameCanvas var1) {
      this.a = var1;
   }

   public final boolean suppressedKeyEvents(GameCanvas var1) {
      return GameCanvas.access$000(var1);
   }

   public final void recordKeyPressed(GameCanvas var1, int var2) {
      int var3 = 1 << var2;
      GameCanvas.access$176(this.a, var3);
      GameCanvas.access$276(this.a, var3);
   }

   public final void recordKeyReleased(GameCanvas var1, int var2) {
      int var3 = 1 << var2;
      GameCanvas.access$272(this.a, ~var3);
   }

   public final void setActualKeyState(GameCanvas var1, int var2) {
      GameCanvas.access$202(this.a, var2);
   }

   public final void initBuffer() {
      this.a.offscreenBuffer = Image.createImage(this.a.getWidth(), this.a.getHeight());
   }

   public B(GameCanvas var1, byte var2) {
      this(var1);
   }
}
