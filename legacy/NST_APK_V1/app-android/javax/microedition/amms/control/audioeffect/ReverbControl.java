package javax.microedition.amms.control.audioeffect;

import javax.microedition.amms.control.EffectControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ReverbControl extends EffectControl {
    int getReverbLevel();

    int getReverbTime();

    int setReverbLevel(int i);

    void setReverbTime(int i);
}
