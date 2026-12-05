package javax.microedition.media.tone;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class VolumeEvent extends Event {
    public VolumeEvent(byte[] bArr, MidiSequence midiSequence) {
        super(bArr, midiSequence);
    }

    @Override // javax.microedition.media.tone.Event
    public int advance(int i) throws MidiSequenceException {
        if (doValidate(i) == 0) {
            return 0;
        }
        byte[] bArr = this.sequence;
        byte b = bArr[i];
        byte b2 = (byte) (bArr[i + 1] * 1.27f);
        if (b2 < 0) {
            b2 = 0;
        }
        if (b2 > 127) {
            b2 = 127;
        }
        this.midiSequence.writeMidiEvent(0, MidiToneConstants.MIDI_CONTROL_CHANGE, (byte) 7, b2);
        return 2;
    }

    @Override // javax.microedition.media.tone.Event
    public void checkEventAtNextPosition(int i) {
        try {
            byte b = this.sequence[i];
            if (b < -1 && b != -6 && b != -7 && b != -8 && b != -9) {
                throw new IllegalArgumentException("Illegal event found; sequence is corrupted");
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
    }

    @Override // javax.microedition.media.tone.Event
    public int doValidate(int i) {
        byte[] bArr = this.sequence;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if (b != -8) {
            return 0;
        }
        if (b2 < 0 || b2 > 100) {
            throw new IllegalArgumentException("Volume is out of range, valid range is  0 <= volume <= 100");
        }
        return 2;
    }
}
