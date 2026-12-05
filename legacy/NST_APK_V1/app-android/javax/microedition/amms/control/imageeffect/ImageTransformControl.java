package javax.microedition.amms.control.imageeffect;

import javax.microedition.amms.control.EffectControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ImageTransformControl extends EffectControl {
    int getSourceHeight();

    int getSourceWidth();

    void setSourceRect(int i, int i2, int i3, int i4);

    void setTargetSize(int i, int i2, int i3);
}
