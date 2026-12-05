package javax.microedition.media.tone;

import android.util.Log;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ToneSequence {
    private static final String TAG = "javax.microedition.media.tone.ToneSequence";
    private EventList eventList;
    private MidiSequence midiSequence = new MidiSequence((byte) 0, MidiToneConstants.MIDI_TONE_INSTRUMENT);
    private byte[] toneSequence;

    public ToneSequence(byte[] bArr) {
        this.toneSequence = bArr;
        this.eventList = new EventList(this.toneSequence, this.midiSequence);
    }

    public byte[] getByteArray() {
        return this.midiSequence.getByteArray();
    }

    public long getDuration() {
        return this.midiSequence.getCumulativeDuration();
    }

    public ByteArrayInputStream getStream() {
        return this.midiSequence.getStream();
    }

    public void process() {
        int i;
        this.eventList.reset();
        byte[] bArr = this.toneSequence;
        if (bArr.length % 2 != 0) {
            throw new IllegalArgumentException("Illegal sequence, tone sequence must be multiple of single tone event size (2)");
        }
        int i2 = 0;
        if (bArr[0] != -2 || bArr[1] != 1) {
            throw new IllegalArgumentException("Illegal sequence, first two bytes must belong to version");
        }
        if (bArr[2] == -3) {
            this.midiSequence.setTempo(bArr[3]);
            i = 4;
        } else {
            i = 2;
        }
        byte[] bArr2 = this.toneSequence;
        if (bArr2[i] == -4) {
            this.midiSequence.setResolution(bArr2[i + 1]);
            i += 2;
        }
        while (i < this.toneSequence.length) {
            int iValidate = this.eventList.validate(i);
            i += iValidate;
            if (iValidate == 0) {
                if (i != this.toneSequence.length) {
                    throw new IllegalArgumentException("Validation failed, sequence corrupted");
                }
                break;
            }
        }
        for (int length = this.toneSequence.length - 2; length >= 0; length -= 2) {
            byte b = this.toneSequence[length];
            if (b < -9) {
                throw new IllegalArgumentException("Illegal sequence, lower value command than ToneControl.REPEAT found");
            }
            if (b < -1 && b != -7 && b != -8 && b != -9) {
                i2 = length + 2;
                break;
            }
        }
        if (i2 < 2) {
            throw new IllegalArgumentException("Illegal sequence, no start position found");
        }
        while (i2 > 0) {
            try {
                if (i2 >= this.toneSequence.length) {
                    return;
                }
                int iAdvance = this.eventList.advance(i2);
                i2 += iAdvance;
                if (iAdvance == 0) {
                    if (i2 == this.toneSequence.length) {
                        return;
                    } else {
                        throw new IllegalArgumentException("Validation failed, sequence corrupted");
                    }
                }
            } catch (MidiSequenceException unused) {
                Log.w(TAG, "MMA: ToneSequence: MIDI maximum lenght reached.");
                return;
            }
        }
    }
}
