package javax.microedition.media.control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface VideoControl extends GUIControl {
    public static final int USE_DIRECT_VIDEO = 1;

    int getDisplayHeight();

    int getDisplayWidth();

    int getDisplayX();

    int getDisplayY();

    byte[] getSnapshot(String str);

    int getSourceHeight();

    int getSourceWidth();

    @Override // javax.microedition.media.control.GUIControl
    Object initDisplayMode(int i, Object obj);

    void setDisplayFullScreen(boolean z);

    void setDisplayLocation(int i, int i2);

    void setDisplaySize(int i, int i2);

    void setVisible(boolean z);
}
