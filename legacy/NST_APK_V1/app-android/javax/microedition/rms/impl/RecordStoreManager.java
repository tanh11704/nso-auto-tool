package javax.microedition.rms.impl;

import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface RecordStoreManager {
    void deleteRecord(RecordStoreImpl recordStoreImpl, int i);

    void deleteRecordStore(String str);

    String getName();

    int getSizeAvailable(RecordStoreImpl recordStoreImpl);

    String[] listRecordStores();

    void loadRecord(RecordStoreImpl recordStoreImpl, int i);

    RecordStore openRecordStore(String str, boolean z);

    void saveRecord(RecordStoreImpl recordStoreImpl, int i);
}
