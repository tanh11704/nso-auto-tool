package org.microemu;

import java.io.InputStream;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

public interface EmulatorContext {
   DisplayComponent getDisplayComponent();

   InputMethod getDeviceInputMethod();

   DeviceDisplay getDeviceDisplay();

   FontManager getDeviceFontManager();

   InputStream getResourceAsStream(String var1);

   boolean platformRequest(String var1);
}
