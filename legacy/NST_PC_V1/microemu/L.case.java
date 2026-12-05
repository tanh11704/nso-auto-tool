import java.io.InputStream;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

public final class L implements EmulatorContext {
   private InputMethod a;
   private DeviceDisplay b;
   private FontManager c;
   // $FF: synthetic field
   private Main d;

   public L(Main var1) {
      this.d = var1;
      super();
      this.a = new J2SEInputMethod();
      this.b = new J2SEDeviceDisplay(this);
      this.c = new J2SEFontManager();
   }

   public final DisplayComponent getDisplayComponent() {
      return Main.a(this.d).getDisplayComponent();
   }

   public final InputMethod getDeviceInputMethod() {
      return this.a;
   }

   public final DeviceDisplay getDeviceDisplay() {
      return this.b;
   }

   public final FontManager getDeviceFontManager() {
      return this.c;
   }

   public final InputStream getResourceAsStream(String var1) {
      return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(var1);
   }

   public final boolean platformRequest(String var1) {
      (new Thread(new M(this, var1))).start();
      return false;
   }
}
