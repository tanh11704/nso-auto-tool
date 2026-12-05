import javax.microedition.lcdui.TextBox;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

public final class x implements InputMethodListener {
   private final TextBox a;

   public x(TextBox var1) {
      this.a = var1;
   }

   public final void caretPositionChanged(InputMethodEvent var1) {
      this.a.setCaretPosition(var1.getCaret());
      this.a.tf.setCaretVisible(true);
      this.a.repaint();
   }

   public final void inputMethodTextChanged(InputMethodEvent var1) {
      this.a.tf.setCaretVisible(false);
      this.a.tf.setString(var1.getText(), var1.getCaret());
      this.a.repaint();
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
