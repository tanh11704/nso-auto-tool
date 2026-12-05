package javax.microedition.io;

import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.io.PushRegistryDelegate;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PushRegistry {
    private static PushRegistryDelegate impl = (PushRegistryDelegate) ImplFactory.getImplementation(PushRegistry.class, PushRegistryDelegate.class);

    public static String getFilter(String str) {
        return impl.getFilter(str);
    }

    public static String getMIDlet(String str) {
        return impl.getMIDlet(str);
    }

    public static String[] listConnections(boolean z) {
        return impl.listConnections(z);
    }

    public static long registerAlarm(String str, long j) {
        return impl.registerAlarm(str, j);
    }

    public static void registerConnection(String str, String str2, String str3) {
        impl.registerConnection(str, str2, str3);
    }

    public static boolean unregisterConnection(String str) {
        return impl.unregisterConnection(str);
    }
}
