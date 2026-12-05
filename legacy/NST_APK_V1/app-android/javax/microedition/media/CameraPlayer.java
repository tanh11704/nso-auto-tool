package javax.microedition.media;

import javax.microedition.lcdui.VideoItem;
import javax.microedition.media.control.VideoControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CameraPlayer extends BasePlayer implements VideoControl {
    private final CameraController controller = new CameraController();

    public CameraPlayer() {
        addControl(VideoControl.class.getName(), this);
    }

    @Override // javax.microedition.media.control.VideoControl
    public int getDisplayHeight() {
        return 0;
    }

    @Override // javax.microedition.media.control.VideoControl
    public int getDisplayWidth() {
        return 0;
    }

    @Override // javax.microedition.media.control.VideoControl
    public int getDisplayX() {
        return 0;
    }

    @Override // javax.microedition.media.control.VideoControl
    public int getDisplayY() {
        return 0;
    }

    @Override // javax.microedition.media.control.VideoControl
    public byte[] getSnapshot(String str) {
        return this.controller.getSnapshot();
    }

    @Override // javax.microedition.media.control.VideoControl
    public int getSourceHeight() {
        return 0;
    }

    @Override // javax.microedition.media.control.VideoControl
    public int getSourceWidth() {
        return 0;
    }

    @Override // javax.microedition.media.control.VideoControl, javax.microedition.media.control.GUIControl
    public Object initDisplayMode(int i, Object obj) {
        if (i == 0) {
            return new VideoItem(this.controller);
        }
        return null;
    }

    @Override // javax.microedition.media.control.VideoControl
    public void setDisplayFullScreen(boolean z) {
    }

    @Override // javax.microedition.media.control.VideoControl
    public void setVisible(boolean z) {
    }

    @Override // javax.microedition.media.control.VideoControl
    public void setDisplayLocation(int i, int i2) {
    }

    @Override // javax.microedition.media.control.VideoControl
    public void setDisplaySize(int i, int i2) {
    }
}
