package javax.microedition.rms.impl;

import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ExtendedRecordListener extends RecordListener {
    public static final int RECORD_ADD = 1;
    public static final int RECORD_CHANGE = 3;
    public static final int RECORD_DELETE = 4;
    public static final int RECORD_READ = 2;

    void recordEvent(int i, long j, RecordStore recordStore, int i2);
}
