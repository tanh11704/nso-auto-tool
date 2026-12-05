package javax.microedition.media;

import javax.microedition.media.control.ToneControl;
import javax.microedition.media.tone.MidiToneConstants;
import javax.microedition.media.tone.ToneSequence;
import org.billthefarmer.mididriver.MidiDriver;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class TonePlayer extends BasePlayer implements ToneControl {
    private static final byte[] EMPTY_MIDI_SEQUENCE = {77, 84, 104, MidiToneConstants.TONE_MAX_VOLUME, 0, 0, 0, 6, 0, 0, 0, 1, 0, 16, 77, 84, 114, 107, 0, 0, 0, 18, 0, -1, 81, 3, 7, -95, 32, 0, MidiToneConstants.MIDI_PROGRAM_CHANGE, 1, 0, MidiToneConstants.MIDI_NOTE_OFF, 64, 127, 0, -1, 47, 0};
    private long duration;
    private final MidiDriver midiDriver = MidiInterface.getDriver();
    private byte[] midiSequence = EMPTY_MIDI_SEQUENCE;

    public TonePlayer() {
        addControl(ToneControl.class.getName(), this);
    }

    @Override // javax.microedition.media.BasePlayer
    public long doGetDuration() {
        return this.duration;
    }

    @Override // javax.microedition.media.BasePlayer
    public void doStart() {
        this.midiDriver.write(this.midiSequence);
    }

    @Override // javax.microedition.media.control.ToneControl
    public void setSequence(byte[] bArr) {
        try {
            ToneSequence toneSequence = new ToneSequence(bArr);
            toneSequence.process();
            this.midiSequence = toneSequence.getByteArray();
            this.duration = toneSequence.getDuration();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
