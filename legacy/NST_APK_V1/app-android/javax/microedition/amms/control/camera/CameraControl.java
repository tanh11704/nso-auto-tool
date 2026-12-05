package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface CameraControl extends Control {
    public static final int ROTATE_LEFT = 2;
    public static final int ROTATE_NONE = 1;
    public static final int ROTATE_RIGHT = 3;
    public static final int UNKNOWN = -1004;

    void enableShutterFeedback(boolean z);

    int getCameraRotation();

    String getExposureMode();

    int getStillResolution();

    String[] getSupportedExposureModes();

    int[] getSupportedStillResolutions();

    int[] getSupportedVideoResolutions();

    int getVideoResolution();

    boolean isShutterFeedbackEnabled();

    void setExposureMode(String str);

    void setStillResolution(int i);

    void setVideoResolution(int i);
}
