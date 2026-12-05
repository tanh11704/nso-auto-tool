package javax.microedition.media.tone;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PlayBlockEvent extends Event {
    public static final int PLAY_BLOCK_MAX_VALUE = 127;
    public static final int PLAY_BLOCK_MIN_VALUE = 0;

    public PlayBlockEvent(byte[] bArr, MidiSequence midiSequence) {
        super(bArr, midiSequence);
    }

    private int findBlock(int i) {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.sequence;
            if (i2 >= bArr.length) {
                throw new IllegalArgumentException("No block found, sequence is corrupted");
            }
            if (bArr[i2] == -5 && bArr[i2 + 1] == i) {
                return i2;
            }
            i2 += 2;
        }
    }

    @Override // javax.microedition.media.tone.Event
    public int advance(int i) {
        int iDoValidate = doValidate(i);
        if (iDoValidate == 0) {
            return iDoValidate;
        }
        Event.returnPositionStack.push(new Integer(i + 2));
        return findBlock(this.sequence[i + 1]) - i;
    }

    @Override // javax.microedition.media.tone.Event
    public void checkEventAtNextPosition(int i) {
        try {
            byte b = this.sequence[i];
            if (b < -1 && b != -6 && b != -7 && b != -8 && b != -9) {
                throw new IllegalArgumentException("Illegal event found, sequence is corrupted");
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
    }

    @Override // javax.microedition.media.tone.Event
    public int doValidate(int i) {
        byte[] bArr = this.sequence;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if (b != -7) {
            return 0;
        }
        if (b2 < 0 || b2 > 127) {
            throw new IllegalArgumentException("Block number out of range");
        }
        findBlock(b2);
        return 2;
    }
}
