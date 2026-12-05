package javax.microedition.amms.control.tuner;

import java.util.Date;
import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface RDSControl extends Control {
    public static final String RADIO_CHANGED = "radio_changed";
    public static final String RDS_NEW_ALARM = "RDS_ALARM";
    public static final String RDS_NEW_DATA = "RDS_NEW_DATA";

    boolean getAutomaticSwitching();

    boolean getAutomaticTA();

    Date getCT();

    int[] getFreqsByPTY(short s);

    int[][] getFreqsByTA(boolean z);

    short getPI();

    String getPS();

    String[] getPSByPTY(short s);

    String[] getPSByTA(boolean z);

    short getPTY();

    String getPTYString(boolean z);

    String getRT();

    boolean getTA();

    boolean getTP();

    boolean isRDSSignal();

    void setAutomaticSwitching(boolean z);

    void setAutomaticTA(boolean z);
}
