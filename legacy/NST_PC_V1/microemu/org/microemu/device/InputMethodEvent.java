package org.microemu.device;

public class InputMethodEvent {
   public static final int CARET_POSITION_CHANGED = 1;
   public static final int INPUT_METHOD_TEXT_CHANGED = 2;
   private int a;
   private String b;

   public InputMethodEvent(int var1, int var2, String var3) {
      this.a = var2;
      this.b = var3;
   }

   public int getCaret() {
      return this.a;
   }

   public String getText() {
      return this.b;
   }
}
