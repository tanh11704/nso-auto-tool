package javax.microedition.lcdui;

import java.util.Timer;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.EventDispatcher$Event;
import org.microemu.device.ui.EventDispatcher$PaintEvent;
import org.microemu.device.ui.EventDispatcher$ShowNotifyEvent;

public class Display {
   public static final int LIST_ELEMENT = 1;
   public static final int CHOICE_GROUP_ELEMENT = 2;
   public static final int ALERT = 3;
   public static final int COLOR_BACKGROUND = 0;
   public static final int COLOR_FOREGROUND = 1;
   public static final int COLOR_HIGHLIGHTED_BACKGROUND = 2;
   public static final int COLOR_HIGHLIGHTED_FOREGROUND = 3;
   public static final int COLOR_BORDER = 4;
   public static final int COLOR_HIGHLIGHTED_BORDER = 5;
   private Displayable current = null;
   private .n accessor = null;
   private EventDispatcher eventDispatcher;
   private final Timer timer = new Timer();

   Display() {
      this.accessor = new .n(this, this);
      this.eventDispatcher = DeviceFactory.getDevice().getUIFactory().createEventDispatcher(this);
      this.timer.scheduleAtFixedRate(new .t(this, new .u(this, (byte)0)), 0L, (long)Ticker.PAINT_TIMEOUT);
      this.timer.scheduleAtFixedRate(new .t(this, new .r(this, (byte)0)), 0L, (long)Ticker.PAINT_TIMEOUT);
   }

   public void callSerially(Runnable var1) {
      this.eventDispatcher.put(var1);
   }

   public int numAlphaLevels() {
      return DeviceFactory.getDevice().getDeviceDisplay().numAlphaLevels();
   }

   public int numColors() {
      return DeviceFactory.getDevice().getDeviceDisplay().numColors();
   }

   public boolean flashBacklight(int var1) {
      return false;
   }

   public static Display getDisplay(MIDlet var0) {
      Display var1;
      if (MIDletBridge.getMIDletAccess(var0).getDisplayAccess() == null) {
         var1 = new Display();
         MIDletBridge.getMIDletAccess(var0).setDisplayAccess(var1.accessor);
      } else {
         var1 = MIDletBridge.getMIDletAccess(var0).getDisplayAccess().getDisplay();
      }

      return var1;
   }

   public int getColor(int var1) {
      switch (var1) {
         case 0:
         case 3:
         case 5:
            return 16777215;
         default:
            return 0;
      }
   }

   public int getBorderStyle(boolean var1) {
      return var1 ? 1 : 0;
   }

   public int getBestImageWidth(int var1) {
      return 0;
   }

   public int getBestImageHeight(int var1) {
      return 0;
   }

   public Displayable getCurrent() {
      return this.current;
   }

   public boolean isColor() {
      return DeviceFactory.getDevice().getDeviceDisplay().isColor();
   }

   public void setCurrent(Displayable var1) {
      if (var1 != null) {
         EventDispatcher var10000 = this.eventDispatcher;
         EventDispatcher var10003 = this.eventDispatcher;
         var10003.getClass();
         var10000.put((EventDispatcher$Event)(new EventDispatcher$ShowNotifyEvent(var10003, new .k(this, var1))));
      }

   }

   public void setCurrent(Alert var1, Displayable var2) {
      Alert.nextDisplayable = var2;
      this.current = var1;
      this.current.showNotify(this);
      this.current.repaint();
      if (var1.getTimeout() != -2) {
         .m var3 = new .m(this, var1.getTimeout());
         (new Thread(var3)).start();
      }

   }

   public void setCurrentItem(Item var1) {
   }

   public boolean vibrate(int var1) {
      return DeviceFactory.getDevice().vibrate(var1);
   }

   void clearAlert() {
      this.setCurrent(Alert.nextDisplayable);
   }

   static int getGameAction(int var0) {
      return DeviceFactory.getDevice().getInputMethod().getGameAction(var0);
   }

   static int getKeyCode(int var0) {
      return DeviceFactory.getDevice().getInputMethod().getKeyCode(var0);
   }

   static String getKeyName(int var0) {
      return DeviceFactory.getDevice().getInputMethod().getKeyName(var0);
   }

   boolean isShown(Displayable var1) {
      return this.current != null && this.current == var1;
   }

   public void repaint(Displayable var1, int var2, int var3, int var4, int var5) {
      if (this.current == var1) {
         EventDispatcher var10000 = this.eventDispatcher;
         EventDispatcher var10003 = this.eventDispatcher;
         var10003.getClass();
         var10000.put((EventDispatcher$Event)(new EventDispatcher$PaintEvent(var10003, var2, var3, var4, var5)));
      }

   }

   public void serviceRepaints() {
      if ("event-thread".equals(Thread.currentThread().getName())) {
         DeviceFactory.getDevice().getDeviceDisplay().repaint(0, 0, this.current.getWidth(), this.current.getHeight());
      } else {
         this.eventDispatcher.serviceRepaints();
      }
   }

   public void setScrollDown(boolean var1) {
      DeviceFactory.getDevice().getDeviceDisplay().setScrollDown(var1);
   }

   public void setScrollUp(boolean var1) {
      DeviceFactory.getDevice().getDeviceDisplay().setScrollUp(var1);
   }

   // $FF: synthetic method
   public static Displayable access$000(Display var0) {
      return var0.current;
   }

   // $FF: synthetic method
   public static EventDispatcher access$100(Display var0) {
      return var0.eventDispatcher;
   }

   // $FF: synthetic method
   public static Timer access$200(Display var0) {
      return var0.timer;
   }

   // $FF: synthetic method
   public static Displayable access$002(Display var0, Displayable var1) {
      return var0.current = var1;
   }
}
