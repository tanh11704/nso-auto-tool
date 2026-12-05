import javax.swing.JTextField;
import javax.swing.text.Document;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;

public final class aG extends JTextField {
   private int a = 1;
   private int b = 9999;

   public aG(ResizeDeviceDisplayDialog var1, int var2, int var3, int var4) {
      super(5);
   }

   protected final Document createDefaultModel() {
      return new aH(this);
   }

   static int a(aG var0) {
      return var0.a;
   }

   static int b(aG var0) {
      return var0.b;
   }
}
