package org.microemu.device.impl;

import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

public abstract class InputMethodImpl extends InputMethod implements Runnable {
   protected boolean resetKey;
   protected Button lastButton = null;
   protected int lastButtonCharIndex = -1;
   private boolean a = false;
   private Thread b = new Thread(this, "InputMethodThread");

   public InputMethodImpl() {
      this.b.setDaemon(true);
      this.b.start();
   }

   public void dispose() {
      this.a = true;
      synchronized(this) {
         this.notify();
      }
   }

   public void run() {
      while(!this.a) {
         try {
            this.resetKey = true;
            synchronized(this) {
               this.wait(1500L);
            }
         } catch (InterruptedException var5) {
         }

         synchronized(this) {
            int var2;
            if (this.resetKey && this.lastButton != null && this.inputMethodListener != null && (var2 = this.inputMethodListener.getCaretPosition() + 1) <= this.inputMethodListener.getText().length()) {
               this.lastButton = null;
               this.lastButtonCharIndex = -1;
               InputMethodEvent var6 = new InputMethodEvent(1, var2, this.inputMethodListener.getText());
               this.inputMethodListener.caretPositionChanged(var6);
            }
         }
      }

   }

   public void setInputMethodListener(InputMethodListener var1) {
      super.setInputMethodListener(var1);
      this.lastButton = null;
      this.lastButtonCharIndex = -1;
   }

   public void pointerPressed(int var1, int var2) {
      if (DeviceFactory.getDevice().hasPointerEvents()) {
         MIDletBridge.getMIDletAccess().getDisplayAccess().pointerPressed(var1, var2);
      }

   }

   public void pointerReleased(int var1, int var2) {
      if (DeviceFactory.getDevice().hasPointerEvents()) {
         MIDletBridge.getMIDletAccess().getDisplayAccess().pointerReleased(var1, var2);
      }

   }

   public void pointerDragged(int var1, int var2) {
      if (DeviceFactory.getDevice().hasPointerMotionEvents()) {
         MIDletBridge.getMIDletAccess().getDisplayAccess().pointerDragged(var1, var2);
      }

   }

   protected void insertText(String var1) {
      if (var1.length() > 0) {
         int var2 = this.inputMethodListener.getCaretPosition();
         String var3 = "";
         synchronized(this) {
            if (this.lastButton != null) {
               ++var2;
               this.lastButton = null;
               this.lastButtonCharIndex = -1;
            }

            if (var2 > 0) {
               var3 = var3 + this.inputMethodListener.getText().substring(0, var2);
            }

            var3 = var3 + var1;
            if (var2 < this.inputMethodListener.getText().length()) {
               var3 = var3 + this.inputMethodListener.getText().substring(var2);
            }

            var2 += var1.length();
         }

         if (!validate(var3, this.inputMethodListener.getConstraints())) {
            return;
         }

         InputMethodEvent var4 = new InputMethodEvent(2, var2, var3);
         this.inputMethodListener.inputMethodTextChanged(var4);
         var4 = new InputMethodEvent(1, var2, var3);
         this.inputMethodListener.caretPositionChanged(var4);
      }

   }

   protected char[] filterConstraints(char[] var1) {
      char[] var2 = new char[var1.length];
      int var3 = 0;

      int var4;
      for(var4 = 0; var3 < var1.length; ++var3) {
         switch (this.inputMethodListener.getConstraints() & 65535) {
            case 0:
               var2[var4] = var1[var3];
               ++var4;
            case 1:
            case 3:
            default:
               continue;
            case 2:
               if (Character.isDigit(var1[var3]) || var1[var3] == '-') {
                  var2[var4] = var1[var3];
                  ++var4;
               }
               continue;
            case 4:
               if (var1[var3] == '\n') {
                  continue;
               }
               break;
            case 5:
               if (!Character.isDigit(var1[var3]) && var1[var3] != '-' && var1[var3] != '.') {
                  continue;
               }
         }

         var2[var4] = var1[var3];
         ++var4;
      }

      if (var3 != var4) {
         var1 = new char[var4];
         System.arraycopy(var2, 0, var1, 0, var4);
         var2 = var1;
      }

      return var2;
   }

   protected char[] filterInputMode(char[] var1) {
      if (var1 == null) {
         return new char[0];
      } else {
         int var2 = this.getInputMode();
         char[] var3 = new char[var1.length];
         int var4 = 0;

         int var5;
         for(var5 = 0; var4 < var1.length; ++var4) {
            if (var2 == 2) {
               var3[var5] = Character.toUpperCase(var1[var4]);
               ++var5;
            } else if (var2 == 3) {
               var3[var5] = Character.toLowerCase(var1[var4]);
               ++var5;
            } else if (var2 == 1 && (Character.isDigit(var1[var4]) || var1[var4] == '-' || var1[var4] == '.')) {
               var3[var5] = var1[var4];
               ++var5;
            }
         }

         if (var4 != var5) {
            var1 = new char[var5];
            System.arraycopy(var3, 0, var1, 0, var5);
            var3 = var1;
         }

         return var3;
      }
   }
}
