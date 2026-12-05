package javax.microedition.rms.impl;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreFullException;
import javax.microedition.rms.RecordStoreNotOpenException;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RecordStoreImpl extends RecordStore {
    private static final String TAG = "javax.microedition.rms.impl.RecordStoreImpl";
    private static final byte[] fileIdentifier = "MIDRMS".getBytes();
    private static final byte versionMajor = 3;
    private static final byte versionMinor = 0;
    private boolean open;
    private final RecordStoreManager recordStoreManager;
    private String recordStoreName;
    final HashMap<Integer, byte[]> records = new HashMap<>();
    private final Vector<RecordListener> recordListeners = new Vector<>();
    private int lastRecordId = 0;
    private int version = 0;
    private long lastModified = 0;
    private int openCount = 0;

    public RecordStoreImpl(RecordStoreManager recordStoreManager, String str) {
        this.recordStoreManager = recordStoreManager;
        if (str.length() <= 32) {
            this.recordStoreName = str;
        } else {
            this.recordStoreName = str.substring(0, 32);
        }
        this.open = false;
    }

    private void fireRecordListener(int i, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Vector<RecordListener> vector = this.recordListeners;
        if (vector != null) {
            Enumeration<RecordListener> enumerationElements = vector.elements();
            while (enumerationElements.hasMoreElements()) {
                RecordListener recordListenerNextElement = enumerationElements.nextElement();
                if (recordListenerNextElement instanceof ExtendedRecordListener) {
                    ((ExtendedRecordListener) recordListenerNextElement).recordEvent(i, jCurrentTimeMillis, this, i2);
                } else if (i == 1) {
                    recordListenerNextElement.recordAdded(this, i2);
                } else if (i == 3) {
                    recordListenerNextElement.recordChanged(this, i2);
                } else if (i == 4) {
                    recordListenerNextElement.recordDeleted(this, i2);
                }
            }
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public int addRecord(byte[] bArr, int i, int i2) throws RecordStoreNotOpenException, RecordStoreFullException {
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        if (bArr == null && i2 > 0) {
            throw null;
        }
        if (i2 > this.recordStoreManager.getSizeAvailable(this)) {
            throw new RecordStoreFullException();
        }
        byte[] bArr2 = new byte[i2];
        if (bArr != null) {
            System.arraycopy(bArr, i, bArr2, 0, i2);
        }
        int nextRecordID = getNextRecordID();
        synchronized (this.records) {
            this.records.put(Integer.valueOf(nextRecordID), bArr2);
            this.version++;
            this.lastModified = System.currentTimeMillis();
            this.lastRecordId = nextRecordID;
        }
        this.recordStoreManager.saveRecord(this, nextRecordID);
        fireRecordListener(1, nextRecordID);
        return nextRecordID;
    }

    @Override // javax.microedition.rms.RecordStore
    public void addRecordListener(RecordListener recordListener) {
        if (this.recordListeners.contains(recordListener)) {
            return;
        }
        this.recordListeners.addElement(recordListener);
    }

    @Override // javax.microedition.rms.RecordStore
    public void closeRecordStore() {
        synchronized (this.records) {
            try {
                if (!this.open) {
                    throw new RecordStoreNotOpenException();
                }
                int i = this.openCount - 1;
                this.openCount = i;
                if (i > 0) {
                    return;
                }
                Vector<RecordListener> vector = this.recordListeners;
                if (vector != null) {
                    vector.removeAllElements();
                }
                this.records.clear();
                this.open = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public void deleteRecord(int i) throws RecordStoreNotOpenException {
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this.records) {
            if (this.records.remove(Integer.valueOf(i)) == null) {
                throw new InvalidRecordIDException();
            }
            this.version++;
            this.lastModified = System.currentTimeMillis();
        }
        this.recordStoreManager.deleteRecord(this, i);
        fireRecordListener(4, i);
    }

    @Override // javax.microedition.rms.RecordStore
    public RecordEnumeration enumerateRecords(RecordFilter recordFilter, RecordComparator recordComparator, boolean z) throws RecordStoreNotOpenException {
        if (this.open) {
            return new RecordEnumerationImpl(this, recordFilter, recordComparator, z);
        }
        throw new RecordStoreNotOpenException();
    }

    @Override // javax.microedition.rms.RecordStore
    public long getLastModified() throws RecordStoreNotOpenException {
        long j;
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this.records) {
            j = this.lastModified;
        }
        return j;
    }

    @Override // javax.microedition.rms.RecordStore
    public String getName() throws RecordStoreNotOpenException {
        if (this.open) {
            return this.recordStoreName;
        }
        throw new RecordStoreNotOpenException();
    }

    @Override // javax.microedition.rms.RecordStore
    public int getNextRecordID() throws RecordStoreNotOpenException {
        int i;
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this.records) {
            i = this.lastRecordId + 1;
            if (i < 0) {
                i = 0;
            }
        }
        return i;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getNumRecords() throws RecordStoreNotOpenException {
        if (this.open) {
            return this.records.size();
        }
        throw new RecordStoreNotOpenException();
    }

    @Override // javax.microedition.rms.RecordStore
    public int getRecord(int i, byte[] bArr, int i2) throws RecordStoreNotOpenException {
        int length;
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this.records) {
            try {
                byte[] bArr2 = this.records.get(Integer.valueOf(i));
                if (bArr2 == null) {
                    throw new InvalidRecordIDException();
                }
                length = bArr2.length;
                System.arraycopy(bArr2, 0, bArr, i2, length);
            } catch (Throwable th) {
                throw th;
            }
        }
        return length;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getRecordSize(int i) throws RecordStoreNotOpenException {
        int length;
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this.records) {
            try {
                byte[] bArr = this.records.get(Integer.valueOf(i));
                if (bArr == null) {
                    throw new InvalidRecordIDException();
                }
                length = bArr.length;
            } catch (Throwable th) {
                throw th;
            }
        }
        return length;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getSize() throws RecordStoreNotOpenException {
        int length;
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this.records) {
            try {
                length = 0;
                for (byte[] bArr : this.records.values()) {
                    if (bArr != null) {
                        length += bArr.length;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return length;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getSizeAvailable() throws RecordStoreNotOpenException {
        if (this.open) {
            return this.recordStoreManager.getSizeAvailable(this);
        }
        throw new RecordStoreNotOpenException();
    }

    @Override // javax.microedition.rms.RecordStore
    public int getVersion() throws RecordStoreNotOpenException {
        int i;
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this.records) {
            i = this.version;
        }
        return i;
    }

    public boolean isOpen() {
        return this.open;
    }

    public void readHeader(DataInputStream dataInputStream) throws IOException {
        for (byte b : fileIdentifier) {
            if (dataInputStream.read() != b) {
                throw new IOException();
            }
        }
        dataInputStream.readByte();
        dataInputStream.readByte();
        dataInputStream.readByte();
        this.recordStoreName = dataInputStream.readUTF();
        this.lastModified = dataInputStream.readLong();
        this.version = dataInputStream.readInt();
        dataInputStream.readInt();
        dataInputStream.readByte();
        dataInputStream.readInt();
        if (dataInputStream.available() >= 4) {
            this.lastRecordId = dataInputStream.readInt();
        }
    }

    public void readRecord(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        if (i > this.lastRecordId) {
            this.lastRecordId = i;
        }
        dataInputStream.readInt();
        int i2 = dataInputStream.readInt();
        byte[] bArr = new byte[i2];
        dataInputStream.readFully(bArr, 0, i2);
        this.records.put(Integer.valueOf(i), bArr);
    }

    @Override // javax.microedition.rms.RecordStore
    public void removeRecordListener(RecordListener recordListener) {
        this.recordListeners.removeElement(recordListener);
    }

    public void setOpen() {
        this.openCount++;
        this.open = true;
    }

    @Override // javax.microedition.rms.RecordStore
    public void setRecord(int i, byte[] bArr, int i2, int i3) throws RecordStoreNotOpenException, RecordStoreFullException {
        if (!this.open) {
            throw new RecordStoreNotOpenException();
        }
        if (i3 > this.recordStoreManager.getSizeAvailable(this)) {
            throw new RecordStoreFullException();
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        synchronized (this.records) {
            if (!this.records.containsKey(Integer.valueOf(i))) {
                throw new InvalidRecordIDException();
            }
            this.records.put(Integer.valueOf(i), bArr2);
            this.version++;
            this.lastModified = System.currentTimeMillis();
        }
        this.recordStoreManager.saveRecord(this, i);
        fireRecordListener(3, i);
    }

    public void writeHeader(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.write(fileIdentifier);
        dataOutputStream.write(3);
        dataOutputStream.write(0);
        dataOutputStream.write(0);
        dataOutputStream.writeUTF(this.recordStoreName);
        dataOutputStream.writeLong(this.lastModified);
        dataOutputStream.writeInt(this.version);
        dataOutputStream.writeInt(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeInt(this.records.size());
        dataOutputStream.writeInt(this.lastRecordId);
    }

    public void writeRecord(DataOutputStream dataOutputStream, int i) throws IOException {
        dataOutputStream.writeInt(i);
        dataOutputStream.writeInt(0);
        try {
            byte[] record = getRecord(i);
            if (record == null) {
                dataOutputStream.writeInt(0);
            } else {
                dataOutputStream.writeInt(record.length);
                dataOutputStream.write(record);
            }
        } catch (RecordStoreException unused) {
            throw new IOException();
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public byte[] getRecord(int i) throws RecordStoreNotOpenException {
        byte[] bArr;
        if (this.open) {
            synchronized (this.records) {
                try {
                    byte[] bArr2 = this.records.get(Integer.valueOf(i));
                    if (bArr2 != null) {
                        bArr = bArr2.length < 1 ? null : (byte[]) bArr2.clone();
                    } else {
                        throw new InvalidRecordIDException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return bArr;
        }
        throw new RecordStoreNotOpenException();
    }

    public RecordStoreImpl(RecordStoreManager recordStoreManager) {
        this.recordStoreManager = recordStoreManager;
    }
}
