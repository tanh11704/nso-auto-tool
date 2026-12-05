import java.io.InputStream;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.app.Headless;
import org.microemu.app.ui.noui.NoUiDisplayComponent;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

public final class J implements EmulatorContext {
   private DisplayComponent a = new NoUiDisplayComponent();
   private InputMethod b = new J2SEInputMethod();
   private DeviceDisplay c = new J2SEDeviceDisplay(this);
   private FontManager d = new J2SEFontManager();

   public J(Headless var1) {
   }

   public final DisplayComponent getDisplayComponent() {
      return this.a;
   }

   public final InputMethod getDeviceInputMethod() {
      return this.b;
   }

   public final DeviceDisplay getDeviceDisplay() {
      return this.c;
   }

   public final FontManager getDeviceFontManager() {
      return this.d;
   }

   public final InputStream getResourceAsStream(String var1) {
      return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(var1);
   }

   public final boolean platformRequest(String var1) {
      (new Thread(new K(this, var1))).start();
      return false;
   }
}
