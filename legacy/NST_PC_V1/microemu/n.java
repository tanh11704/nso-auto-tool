import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemCommandListener;
import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.DisplayAccess;
import org.microemu.GameCanvasKeyAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.ui.DisplayableUI;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.EventDispatcher$Event;
import org.microemu.device.ui.EventDispatcher$PointerEvent;

public class n implements DisplayAccess {
   private Display b;
   // $FF: synthetic field
   final Display a;

   public n(Display var1, Display var2) {
      this.a = var1;
      this.b = var2;
   }

   public void commandAction(Command var1, Displayable var2) {
      if (var1.isRegularCommand()) {
         if (var2 != null) {
            CommandListener var5;
            if ((var5 = var2.getCommandListener()) != null) {
               var5.commandAction(var1, var2);
            }
         }
      } else {
         Item var3;
         ItemCommandListener var4;
         if ((var4 = (var3 = var1.getFocusedItem()).getItemCommandListener()) != null) {
            var4.commandAction(var1.getOriginalCommand(), var3);
         }
      }
   }

   public Display getDisplay() {
      return this.b;
   }

   private void a(GameCanvas var1, int var2, boolean var3) {
      GameCanvasKeyAccess var4 = MIDletBridge.getGameCanvasKeyAccess(var1);
      int var5 = var1.getGameAction(var2);
      boolean var6 = false;
      if (var5 != 0) {
         if (var3) {
            var4.recordKeyPressed(var1, var5);
         } else {
            var4.recordKeyReleased(var1, var5);
         }

         var6 = var4.suppressedKeyEvents(var1);
      }

      if (!var6) {
         if (var3) {
            Display.access$100(this.a).put((EventDispatcher$Event)(new s(this.a, (short)0, var2)));
            return;
         }

         Display.access$100(this.a).put((EventDispatcher$Event)(new s(this.a, (short)1, var2)));
      }

   }

   public void keyPressed(int var1) {
      Displayable.timeClick = System.currentTimeMillis();
      if (var1 == 92 && Display.access$000(this.a) != null && !(Display.access$000(this.a) instanceof a)) {
         (new a(Display.access$000(this.a))).a();
      } else if (Display.access$000(this.a) != null && Display.access$000(this.a) instanceof GameCanvas) {
         this.a((GameCanvas)Display.access$000(this.a), var1, true);
      } else {
         Display.access$100(this.a).put((EventDispatcher$Event)(new s(this.a, (short)0, var1)));
      }
   }

   public void keyRepeated(int var1) {
      Display.access$100(this.a).put((EventDispatcher$Event)(new s(this.a, (short)2, var1)));
   }

   public void keyReleased(int var1) {
      if (Display.access$000(this.a) != null && Display.access$000(this.a) instanceof GameCanvas) {
         this.a((GameCanvas)Display.access$000(this.a), var1, false);
      } else {
         Display.access$100(this.a).put((EventDispatcher$Event)(new s(this.a, (short)1, var1)));
      }
   }

   public void pointerPressed(int var1, int var2) {
      Displayable.timeClick = System.currentTimeMillis();
      if (Display.access$000(this.a) != null) {
         EventDispatcher var10000 = Display.access$100(this.a);
         EventDispatcher var10003 = Display.access$100(this.a);
         var10003.getClass();
         var10000.put((EventDispatcher$Event)(new EventDispatcher$PointerEvent(var10003, new o(this, var1, var2), (short)0, var1, var2)));
      }

   }

   public void pointerReleased(int var1, int var2) {
      if (Display.access$000(this.a) != null) {
         EventDispatcher var10000 = Display.access$100(this.a);
         EventDispatcher var10003 = Display.access$100(this.a);
         var10003.getClass();
         var10000.put((EventDispatcher$Event)(new EventDispatcher$PointerEvent(var10003, new p(this, var1, var2), (short)1, var1, var2)));
      }

   }

   public void pointerDragged(int var1, int var2) {
      if (Display.access$000(this.a) != null) {
         EventDispatcher var10000 = Display.access$100(this.a);
         EventDispatcher var10003 = Display.access$100(this.a);
         var10003.getClass();
         var10000.put((EventDispatcher$Event)(new EventDispatcher$PointerEvent(var10003, new q(this, var1, var2), (short)2, var1, var2)));
      }

   }

   public void paint(Graphics var1) {
      if (Display.access$000(this.a) != null) {
         try {
            Display.access$000(this.a).paint(var1);
         } catch (Throwable var3) {
            var3.printStackTrace();
         }

         var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
      }

   }

   public Displayable getCurrent() {
      return this.getDisplay().getCurrent();
   }

   public DisplayableUI getCurrentUI() {
      Displayable var1;
      return (var1 = this.getCurrent()) == null ? null : var1.ui;
   }

   public boolean isFullScreenMode() {
      Displayable var1;
      return (var1 = this.getCurrent()) instanceof Canvas ? ((Canvas)var1).fullScreenMode : false;
   }

   public void serviceRepaints() {
      this.getDisplay().serviceRepaints();
   }

   public void setCurrent(Displayable var1) {
      this.getDisplay().setCurrent(var1);
   }

   public void sizeChanged() {
      if (Display.access$000(this.a) != null) {
         if (Display.access$000(this.a) instanceof GameCanvas) {
            Display.access$000(this.a).width = -1;
            Display.access$000(this.a).height = -1;
            MIDletBridge.getGameCanvasKeyAccess((GameCanvas)Display.access$000(this.a)).initBuffer();
         }

         Display.access$000(this.a).sizeChanged(this.a);
      }

   }

   public void repaint() {
      Displayable var1;
      if ((var1 = this.getCurrent()) != null) {
         this.getDisplay().repaint(var1, 0, 0, var1.getWidth(), var1.getHeight());
      }

   }

   public void clean() {
      if (Display.access$000(this.a) != null) {
         Display.access$000(this.a).hideNotify();
      }

      Display.access$100(this.a).cancel();
      Display.access$200(this.a).cancel();
   }
}
