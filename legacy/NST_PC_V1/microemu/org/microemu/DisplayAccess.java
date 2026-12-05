package org.microemu;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import org.microemu.device.ui.DisplayableUI;

public interface DisplayAccess {
   void commandAction(Command var1, Displayable var2);

   Display getDisplay();

   void keyPressed(int var1);

   void keyRepeated(int var1);

   void keyReleased(int var1);

   void pointerPressed(int var1, int var2);

   void pointerReleased(int var1, int var2);

   void pointerDragged(int var1, int var2);

   void paint(Graphics var1);

   boolean isFullScreenMode();

   void serviceRepaints();

   Displayable getCurrent();

   DisplayableUI getCurrentUI();

   void setCurrent(Displayable var1);

   void sizeChanged();

   void repaint();

   void clean();
}
