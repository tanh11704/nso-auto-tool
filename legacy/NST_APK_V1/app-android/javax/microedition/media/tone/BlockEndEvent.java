package javax.microedition.media.tone;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BlockEndEvent extends Event {
    public BlockEndEvent(byte[] bArr, MidiSequence midiSequence) {
        super(bArr, midiSequence);
    }

    @Override // javax.microedition.media.tone.Event
    public int advance(int i) {
        if (doValidate(i) == 0) {
            return 0;
        }
        if (Event.returnPositionStack.empty()) {
            throw new IllegalArgumentException("Illegal BLOCK_END");
        }
        return Event.returnPositionStack.pop().intValue() - i;
    }

    @Override // javax.microedition.media.tone.Event
    public void checkEventAtNextPosition(int i) {
        try {
            byte b = this.sequence[i];
            if (b < -1 && b != -5 && b != -7 && b != -8 && b != -9) {
                throw new IllegalArgumentException("Illegal event found; sequence is corrupted");
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("Validation failed, invalid position found in sequence");
        }
    }

    @Override // javax.microedition.media.tone.Event
    public int doValidate(int i) {
        byte[] bArr = this.sequence;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if (b != -6) {
            return 0;
        }
        leaveBlock(b2);
        return 2;
    }
}
