package javax.microedition.io;

import java.io.DataInput;
import java.io.DataOutput;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Datagram extends DataInput, DataOutput {
    String getAddress();

    byte[] getData();

    int getLength();

    int getOffset();

    void reset();

    void setAddress(String str);

    void setAddress(Datagram datagram);

    void setData(byte[] bArr, int i, int i2);

    void setLength(int i);
}
