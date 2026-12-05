package javax.microedition.amms.control.imageeffect;

import javax.microedition.amms.control.EffectControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ImageTonalityControl extends EffectControl {
    public static final int AUTO = -1000;
    public static final int NEXT = -1001;
    public static final int PREVIOUS = -1002;

    int getBrightness();

    int getBrightnessLevels();

    int getContrast();

    int getContrastLevels();

    int getGamma();

    int getGammaLevels();

    int setBrightness(int i);

    int setContrast(int i);

    int setGamma(int i);
}
