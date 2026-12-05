package javax.microedition.media.tone;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MidiSequence {
    private static final int MIDI_EVENTS_MAX_BYTE_COUNT = 32768;
    private static final int MIDI_EVENTS_TRACK_GRANULARITY = 100;
    private static final byte MIDI_EVENT_CHANNEL_MASK = -16;
    private static final int MIDI_EVENT_COMMAND_LENGTH = 3;
    public static final byte MIDI_SILENCE_NOTE = 0;
    private static final int MIDI_VARIABLE_LENGTH_MAX_VALUE = 268435455;
    private static final byte TONE_DEFAULT_RESOLUTION = 64;
    private static final byte TONE_DEFAULT_TEMPO = 30;
    private static final byte TONE_MULTIPLIER = 1;
    private byte channel;
    private int duration;
    private byte instrument;
    private int midiEventsByteCount;
    private int tempo = 30;
    private int resolution = 64;
    private ByteArrayOutputStream midiTrackEvents = new ByteArrayOutputStream(100);

    public MidiSequence(byte b, byte b2) {
        this.channel = b;
        this.instrument = b2;
    }

    private int writeVarLen(int i) {
        if (i > MIDI_VARIABLE_LENGTH_MAX_VALUE || i < 0) {
            throw new IllegalArgumentException("Input(time) value is not within range");
        }
        int i2 = i & 127;
        while (true) {
            i >>= 7;
            if (i == 0) {
                break;
            }
            i2 = (i2 << 8) | (i & 127) | 128;
        }
        int i3 = 0;
        while (true) {
            i3++;
            if ((i2 & 128) == 0) {
                return i3;
            }
            i2 >>= 8;
        }
    }

    public byte[] getByteArray() throws IOException {
        this.midiTrackEvents.flush();
        byte[] byteArray = this.midiTrackEvents.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byteArray.length);
        byteArrayOutputStream.write(byteArray);
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray2;
    }

    public long getCumulativeDuration() {
        return (((long) this.duration) * 60000000) / ((long) (this.resolution * this.tempo));
    }

    public ByteArrayInputStream getStream() throws IOException {
        this.midiTrackEvents.flush();
        byte[] byteArray = this.midiTrackEvents.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byteArray.length);
        byteArrayOutputStream.write(byteArray);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        byteArrayOutputStream.close();
        return byteArrayInputStream;
    }

    public void setResolution(int i) {
        if (i < 1 || i > 127) {
            throw new IllegalArgumentException("Resolution is out of range, valid range is 1 <= resolution <= 127");
        }
        this.resolution = i;
    }

    public void setTempo(int i) {
        if (i < 5 || i > 127) {
            throw new IllegalArgumentException("Tempo is out of range, valid range is 5 <= tempo <= 127");
        }
        this.tempo = i;
    }

    public void writeMidiEvent(int i, byte b, byte b2, byte b3) throws MidiSequenceException {
        int i2 = this.midiEventsByteCount;
        if (i2 > 32768) {
            throw new MidiSequenceException();
        }
        this.midiEventsByteCount = i2 + writeVarLen(i);
        if (b == -128) {
            this.duration += i;
        }
        this.midiTrackEvents.write((byte) (((byte) (b & MIDI_EVENT_CHANNEL_MASK)) | this.channel));
        this.midiTrackEvents.write(b2);
        this.midiTrackEvents.write(b3);
        this.midiEventsByteCount += 3;
    }
}
