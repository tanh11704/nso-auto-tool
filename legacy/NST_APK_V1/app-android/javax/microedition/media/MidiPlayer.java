package javax.microedition.media;

import javax.microedition.media.control.MIDIControl;
import org.billthefarmer.mididriver.MidiDriver;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MidiPlayer extends BasePlayer implements MIDIControl {
    private final MidiDriver midiDriver = MidiInterface.getDriver();

    public MidiPlayer() {
        addControl(MIDIControl.class.getName(), this);
    }

    @Override // javax.microedition.media.control.MIDIControl
    public int[] getBankList(boolean z) {
        return new int[0];
    }

    @Override // javax.microedition.media.control.MIDIControl
    public int getChannelVolume(int i) {
        return -1;
    }

    @Override // javax.microedition.media.control.MIDIControl
    public String getKeyName(int i, int i2, int i3) {
        return null;
    }

    @Override // javax.microedition.media.control.MIDIControl
    public int[] getProgram(int i) {
        return new int[0];
    }

    @Override // javax.microedition.media.control.MIDIControl
    public int[] getProgramList(int i) {
        return new int[0];
    }

    @Override // javax.microedition.media.control.MIDIControl
    public String getProgramName(int i, int i2) {
        return "";
    }

    @Override // javax.microedition.media.control.MIDIControl
    public boolean isBankQuerySupported() {
        return false;
    }

    @Override // javax.microedition.media.control.MIDIControl
    public int longMidiEvent(byte[] bArr, int i, int i2) {
        if (this.midiDriver.write(bArr)) {
            return bArr.length;
        }
        return -1;
    }

    @Override // javax.microedition.media.control.MIDIControl
    public void setProgram(int i, int i2, int i3) {
        this.midiDriver.write(new byte[]{(byte) (i | (-64)), (byte) i3});
    }

    @Override // javax.microedition.media.control.MIDIControl
    public void shortMidiEvent(int i, int i2, int i3) {
        this.midiDriver.write(new byte[]{(byte) i, (byte) i2, (byte) i3});
    }

    @Override // javax.microedition.media.control.MIDIControl
    public void setChannelVolume(int i, int i2) {
    }
}
