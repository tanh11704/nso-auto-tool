package javax.microedition.rms.impl;

import android.util.Log;
import defpackage.V0;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import javax.microedition.shell.AppClassLoader;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AndroidRecordStoreManager implements RecordStoreManager {
    private static final Object NULL_STORE = new Object();
    private static final String RECORD_STORE_HEADER_SUFFIX = ".rsh";
    private static final String RECORD_STORE_RECORD_SUFFIX = ".rsr";
    private static final String TAG = "RecordStore";
    private Map<String, Object> recordStores = null;

    private synchronized void deleteFromDisk(RecordStoreImpl recordStoreImpl, int i) {
        String headerFileName = getHeaderFileName(recordStoreImpl.getName());
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(ContextHolder.openFileOutput(headerFileName));
            try {
                recordStoreImpl.writeHeader(dataOutputStream);
                dataOutputStream.close();
                ContextHolder.deleteFile(getRecordFileName(recordStoreImpl.getName(), i));
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            Log.e(TAG, "RecordStore.saveToDisk: ERROR writing object to " + headerFileName, e);
            throw new RecordStoreException(e.getMessage());
        }
    }

    private String getHeaderFileName(String str) {
        return V0.q(str, RECORD_STORE_HEADER_SUFFIX);
    }

    private String getRecordFileName(String str, int i) {
        return str + "." + i + RECORD_STORE_RECORD_SUFFIX;
    }

    private synchronized void initializeIfNecessary() {
        if (this.recordStores == null) {
            this.recordStores = new ConcurrentHashMap();
            String[] list = new File(AppClassLoader.getDataDir()).list();
            if (list != null) {
                for (String str : list) {
                    if (str.endsWith(RECORD_STORE_HEADER_SUFFIX)) {
                        this.recordStores.put(str.substring(0, str.length() - 4), NULL_STORE);
                    }
                }
            }
        }
    }

    private synchronized void saveToDisk(RecordStoreImpl recordStoreImpl, int i) {
        String headerFileName = getHeaderFileName(recordStoreImpl.getName());
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(ContextHolder.openFileOutput(headerFileName));
            try {
                recordStoreImpl.writeHeader(dataOutputStream);
                dataOutputStream.close();
                if (i != -1) {
                    String recordFileName = getRecordFileName(recordStoreImpl.getName(), i);
                    try {
                        DataOutputStream dataOutputStream2 = new DataOutputStream(ContextHolder.openFileOutput(recordFileName));
                        try {
                            recordStoreImpl.writeRecord(dataOutputStream2, i);
                            dataOutputStream2.close();
                        } catch (Throwable th) {
                            try {
                                dataOutputStream2.close();
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        Log.e(TAG, "RecordStore.saveToDisk: ERROR writing object to " + recordFileName, e);
                        throw new RecordStoreException(e.getMessage());
                    }
                }
            } catch (Throwable th3) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th4) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                    } catch (Exception unused2) {
                    }
                }
                throw th3;
            }
        } catch (IOException e2) {
            Log.e(TAG, "RecordStore.saveToDisk: ERROR writing object to " + headerFileName, e2);
            throw new RecordStoreException(e2.getMessage());
        }
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public void deleteRecord(RecordStoreImpl recordStoreImpl, int i) {
        deleteFromDisk(recordStoreImpl, i);
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public void deleteRecordStore(String str) throws RecordStoreException {
        initializeIfNecessary();
        String strReplaceAll = str.replaceAll("[/\\\\:*?\"<>|]", "");
        Object obj = this.recordStores.get(strReplaceAll);
        if (obj == null) {
            throw new RecordStoreNotFoundException(strReplaceAll);
        }
        if ((obj instanceof RecordStoreImpl) && ((RecordStoreImpl) obj).isOpen()) {
            throw new RecordStoreException();
        }
        File file = new File(AppClassLoader.getDataDir());
        String strQ = V0.q(strReplaceAll, ".");
        String[] list = file.list();
        if (list != null) {
            for (String str2 : list) {
                int iIndexOf = str2.indexOf(46, strQ.length() + 1);
                if ((iIndexOf == -1 || iIndexOf == str2.lastIndexOf(46)) && str2.startsWith(strQ)) {
                    new File(file, str2).delete();
                }
            }
        }
        this.recordStores.remove(strReplaceAll);
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public String getName() {
        return "Android record store";
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public int getSizeAvailable(RecordStoreImpl recordStoreImpl) {
        return 1048576;
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public String[] listRecordStores() {
        initializeIfNecessary();
        String[] strArr = (String[]) this.recordStores.keySet().toArray(new String[0]);
        if (strArr.length > 0) {
            return strArr;
        }
        return null;
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public void loadRecord(RecordStoreImpl recordStoreImpl, int i) throws InvalidRecordIDException {
        String recordFileName = getRecordFileName(recordStoreImpl.getName(), i);
        try {
            DataInputStream dataInputStream = new DataInputStream(ContextHolder.openFileInput(recordFileName));
            try {
                recordStoreImpl.readRecord(dataInputStream);
                dataInputStream.close();
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            throw new InvalidRecordIDException();
        } catch (IOException e) {
            Log.e(TAG, "RecordStore.loadFromDisk: ERROR reading " + recordFileName, e);
        }
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public RecordStore openRecordStore(String str, boolean z) throws RecordStoreNotFoundException {
        RecordStoreImpl recordStoreImpl;
        initializeIfNecessary();
        String strReplaceAll = str.replaceAll("[/\\\\:*?\"<>|]", "");
        Object obj = this.recordStores.get(strReplaceAll);
        if (obj instanceof RecordStoreImpl) {
            RecordStoreImpl recordStoreImpl2 = (RecordStoreImpl) obj;
            if (recordStoreImpl2.isOpen()) {
                recordStoreImpl2.setOpen();
                return recordStoreImpl2;
            }
        }
        File file = new File(AppClassLoader.getDataDir(), getHeaderFileName(strReplaceAll));
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                recordStoreImpl = new RecordStoreImpl(this);
                recordStoreImpl.readHeader(dataInputStream);
                recordStoreImpl.setOpen();
                dataInputStream.close();
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    } catch (Exception unused) {
                        throw th;
                    }
                }
            }
        } catch (FileNotFoundException unused2) {
            if (!z) {
                throw new RecordStoreNotFoundException(strReplaceAll);
            }
            recordStoreImpl = new RecordStoreImpl(this, strReplaceAll);
            recordStoreImpl.setOpen();
            saveToDisk(recordStoreImpl, -1);
        } catch (IOException e) {
            Log.w(TAG, "openRecordStore: broken header " + file, e);
            recordStoreImpl = new RecordStoreImpl(this, strReplaceAll);
            recordStoreImpl.setOpen();
            saveToDisk(recordStoreImpl, -1);
        }
        RecordStoreImpl recordStoreImpl3 = recordStoreImpl;
        this.recordStores.put(strReplaceAll, recordStoreImpl3);
        synchronized (recordStoreImpl3.records) {
            File file2 = new File(AppClassLoader.getDataDir());
            String str2 = strReplaceAll + ".";
            String[] list = file2.list();
            if (list != null) {
                for (String str3 : list) {
                    if (str3.startsWith(str2) && str3.endsWith(RECORD_STORE_RECORD_SUFFIX)) {
                        File file3 = new File(file2, str3);
                        try {
                            DataInputStream dataInputStream2 = new DataInputStream(new FileInputStream(file3));
                            try {
                                recordStoreImpl3.readRecord(dataInputStream2);
                                dataInputStream2.close();
                            } catch (Throwable th3) {
                                try {
                                    dataInputStream2.close();
                                } catch (Throwable th4) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                    } catch (Exception unused3) {
                                    }
                                }
                                throw th3;
                            }
                        } catch (IOException e2) {
                            Log.w(TAG, "loadFromDisk: broken record " + file3, e2);
                            int length = str2.length();
                            int length2 = str3.length();
                            if (length + 4 < length2) {
                                try {
                                    recordStoreImpl3.records.put(Integer.valueOf(Integer.parseInt(str3.substring(length, length2 - 4))), new byte[0]);
                                } catch (NumberFormatException unused4) {
                                    Log.w(TAG, "loadFromDisk: ERROR stubbing broken record " + file3);
                                }
                            }
                        }
                    }
                }
            }
        }
        return recordStoreImpl3;
    }

    @Override // javax.microedition.rms.impl.RecordStoreManager
    public void saveRecord(RecordStoreImpl recordStoreImpl, int i) {
        saveToDisk(recordStoreImpl, i);
    }
}
