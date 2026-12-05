package javax.microedition.lcdui;

import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodListener;

public class TextField extends Item {
   public static final int ANY = 0;
   public static final int EMAILADDR = 1;
   public static final int NUMERIC = 2;
   public static final int PHONENUMBER = 3;
   public static final int URL = 4;
   public static final int DECIMAL = 5;
   public static final int PASSWORD = 65536;
   public static final int UNEDITABLE = 131072;
   public static final int SENSITIVE = 262144;
   public static final int NON_PREDICTIVE = 524288;
   public static final int INITIAL_CAPS_WORD = 1048576;
   public static final int INITIAL_CAPS_SENTENCE = 2097152;
   public static final int CONSTRAINT_MASK = 65535;
   .w stringComponent;
   private String field;
   private int caret;
   private boolean caretVisible;
   private int maxSize;
   private int constraints;
   private InputMethodListener inputMethodListener = new .y(this);

   public TextField(String var1, String var2, int var3, int var4) {
      super(var1);
      if (var3 <= 0) {
         throw new IllegalArgumentException();
      } else {
         this.setConstraints(var4);
         if (!InputMethod.validate(var2, var4)) {
            throw new IllegalArgumentException();
         } else {
            this.maxSize = var3;
            this.stringComponent = new .w();
            if (var2 != null) {
               this.setString(var2);
            } else {
               this.setString("");
            }

            this.stringComponent.c(8);
         }
      }
   }

   public String getString() {
      return this.field;
   }

   public void setString(String var1) {
      this.setString(var1, var1.length());
   }

   public void setString(String var1, int var2) {
      if (!InputMethod.validate(var1, this.constraints)) {
         throw new IllegalArgumentException();
      } else {
         if (var1 == null) {
            this.field = "";
            this.stringComponent.a("");
         } else {
            if (var1.length() > this.maxSize) {
               throw new IllegalArgumentException();
            }

            this.field = var1;
            if ((this.constraints & 65536) == 0) {
               this.stringComponent.a(var1);
            } else {
               StringBuffer var3 = new StringBuffer();

               for(int var4 = 0; var4 < var1.length(); ++var4) {
                  var3.append('*');
               }

               this.stringComponent.a(var3.toString());
            }
         }

         this.setCaretPosition(var2);
         this.setCaretVisible(false);
         this.repaint();
      }
   }

   public int getChars(char[] var1) {
      if (var1.length < this.field.length()) {
         throw new ArrayIndexOutOfBoundsException();
      } else {
         this.getString().getChars(0, this.field.length(), var1, 0);
         return this.field.length();
      }
   }

   public void setChars(char[] var1, int var2, int var3) {
      if (var1 == null) {
         this.setString("");
      } else {
         if (var3 > this.maxSize) {
            throw new IllegalArgumentException();
         }

         String var4;
         if (!InputMethod.validate(var4 = new String(var1, var2, var3), this.constraints)) {
            throw new IllegalArgumentException();
         }

         this.setString(var4);
      }

      this.repaint();
   }

   public void insert(String var1, int var2) {
      if (!InputMethod.validate(var1, this.constraints)) {
         throw new IllegalArgumentException();
      } else if (this.field.length() + var1.length() > this.maxSize) {
         throw new IllegalArgumentException();
      } else {
         String var3 = "";
         if (var2 > 0) {
            var3 = this.getString().substring(0, var2);
         }

         var3 = var3 + var1;
         if (var2 < this.field.length()) {
            var3 = var3 + this.getString().substring(var2 + 1);
         }

         this.setString(var3);
         this.repaint();
      }
   }

   public void insert(char[] var1, int var2, int var3, int var4) {
      if (var2 + var3 > var1.length) {
         throw new ArrayIndexOutOfBoundsException();
      } else {
         this.insert(new String(var1, var2, var3), var4);
      }
   }

   public void delete(int var1, int var2) {
      if (var1 + var2 > this.field.length()) {
         throw new StringIndexOutOfBoundsException();
      } else {
         String var3 = "";
         if (var1 > 0) {
            var3 = this.getString().substring(0, var1);
         }

         if (var1 + var2 < this.field.length()) {
            var3 = var3 + this.getString().substring(var1 + var2);
         }

         this.setString(var3);
         this.repaint();
      }
   }

   public int getMaxSize() {
      return this.maxSize;
   }

   public int setMaxSize(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException();
      } else {
         if (this.field.length() > var1) {
            this.setString(this.getString().substring(0, var1));
         }

         this.maxSize = var1;
         return var1;
      }
   }

   public int size() {
      return this.field.length();
   }

   public int getCaretPosition() {
      return this.caret;
   }

   public void setConstraints(int var1) {
      if ((var1 & '\uffff') >= 0 && (var1 & '\uffff') <= 5) {
         this.constraints = var1;
         if (!InputMethod.validate(this.field, var1)) {
            this.setString("");
         }

      } else {
         throw new IllegalArgumentException("constraints " + var1 + " is an illegal value");
      }
   }

   public int getConstraints() {
      return this.constraints;
   }

   public void setInitialInputMode(String var1) {
   }

   boolean isFocusable() {
      return true;
   }

   int getHeight() {
      return super.getHeight() + this.stringComponent.b() + 8;
   }

   int paint(Graphics var1) {
      super.paintContent(var1);
      var1.translate(0, super.getHeight());
      int var2 = var1.getColor();
      if (!this.hasFocus()) {
         var1.setGrayScale(127);
      }

      var1.drawRect(1, 1, this.owner.getWidth() - 3, this.stringComponent.b() + 4);
      if (!this.hasFocus()) {
         var1.setColor(var2);
      }

      var1.translate(3, 3);
      this.paintContent(var1);
      var1.translate(-3, -3);
      var1.translate(0, -super.getHeight());
      return this.getHeight();
   }

   void paintContent(Graphics var1) {
      this.stringComponent.a(var1);
      if (this.caretVisible) {
         int var2 = this.stringComponent.a(this.caret);
         int var3 = this.stringComponent.b(this.caret);
         var1.drawLine(var2, var3, var2, var3 + Font.getDefaultFont().getHeight());
      }

   }

   public void setCaretPosition(int var1) {
      this.caret = var1;
   }

   public void setCaretVisible(boolean var1) {
      this.caretVisible = var1;
   }

   int traverse(int var1, int var2, int var3, boolean var4) {
      if (var1 == 1) {
         return var2 > 0 ? -var2 : Integer.MAX_VALUE;
      } else if (var1 == 6) {
         return this.getHeight() > var3 ? this.getHeight() - var3 : Integer.MAX_VALUE;
      } else {
         return 0;
      }
   }

   void setFocus(boolean var1) {
      super.setFocus(var1);
      if (var1) {
         InputMethod var2;
         (var2 = DeviceFactory.getDevice().getInputMethod()).setInputMethodListener(this.inputMethodListener);
         var2.setMaxSize(this.getMaxSize());
         this.setCaretVisible(true);
      } else {
         DeviceFactory.getDevice().getInputMethod().removeInputMethodListener(this.inputMethodListener);
         this.setCaretVisible(false);
      }
   }
}
