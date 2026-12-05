import java.io.InputStream;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

public final class b implements EmulatorContext {
   private EmulatorContext a;

   public b(EmulatorContext var1) {
      this.a = var1;
   }

   public final DeviceDisplay getDeviceDisplay() {
      return this.a.getDeviceDisplay();
   }

   public final FontManager getDeviceFontManager() {
      return this.a.getDeviceFontManager();
   }

   public final InputMethod getDeviceInputMethod() {
      return this.a.getDeviceInputMethod();
   }

   public final DisplayComponent getDisplayComponent() {
      return this.a.getDisplayComponent();
   }

   public final InputStream getResourceAsStream(String var1) {
      return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(var1);
   }

   public final boolean platformRequest(String var1) {
      (new Thread(new c(this, var1))).start();
      return false;
   }
}
