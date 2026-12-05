package javax.microedition.lcdui;

import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodListener;
import org.microemu.device.ui.TextBoxUI;

public class TextBox extends Screen {
   public TextField tf;
   InputMethodListener inputMethodListener = new .x(this);

   public TextBox(String var1, String var2, int var3, int var4) {
      super(var1);
      this.tf = new TextField((String)null, var2, var3, var4);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createTextBoxUI(this));
   }

   public void delete(int var1, int var2) {
      this.tf.delete(var1, var2);
   }

   public int getCaretPosition() {
      return this.ui != null && this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidTextBoxUI") ? ((TextBoxUI)this.ui).getCaretPosition() : this.tf.getCaretPosition();
   }

   public int getChars(char[] var1) {
      return this.tf.getChars(var1);
   }

   public int getConstraints() {
      return this.tf.getConstraints();
   }

   public int getMaxSize() {
      return this.tf.getMaxSize();
   }

   public String getString() {
      return this.ui != null && this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidTextBoxUI") ? ((TextBoxUI)this.ui).getString() : this.tf.getString();
   }

   public void insert(char[] var1, int var2, int var3, int var4) {
      this.tf.insert(var1, var2, var3, var4);
   }

   public void insert(String var1, int var2) {
      this.tf.insert(var1, var2);
   }

   public void setChars(char[] var1, int var2, int var3) {
      this.tf.setChars(var1, var2, var3);
   }

   public void setConstraints(int var1) {
      this.tf.setConstraints(var1);
   }

   public void setInitialInputMode(String var1) {
   }

   public int setMaxSize(int var1) {
      return this.tf.setMaxSize(var1);
   }

   public void setString(String var1) {
      if (this.ui != null && this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidTextBoxUI")) {
         ((TextBoxUI)this.ui).setString(var1);
      } else {
         this.tf.setString(var1);
      }
   }

   public void setTicker(Ticker var1) {
   }

   public void setTitle(String var1) {
      super.setTitle(var1);
   }

   public int size() {
      return this.tf.size();
   }

   void hideNotify() {
      DeviceFactory.getDevice().getInputMethod().removeInputMethodListener(this.inputMethodListener);
      super.hideNotify();
   }

   int paintContent(Graphics var1) {
      var1.translate(0, this.viewPortY);
      var1.drawRect(1, 1, this.getWidth() - 3, this.viewPortHeight - 3);
      var1.setClip(3, 3, this.getWidth() - 6, this.viewPortHeight - 6);
      var1.translate(3, 3);
      var1.translate(0, -this.viewPortY);
      this.tf.paintContent(var1);
      return this.tf.stringComponent.b() + 6;
   }

   public void setCaretPosition(int var1) {
      this.tf.setCaretPosition(var1);
      .w var2;
      if ((var2 = this.tf.stringComponent).b(var1) < this.viewPortY) {
         this.viewPortY = var2.b(var1);
      } else {
         if (var2.b(var1) + .w.a() > this.viewPortY + this.viewPortHeight - 6) {
            this.viewPortY = var2.b(var1) + .w.a() - (this.viewPortHeight - 6);
         }

      }
   }

   void showNotify() {
      super.showNotify();
      InputMethod var1;
      (var1 = DeviceFactory.getDevice().getInputMethod()).setInputMethodListener(this.inputMethodListener);
      var1.setMaxSize(this.getMaxSize());
      this.setCaretPosition(this.getString().length());
      this.tf.setCaretVisible(true);
   }

   int traverse(int var1, int var2, int var3) {
      int var4;
      return (var4 = this.tf.traverse(var1, var2, var3, true)) == Integer.MAX_VALUE ? 0 : var4;
   }
}
