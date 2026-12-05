package javax.microedition.io.file;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import javax.microedition.io.StreamConnection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface FileConnection extends StreamConnection {
    long availableSize();

    boolean canRead();

    boolean canWrite();

    void create();

    void delete();

    long directorySize(boolean z);

    boolean exists();

    long fileSize();

    String getName();

    String getPath();

    String getURL();

    boolean isDirectory();

    boolean isHidden();

    boolean isOpen();

    long lastModified();

    Enumeration list();

    Enumeration list(String str, boolean z);

    void mkdir();

    @Override // javax.microedition.io.InputConnection
    DataInputStream openDataInputStream();

    @Override // javax.microedition.io.OutputConnection
    DataOutputStream openDataOutputStream();

    @Override // javax.microedition.io.InputConnection
    InputStream openInputStream();

    @Override // javax.microedition.io.OutputConnection
    OutputStream openOutputStream();

    OutputStream openOutputStream(long j);

    void rename(String str);

    void setFileConnection(String str);

    void setHidden(boolean z);

    void setReadable(boolean z);

    void setWritable(boolean z);

    long totalSize();

    void truncate(long j);

    long usedSize();
}
