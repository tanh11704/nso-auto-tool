package javax.microedition.amms.control.audioeffect;

import javax.microedition.amms.control.EffectControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ChorusControl extends EffectControl {
    int getAverageDelay();

    int getMaxAverageDelay();

    int getMaxModulationDepth();

    int getMaxModulationRate();

    int getMinModulationRate();

    int getModulationDepth();

    int getModulationRate();

    int getWetLevel();

    void setAverageDelay(int i);

    void setModulationDepth(int i);

    void setModulationRate(int i);

    int setWetLevel(int i);
}
