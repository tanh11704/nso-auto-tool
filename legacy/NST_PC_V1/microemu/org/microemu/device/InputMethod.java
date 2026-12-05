package org.microemu.device;

public abstract class InputMethod {
   public static final int INPUT_NONE = 0;
   public static final int INPUT_123 = 1;
   public static final int INPUT_ABC_UPPER = 2;
   public static final int INPUT_ABC_LOWER = 3;
   private int a = 0;
   protected InputMethodListener inputMethodListener = null;
   protected int maxSize;

   public abstract void dispose();

   public abstract int getGameAction(int var1);

   public abstract int getKeyCode(int var1);

   public abstract String getKeyName(int var1);

   public void removeInputMethodListener(InputMethodListener var1) {
      if (var1 == this.inputMethodListener) {
         this.inputMethodListener = null;
         this.setInputMode(0);
      }

   }

   public void setInputMethodListener(InputMethodListener var1) {
      this.inputMethodListener = var1;
      switch (var1.getConstraints() & 65535) {
         case 0:
         case 1:
         case 4:
            this.setInputMode(3);
            return;
         case 2:
         case 3:
         case 5:
            this.setInputMode(1);
         default:
      }
   }

   public int getInputMode() {
      return this.a;
   }

   public void setInputMode(int var1) {
      this.a = var1;
   }

   public void setMaxSize(int var1) {
      this.maxSize = var1;
   }

   public static boolean validate(String var0, int var1) {
      switch (var1 & 65535) {
         case 0:
         case 1:
         case 3:
         case 4:
         default:
            break;
         case 2:
            if (var0 != null && var0.length() > 0 && !var0.equals("-")) {
               try {
                  Integer.parseInt(var0);
               } catch (NumberFormatException var3) {
                  return false;
               }
            }
            break;
         case 5:
            if (var0 != null && var0.length() > 0 && !var0.equals("-")) {
               try {
                  Double.valueOf(var0);
               } catch (NumberFormatException var2) {
                  return false;
               }
            }
      }

      return true;
   }
}
