import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;

public final class m implements Runnable {
   private int a;
   // $FF: synthetic field
   private Display b;

   public m(Display var1, int var2) {
      this.b = var1;
      super();
      this.a = var2;
   }

   public final void run() {
      try {
         Thread.sleep((long)this.a);
      } catch (InterruptedException var2) {
         var2.printStackTrace();
      }

      Displayable var1;
      Alert var3;
      if ((var1 = Display.access$000(this.b)) != null && var1 instanceof Alert && (var3 = (Alert)var1).time != -2) {
         var3.getCommandListener().commandAction((Command)var3.getCommands().get(0), var3);
      }

   }
}
