package javax.microedition.amms.control;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface EffectOrderControl extends Control {
    int getEffectOrder(EffectControl effectControl);

    EffectControl[] getEffectOrders();

    int setEffectOrder(EffectControl effectControl, int i);
}
