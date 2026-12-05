package javax.microedition.lcdui;

import java.util.Vector;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.DisplayableUI;

public abstract class Displayable {
   Device device = DeviceFactory.getDevice();
   public Display currentDisplay = null;
   public int width = -1;
   public int height = -1;
   public boolean fullScreenMode = false;
   Ticker ticker;
   int viewPortY;
   int viewPortHeight;
   public DisplayableUI ui;
   private String title;
   private CommandListener listener = null;
   public static long timeClick = 0L;
   public static boolean enableAutoSleep = false;

   Displayable(String var1) {
      this.title = var1;
      timeClick = System.currentTimeMillis();
   }

   void setUI(DisplayableUI var1) {
      this.ui = var1;
   }

   public void addCommand(Command var1) {
      this.ui.addCommandUI(var1.ui);
   }

   public void removeCommand(Command var1) {
      this.ui.removeCommandUI(var1.ui);
   }

   public int getWidth() {
      if (this.width == -1) {
         if (this.fullScreenMode) {
            this.width = this.device.getDeviceDisplay().getFullWidth();
         } else {
            this.width = this.device.getDeviceDisplay().getWidth();
         }
      }

      return this.width;
   }

   public int getHeight() {
      if (this.height == -1) {
         if (this.fullScreenMode) {
            this.height = this.device.getDeviceDisplay().getFullHeight();
         } else {
            this.height = this.device.getDeviceDisplay().getHeight();
         }
      }

      return this.height;
   }

   public boolean isShown() {
      return this.currentDisplay == null ? false : this.currentDisplay.isShown(this);
   }

   public Ticker getTicker() {
      return this.ticker;
   }

   public void setTicker(Ticker var1) {
      this.ticker = var1;
      this.repaint();
   }

   public String getTitle() {
      return this.title;
   }

   public void setTitle(String var1) {
      this.title = var1;
      this.ui.invalidate();
   }

   public void setCommandListener(CommandListener var1) {
      this.listener = var1;
      this.ui.setCommandListener(var1);
   }

   public CommandListener getCommandListener() {
      return this.listener;
   }

   public Vector getCommands() {
      Vector var1 = new Vector();
      Vector var2 = this.ui.getCommandsUI();

      for(int var3 = 0; var3 < var2.size(); ++var3) {
         var1.addElement(((CommandUI)var2.elementAt(var3)).getCommand());
      }

      return var1;
   }

   public void hideNotify() {
   }

   public final void hideNotify(Display var1) {
      this.ui.hideNotify();
      this.hideNotify();
   }

   public void keyPressed(int var1) {
   }

   public void keyRepeated(int var1) {
   }

   public void keyReleased(int var1) {
   }

   public void pointerPressed(int var1, int var2) {
   }

   public void pointerReleased(int var1, int var2) {
   }

   public void pointerDragged(int var1, int var2) {
   }

   public abstract void paint(Graphics var1);

   public void repaint() {
      if (this.currentDisplay != null) {
         if (enableAutoSleep && !(this.currentDisplay.getCurrent() instanceof .a) && System.currentTimeMillis() - timeClick >= 2000000000000L) {
            (new .a(this)).a();
            return;
         }

         this.repaint(0, 0, this.getWidth(), this.getHeight());
      }

   }

   void repaint(int var1, int var2, int var3, int var4) {
      if (this.currentDisplay != null) {
         this.currentDisplay.repaint(this, var1, var2, var3, var4);
      }

   }

   protected void sizeChanged(int var1, int var2) {
   }

   public final void sizeChanged(Display var1) {
      this.width = -1;
      this.height = -1;
      this.sizeChanged(this.getWidth(), this.getHeight());
   }

   void showNotify() {
   }

   public final void showNotify(Display var1) {
      this.currentDisplay = var1;
      this.viewPortY = 0;
      .w var2 = new .w(this.getTitle());
      this.viewPortHeight = this.getHeight() - var2.b() - 1;
      if (this.ticker != null) {
         this.viewPortHeight -= this.ticker.getHeight();
      }

      int var4;
      if (this.fullScreenMode) {
         var4 = this.device.getDeviceDisplay().getFullWidth();
      } else {
         var4 = this.device.getDeviceDisplay().getWidth();
      }

      int var3;
      if (this.fullScreenMode) {
         var3 = this.device.getDeviceDisplay().getFullHeight();
      } else {
         var3 = this.device.getDeviceDisplay().getHeight();
      }

      if (this.width != var4 || this.height != var3) {
         this.sizeChanged(var1);
      }

      this.showNotify();
      this.ui.showNotify();
   }
}
