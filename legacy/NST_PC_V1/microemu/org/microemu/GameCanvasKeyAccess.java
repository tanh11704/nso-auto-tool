package org.microemu;

import javax.microedition.lcdui.game.GameCanvas;

public interface GameCanvasKeyAccess {
   boolean suppressedKeyEvents(GameCanvas var1);

   void recordKeyPressed(GameCanvas var1, int var2);

   void recordKeyReleased(GameCanvas var1, int var2);

   void setActualKeyState(GameCanvas var1, int var2);

   void initBuffer();
}
