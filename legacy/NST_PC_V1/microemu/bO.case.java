import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.List;
import org.microemu.MIDletBridge;
import org.microemu.device.impl.ui.CommandManager;

public final class bO implements CommandListener {
   private final CommandManager a;

   public bO(CommandManager var1) {
      this.a = var1;
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (CommandManager.a(this.a) == null) {
         CommandManager.b(this.a);
      }

      MIDletBridge.getMIDletAccess().getDisplayAccess().setCurrent(CommandManager.c(this.a));
      if (var1 == CommandManager.a() || var1 == List.SELECT_COMMAND) {
         MIDletBridge.getMIDletAccess().getDisplayAccess().commandAction((Command)CommandManager.d(this.a).elementAt(CommandManager.a(this.a).getSelectedIndex()), CommandManager.c(this.a));
      }

   }
}
