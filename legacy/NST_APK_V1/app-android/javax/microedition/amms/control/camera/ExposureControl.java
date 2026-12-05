package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ExposureControl extends Control {
    int getExposureCompensation();

    int getExposureTime();

    int getExposureValue();

    int getFStop();

    int getISO();

    String getLightMetering();

    int getMaxExposureTime();

    int getMinExposureTime();

    int[] getSupportedExposureCompensations();

    int[] getSupportedFStops();

    int[] getSupportedISOs();

    String[] getSupportedLightMeterings();

    void setExposureCompensation(int i);

    int setExposureTime(int i);

    void setFStop(int i);

    void setISO(int i);

    void setLightMetering(String str);
}
