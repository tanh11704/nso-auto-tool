package javax.microedition.media.tone;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ToneEvent extends Event {
    public ToneEvent(byte[] bArr, MidiSequence midiSequence) {
        super(bArr, midiSequence);
    }

    private static int doStaticValidate(int i, byte[] bArr) {
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if (b < -1 || b > 127) {
            return 0;
        }
        if (b2 < 1 || b2 > 127) {
            throw new IllegalArgumentException("Note duration out of range, valid range is 1 <= duration <=127");
        }
        return 2;
    }

    private static int processToneEvent(byte b, byte b2, boolean z, MidiSequence midiSequence) throws MidiSequenceException {
        midiSequence.writeMidiEvent(0, z ? MidiToneConstants.MIDI_NOTE_OFF : MidiToneConstants.MIDI_NOTE_ON, b, (byte) 127);
        midiSequence.writeMidiEvent(b2, MidiToneConstants.MIDI_NOTE_OFF, b, (byte) 127);
        return 2;
    }

    public static int staticAdvance(int i, byte[] bArr, MidiSequence midiSequence) {
        int iDoStaticValidate = doStaticValidate(i, bArr);
        if (iDoStaticValidate == 0) {
            return 0;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if (b == -1) {
            return processToneEvent(b, b2, true, midiSequence);
        }
        return (b < 0 || b > 127) ? iDoStaticValidate : processToneEvent(b, b2, false, midiSequence);
    }

    @Override // javax.microedition.media.tone.Event
    public int advance(int i) {
        return staticAdvance(i, this.sequence, this.midiSequence);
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
        return doStaticValidate(i, this.sequence);
    }
}
