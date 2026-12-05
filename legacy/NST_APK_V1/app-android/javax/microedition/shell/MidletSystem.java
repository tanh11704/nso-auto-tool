package javax.microedition.shell;

import android.text.TextUtils;
import defpackage.InterfaceC0549nj;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.lcdui.Display;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@InterfaceC0549nj
public final class MidletSystem {
    private static final Map<String, String> PROPERTY = new ConcurrentHashMap();
    private static final String TAG = "javax.microedition.shell.MidletSystem";

    public static String getProperty(String str) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        String systemProperty = slotSessionCurrent != null ? slotSessionCurrent.getSystemProperty(str) : null;
        if (systemProperty == null) {
            systemProperty = PROPERTY.get(str);
        }
        if (!Display.isMultiTouchSupported() || !str.equals("com.nokia.pointer.number")) {
            return TextUtils.isEmpty(systemProperty) ? System.getProperty(str) : systemProperty;
        }
        if (Display.getDisplay(null) != null) {
            return Display.getPointerNumber();
        }
        return null;
    }

    public static void setProperty(String str, String str2) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            slotSessionCurrent.setSystemProperty(str, str2);
        } else {
            PROPERTY.put(str, str2);
        }
    }
}
