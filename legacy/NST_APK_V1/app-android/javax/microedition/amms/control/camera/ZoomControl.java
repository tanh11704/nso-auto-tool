package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ZoomControl extends Control {
    public static final int NEXT = -1001;
    public static final int PREVIOUS = -1002;
    public static final int UNKNOWN = -1004;

    int getDigitalZoom();

    int getDigitalZoomLevels();

    int getMaxDigitalZoom();

    int getMaxOpticalZoom();

    int getMinFocalLength();

    int getOpticalZoom();

    int getOpticalZoomLevels();

    int setDigitalZoom(int i);

    int setOpticalZoom(int i);
}
