import java.io.InputStream;
import java.net.URL;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.applet.Main;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

public final class bl implements EmulatorContext {
   private InputMethod a;
   private DeviceDisplay b;
   private FontManager c;
   private final Main d;

   public bl(Main var1) {
      this.d = var1;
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
      return this.getClass().getResourceAsStream(var1);
   }

   public final boolean platformRequest(String var1) {
      try {
         this.d.getAppletContext().showDocument(new URL(var1), "mini");
      } catch (Exception var2) {
      }

      return false;
   }
}
