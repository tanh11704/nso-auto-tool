import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;

public final class f implements CommandListener {
   public final void commandAction(Command var1, Displayable var2) {
      ((Alert)var2).currentDisplay.setCurrent(Alert.nextDisplayable);
   }
}
