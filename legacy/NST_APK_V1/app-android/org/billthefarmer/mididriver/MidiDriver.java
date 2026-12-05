package org.billthefarmer.mididriver;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MidiDriver {
    public static MidiDriver a;

    static {
        System.loadLibrary("midi");
    }

    private native boolean init();

    public final void a() {
        init();
    }

    public native boolean write(byte[] bArr);
}
