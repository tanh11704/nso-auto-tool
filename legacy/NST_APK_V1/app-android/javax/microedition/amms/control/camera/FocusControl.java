package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface FocusControl extends Control {
    public static final int AUTO = -1000;
    public static final int AUTO_LOCK = -1005;
    public static final int NEXT = -1001;
    public static final int PREVIOUS = -1002;
    public static final int UNKNOWN = -1004;

    int getFocus();

    int getFocusSteps();

    boolean getMacro();

    int getMinFocus();

    boolean isAutoFocusSupported();

    boolean isMacroSupported();

    boolean isManualFocusSupported();

    int setFocus(int i);

    void setMacro(boolean z);
}
