package org.microemu.device;

public interface InputMethodListener {
   void caretPositionChanged(InputMethodEvent var1);

   void inputMethodTextChanged(InputMethodEvent var1);

   int getCaretPosition();

   String getText();

   int getConstraints();
}
