package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface FlashControl extends Control {
    public static final int AUTO = 2;
    public static final int AUTO_WITH_REDEYEREDUCE = 3;
    public static final int FILLIN = 6;
    public static final int FORCE = 4;
    public static final int FORCE_WITH_REDEYEREDUCE = 5;
    public static final int OFF = 1;

    int getMode();

    int[] getSupportedModes();

    boolean isFlashReady();

    void setMode(int i);
}
