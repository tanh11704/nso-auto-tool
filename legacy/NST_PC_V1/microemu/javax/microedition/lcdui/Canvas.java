package javax.microedition.lcdui;

import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;

public abstract class Canvas extends Displayable {
   public static final int UP = 1;
   public static final int DOWN = 6;
   public static final int LEFT = 2;
   public static final int RIGHT = 5;
   public static final int FIRE = 8;
   public static final int GAME_A = 9;
   public static final int GAME_B = 10;
   public static final int GAME_C = 11;
   public static final int GAME_D = 12;
   public static final int KEY_NUM0 = 48;
   public static final int KEY_NUM1 = 49;
   public static final int KEY_NUM2 = 50;
   public static final int KEY_NUM3 = 51;
   public static final int KEY_NUM4 = 52;
   public static final int KEY_NUM5 = 53;
   public static final int KEY_NUM6 = 54;
   public static final int KEY_NUM7 = 55;
   public static final int KEY_NUM8 = 56;
   public static final int KEY_NUM9 = 57;
   public static final int KEY_STAR = 42;
   public static final int KEY_POUND = 35;

   public Canvas() {
      super((String)null);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createCanvasUI(this));
   }

   public int getGameAction(int var1) {
      return Display.getGameAction(var1);
   }

   public int getKeyCode(int var1) {
      return Display.getKeyCode(var1);
   }

   public String getKeyName(int var1) {
      return Display.getKeyName(var1);
   }

   public boolean hasPointerEvents() {
      return this.device.hasPointerEvents();
   }

   public boolean hasPointerMotionEvents() {
      return this.device.hasPointerMotionEvents();
   }

   public boolean hasRepeatEvents() {
      return this.device.hasRepeatEvents();
   }

   protected void hideNotify() {
   }

   public boolean isDoubleBuffered() {
      return true;
   }

   protected void keyPressed(int var1) {
   }

   protected void keyRepeated(int var1) {
   }

   protected void keyReleased(int var1) {
   }

   protected abstract void paint(Graphics var1);

   protected void pointerPressed(int var1, int var2) {
   }

   protected void pointerReleased(int var1, int var2) {
   }

   protected void pointerDragged(int var1, int var2) {
   }

   public final void repaint() {
      super.repaint();
   }

   public final void repaint(int var1, int var2, int var3, int var4) {
      super.repaint(var1, var2, var3, var4);
   }

   public final void serviceRepaints() {
      if (this.currentDisplay != null) {
         this.currentDisplay.serviceRepaints();
      }

   }

   public void setFullScreenMode(boolean var1) {
      if (this.fullScreenMode != var1) {
         this.fullScreenMode = var1;
         if (this instanceof GameCanvas) {
            this.width = -1;
            this.height = -1;
            MIDletBridge.getGameCanvasKeyAccess((GameCanvas)this).initBuffer();
         }

         if (this.currentDisplay != null) {
            this.sizeChanged(this.currentDisplay);
         }
      }

   }

   protected void sizeChanged(int var1, int var2) {
   }

   protected void showNotify() {
   }
}
