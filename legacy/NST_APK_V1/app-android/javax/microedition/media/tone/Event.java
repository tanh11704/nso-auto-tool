package javax.microedition.media.tone;

import android.util.Log;
import java.util.Stack;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Event {
    public static final byte EVENT_SIZE = 2;
    private static final String TAG = "javax.microedition.media.tone.Event";
    protected MidiSequence midiSequence;
    protected byte[] sequence;
    protected static Stack<Integer> returnPositionStack = new Stack<>();
    private static Stack<Integer> currentBlockNumStack = new Stack<>();

    public Event(byte[] bArr, MidiSequence midiSequence) {
        this.sequence = bArr;
        this.midiSequence = midiSequence;
    }

    public abstract int advance(int i);

    public abstract void checkEventAtNextPosition(int i);

    public abstract int doValidate(int i);

    public void enterBlock(int i) {
        currentBlockNumStack.push(new Integer(i));
    }

    public void leaveBlock(int i) {
        if (currentBlockNumStack.isEmpty()) {
            Log.w(TAG, "MMA: Event: leaveBlock: Not inside block, IAE");
            throw new IllegalArgumentException("Illegal Sequence, invalid block number found");
        }
        if (i == currentBlockNumStack.pop().intValue()) {
            return;
        }
        Log.w(TAG, "MMA: Event: leaveBlock: Incorrect block number, IAE");
        throw new IllegalArgumentException("Illegal Sequence, invalid block number found");
    }

    public void reset() {
        if (!returnPositionStack.empty()) {
            returnPositionStack = new Stack<>();
        }
        if (currentBlockNumStack.isEmpty()) {
            return;
        }
        currentBlockNumStack = new Stack<>();
    }

    public int validate(int i) {
        try {
            int iDoValidate = doValidate(i);
            if (iDoValidate < 0) {
                throw new Error();
            }
            if (iDoValidate != 0) {
                checkEventAtNextPosition(i + iDoValidate);
            }
            return iDoValidate;
        } catch (ArrayIndexOutOfBoundsException unused) {
            Log.w(TAG, "MMA: Event: validate: AIOOBE");
            return 0;
        }
    }
}
