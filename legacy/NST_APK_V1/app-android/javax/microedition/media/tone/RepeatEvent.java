package javax.microedition.media.tone;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RepeatEvent extends Event {
    public static final int REPEAT_MAX_MULTIPLIER = 127;
    public static final int REPEAT_MIN_MULTIPLIER = 2;

    public RepeatEvent(byte[] bArr, MidiSequence midiSequence) {
        super(bArr, midiSequence);
    }

    @Override // javax.microedition.media.tone.Event
    public int advance(int i) {
        byte[] bArr = this.sequence;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        int iDoValidate = doValidate(i);
        int i2 = 0;
        if (iDoValidate == 0) {
            return 0;
        }
        while (i2 < b2) {
            if (ToneEvent.staticAdvance(i + 2, this.sequence, this.midiSequence) == 0) {
                throw new IllegalArgumentException("Illegal sequence, processing events for playing failed");
            }
            i2++;
            iDoValidate = 4;
        }
        return iDoValidate;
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
        if (b != -9) {
            return 0;
        }
        if (b2 < 2 || b2 > 127) {
            throw new IllegalArgumentException("Repeat multiplier out of range, valid range is 2 <= multiplier <= 127");
        }
        if (bArr.length - (i + 2) >= 2) {
            return 4;
        }
        throw new IllegalArgumentException("Illegal ToneControl.REPEAT event, there should be two more bytes available after REPEAT event");
    }
}
