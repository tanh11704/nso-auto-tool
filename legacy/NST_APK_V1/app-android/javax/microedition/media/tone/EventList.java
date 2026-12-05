package javax.microedition.media.tone;

import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class EventList extends Event {
    private static final int EVENT_PROCESSOR_COUNT = 6;
    private final Vector<Event> events;

    public EventList(byte[] bArr, MidiSequence midiSequence) {
        super(bArr, midiSequence);
        Vector<Event> vector = new Vector<>(6);
        this.events = vector;
        vector.addElement(new ToneEvent(bArr, midiSequence));
        vector.addElement(new BlockStartEvent(bArr, midiSequence));
        vector.addElement(new BlockEndEvent(bArr, midiSequence));
        vector.addElement(new PlayBlockEvent(bArr, midiSequence));
        vector.addElement(new RepeatEvent(bArr, midiSequence));
        vector.addElement(new VolumeEvent(bArr, midiSequence));
    }

    @Override // javax.microedition.media.tone.Event
    public int advance(int i) {
        if (this.sequence.length - i < 2) {
            return 0;
        }
        Enumeration<Event> enumerationElements = this.events.elements();
        while (enumerationElements.hasMoreElements()) {
            int iAdvance = enumerationElements.nextElement().advance(i);
            if (iAdvance != 0) {
                return iAdvance;
            }
        }
        throw new IllegalArgumentException("Illegal event found, sequence is corrupted");
    }

    @Override // javax.microedition.media.tone.Event
    public void checkEventAtNextPosition(int i) {
        throw new Error("Illegal validation call");
    }

    @Override // javax.microedition.media.tone.Event
    public int doValidate(int i) {
        throw new Error("Illegal validation call");
    }

    @Override // javax.microedition.media.tone.Event
    public int validate(int i) {
        Enumeration<Event> enumerationElements = this.events.elements();
        while (enumerationElements.hasMoreElements()) {
            int iValidate = enumerationElements.nextElement().validate(i);
            if (iValidate != 0) {
                return iValidate;
            }
        }
        throw new IllegalArgumentException("Illegal event found, sequence is corrupted");
    }
}
