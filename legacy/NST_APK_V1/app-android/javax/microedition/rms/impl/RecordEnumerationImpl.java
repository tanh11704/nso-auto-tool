package javax.microedition.rms.impl;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreNotOpenException;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RecordEnumerationImpl implements RecordEnumeration {
    private final RecordComparator comparator;
    private int currentRecord;
    private final Vector<EnumerationRecord> enumerationRecords = new Vector<>();
    private final RecordFilter filter;
    private boolean keepUpdated;
    private final RecordListener recordListener;
    private final RecordStoreImpl recordStoreImpl;

    public static class EnumerationRecord {
        final int recordId;
        final byte[] value;

        public EnumerationRecord(int i, byte[] bArr) {
            this.recordId = i;
            this.value = bArr;
        }
    }

    public RecordEnumerationImpl(RecordStoreImpl recordStoreImpl, RecordFilter recordFilter, RecordComparator recordComparator, boolean z) {
        RecordListener recordListener = new RecordListener() { // from class: javax.microedition.rms.impl.RecordEnumerationImpl.1
            @Override // javax.microedition.rms.RecordListener
            public void recordAdded(RecordStore recordStore, int i) {
                RecordEnumerationImpl.this.rebuild();
            }

            @Override // javax.microedition.rms.RecordListener
            public void recordChanged(RecordStore recordStore, int i) {
                RecordEnumerationImpl.this.rebuild();
            }

            @Override // javax.microedition.rms.RecordListener
            public void recordDeleted(RecordStore recordStore, int i) {
                RecordEnumerationImpl.this.rebuild();
            }
        };
        this.recordListener = recordListener;
        this.recordStoreImpl = recordStoreImpl;
        this.filter = recordFilter;
        this.comparator = recordComparator;
        this.keepUpdated = z;
        rebuild();
        if (z) {
            recordStoreImpl.addRecordListener(recordListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$rebuild$0(EnumerationRecord enumerationRecord, EnumerationRecord enumerationRecord2) {
        return this.comparator.compare(enumerationRecord.value, enumerationRecord2.value);
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public boolean hasNextElement() {
        return this.currentRecord != numRecords();
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public boolean hasPreviousElement() {
        return this.currentRecord != 0;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public boolean isKeptUpdated() {
        return this.keepUpdated;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void keepUpdated(boolean z) {
        if (!z) {
            this.recordStoreImpl.removeRecordListener(this.recordListener);
        } else if (!this.keepUpdated) {
            rebuild();
            this.recordStoreImpl.addRecordListener(this.recordListener);
        }
        this.keepUpdated = z;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public byte[] nextRecord() throws RecordStoreNotOpenException, InvalidRecordIDException {
        if (!this.recordStoreImpl.isOpen()) {
            throw new RecordStoreNotOpenException();
        }
        if (this.currentRecord >= numRecords()) {
            throw new InvalidRecordIDException();
        }
        byte[] bArr = (byte[]) this.enumerationRecords.elementAt(this.currentRecord).value.clone();
        this.currentRecord++;
        return bArr;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public int nextRecordId() throws InvalidRecordIDException {
        if (this.currentRecord >= numRecords()) {
            throw new InvalidRecordIDException();
        }
        int i = this.enumerationRecords.elementAt(this.currentRecord).recordId;
        this.currentRecord++;
        return i;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public int numRecords() {
        return this.enumerationRecords.size();
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public byte[] previousRecord() throws RecordStoreNotOpenException, InvalidRecordIDException {
        if (!this.recordStoreImpl.isOpen()) {
            throw new RecordStoreNotOpenException();
        }
        int i = this.currentRecord;
        if (i < 0) {
            throw new InvalidRecordIDException();
        }
        int i2 = i - 1;
        this.currentRecord = i2;
        return (byte[]) this.enumerationRecords.elementAt(i2).value.clone();
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public int previousRecordId() throws InvalidRecordIDException {
        int i = this.currentRecord;
        if (i < 0) {
            throw new InvalidRecordIDException();
        }
        int i2 = i - 1;
        this.currentRecord = i2;
        return this.enumerationRecords.elementAt(i2).recordId;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void rebuild() {
        this.enumerationRecords.removeAllElements();
        synchronized (this.recordStoreImpl.records) {
            try {
                for (Map.Entry<Integer, byte[]> entry : this.recordStoreImpl.records.entrySet()) {
                    byte[] value = entry.getValue();
                    RecordFilter recordFilter = this.filter;
                    if (recordFilter == null || recordFilter.matches(value)) {
                        this.enumerationRecords.add(new EnumerationRecord(entry.getKey().intValue(), value));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.comparator != null) {
            Collections.sort(this.enumerationRecords, new Comparator() { // from class: javax.microedition.rms.impl.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return this.a.lambda$rebuild$0((RecordEnumerationImpl.EnumerationRecord) obj, (RecordEnumerationImpl.EnumerationRecord) obj2);
                }
            });
        }
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void reset() {
        this.currentRecord = 0;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void destroy() {
    }
}
