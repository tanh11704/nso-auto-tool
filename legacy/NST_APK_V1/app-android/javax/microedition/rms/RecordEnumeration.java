package javax.microedition.rms;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface RecordEnumeration {
    void destroy();

    boolean hasNextElement();

    boolean hasPreviousElement();

    boolean isKeptUpdated();

    void keepUpdated(boolean z);

    byte[] nextRecord();

    int nextRecordId();

    int numRecords();

    byte[] previousRecord();

    int previousRecordId();

    void rebuild();

    void reset();
}
