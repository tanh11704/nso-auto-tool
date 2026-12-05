package javax.microedition.lcdui;

import android.view.View;
import defpackage.C0914xp;
import javax.microedition.media.CameraController;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class VideoItem extends Item {
    private final CameraController controller;
    private C0914xp view;

    public VideoItem(CameraController cameraController) {
        this.controller = cameraController;
    }

    @Override // javax.microedition.lcdui.Item
    public void clearItemContentView() {
        this.view = null;
    }

    @Override // javax.microedition.lcdui.Item
    public View getItemContentView() {
        if (this.view == null) {
            C0914xp c0914xp = new C0914xp(ContextHolder.getAppContext());
            this.view = c0914xp;
            this.controller.setUp(c0914xp);
        }
        return this.view;
    }
}
