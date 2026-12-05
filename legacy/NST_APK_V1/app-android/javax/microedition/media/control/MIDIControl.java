package javax.microedition.media.control;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface MIDIControl extends Control {
    public static final int CONTROL_CHANGE = 176;
    public static final int NOTE_ON = 144;

    int[] getBankList(boolean z);

    int getChannelVolume(int i);

    String getKeyName(int i, int i2, int i3);

    int[] getProgram(int i);

    int[] getProgramList(int i);

    String getProgramName(int i, int i2);

    boolean isBankQuerySupported();

    int longMidiEvent(byte[] bArr, int i, int i2);

    void setChannelVolume(int i, int i2);

    void setProgram(int i, int i2, int i3);

    void shortMidiEvent(int i, int i2, int i3);
}
