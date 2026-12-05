import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.TextBox;
import org.microemu.device.impl.ui.CommandImplUI;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.ui.J2SEAlertUI;
import org.microemu.device.j2se.ui.J2SECanvasUI;
import org.microemu.device.j2se.ui.J2SEFormUI;
import org.microemu.device.j2se.ui.J2SEListUI;
import org.microemu.device.j2se.ui.J2SETextBoxUI;
import org.microemu.device.ui.AlertUI;
import org.microemu.device.ui.CanvasUI;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.FormUI;
import org.microemu.device.ui.ListUI;
import org.microemu.device.ui.TextBoxUI;
import org.microemu.device.ui.UIFactory;

public final class bR implements UIFactory {
   public bR(J2SEDevice var1) {
   }

   public final EventDispatcher createEventDispatcher(Display var1) {
      EventDispatcher var3 = new EventDispatcher();
      Thread var2;
      (var2 = new Thread(var3, "event-thread")).setDaemon(true);
      var2.start();
      return var3;
   }

   public final AlertUI createAlertUI(Alert var1) {
      return new J2SEAlertUI(var1);
   }

   public final CanvasUI createCanvasUI(Canvas var1) {
      return new J2SECanvasUI(var1);
   }

   public final CommandUI createCommandUI(Command var1) {
      return new CommandImplUI(var1);
   }

   public final FormUI createFormUI(Form var1) {
      return new J2SEFormUI(var1);
   }

   public final ListUI createListUI(List var1) {
      return new J2SEListUI(var1);
   }

   public final TextBoxUI createTextBoxUI(TextBox var1) {
      return new J2SETextBoxUI(var1);
   }
}
