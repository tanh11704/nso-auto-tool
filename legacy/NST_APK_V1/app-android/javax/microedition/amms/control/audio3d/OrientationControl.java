package javax.microedition.amms.control.audio3d;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface OrientationControl extends Control {
    int[] getOrientationVectors();

    void setOrientation(int i, int i2, int i3);

    void setOrientation(int[] iArr, int[] iArr2);
}
