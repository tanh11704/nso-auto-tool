package javax.microedition.shell;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SlotThrottle {
    private static volatile int backgroundFps = 10;

    private SlotThrottle() {
    }

    public static int capFor(int i) {
        if (!SlotRegistry.isMultiSlot() || i == SlotRegistry.getFocusedSlot()) {
            return 0;
        }
        return backgroundFps;
    }

    public static int getBackgroundFps() {
        return backgroundFps;
    }

    public static void setBackgroundFps(int i) {
        backgroundFps = i;
    }
}
