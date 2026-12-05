package javax.microedition.media;

import org.billthefarmer.mididriver.MidiDriver;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MidiInterface {
    private static MidiDriver driver;

    public static synchronized MidiDriver getDriver() {
        try {
            if (driver == null) {
                if (MidiDriver.a == null) {
                    MidiDriver.a = new MidiDriver();
                }
                MidiDriver midiDriver = MidiDriver.a;
                driver = midiDriver;
                midiDriver.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return driver;
    }
}
