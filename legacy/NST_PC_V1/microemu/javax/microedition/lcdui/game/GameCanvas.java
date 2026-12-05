package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.MIDletBridge;

public abstract class GameCanvas extends Canvas {
   public static final int UP_PRESSED = 2;
   public static final int DOWN_PRESSED = 64;
   public static final int LEFT_PRESSED = 4;
   public static final int RIGHT_PRESSED = 32;
   public static final int FIRE_PRESSED = 256;
   public static final int GAME_A_PRESSED = 512;
   public static final int GAME_B_PRESSED = 1024;
   public static final int GAME_C_PRESSED = 2048;
   public static final int GAME_D_PRESSED = 4096;
   private boolean suppressKeyEvents;
   private int latchedKeyState;
   private int actualKeyState;
   public Image offscreenBuffer;

   protected GameCanvas(boolean var1) {
      MIDletBridge.registerGameCanvasKeyAccess(this, new .B(this, (byte)0));
      this.suppressKeyEvents = var1;
      this.offscreenBuffer = Image.createImage(this.getWidth(), this.getHeight());
   }

   protected Graphics getGraphics() {
      return this.offscreenBuffer.getGraphics();
   }

   public void paint(Graphics var1) {
      var1.drawImage(this.offscreenBuffer, 0, 0, 20);
   }

   public void flushGraphics(int var1, int var2, int var3, int var4) {
      this.repaint(var1, var2, var3, var4);
      this.serviceRepaints();
   }

   public void flushGraphics() {
      this.repaint();
      this.serviceRepaints();
   }

   public int getKeyStates() {
      synchronized(this) {
         int var2 = this.latchedKeyState;
         this.latchedKeyState = this.actualKeyState;
         return var2;
      }
   }

   public static boolean access$000(GameCanvas var0) {
      return var0.suppressKeyEvents;
   }

   public static int access$176(GameCanvas var0, int var1) {
      return var0.latchedKeyState |= var1;
   }

   public static int access$276(GameCanvas var0, int var1) {
      return var0.actualKeyState |= var1;
   }

   public static int access$272(GameCanvas var0, int var1) {
      return var0.actualKeyState &= var1;
   }

   public static int access$202(GameCanvas var0, int var1) {
      return var0.actualKeyState = var1;
   }
}
