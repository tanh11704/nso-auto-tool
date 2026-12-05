import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

public final class y implements InputMethodListener {
   private final TextField a;

   public y(TextField var1) {
      this.a = var1;
   }

   public final void caretPositionChanged(InputMethodEvent var1) {
      this.a.setCaretPosition(var1.getCaret());
      this.a.setCaretVisible(true);
      this.a.repaint();
   }

   public final void inputMethodTextChanged(InputMethodEvent var1) {
      this.a.setCaretVisible(false);
      this.a.setString(var1.getText(), var1.getCaret());
      this.a.repaint();
      if (this.a.owner instanceof Form) {
         ((Form)this.a.owner).fireItemStateListener();
      }

   }

   public final int getCaretPosition() {
      return this.a.getCaretPosition();
   }

   public final String getText() {
      return this.a.getString();
   }

   public final int getConstraints() {
      return this.a.getConstraints();
   }
}
