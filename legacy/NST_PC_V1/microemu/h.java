import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;

public final class h implements CommandListener {
   private final ChoiceGroup a;

   public h(ChoiceGroup var1) {
      this.a = var1;
   }

   public final void commandAction(Command var1, Displayable var2) {
      List var4 = (List)var2;
      this.a.setSelectedIndex(var4.getSelectedIndex(), true);

      try {
         this.a.getOwner().currentDisplay.setCurrent(this.a.getOwner());
         ((Form)this.a.getOwner()).fireItemStateListener();
         this.a.repaint();
      } catch (NullPointerException var3) {
      }
   }
}
